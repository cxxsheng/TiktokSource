package com.bytedance.android.live.liveinteract.api.fulllink;

import X.AbstractC19783912Ly;
import X.C0C7H;
import X.C0CIQ;
import X.C0CKT;
import X.C0CLJ;
import X.C12M5;
import X.C309360Bxj;
import X.C312780C7t;
import X.C668770Q4y;
import X.C936650aNA;
import X.C941030aUE;
import android.util.Log;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.IInteractListResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeApplyResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeReplyResponse;
import com.bytedance.android.livesdk.link.model.ILinkerAnchorStreamSwitchContent;
import com.bytedance.android.livesdk.link.model.ILinkerUpdateLinkTypeApplyContent;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestReplyContent;
import com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContent;
import com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContentKt;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeReplyContent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class TalkRoomBusinessFullLinkMonitor {
    public static final TalkRoomBusinessFullLinkMonitor LIZ = new TalkRoomBusinessFullLinkMonitor();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WrdsStatusType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WrdsStatusType[] $VALUES;
        public static final WrdsStatusType BackLog;
        public static final WrdsStatusType Exception;
        public static final WrdsStatusType Success;
        public static final WrdsStatusType Timeout;
        public final int code;
        public final String msg;

        public static EnumEntries<WrdsStatusType> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getMsg() {
            return this.msg;
        }

        public static WrdsStatusType[] values() {
            return (WrdsStatusType[]) $VALUES.clone();
        }

        static {
            WrdsStatusType wrdsStatusType = new WrdsStatusType("Success", 0, 0, "check wrds success");
            Success = wrdsStatusType;
            WrdsStatusType wrdsStatusType2 = new WrdsStatusType("BackLog", 1, 1, "message backlog");
            BackLog = wrdsStatusType2;
            WrdsStatusType wrdsStatusType3 = new WrdsStatusType("Timeout", 2, 2, "waiting timeout");
            Timeout = wrdsStatusType3;
            WrdsStatusType wrdsStatusType4 = new WrdsStatusType("Exception", 3, 3, "something exception");
            Exception = wrdsStatusType4;
            WrdsStatusType[] wrdsStatusTypeArr = {wrdsStatusType, wrdsStatusType2, wrdsStatusType3, wrdsStatusType4};
            $VALUES = wrdsStatusTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(wrdsStatusTypeArr);
        }

        public static WrdsStatusType valueOf(String str) {
            return (WrdsStatusType) Enum.valueOf(WrdsStatusType.class, str);
        }

        public WrdsStatusType(String str, int i, int i2, String str2) {
            this.code = i2;
            this.msg = str2;
        }
    }

    public static void LJJJLZIJ() {
        C0CKT.LJIJJ(LinkMonitorData.LinkPermissionCheckMonitorData, new JSONObject(), 0, null, false, 28);
    }

    public static void LJJLIIJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("exception_msg", Log.getStackTraceString(new Exception()));
        C0CKT.LJIJJ(LinkMonitorData.RealOnCreateException, jSONObject, 0, null, false, 28);
    }

    public static void LJFF(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sei", sei);
        C0CKT.LJIJJ(LinkMonitorData.AudioSubtitleSeiErrorMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJII(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", i);
        C0CKT.LJIJJ(LinkMonitorData.AVCaptureStateChangedMonitorData, jSONObject, i, null, false, 24);
    }

    public static long LJIIIZ(long j) {
        if (j <= 0 || j >= System.currentTimeMillis()) {
            return 0L;
        }
        return System.currentTimeMillis() - j;
    }

    public static void LJIILIIL(String reason) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        C0CKT.LJIJJ(LinkMonitorData.AvatarRecognitionFailMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJIILL(List modes) throws JSONException {
        Intrinsics.checkNotNullParameter(modes, "modes");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("modes", modes.toString());
        C0CKT.LJIJJ(LinkMonitorData.AvatarSupportedVideoShowModeMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJIJ(String kickOutUserIds) throws JSONException {
        Intrinsics.checkNotNullParameter(kickOutUserIds, "kickOutUserIds");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("kick_out_user_ids", kickOutUserIds);
        C0CKT.LJIJJ(LinkMonitorData.EnlargeCloseStartApiMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJJII(String requestPage) throws JSONException {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_page", requestPage);
        C0CKT.LJIJJ(LinkMonitorData.FastMatchActionMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJJJJZ(boolean z) throws JSONException {
        int i;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("show_notification", z);
        C0CKT.LJIJJ(LinkMonitorData.LinkOnlineFloatWindowStatusBarNotification, jSONObject, i, null, false, 24);
    }

    public static void LJJLIIIJLLLLLLLZ(String failReason) throws JSONException {
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", 0);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, failReason);
        C0CKT.LJIJJ(LinkMonitorData.AnchorPreCheckActionMonitorData, jSONObject, 1, failReason, false, 16);
    }

    public static void LJJLIL(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", j);
        jSONObject.put("banner_type", "anchor_finish");
        C0CKT.LJIJJ(LinkMonitorData.BannerMsgMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJJZZIII(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", j);
        jSONObject.put("banner_type", "guest_kick_out");
        C0CKT.LJIJJ(LinkMonitorData.BannerMsgMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJLIIL(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", j);
        jSONObject.put("banner_type", "guest_sys_kick_out");
        C0CKT.LJIJJ(LinkMonitorData.BannerMsgMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJLJJL(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_status", LJJIJIL(i));
        C0CKT.LJIJJ(LinkMonitorData.SelfDisciplineManagePanelOpenMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJLLILLLL(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", "open");
        jSONObject.put("source_room_id", j);
        C0CKT.LJIJJ(LinkMonitorData.LinkmicApplyFloatWindowData, jSONObject, 0, null, false, 28);
    }

    public static String LJJIJIL(int i) {
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknown(");
                    sb.append(i);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }
                return "switch_continue";
            }
            return "switch_off";
        }
        return "switch_on";
    }

    public static void LJJLIIIJ(Map extraParams) throws JSONException {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : extraParams.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        C0CKT.LJIJJ(LinkMonitorData.BusinessPanelAction, jSONObject, 0, null, false, 28);
    }

    public static void LJJLIIIJILLIZJL(HashMap logMap) throws JSONException {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : logMap.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        C0CKT.LJIJJ(LinkMonitorData.MultiLinkScopeError, jSONObject, 0, null, true, 12);
    }

    public static void LJJLJ(ILinkerMessageBridge linkerMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", linkerMessage.getMessageId());
        jSONObject.put("big_event_type", "switch_backup_stream");
        ILinkerAnchorStreamSwitchContent anchorStreamSwitchContent = linkerMessage.getAnchorStreamSwitchContent();
        if (anchorStreamSwitchContent != null) {
            jSONObject.put("is_use_backup_stream", anchorStreamSwitchContent.isUseBackUp());
        }
        C0CKT.LJIJJ(LinkMonitorData.ReceiveBigEventMsgMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJJZZI(ILinkMicMessage iLinkMicMessage) throws JSONException {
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
        C0CKT.LJIJJ(LinkMonitorData.ReceiveInviteMsgMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJL(ILinkMicMessage iLinkMicMessage) throws JSONException {
        Long lValueOf;
        JSONObject jSONObject = new JSONObject();
        if (iLinkMicMessage != null) {
            lValueOf = Long.valueOf(iLinkMicMessage.getMessageId());
        } else {
            lValueOf = null;
        }
        jSONObject.put("msg_id", lValueOf);
        C0CKT.LJIJJ(LinkMonitorData.ReceivePermitMsgMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJLI(ILinkMicMessage iLinkMicMessage) throws JSONException {
        Long lValueOf;
        int replyType;
        JSONObject jSONObject = new JSONObject();
        String replyPrompts = null;
        if (iLinkMicMessage != null) {
            lValueOf = Long.valueOf(iLinkMicMessage.getMessageId());
        } else {
            lValueOf = null;
        }
        jSONObject.put("msg_id", lValueOf);
        if (iLinkMicMessage != null) {
            replyType = iLinkMicMessage.getReplyType();
        } else {
            replyType = 0;
        }
        jSONObject.put("reply_type", C312780C7t.LJIIIIZZ(replyType));
        if (iLinkMicMessage != null) {
            replyPrompts = iLinkMicMessage.getReplyPrompts();
        }
        jSONObject.put("reply_prompts", replyPrompts);
        C0CKT.LJIJJ(LinkMonitorData.ReceiveReplyMsgMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJLIL(ILinkerMessageBridge linkerMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", linkerMessage.getMessageId());
        ILinkerUpdateLinkTypeApplyContent updateLinkTypeApplyContent = linkerMessage.getUpdateLinkTypeApplyContent();
        if (updateLinkTypeApplyContent != null) {
            jSONObject.put("from_user_id", updateLinkTypeApplyContent.getFromUserIdString());
            jSONObject.put("link_type", C312780C7t.LJI(updateLinkTypeApplyContent.getLinkType()));
        }
        C0CKT.LJIJJ(LinkMonitorData.ReceiveUpdateLinkTypeApplyMsgMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJLILLLLZI(ILinkerMessageBridge linkerMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", linkerMessage.getMessageId());
        ILinkerUpdateLinkTypeReplyContent updateLinkTypeReplyContent = linkerMessage.getUpdateLinkTypeReplyContent();
        if (updateLinkTypeReplyContent != null) {
            jSONObject.put("reply_type", C312780C7t.LJIIIIZZ(updateLinkTypeReplyContent.getReplyType()));
            jSONObject.put("prompt", updateLinkTypeReplyContent.getPrompts());
        }
        C0CKT.LJIJJ(LinkMonitorData.ReceiveUpdateLinkTypeReplyMsgMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJJJLL(BaseCheckException exception) throws JSONException {
        String str;
        String strRelease;
        Intrinsics.checkNotNullParameter(exception, "exception");
        JSONObject jSONObject = new JSONObject();
        switch (C0CLJ.LIZ[exception.getOperateType().ordinal()]) {
            case 1:
                str = "apply";
                break;
            case 2:
                str = "reply";
                break;
            case 3:
                str = "pre_apply";
                break;
            case 4:
                str = "resume";
                break;
            case 5:
                str = "join";
                break;
            case 6:
                str = "pre_reply";
                break;
            case 7:
                str = "midi";
                break;
            case 8:
                str = "universal_anim_for_saas";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        jSONObject.put("operate_type", str);
        int i = C0CLJ.LIZIZ[exception.getCheckType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unknown: ");
                            sb.append(exception.getCheckType());
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            strRelease = "server_permission_check";
                        }
                    } else {
                        strRelease = "interact_plugin_check";
                    }
                } else {
                    strRelease = "video_short_plugin_check";
                }
            } else {
                strRelease = "android_permission_check";
            }
        } else {
            strRelease = "login_check";
        }
        jSONObject.put("check_type", strRelease);
        Pair pairLJJII = C0CKT.LJJII(exception.getCause(), jSONObject);
        C0CKT.LJIJJ(LinkMonitorData.LinkPermissionCheckMonitorData, jSONObject, ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), false, 16);
    }

    public static void LJLIIIL(ILinkMicMessage linkMicMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(linkMicMessage, "linkMicMessage");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", linkMicMessage.getMessageId());
        jSONObject.put("to_scene", C312780C7t.LJ(linkMicMessage.getValidScene()));
        jSONObject.put("to_ui_layout", C312780C7t.LJFF(linkMicMessage.getUiLayout()));
        jSONObject.put("rtc_ext_info", linkMicMessage.getRtcExtInfo());
        jSONObject.put("live_core_ext_info", linkMicMessage.getLiveCoreExtInfo());
        jSONObject.put("multi_rtc_info", GsonProtectorUtils.toJson(GsonHelper.get(), linkMicMessage.getMultiRtcInfo()));
        jSONObject.put("multi_live_core_info", GsonProtectorUtils.toJson(GsonHelper.get(), linkMicMessage.getMultiLiveCoreInfo()));
        jSONObject.put("mcu_content", GsonProtectorUtils.toJson(GsonHelper.get(), linkMicMessage.getMcuContent()));
        if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) && !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) {
            C0CKT.LJIJJ(LinkMonitorData.ReceiveSwitchSceneMsgMonitorDataSampling, jSONObject, 0, null, false, 28);
            return;
        }
        C0CKT.LJIJJ(LinkMonitorData.ReceiveSwitchSceneMsgMonitorData, jSONObject, 0, null, false, 28);
        if (!LinkMicPlayMode.hasCPositionPlayModeWithInt(linkMicMessage.getPlayModes())) {
            return;
        }
        LIZ(linkMicMessage.getMessageId(), jSONObject);
    }

    public static void LJJIIJZLJL(long j, Throwable th) {
        LJJLI(LinkMonitorData.InteractListApiMonitorData, LJIIIZ(j), th, new JSONObject());
    }

    public static void LJJIJIIJI(long j, Throwable th) {
        LJJLI(LinkMonitorData.InviteListApiMonitorData, LJIIIZ(j), th, new JSONObject());
    }

    public static void LJJIJL(long j, Throwable th) {
        LJJLI(LinkMonitorData.GetSettingApiMonitorData, LJIIIZ(j), th, new JSONObject());
    }

    public static void LJJIL(long j, Throwable th) {
        LJJLI(LinkMonitorData.WaitingListApiMonitorData, LJIIIZ(j), th, new JSONObject());
    }

    public static void LJJJJJ(long j, Throwable th) {
        LJJLI(LinkMonitorData.JoinChannelApiMonitorData, LJIIIZ(j), th, new JSONObject());
    }

    public static void LJIIIIZZ(String tag, String msg) throws JSONException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tag", tag);
        jSONObject.put("msg", msg);
        C0CKT.LJIJJ(LinkMonitorData.AVSecurityMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJIIJJI(JSONObject extra, boolean z) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (z) {
            str = "anchor";
        } else {
            str = "guest";
        }
        extra.put("role", str);
        C0CKT.LJIJJ(LinkMonitorData.CommonWMUpdateLiveCoreAndRtcInfo, extra, 0, null, false, 28);
    }

    public static void LJIIL(String scene, String stickerType) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        jSONObject.put("stickerType", stickerType);
        C0CKT.LJIJJ(LinkMonitorData.AvatarReceiveStickerReayMsgMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJJIJIIJIL(long j, String logId) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        LJJLIIIIJ(LinkMonitorData.InviteListApiMonitorData, LJIIIZ(j), logId, new JSONObject());
    }

    public static void LJJIJLIJ(long j, String logId) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        LJJLIIIIJ(LinkMonitorData.GetSettingApiMonitorData, LJIIIZ(j), logId, new JSONObject());
    }

    public static void LJJIZ(long j, String logId) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        LJJLIIIIJ(LinkMonitorData.WaitingListApiMonitorData, LJIIIZ(j), logId, new JSONObject());
    }

    public static void LJJJJJL(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        LJJLIIIIJ(LinkMonitorData.JoinChannelApiMonitorData, LJIIIZ(j), response.logId, new JSONObject());
    }

    public static void LJJJLIIL(int i, String statusMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(MiPushCommandMessage.KEY_REASON, statusMsg);
        C0CKT.LJIJJ(LinkMonitorData.LinkOnlineFloatWindowStatusChanged, jSONObject, i, statusMsg, false, 16);
    }

    public static void LJJLIIIJL(boolean z, boolean z2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_paidlive", z);
        jSONObject.put("has_ticket", z2);
        C0CKT.LJIJJ(LinkMonitorData.PaidLiveApplyNoTicketMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJLJJI(int i, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", j);
        C0CKT.LJIJJ(LinkMonitorData.ANCHOR_ZERO_LINK_DURATION_WHEN_CONNECTION_OVER, jSONObject, i, null, false, 24);
    }

    public static void LIZ(long j, JSONObject extra) throws JSONException {
        Intrinsics.checkNotNullParameter(extra, "extra");
        extra.put("msg_id", j);
        C0CKT.LJIJJ(LinkMonitorData.AnchorReceiveEnlargeGuestUiChangeMessage, extra, 0, null, false, 28);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.ChatRoom, MultiTraceData$TraceEvent.OpenEnlargeGuest, "receiveEnlargeGuestUIChangeMessage", 0, null, extra, 88);
    }

    public static void LJI(long j, String interactId) throws JSONException {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("interactId", interactId);
        jSONObject.put("duration", LJIIIZ(j));
        C0CKT.LJIJJ(LinkMonitorData.AutoJoinChannelData, jSONObject, 0, null, false, 28);
    }

    public static void LJIILLIIL(Exception e, String mode) throws JSONException {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(e, "e");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mode", mode);
        jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
        C0CKT.LJIJJ(LinkMonitorData.AvatarVideoShowModeSwitchFailMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJJI(String str, boolean z) throws JSONException {
        String str2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_user_id", str);
        if (z) {
            str2 = "accept";
        } else {
            str2 = "reject";
        }
        jSONObject.put("reply_type", str2);
        C0CKT.LJIJJ(LinkMonitorData.EnlargeReplyStartApiMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJJJJLL(String settingContent, String source) throws JSONException {
        Intrinsics.checkNotNullParameter(settingContent, "settingContent");
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("setting_content", settingContent);
        jSONObject.put("source", source);
        C0CKT.LJIJJ(LinkMonitorData.LinkMicSettingUpdateMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJJLL(long j, LinkerEnlargeGuestInviteContent linkerEnlargeGuestInviteContent) throws JSONException {
        String fromUid;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", j);
        if (linkerEnlargeGuestInviteContent != null) {
            fromUid = LinkerEnlargeGuestInviteContentKt.getFromUid(linkerEnlargeGuestInviteContent);
        } else {
            fromUid = null;
        }
        jSONObject.put("from_user_id", fromUid);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.ChatRoom, MultiTraceData$TraceEvent.OpenEnlargeGuest, "receiveEnlargeGuestInviteMessage", 0, null, jSONObject, 88);
        C0CKT.LJIJJ(LinkMonitorData.ReceiveEnlargeInviteMsgMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJJZ(long j, ILinkerEnlargeGuestReplyContent enlargeReplyContent) throws JSONException {
        Intrinsics.checkNotNullParameter(enlargeReplyContent, "enlargeReplyContent");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", j);
        jSONObject.put("reply_type", C312780C7t.LJIIIIZZ(enlargeReplyContent.getReplyType()));
        jSONObject.put("reply_prompts", enlargeReplyContent.getReplyPrompts());
        C0CKT.LJIJJ(LinkMonitorData.ReceiveEnlargeReplyMsgMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJJIIZ(long j, C12M5 response) throws JSONException {
        List<ILinkmicInteractItem> interactItems;
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        IInteractListResponse iInteractListResponse = (IInteractListResponse) response.LIZJ;
        if (iInteractListResponse != null && (interactItems = iInteractListResponse.getInteractItems()) != null) {
            for (ILinkmicInteractItem iLinkmicInteractItem : interactItems) {
                jSONObject2.put(String.valueOf(iLinkmicInteractItem.getType()), iLinkmicInteractItem.getTitle());
            }
        }
        jSONObject.put("play_mode_list", jSONObject2);
        LJJLIIIIJ(LinkMonitorData.InteractListApiMonitorData, LJIIIZ(j), response.logId, jSONObject);
    }

    public static void LIZIZ(int i, long j, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", i);
        LJJLI(LinkMonitorData.ApplyStashData, LJIIIZ(j), th, jSONObject);
    }

    public static void LIZJ(int i, long j, AbstractC19783912Ly response) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", i);
        LJJLIIIIJ(LinkMonitorData.ApplyStashData, LJIIIZ(j), response.logId, jSONObject);
    }

    public static void LJIIZILJ(long j, String kickOutUserIds, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(kickOutUserIds, "kickOutUserIds");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("kick_out_user_ids", kickOutUserIds);
        LJJLI(LinkMonitorData.EnlargeCloseApiMonitorData, LJIIIZ(j), th, jSONObject);
    }

    public static void LJIJI(long j, String kickOutUserIds, C12M5 response) throws JSONException {
        Intrinsics.checkNotNullParameter(kickOutUserIds, "kickOutUserIds");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("kick_out_user_ids", kickOutUserIds);
        LJJLIIIIJ(LinkMonitorData.EnlargeCloseApiMonitorData, LJIIIZ(j), response.logId, jSONObject);
    }

    public static void LJJIIZI(long j, String reqFrom, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("req_from", reqFrom);
        LJJLI(LinkMonitorData.FinishApiMonitorData, LJIIIZ(j), th, jSONObject);
    }

    public static void LJJIJ(long j, String reqFrom, C12M5 response) throws JSONException {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("req_from", reqFrom);
        LJJLIIIIJ(LinkMonitorData.FinishApiMonitorData, LJIIIZ(j), response.logId, jSONObject);
    }

    public static void LL(long j, Throwable th, long j2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_position", j);
        LJJLI(LinkMonitorData.UpdatePositionApiMonitorData, LJIIIZ(j2), th, jSONObject);
    }

    public static void LLD(long j, long j2, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_position", j);
        LJJLIIIIJ(LinkMonitorData.UpdatePositionApiMonitorData, LJIIIZ(j2), logId, jSONObject);
    }

    public static void LJIILJJIL(String extraInfo, boolean z, boolean z2) throws JSONException {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("support", z);
        jSONObject.put("is_anchor", z2);
        jSONObject.put("extra_info", extraInfo);
        C0CKT.LJIJJ(LinkMonitorData.AvatarSupportVideoAvatarMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJIJJLI(long j, String targetUserId, boolean z) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_user_id", targetUserId);
        if (z) {
            str = "enlarge";
        } else {
            str = "reduce";
        }
        jSONObject.put("invite_type", str);
        jSONObject.put("operate_type", j);
        C0CKT.LJIJJ(LinkMonitorData.EnlargeInviteStartApiMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJJLIIIJJI(int i, int i2, String openSource) throws JSONException {
        Intrinsics.checkNotNullParameter(openSource, "openSource");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("open_source", openSource);
        jSONObject.put("target_scene", C312780C7t.LJ(i));
        jSONObject.put("target_ui_layout", C312780C7t.LJFF(i2));
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.ChatRoom, MultiTraceData$TraceEvent.OpenChatRoom, "openAction", 0, null, jSONObject, 88);
        C0CKT.LJIJJ(LinkMonitorData.OpenChatRoomActionMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJLJI(int i, long j, String actionType) throws JSONException {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", j);
        jSONObject.put("status_code", i);
        jSONObject.put("action_type", actionType);
        C0CKT.LJIJJ(LinkMonitorData.BackendSpendTimeMonitorData, jSONObject, i, null, false, 24);
    }

    public static void LJJLJLI(long j, long j2, ILinkmicProfitMessage message) throws JSONException {
        String strRelease;
        Intrinsics.checkNotNullParameter(message, "message");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", message.getMessageId());
        int msgType = message.getMsgType();
        if (msgType == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_AudioSubtitleCheckIn.getValue()) {
            strRelease = "checkin";
        } else if (msgType == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_AudioSubtitleStart.getValue()) {
            strRelease = "start";
        } else if (msgType == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_AudioSubtitleClose.getValue()) {
            strRelease = "close";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown: ");
            sb.append(message.getMsgType());
            strRelease = StringBuilderCache.release(sb);
        }
        jSONObject.put("msg_type", strRelease);
        jSONObject.put("current_version_id", j);
        jSONObject.put("msg_version_id", j2);
        C0CKT.LJIJJ(LinkMonitorData.ReceiveAudioSubtitleMsgMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJLJLJ(C0CIQ signal, long j, Throwable th) throws JSONException {
        String strRelease;
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) || ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) {
            JSONObject jSONObject = new JSONObject();
            switch (signal.LJIIIIZZ) {
                case 100101:
                    strRelease = "background";
                    break;
                case 100102:
                    strRelease = "foreground";
                    break;
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknown: ");
                    sb.append(signal.LJIIIIZZ);
                    strRelease = StringBuilderCache.release(sb);
                    break;
            }
            jSONObject.put("signal_type", strRelease);
            LJJLI(LinkMonitorData.SendSignalingApiMonitorData, LJIIIZ(j), th, jSONObject);
        }
    }

    public static void LJLJLLL(C0CIQ signal, long j, String logId) throws JSONException {
        String strRelease;
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(logId, "logId");
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) || ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) {
            JSONObject jSONObject = new JSONObject();
            switch (signal.LJIIIIZZ) {
                case 100101:
                    strRelease = "background";
                    break;
                case 100102:
                    strRelease = "foreground";
                    break;
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknown: ");
                    sb.append(signal.LJIIIIZZ);
                    strRelease = StringBuilderCache.release(sb);
                    break;
            }
            jSONObject.put("signal_type", strRelease);
            LJJLIIIIJ(LinkMonitorData.SendSignalingApiMonitorData, LJIIIZ(j), logId, jSONObject);
        }
    }

    public static void LJLLLLLL(String targetLayoutConfig, String str, String switchType) throws JSONException {
        Intrinsics.checkNotNullParameter(targetLayoutConfig, "targetLayoutConfig");
        Intrinsics.checkNotNullParameter(switchType, "switchType");
        if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) && !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trySwitchLayout, targetLayoutConfig = ");
            sb.append(targetLayoutConfig);
            sb.append(", originLayoutConfig = ");
            sb.append(str);
            sb.append(", switchType = ");
            sb.append(switchType);
            ALogger.i("ttlive_link", StringBuilderCache.release(sb));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_layout_config", targetLayoutConfig);
        jSONObject.put("origin_layout_config", str);
        jSONObject.put("switch_type", switchType);
        C0CKT.LJIJJ(LinkMonitorData.CommonWindowSwitchUILayout, jSONObject, 0, null, false, 28);
    }

    public static void LJJLI(LinkMonitorData linkMonitorData, long j, Throwable th, JSONObject jSONObject) {
        C0CKT.LIZ.LJJ(linkMonitorData, C0CKT.LJIIZILJ(), j, th, jSONObject, false);
    }

    public static void LJJLIIIIJ(LinkMonitorData linkMonitorData, long j, String str, JSONObject jSONObject) {
        C0CKT.LJJIFFI(linkMonitorData, null, j, str, jSONObject, 98);
    }

    public static void LJJJJL(String userId, long j, String str, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("user_id", userId);
        jSONObject.put("sec_user_id", str);
        LJJLI(LinkMonitorData.KickOutApiMonitorData, LJIIIZ(j), th, jSONObject);
    }

    public static void LJJJZ(int i, long j, long j2, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_position", j);
        jSONObject.put("position_status", C312780C7t.LJII(i));
        LJJLI(LinkMonitorData.LockPositionApiMonitorData, LJIIIZ(j2), th, jSONObject);
    }

    public static void LJJLIIIJLJLI(long j, C12M5 response, String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_user_id", str);
        jSONObject.put("target_sec_user_id", str2);
        LJJLIIIIJ(LinkMonitorData.PermitApiMonitorData, LJIIIZ(j), response.logId, jSONObject);
    }

    public static void LJLJJLL(int i, long j, long j2, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("emoji_id", j);
        jSONObject.put("emoji_type", C312780C7t.LIZIZ(i));
        LJJLI(LinkMonitorData.SendEmojiApiMonitorData, LJIIIZ(j2), th, jSONObject);
    }

    public static void LJLL(long j, long j2, String positionName, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(positionName, "positionName");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_position", j);
        jSONObject.put("target_position_name", positionName);
        LJJLI(LinkMonitorData.SetPositionAttributeApiMonitorData, LJIIIZ(j2), th, jSONObject);
    }

    public static void LJJIFFI(String targetUserId, boolean z, long j, C12M5 response) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_user_id", targetUserId);
        if (z) {
            str = "accept";
        } else {
            str = "reject";
        }
        jSONObject.put("reply_type", str);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.ChatRoom, MultiTraceData$TraceEvent.OpenEnlargeGuest, "replyEnlargeGuest", 0, null, jSONObject, 88);
        LJJLIIIIJ(LinkMonitorData.EnlargeReplyApiMonitorData, LJIIIZ(j), response.logId, jSONObject);
    }

    public static void LJJJJI(String toUserId, long j, String secToUserId, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        jSONObject.put("sec_to_user_id", secToUserId);
        LJJLI(LinkMonitorData.InviteApiMonitorData, LJIIIZ(j), th, jSONObject);
    }

    public static void LJJJJIZL(long j, C12M5 response, String toUserId, String secToUserId) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        jSONObject.put("sec_to_user_id", secToUserId);
        LJJLIIIIJ(LinkMonitorData.InviteApiMonitorData, LJIIIZ(j), response.logId, jSONObject);
    }

    public static void LJJJJLI(long j, String userId, String str, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("user_id", userId);
        jSONObject.put("sec_user_id", str);
        LJJLIIIIJ(LinkMonitorData.KickOutApiMonitorData, LJIIIZ(j), logId, jSONObject);
    }

    public static void LJJJJZI(int i, boolean z, Exception exc, String statusMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_setting_open", z);
        if (exc != null) {
            jSONObject.put("exception_msg", exc.getMessage());
        }
        C0CKT.LJIJJ(LinkMonitorData.LinkOnlineFloatWindowRTCBackUpEvent, jSONObject, i, statusMsg, false, 16);
    }

    public static void LJJL(int i, long j, long j2, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_position", j);
        jSONObject.put("position_status", C312780C7t.LJII(i));
        LJJLIIIIJ(LinkMonitorData.LockPositionApiMonitorData, LJIIIZ(j2), logId, jSONObject);
    }

    public static void LJLJL(int i, long j, long j2, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("emoji_id", j);
        jSONObject.put("emoji_type", C312780C7t.LIZIZ(i));
        LJJLIIIIJ(LinkMonitorData.SendEmojiApiMonitorData, LJIIIZ(j2), logId, jSONObject);
    }

    public static void LJLLI(long j, long j2, String positionName, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(positionName, "positionName");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_position", j);
        jSONObject.put("target_position_name", positionName);
        LJJLIIIIJ(LinkMonitorData.SetPositionAttributeApiMonitorData, LJIIIZ(j2), logId, jSONObject);
    }

    public static void LJLZ(long j, int i, String toUserId, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        jSONObject.put("target_link_type", C312780C7t.LJI(i));
        LJJLI(LinkMonitorData.UpdateLinkTypeApplyApiMonitorData, LJIIIZ(j), th, jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJZ(int i, long j, C12M5 response, String toUserId) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        jSONObject.put("target_link_type", C312780C7t.LJI(i));
        LJJLIIIIJ(LinkMonitorData.UpdateLinkTypeApplyApiMonitorData, LJIIIZ(j), response.logId, jSONObject);
        UpdateLinkTypeApplyResponse updateLinkTypeApplyResponse = (UpdateLinkTypeApplyResponse) response.LIZJ;
        InteractLinkFullLinkMonitor.LJJLJ("update_link_type_apply_success", updateLinkTypeApplyResponse.liveCoreExtInfo, updateLinkTypeApplyResponse.rtcExtInfo, null, null);
    }

    public static void LJZI(long j, int i, String toUserId, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        jSONObject.put("reply_type", C312780C7t.LJIIIIZZ(i));
        LJJLI(LinkMonitorData.UpdateLinkTypeReplyApiMonitorData, LJIIIZ(j), th, jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJZL(int i, long j, C12M5 response, String toUserId) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_user_id", toUserId);
        jSONObject.put("reply_type", C312780C7t.LJIIIIZZ(i));
        LJJLIIIIJ(LinkMonitorData.UpdateLinkTypeReplyApiMonitorData, LJIIIZ(j), response.logId, jSONObject);
        UpdateLinkTypeReplyResponse updateLinkTypeReplyResponse = (UpdateLinkTypeReplyResponse) response.LIZJ;
        InteractLinkFullLinkMonitor.LJJLJ("update_link_type_reply_success", updateLinkTypeReplyResponse.liveCoreExtInfo, updateLinkTypeReplyResponse.rtcExtInfo, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(String duration, String requestPage, boolean z, boolean z2) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        JSONObject jSONObject = new JSONObject();
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num != null && num.intValue() == 0) {
                str = "user";
            } else {
                str = "guest";
            }
        }
        jSONObject.put("open_status", z);
        jSONObject.put("subtitle_is_show", z2);
        jSONObject.put("user_type", str);
        jSONObject.put("duration", duration);
        jSONObject.put("request_page", requestPage);
        C0CKT.LJIJJ(LinkMonitorData.AudioSubtitleDurationMonitorData, jSONObject, 0, null, false, 28);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(String duration, String requestPage, boolean z, boolean z2) {
        String str;
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        JSONObject jSONObject = new JSONObject();
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num != null && num.intValue() == 0) {
                str = "user";
            } else {
                str = "guest";
            }
        }
        jSONObject.put("open_status", z);
        jSONObject.put("subtitle_is_show", z2);
        jSONObject.put("user_type", str);
        jSONObject.put("duration", duration);
        jSONObject.put("request_page", requestPage);
        C0CKT.LJIJJ(LinkMonitorData.AudioSubtitlePauseDurationMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJIIJ(int i, long j, C668770Q4y request, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", j);
        jSONObject.put("ui_layout", request.LIZ);
        jSONObject.put("to_ui_layout", request.LIZ);
        if (str == null || jSONObject.put("trace_info", str) == null) {
            jSONObject.put("trace_info", request.LIZJ.LIZ.toString());
        }
        if (i == -1 || i == 101) {
            C0CKT.LJIJJ(LinkMonitorData.CommonWMLayoutConfigLoadMonitorData, jSONObject, i, null, false, 24);
        }
        if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) && !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) {
            C0CKT.LJIJJ(LinkMonitorData.CommonWMLayoutConfigLoadMonitorDataWithSampling, jSONObject, i, null, false, 24);
        }
    }

    public static void LJJ(long j, String targetUserId, Throwable th, boolean z) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_user_id", targetUserId);
        if (z) {
            str = "accept";
        } else {
            str = "reject";
        }
        jSONObject.put("reply_type", str);
        Pair pairLJJII = C0CKT.LJJII(th, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.ChatRoom, MultiTraceData$TraceEvent.OpenEnlargeGuest, "replyEnlargeGuest", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        LJJLI(LinkMonitorData.EnlargeReplyApiMonitorData, LJIIIZ(j), th, jSONObject);
    }

    public static void LJLLLL(ILinkerMessageBridge linkerMessage, long j, long j2, WrdsStatusType wrdsStatusType) throws JSONException {
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        Intrinsics.checkNotNullParameter(wrdsStatusType, "wrdsStatusType");
        if ((Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) || ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) && wrdsStatusType != WrdsStatusType.Success) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", LJIIIZ(j2));
            jSONObject.put("msg_id", linkerMessage.getMessageId());
            jSONObject.put("wrds_version", j);
            jSONObject.put("msg_type", linkerMessage.getType());
            jSONObject.put("from_source", "for_linker_msg");
            C0CKT.LJIJJ(LinkMonitorData.WRDSForMsgMonitorData, jSONObject, wrdsStatusType.getCode(), wrdsStatusType.getMsg(), false, 16);
        }
    }

    public static void LJIL(long j, long j2, String targetUserId, String logId, boolean z) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_user_id", targetUserId);
        if (z) {
            str = "enlarge";
        } else {
            str = "reduce";
        }
        jSONObject.put("invite_type", str);
        jSONObject.put("operate_type", j);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.ChatRoom, MultiTraceData$TraceEvent.OpenEnlargeGuest, "enlargeGuestInvite", 0, null, jSONObject, 88);
        LJJLIIIIJ(LinkMonitorData.EnlargeInviteApiMonitorData, LJIIIZ(j2), logId, jSONObject);
    }

    public static void LJJIII(int i, int i2, int i3, long j, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_scene", i);
        jSONObject.put("emoji_type", C312780C7t.LIZIZ(i2));
        jSONObject.put("category", C312780C7t.LIZ(i3));
        LJJLI(LinkMonitorData.ListEmojisApiMonitorData, LJIIIZ(j), th, jSONObject);
    }

    public static void LJJIIJ(int i, int i2, int i3, long j, C12M5 response) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_scene", i);
        jSONObject.put("emoji_type", C312780C7t.LIZIZ(i2));
        jSONObject.put("category", C312780C7t.LIZ(i3));
        LJJLIIIIJ(LinkMonitorData.ListEmojisApiMonitorData, LJIIIZ(j), response.logId, jSONObject);
    }

    public static void LJJJ(int i, LinkApplyType applyType, int i2, Throwable th, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("apply_position", i);
        jSONObject.put("apply_type", C312780C7t.LIZLLL(applyType));
        jSONObject.put("target_link_type", C312780C7t.LJI(i2));
        LJJLI(LinkMonitorData.ApplyApiMonitorData, LJIIIZ(j), th, jSONObject);
    }

    public static void LJJJI(int i, LinkApplyType applyType, int i2, C12M5 response, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("position", i);
        jSONObject.put("apply_type", C312780C7t.LIZLLL(applyType));
        jSONObject.put("target_link_type", C312780C7t.LJI(i2));
        LJJLIIIIJ(LinkMonitorData.ApplyApiMonitorData, LJIIIZ(j), response.logId, jSONObject);
    }

    public static void LJJJIL(int i, int i2, long j, String secToUserId, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sec_to_user_id", secToUserId);
        jSONObject.put("target_reply_type", C312780C7t.LJIIIIZZ(i));
        jSONObject.put("target_link_type", C312780C7t.LJI(i2));
        LJJLI(LinkMonitorData.ReplyApiMonitorData, LJIIIZ(j), th, jSONObject);
    }

    public static void LJJJJ(String secToUserId, int i, int i2, C12M5 response, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sec_to_user_id", secToUserId);
        jSONObject.put("target_reply_type", C312780C7t.LJIIIIZZ(i));
        jSONObject.put("target_link_type", C312780C7t.LJI(i2));
        LJJLIIIIJ(LinkMonitorData.ReplyApiMonitorData, LJIIIZ(j), response.logId, jSONObject);
    }

    public static void LLF(int i, int i2, long j, String sourceFrom, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(sourceFrom, "sourceFrom");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_status", LJJIJIL(i));
        jSONObject.put("setting_value", i2);
        jSONObject.put("source_from", sourceFrom);
        LJJLI(LinkMonitorData.SelfDisciplineConfigApiMonitorData, LJIIIZ(j), th, jSONObject);
    }

    public static void LLFF(int i, int i2, String sourceFrom, long j, C941030aUE response) throws JSONException {
        Intrinsics.checkNotNullParameter(sourceFrom, "sourceFrom");
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_status", LJJIJIL(i));
        jSONObject.put("setting_value", i2);
        jSONObject.put("source_from", sourceFrom);
        LinkMonitorData linkMonitorData = LinkMonitorData.SelfDisciplineConfigApiMonitorData;
        long jLJIIIZ = LJIIIZ(j);
        String logId = response.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        LJJLIIIIJ(linkMonitorData, jLJIIIZ, logId, jSONObject);
    }

    public static void LJIJJ(String targetUserId, boolean z, long j, long j2, Throwable th) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_user_id", targetUserId);
        if (z) {
            str = "enlarge";
        } else {
            str = "reduce";
        }
        jSONObject.put("invite_type", str);
        jSONObject.put("operate_type", j);
        Pair pairLJJII = C0CKT.LJJII(th, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.ChatRoom, MultiTraceData$TraceEvent.OpenEnlargeGuest, "enlargeGuestInvite", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        LJJLI(LinkMonitorData.EnlargeInviteApiMonitorData, LJIIIZ(j2), th, jSONObject);
    }

    public static void LJJLIIIJJIZ(String step, Map extraParams, Throwable th, Integer num, String str) throws JSONException {
        int iIntValue;
        String str2 = str;
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : extraParams.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        Pair pairLJJII = C0CKT.LJJII(th, jSONObject);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = ((Number) pairLJJII.getFirst()).intValue();
        }
        if (str2 == null) {
            str2 = (String) pairLJJII.getSecond();
        }
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.ChatRoom, MultiTraceData$TraceEvent.OPEN_LINKED_PANEL, step, iIntValue, str2, jSONObject, 64);
    }

    public static void LJLLL(int i, int i2, int i3, long j, C12M5 response) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        int currentUiLayout = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentUiLayout();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("from_scene", C312780C7t.LJ(i));
        jSONObject.put("to_scene", C312780C7t.LJ(i2));
        jSONObject.put("from_ui_layout", C312780C7t.LJFF(currentUiLayout));
        jSONObject.put("to_ui_layout", C312780C7t.LJFF(i3));
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.ChatRoom, MultiTraceData$TraceEvent.SwitchScene, "switchScene", 0, null, jSONObject, 88);
        LJJLIIIIJ(LinkMonitorData.SwitchSceneApiMonitorData, LJIIIZ(j), response.logId, jSONObject);
        InteractLinkFullLinkMonitor.LJJLJ("switch_scene_success", ((ISwitchSceneResponse) response.LIZJ).getLiveCoreExtInfo(), ((ISwitchSceneResponse) response.LIZJ).getRtcExtInfo(), ((ISwitchSceneResponse) response.LIZJ).getMultiLiveCoreInfo(), ((ISwitchSceneResponse) response.LIZJ).getMultiRtcInfo());
    }

    public static void LJLLJ(int i, int i2, int i3, String reason, long j, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        int currentUiLayout = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentUiLayout();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("from_scene", C312780C7t.LJ(i));
        jSONObject.put("to_scene", C312780C7t.LJ(i2));
        jSONObject.put("from_ui_layout", C312780C7t.LJFF(currentUiLayout));
        jSONObject.put("to_ui_layout", C312780C7t.LJFF(i3));
        Pair pairLJJII = C0CKT.LJJII(th, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.ChatRoom, MultiTraceData$TraceEvent.SwitchScene, "switchScene", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
        LJJLI(LinkMonitorData.SwitchSceneApiMonitorData, LJIIIZ(j), th, jSONObject);
    }
}
