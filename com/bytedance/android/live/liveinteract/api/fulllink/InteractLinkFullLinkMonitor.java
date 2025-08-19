package com.bytedance.android.live.liveinteract.api.fulllink;

import X.C0C58;
import X.C0C7H;
import X.C0CKT;
import X.C309360Bxj;
import X.C315980CKb;
import X.C936650aNA;
import android.util.Log;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkMultiInviteResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class InteractLinkFullLinkMonitor {
    public static final Set<Long> LIZ = new LinkedHashSet();
    public static final Map<String, Long> LIZIZ = new LinkedHashMap();
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static boolean LJFF;
    public static boolean LJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LinkSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LinkSource[] $VALUES;
        public static final LinkSource APPLY;
        public static final LinkSource APPLY_AUTO;
        public static final LinkSource JOIN;
        public static final LinkSource REPLY;
        public static final LinkSource UNKNOWN;
        public final String des;

        public static EnumEntries<LinkSource> getEntries() {
            return $ENTRIES;
        }

        public final String getDes() {
            return this.des;
        }

        public static LinkSource[] values() {
            return (LinkSource[]) $VALUES.clone();
        }

        static {
            LinkSource linkSource = new LinkSource("APPLY", 0, "apply");
            APPLY = linkSource;
            LinkSource linkSource2 = new LinkSource("APPLY_AUTO", 1, "apply_auto");
            APPLY_AUTO = linkSource2;
            LinkSource linkSource3 = new LinkSource("REPLY", 2, "reply");
            REPLY = linkSource3;
            LinkSource linkSource4 = new LinkSource("JOIN", 3, "join");
            JOIN = linkSource4;
            LinkSource linkSource5 = new LinkSource("UNKNOWN", 4, "unknown");
            UNKNOWN = linkSource5;
            LinkSource[] linkSourceArr = {linkSource, linkSource2, linkSource3, linkSource4, linkSource5};
            $VALUES = linkSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(linkSourceArr);
        }

        public static LinkSource valueOf(String str) {
            return (LinkSource) Enum.valueOf(LinkSource.class, str);
        }

        public LinkSource(String str, int i, String str2) {
            this.des = str2;
        }
    }

    @JvmStatic
    public static final void LJJII() {
        System.currentTimeMillis();
        C0CKT.LJIJJ(LinkMonitorData.LiveCoreAudioCaptureStarted, new JSONObject(), 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJIIZ() {
        LJ = System.currentTimeMillis();
        C0CKT.LJIJJ(LinkMonitorData.LiveCoreVideoCaptureStarted, new JSONObject(), 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJL() {
        JSONObject jSONObject = new JSONObject();
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.CloseLink, "stopRtc", 0, null, jSONObject, 88);
        C0CKT.LJIJJ(LinkMonitorData.StopRtc, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJIILJJIL() {
        MultiTraceData$TraceEvent multiTraceData$TraceEvent;
        JSONObject jSONObject = new JSONObject();
        LIZ(jSONObject);
        if (LJFF) {
            multiTraceData$TraceEvent = MultiTraceData$TraceEvent.AudienceApplyLink;
        } else {
            if (LJI) {
                multiTraceData$TraceEvent = MultiTraceData$TraceEvent.InviteAudienceLink;
            }
            C0CKT.LJJIFFI(LinkMonitorData.StartJoinChannel, null, 0L, "", jSONObject, 98);
        }
        if (multiTraceData$TraceEvent != null) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, multiTraceData$TraceEvent, "start_join_channel", 0, null, jSONObject, 88);
        }
        C0CKT.LJJIFFI(LinkMonitorData.StartJoinChannel, null, 0L, "", jSONObject, 98);
    }

    @JvmStatic
    public static final void LJJIII() throws JSONException {
        if (LJ == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", System.currentTimeMillis() - LJ);
        LJ = 0L;
        C0CKT.LJIJJ(LinkMonitorData.LiveCoreVideoCaptureFirstFrame, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJJJZI() {
        JSONObject jSONObject = new JSONObject();
        LIZ(jSONObject);
        if (LJFF) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.AudienceApplyLink, "startRtc", 0, null, jSONObject, 88);
        } else if (LJI) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.InviteAudienceLink, "startRtc", 0, null, jSONObject, 88);
        }
        C0CKT.LJIJJ(LinkMonitorData.StartRtc, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJI() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        LIZ(jSONObject);
        if (LJFF) {
            long jCurrentTimeMillis = System.currentTimeMillis() - LIZJ;
            jSONObject.put("duration", jCurrentTimeMillis);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("advance apply link rtc set up duration ");
            sb.append(jCurrentTimeMillis);
            ALogger.d("ttlive_multi_advance_link", StringBuilderCache.release(sb));
            C0CKT.LJIJJ(LinkMonitorData.ApplyRTCSetupSuccess, jSONObject, 0, null, false, 28);
            return;
        }
        if (!LJI) {
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - LIZLLL;
        jSONObject.put("duration", jCurrentTimeMillis2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("advance reply link rtc set up duration ");
        sb2.append(jCurrentTimeMillis2);
        ALogger.d("ttlive_multi_advance_link", StringBuilderCache.release(sb2));
        C0CKT.LJIJJ(LinkMonitorData.ReplyRTCSetupSuccess, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJIFFI() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        LIZ(jSONObject);
        if (LJFF) {
            long jCurrentTimeMillis = System.currentTimeMillis() - LIZJ;
            jSONObject.put("duration", jCurrentTimeMillis);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("advance apply link server set up duration ");
            sb.append(jCurrentTimeMillis);
            ALogger.d("ttlive_multi_advance_link", StringBuilderCache.release(sb));
            C0CKT.LJIJJ(LinkMonitorData.ApplyJoinChannelSuccess, jSONObject, 0, null, false, 28);
            return;
        }
        if (!LJI) {
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - LIZLLL;
        jSONObject.put("duration", jCurrentTimeMillis2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("advance reply link server set up duration ");
        sb2.append(jCurrentTimeMillis2);
        ALogger.d("ttlive_multi_advance_link", StringBuilderCache.release(sb2));
        C0CKT.LJIJJ(LinkMonitorData.ReplyJoinChannelSuccess, jSONObject, 0, null, false, 28);
    }

    public static void LIZ(JSONObject jSONObject) {
        LinkSource linkSource;
        if (LJFF) {
            linkSource = LinkSource.APPLY;
        } else if (LJI) {
            linkSource = LinkSource.REPLY;
        } else {
            linkSource = LinkSource.JOIN;
        }
        jSONObject.put("link_source", linkSource.getDes());
    }

    public static String LJII(String str) {
        IBaseUser iBaseUserO;
        ILinkUserInfoCenter<? extends ILinkPlayerInfoBridge> linkUserInfoCenter = ((IMiddlewareBaseInteractService) ServiceManager.LJIIJ(IMiddlewareBaseInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter != null && (iBaseUserO = linkUserInfoCenter.O(str)) != null) {
            return iBaseUserO.getIdString();
        }
        return null;
    }

    @JvmStatic
    public static final void LJIIZILJ(String toUserId) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        C0CKT.LJJIFFI(LinkMonitorData.StartKickOut, null, 0L, "", jSONObject, 98);
    }

    @JvmStatic
    public static final void LJJJJIZL(String toUserId) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        C0CKT.LJJIFFI(LinkMonitorData.StartSilence, null, 0L, "", jSONObject, 98);
    }

    @JvmStatic
    public static final void LJJJZ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("rtc_ext_info", str);
        C0CKT.LJIJJ(LinkMonitorData.StopForwardRoom, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJLIIIJJI(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trace_null_client", "client = null");
        jSONObject.put("req_src", str);
        C0CKT.LJIJJ(LinkMonitorData.StopForwardRoom, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJLIIIJJIZ(String toUserId) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        C0CKT.LJJIFFI(LinkMonitorData.StartUnSilence, null, 0L, "", jSONObject, 98);
    }

    public static void LJJLJLI(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("rtc_ext_info", str);
        C0CKT.LJIJJ(LinkMonitorData.UpdateRtcExtInfo, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJIJJ(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_source", str);
        LIZ(jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.CloseLink, "start_leave", 0, Log.getStackTraceString(new Throwable()), jSONObject, 64);
        C0CKT.LJJIFFI(LinkMonitorData.StartLeave, null, 0L, "", jSONObject, 98);
    }

    @JvmStatic
    public static final void LJJIJIIJIL(ILinkMicMessage iLinkMicMessage) throws JSONException {
        Long lValueOf;
        JSONObject jSONObject = new JSONObject();
        String str = null;
        if (iLinkMicMessage != null) {
            lValueOf = Long.valueOf(iLinkMicMessage.getMessageId());
        } else {
            lValueOf = null;
        }
        jSONObject.put("msg_id", lValueOf);
        if (iLinkMicMessage != null) {
            str = iLinkMicMessage.get_fromUserId();
        }
        jSONObject.put("from_user_id", str);
        C0CKT.LJIJJ(LinkMonitorData.AdminFirstInviteMessage, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJIJL(String linkMicId) throws JSONException {
        Intrinsics.checkNotNullParameter(linkMicId, "linkMicId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("link_user_id", LJII(linkMicId));
        jSONObject.put("link_mic_id", linkMicId);
        C0CKT.LJIJJ(LinkMonitorData.RTCFirstAudioFrame, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJIJLIJ(String linkMicId) throws JSONException {
        Intrinsics.checkNotNullParameter(linkMicId, "linkMicId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("link_user_id", LJII(linkMicId));
        jSONObject.put("link_mic_id", linkMicId);
        C0CKT.LJIJJ(LinkMonitorData.RTCFirstVideoFrame, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJJIL(int i) throws JSONException {
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) || C0C7H.LJIIJ().LJIIL()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("signal_type", i);
            C0CKT.LJJIFFI(LinkMonitorData.StartSendSignaling, null, 0L, "", jSONObject, 98);
        }
    }

    @JvmStatic
    public static final void LJJJLL(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        LIZ(jSONObject);
        jSONObject.put("duration", j);
        if (LJFF) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.AudienceApplyLink, "startRtcSuccess", 0, null, jSONObject, 88);
        } else if (LJI) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.InviteAudienceLink, "startRtcSuccess", 0, null, jSONObject, 88);
        }
        C0CKT.LJIJJ(LinkMonitorData.RTCStartSuccess, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJLIIIIJ(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", j);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.CloseLink, "stopRtcSuccess", 0, null, jSONObject, 88);
        C0CKT.LJIJJ(LinkMonitorData.RTCStopSuccess, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJIJIL(ILinkMicMessage iLinkMicMessage) throws JSONException {
        Long lValueOf;
        String str;
        Integer numValueOf;
        String str2;
        JSONObject jSONObject = new JSONObject();
        Long longOrNull = null;
        if (iLinkMicMessage != null) {
            lValueOf = Long.valueOf(iLinkMicMessage.getMessageId());
        } else {
            lValueOf = null;
        }
        jSONObject.put("msg_id", lValueOf);
        if (iLinkMicMessage != null) {
            str = iLinkMicMessage.get_fromUserId();
        } else {
            str = null;
        }
        jSONObject.put("from_user_id", str);
        if (iLinkMicMessage != null) {
            numValueOf = Integer.valueOf(iLinkMicMessage.getReplyType());
        } else {
            numValueOf = null;
        }
        jSONObject.put("reply_type", numValueOf);
        if (iLinkMicMessage != null && iLinkMicMessage.getReplyType() == ReplyType.Reject.ordinal()) {
            Set<Long> set = LIZ;
            Intrinsics.checkNotNullParameter(iLinkMicMessage, "<this>");
            String str3 = iLinkMicMessage.get_fromUserId();
            if (str3 != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3);
            }
            TypeIntrinsics.asMutableCollection(set).remove(longOrNull);
        } else {
            Map<String, Long> map = LIZIZ;
            if (iLinkMicMessage == null || (str2 = iLinkMicMessage.get_fromUserId()) == null) {
                str2 = "";
            }
            map.put(str2, Long.valueOf(System.currentTimeMillis()));
        }
        C0CKT.LJIJJ(LinkMonitorData.ReplyMessage, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJJ(String linkMicId) throws JSONException {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(linkMicId, "linkMicId");
        JSONObject jSONObject = new JSONObject();
        String strLJII = LJII(linkMicId);
        jSONObject.put("link_mic_id", linkMicId);
        jSONObject.put("link_user_id", strLJII);
        Set<Long> set = LIZ;
        Long longOrNull2 = null;
        if (strLJII != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJII);
        } else {
            longOrNull = null;
        }
        if (CollectionsKt___CollectionsKt.contains(set, longOrNull)) {
            if (strLJII != null) {
                longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJII);
            }
            TypeIntrinsics.asMutableCollection(set).remove(longOrNull2);
            jSONObject.put("link_source", "invite");
            Map<String, Long> map = LIZIZ;
            Long l = (Long) ((LinkedHashMap) map).get(String.valueOf(strLJII));
            if (l != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("link_user_id", strLJII);
                jSONObject2.put("duration", jCurrentTimeMillis);
                C0CKT.LJIJJ(LinkMonitorData.InviteLinkSuccess, jSONObject2, 0, null, false, 28);
            }
            map.remove(String.valueOf(strLJII));
        }
        C0CKT.LJIJJ(LinkMonitorData.RTCUserJoined, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJIIJJI(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", str);
        jSONObject.put("sec_to_user_id", str2);
        C0CKT.LJJIFFI(LinkMonitorData.StartInviteAudience, null, 0L, "", jSONObject, 98);
    }

    @JvmStatic
    public static final void LJJIIZI(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", str);
        jSONObject.put("sec_to_user_id", str2);
        C0CKT.LJJIFFI(LinkMonitorData.StartPermit, null, 0L, "", jSONObject, 98);
    }

    public static void LJJJJL(int i, String str) {
        String str2 = str;
        JSONObject jSONObject = new JSONObject();
        LinkMonitorData linkMonitorData = LinkMonitorData.LiveCoreAudioCaptureFailed;
        if (str2 == null) {
            str2 = "";
        }
        C0CKT.LJIJJ(linkMonitorData, jSONObject, i, str2, false, 16);
    }

    @JvmStatic
    public static final void LJJJJLL(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("stat", str);
        jSONObject.put("params", str2);
        C0CKT.LJIJJ(LinkMonitorData.RTCForwardRoomFailed, jSONObject, -1, str, false, 16);
    }

    @JvmStatic
    public static final void LJJJLZIJ(int i, String str) {
        String str2 = str;
        LJ = 0L;
        JSONObject jSONObject = new JSONObject();
        LinkMonitorData linkMonitorData = LinkMonitorData.LiveCoreVideoCaptureFailed;
        if (str2 == null) {
            str2 = "";
        }
        C0CKT.LJIJJ(linkMonitorData, jSONObject, i, str2, false, 16);
    }

    @JvmStatic
    public static final void LJJLIIIJILLIZJL(Config.MixStreamType mixStreamType, Config.MixStreamType mixStreamType2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("from", mixStreamType);
        jSONObject.put("to", mixStreamType2);
        C0CKT.LJIJJ(LinkMonitorData.SwitchMixType, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJIL(long j, String linkMicId) throws JSONException {
        Intrinsics.checkNotNullParameter(linkMicId, "linkMicId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("link_user_id", LJII(linkMicId));
        jSONObject.put("link_mic_id", linkMicId);
        jSONObject.put("duration", j);
        C0CKT.LJIJJ(LinkMonitorData.RTCFirstVideoFrameRender, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJIZ(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.RtcLinkError, "rtcError", i, str, jSONObject, 64);
        C0CKT.LJIJJ(LinkMonitorData.RTCError, jSONObject, i, String.valueOf(str), false, 16);
    }

    @JvmStatic
    public static final void LJJJI(long j, String linkMicId) throws JSONException {
        Intrinsics.checkNotNullParameter(linkMicId, "linkMicId");
        JSONObject jSONObject = new JSONObject();
        String strLJII = LJII(linkMicId);
        jSONObject.put("link_mic_id", linkMicId);
        jSONObject.put("link_user_id", strLJII);
        jSONObject.put("duration", j);
        C0CKT.LJIJJ(LinkMonitorData.RTCUserLeaved, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJJLIIL(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        LIZ(jSONObject);
        if (LJFF) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.AudienceApplyLink, "startRtcFailed", i, str, jSONObject, 64);
        } else if (LJI) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.InviteAudienceLink, "startRtcFailed", i, str, jSONObject, 64);
        }
        C0CKT.LJIJJ(LinkMonitorData.RTCStartFailed, jSONObject, i, String.valueOf(str), false, 16);
    }

    @JvmStatic
    public static final void LJJLI(long j, String str) {
        JSONObject jSONObject = new JSONObject();
        int i = (int) j;
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.CloseLink, "stopRtcFailed", i, String.valueOf(str), jSONObject, 64);
        C0CKT.LJIJJ(LinkMonitorData.RTCStopFailed, jSONObject, i, String.valueOf(str), false, 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJLIIIJ(boolean r6, java.lang.String r7) throws org.json.JSONException {
        /*
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r0 = "enable"
            r3.put(r0, r6)
            if (r7 == 0) goto L34
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            r2 = 1
            r0 = r0 ^ 1
            if (r0 != r2) goto L34
        L15:
            java.lang.String r1 = "reason"
            if (r2 == 0) goto L27
            r3.put(r1, r7)
        L1c:
            com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData r2 = com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData.SwitchAudio
            r4 = 0
            r5 = 0
            r7 = 28
            r6 = r4
            X.C0CKT.LJIJJ(r2, r3, r4, r5, r6, r7)
            return
        L27:
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)
            r3.put(r1, r0)
            goto L1c
        L34:
            r2 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor.LJJLIIIJ(boolean, java.lang.String):void");
    }

    @JvmStatic
    public static final void LJJLIIIJLLLLLLLZ(int i, String targetUserId) throws JSONException {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("link_type", i);
        jSONObject.put("to_user_id", targetUserId);
        C0CKT.LJJIFFI(LinkMonitorData.StartUpdateLinkType, null, 0L, "", jSONObject, 98);
    }

    @JvmStatic
    public static final void LJFF(int i, int i2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("link_type", i2);
        jSONObject.put("operation_type", i);
        if (i == OperateType.APPLY.ordinal()) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.AudienceApplyLink, "checkLinkPermission", 0, null, jSONObject, 88);
        } else if (i == OperateType.REPLY.ordinal()) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.InviteAudienceLink, "checkLinkPermission", 0, null, jSONObject, 88);
        }
        C0CKT.LJIJJ(LinkMonitorData.CheckLinkPermission, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJIILL(long j, Throwable th) {
        JSONObject jSONObject = new JSONObject();
        LIZ(jSONObject);
        Pair pairLJJII = C0CKT.LJJII(th, jSONObject);
        if (LJFF) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.AudienceApplyLink, "joinChannel", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        } else if (LJI) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.InviteAudienceLink, "joinChannel", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        }
        C0CKT.LIZ.LJJ(LinkMonitorData.JoinChannel, C0CKT.LJIIZILJ(), j, th, jSONObject, false);
    }

    @JvmStatic
    public static final void LJI(long j, String str, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_source", str);
        C0CKT.LIZ.LJJ(LinkMonitorData.CheckLinkers, C0CKT.LJIIZILJ(), j, th, jSONObject, false);
    }

    @JvmStatic
    public static final void LJIJ(long j, String toUserId, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        C0CKT.LIZ.LJJ(LinkMonitorData.KickOut, C0CKT.LJIIZILJ(), j, th, jSONObject, false);
    }

    @JvmStatic
    public static final void LJIJI(long j, String toUserId, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        C0CKT.LJJIFFI(LinkMonitorData.KickOut, null, j, logId, jSONObject, 98);
    }

    @JvmStatic
    public static final void LJJJJJ(long j, String toUserId, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        C0CKT.LIZ.LJJ(LinkMonitorData.Silence, C0CKT.LJIIZILJ(), j, th, jSONObject, false);
    }

    @JvmStatic
    public static final void LJJJJJL(long j, String toUserId, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        C0CKT.LJJIFFI(LinkMonitorData.Silence, null, j, logId, jSONObject, 98);
    }

    @JvmStatic
    public static final void LJJJJLI(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_room_id", str);
        jSONObject.put("rtc_ext_info", str2);
        jSONObject.put("remote_rtc_ext_info", str3);
        C0CKT.LJIJJ(LinkMonitorData.StartForwardRoom, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJLIIIJL(long j, String toUserId, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        C0CKT.LIZ.LJJ(LinkMonitorData.UnSilence, C0CKT.LJIIZILJ(), j, th, jSONObject, false);
    }

    @JvmStatic
    public static final void LJJLIIIJLJLI(long j, String toUserId, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        C0CKT.LJJIFFI(LinkMonitorData.UnSilence, null, j, logId, jSONObject, 98);
    }

    @JvmStatic
    public static final void LIZIZ(int i, int i2, String applySource) throws JSONException {
        Intrinsics.checkNotNullParameter(applySource, "applySource");
        LJFF = true;
        LJI = false;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("apply_position", i);
        jSONObject.put("apply_link_type", i2);
        jSONObject.put("apply_source", applySource);
        C0CKT.LJJIFFI(LinkMonitorData.StartApply, null, 0L, "", jSONObject, 98);
    }

    @JvmStatic
    public static final void LJIJJLI(long j, String str, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_source", str);
        Pair pairLJJII = C0CKT.LJJII(th, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.CloseLink, "leaveChannel", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        C0CKT.LIZ.LJJ(LinkMonitorData.Leave, C0CKT.LJIIZILJ(), j, th, jSONObject, false);
    }

    @JvmStatic
    public static final void LJIL(long j, String str, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        LIZ(jSONObject);
        jSONObject.put("request_source", str);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.CloseLink, "leaveChannel", 0, Log.getStackTraceString(new Throwable()), jSONObject, 64);
        C0CKT.LJJIFFI(LinkMonitorData.Leave, null, j, logId, jSONObject, 98);
    }

    @JvmStatic
    public static final void LJJJJ(int i, long j, Throwable th) throws JSONException {
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) || C0C7H.LJIIJ().LJIIL()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("signal_type", i);
            C0CKT.LIZ.LJJ(LinkMonitorData.SendSignaling, C0CKT.LJIIZILJ(), j, th, jSONObject, false);
        }
    }

    @JvmStatic
    public static final void LJJJJI(int i, long j, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(logId, "logId");
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) || C0C7H.LJIIJ().LJIIL()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("signal_type", i);
            C0CKT.LJJIFFI(LinkMonitorData.SendSignaling, null, j, logId, jSONObject, 98);
        }
    }

    @JvmStatic
    public static final void LJJJJZ(long j, Object obj, Object obj2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("stat", String.valueOf(obj));
        jSONObject.put("params", String.valueOf(obj2));
        jSONObject.put("duration", j);
        C0CKT.LJIJJ(LinkMonitorData.RTCForwardRoomSuccess, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJ(int i, int i2, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        LJFF = false;
        LJI = false;
        jSONObject.put("operation_type", i);
        jSONObject.put("link_type", i2);
        Pair pairLJJII = C0CKT.LJJII(th, jSONObject);
        if (i == OperateType.APPLY.ordinal()) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.AudienceApplyLink, "checkLinkPermission", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        } else if (i == OperateType.REPLY.ordinal()) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.InviteAudienceLink, "checkLinkPermission", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        }
        C0CKT.LJIJJ(LinkMonitorData.CheckLinkPermission, jSONObject, ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), false, 16);
    }

    @JvmStatic
    public static final void LJIIIIZZ(int i, String supportedScene, String openSource) throws JSONException {
        Intrinsics.checkNotNullParameter(supportedScene, "supportedScene");
        Intrinsics.checkNotNullParameter(openSource, "openSource");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("supported_scene", supportedScene);
        jSONObject.put("request_scene", i);
        jSONObject.put("open_source", openSource);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.ChatRoom, MultiTraceData$TraceEvent.OpenChatRoom, "startInit", 0, null, jSONObject, 88);
        C0CKT.LJJIFFI(LinkMonitorData.StartInit, null, 0L, "", jSONObject, 98);
        ALogger.stacktrace(3, "ttlive_link", ThreadMethodProxy.currentThread().getStackTrace());
    }

    @JvmStatic
    public static final void LJJIJ(String str, long j, String str2, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", str);
        jSONObject.put("sec_to_user_id", str2);
        C0CKT.LIZ.LJJ(LinkMonitorData.Permit, C0CKT.LJIIZILJ(), j, th, jSONObject, false);
    }

    @JvmStatic
    public static final void LJJLIIJ(long j, int i, String targetUserId, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("link_type", i);
        jSONObject.put("to_user_id", targetUserId);
        C0CKT.LIZ.LJJ(LinkMonitorData.UpdateLinkType, C0CKT.LJIIZILJ(), j, th, jSONObject, false);
    }

    @JvmStatic
    public static final void LJJLIL(int i, long j, String targetUserId, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("link_type", i);
        jSONObject.put("to_user_id", targetUserId);
        C0CKT.LJJIFFI(LinkMonitorData.UpdateLinkType, null, j, logId, jSONObject, 98);
    }

    @JvmStatic
    public static final void LJIIL(String str, long j, String secToUserId, Throwable th) throws JSONException {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", str);
        jSONObject.put("sec_to_user_id", secToUserId);
        Set<Long> set = LIZ;
        if (str != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
        } else {
            longOrNull = null;
        }
        TypeIntrinsics.asMutableCollection(set).remove(longOrNull);
        Pair pairLJJII = C0CKT.LJJII(th, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.InviteAudienceLink, "invite", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        C0CKT.LIZ.LJJ(LinkMonitorData.InviteAudience, C0CKT.LJIIZILJ(), j, th, jSONObject, false);
    }

    @JvmStatic
    public static final void LJJIIJ(LinkSource linkType, String linkOptInfo, long j, boolean z) {
        String str;
        LinkMonitorData linkMonitorData;
        LinkMonitorData linkMonitorData2;
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        Intrinsics.checkNotNullParameter(linkOptInfo, "linkOptInfo");
        if (linkType == LinkSource.UNKNOWN || j <= 0) {
            if (LJFF) {
                j = System.currentTimeMillis() - LIZJ;
                linkType = LinkSource.APPLY;
            } else if (LJI) {
                j = System.currentTimeMillis() - LIZLLL;
                linkType = LinkSource.REPLY;
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("link_source", linkType.getDes());
        jSONObject.put("duration", j);
        jSONObject.put("link_opt_info", linkOptInfo);
        if (z) {
            str = "LinkSuccessFirstFrame";
        } else {
            str = "LinkSuccess";
        }
        int i = C315980CKb.LIZ[linkType.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                if (z) {
                    linkMonitorData2 = LinkMonitorData.LinkSuccessFirstFrame;
                } else {
                    linkMonitorData2 = LinkMonitorData.ReplyLinkSuccess;
                }
                C0CKT.LJIJJ(linkMonitorData2, jSONObject, 0, null, false, 28);
                C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.InviteAudienceLink, str, 0, null, jSONObject, 88);
            }
        } else {
            if (z) {
                linkMonitorData = LinkMonitorData.LinkSuccessFirstFrame;
            } else {
                linkMonitorData = LinkMonitorData.ApplyLinkSuccess;
            }
            C0CKT.LJIJJ(linkMonitorData, jSONObject, 0, null, false, 28);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.AudienceApplyLink, str, 0, null, jSONObject, 88);
        }
        LIZJ = 0L;
        LIZLLL = 0L;
        LJFF = false;
        LJI = false;
    }

    @JvmStatic
    public static final void LJIILIIL(String str, String str2, long j, String logId, ILinkMultiInviteResponse response) throws JSONException {
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(response, "response");
        C0C58.LJIIL().LJJI = response.getRemoteLinkerSessionId();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", str);
        jSONObject.put("sec_to_user_id", str2);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.InviteAudienceLink, "invite", 0, null, jSONObject, 80);
        C0CKT.LJJIFFI(LinkMonitorData.InviteAudience, null, j, logId, jSONObject, 98);
    }

    public static void LJJ(int i, Boolean bool, Boolean bool2, int i2, int i3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("diff_count", i);
        jSONObject.put("video_capture_is_open", bool);
        jSONObject.put("audio_capture_is_open", bool2);
        jSONObject.put("silence_status", i2);
        jSONObject.put("link_type", i3);
        C0CKT.LJIJJ(LinkMonitorData.LinkSecurityCheckCountLog, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LJJIJIIJI(String str, String str2, long j, String logId, PermitResponse response) throws JSONException {
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(response, "response");
        C0C58.LJIIL().LJJI = response.getRemoteLinkerSessionId();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", str);
        jSONObject.put("sec_to_user_id", str2);
        C0CKT.LJJIFFI(LinkMonitorData.Permit, null, j, logId, jSONObject, 98);
    }

    @JvmStatic
    public static final void LIZJ(int i, int i2, long j, String applySource, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(applySource, "applySource");
        JSONObject jSONObject = new JSONObject();
        LJFF = false;
        jSONObject.put("apply_position", i);
        jSONObject.put("apply_link_type", i2);
        jSONObject.put("apply_source", applySource);
        Pair pairLJJII = C0CKT.LJJII(th, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.AudienceApplyLink, "apply", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        C0CKT.LIZ.LJJ(LinkMonitorData.Apply, C0CKT.LJIIZILJ(), j, th, jSONObject, false);
    }

    @JvmStatic
    public static final void LJIIIZ(int i, long j, String supportedScene, String openSource, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(supportedScene, "supportedScene");
        Intrinsics.checkNotNullParameter(openSource, "openSource");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("supported_scene", supportedScene);
        jSONObject.put("request_scene", i);
        jSONObject.put("open_source", openSource);
        Pair pairLJJII = C0CKT.LJJII(th, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.ChatRoom, MultiTraceData$TraceEvent.OpenChatRoom, "init", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        C0CKT.LIZ.LJJ(LinkMonitorData.Init, C0CKT.LJIIZILJ(), j, th, jSONObject, false);
    }

    @JvmStatic
    public static final void LJIILLIIL(long j, Long l, String str, String str2, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(logId, "logId");
        if (j <= 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("token", str);
        jSONObject.put("list_version", l);
        jSONObject.put("list_data", str2);
        LIZ(jSONObject);
        if (LJFF) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.AudienceApplyLink, "joinChannel", 0, null, jSONObject, 88);
        } else if (LJI) {
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.InviteAudienceLink, "joinChannel", 0, null, jSONObject, 88);
        }
        C0CKT.LJJIFFI(LinkMonitorData.JoinChannel, null, j, logId, jSONObject, 98);
    }

    @JvmStatic
    public static final void LJJLJ(String fromSource, String str, String str2, IMultiLiveCoreInfoBridge iMultiLiveCoreInfoBridge, IMultiRtcInfoBridge iMultiRtcInfoBridge) {
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("from_source", fromSource);
        if (str != null) {
            jSONObject.put("live_core_ext_info_from_server", str);
        }
        if (iMultiLiveCoreInfoBridge != null) {
            jSONObject.put("multi_live_core_ext_info_from_server", GsonProtectorUtils.toJson(GsonHelper.get(), iMultiLiveCoreInfoBridge));
        }
        if (str2 != null) {
            jSONObject.put("rtc_ext_info_from_server", str2);
        }
        if (iMultiRtcInfoBridge != null) {
            jSONObject.put("multi_rtc_ext_info_from_server", GsonProtectorUtils.toJson(GsonHelper.get(), iMultiRtcInfoBridge));
        }
        C0CKT.LJIJJ(LinkMonitorData.UpdateLiveCoreAndRtcExtInfoFromServer, jSONObject, 0, null, false, 28);
    }

    @JvmStatic
    public static final void LIZLLL(int i, int i2, String applySource, String logId, int i3, int i4, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(applySource, "applySource");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("apply_position", i);
        jSONObject.put("apply_link_type", i2);
        jSONObject.put("apply_source", applySource);
        jSONObject.put("is_auto_join", i3);
        jSONObject.put("is_auto_join_full", i4);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.AudienceApplyLink, "apply", 0, null, jSONObject, 80);
        C0CKT.LJJIFFI(LinkMonitorData.Apply, null, j, logId, jSONObject, 98);
    }

    @JvmStatic
    public static final void LJIIJ(String supportedScene, int i, int i2, ILinkInitResult initResult, long j, String logId, String openSource) throws JSONException {
        Intrinsics.checkNotNullParameter(supportedScene, "supportedScene");
        Intrinsics.checkNotNullParameter(initResult, "initResult");
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(openSource, "openSource");
        C0C58.LJIIL().LJJ = initResult.getLinkerSessionId();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("response_scene", i2);
        jSONObject.put("supported_scene", supportedScene);
        jSONObject.put("request_scene", i);
        jSONObject.put("open_source", openSource);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.ChatRoom, MultiTraceData$TraceEvent.OpenChatRoom, "init", 0, null, jSONObject, 88);
        C0CKT.LJJIFFI(LinkMonitorData.Init, null, j, logId, jSONObject, 98);
        LJJLJ("init_success", initResult.getLiveCoreExtInfo(), initResult.getRtcExtInfo(), initResult.getMultiLiveCoreInfo(), initResult.getMultiRtcInfo());
    }
}
