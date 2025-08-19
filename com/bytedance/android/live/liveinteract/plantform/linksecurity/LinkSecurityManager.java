package com.bytedance.android.live.liveinteract.plantform.linksecurity;

import X.AbstractC19783912Ly;
import X.C0CIV;
import X.C0CIW;
import X.C0CKT;
import X.C0Q6Z;
import X.C12M5;
import X.C1637570sbg;
import X.C309360Bxj;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.AConsumerS94S0100000_6;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.linksecurity.CheckAudienceLinkersResponse;
import com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityApi;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S2000100_5;
import kotlin.jvm.internal.ALambdaS3S2100100_6;
import kotlin.jvm.internal.ALambdaS57S1000000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LinkSecurityManager {
    public static long LIZ = 20;
    public static final CompositeDisposable LIZIZ = new CompositeDisposable();
    public static C0CIV LIZJ;
    public static C0CIW LIZLLL;
    public static boolean LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AckFromSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AckFromSource[] $VALUES;
        public static final AckFromSource KTV_CAMERA_API;
        public static final AckFromSource KTV_CAMERA_MESSAGE;
        public static final AckFromSource LINK_MULTI_RTS;
        public static final AckFromSource PK_WITH_AUDIENCE_CAMERA_API;
        public static final AckFromSource PK_WITH_AUDIENCE_CAMERA_MESSAGE;
        public static final AckFromSource PK_WITH_AUDIENCE_SILENCE_API;
        public static final AckFromSource PK_WITH_AUDIENCE_SILENCE_MESSAGE;
        public static final AckFromSource TALK_ROOM_CAMERA_API;
        public static final AckFromSource TALK_ROOM_CAMERA_MESSAGE;
        public static final AckFromSource TALK_ROOM_SILENCE_API;
        public static final AckFromSource TALK_ROOM_SILENCE_MESSAGE;
        public static final AckFromSource VOICE_CHAT_SILENCE_API;
        public static final AckFromSource VOICE_CHAT_SILENCE_MESSAGE;

        public static EnumEntries<AckFromSource> getEntries() {
            return $ENTRIES;
        }

        public static AckFromSource[] values() {
            return (AckFromSource[]) $VALUES.clone();
        }

        static {
            AckFromSource ackFromSource = new AckFromSource("PK_WITH_AUDIENCE_SILENCE_API", 0);
            PK_WITH_AUDIENCE_SILENCE_API = ackFromSource;
            AckFromSource ackFromSource2 = new AckFromSource("PK_WITH_AUDIENCE_SILENCE_MESSAGE", 1);
            PK_WITH_AUDIENCE_SILENCE_MESSAGE = ackFromSource2;
            AckFromSource ackFromSource3 = new AckFromSource("PK_WITH_AUDIENCE_CAMERA_API", 2);
            PK_WITH_AUDIENCE_CAMERA_API = ackFromSource3;
            AckFromSource ackFromSource4 = new AckFromSource("PK_WITH_AUDIENCE_CAMERA_MESSAGE", 3);
            PK_WITH_AUDIENCE_CAMERA_MESSAGE = ackFromSource4;
            AckFromSource ackFromSource5 = new AckFromSource("TALK_ROOM_SILENCE_API", 4);
            TALK_ROOM_SILENCE_API = ackFromSource5;
            AckFromSource ackFromSource6 = new AckFromSource("TALK_ROOM_SILENCE_MESSAGE", 5);
            TALK_ROOM_SILENCE_MESSAGE = ackFromSource6;
            AckFromSource ackFromSource7 = new AckFromSource("TALK_ROOM_CAMERA_API", 6);
            TALK_ROOM_CAMERA_API = ackFromSource7;
            AckFromSource ackFromSource8 = new AckFromSource("TALK_ROOM_CAMERA_MESSAGE", 7);
            TALK_ROOM_CAMERA_MESSAGE = ackFromSource8;
            AckFromSource ackFromSource9 = new AckFromSource("VOICE_CHAT_SILENCE_API", 8);
            VOICE_CHAT_SILENCE_API = ackFromSource9;
            AckFromSource ackFromSource10 = new AckFromSource("VOICE_CHAT_SILENCE_MESSAGE", 9);
            VOICE_CHAT_SILENCE_MESSAGE = ackFromSource10;
            AckFromSource ackFromSource11 = new AckFromSource("KTV_CAMERA_API", 10);
            KTV_CAMERA_API = ackFromSource11;
            AckFromSource ackFromSource12 = new AckFromSource("KTV_CAMERA_MESSAGE", 11);
            KTV_CAMERA_MESSAGE = ackFromSource12;
            AckFromSource ackFromSource13 = new AckFromSource("LINK_MULTI_RTS", 12);
            LINK_MULTI_RTS = ackFromSource13;
            AckFromSource[] ackFromSourceArr = {ackFromSource, ackFromSource2, ackFromSource3, ackFromSource4, ackFromSource5, ackFromSource6, ackFromSource7, ackFromSource8, ackFromSource9, ackFromSource10, ackFromSource11, ackFromSource12, ackFromSource13};
            $VALUES = ackFromSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(ackFromSourceArr);
        }

        public static AckFromSource valueOf(String str) {
            return (AckFromSource) Enum.valueOf(AckFromSource.class, str);
        }

        public AckFromSource(String str, int i) {
        }
    }

    public static long LIZJ() {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            return value.getRoomId();
        }
        return 0L;
    }

    public static String LIZLLL() {
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        if (iMiddlewareUserCenterUser != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null) {
            return currentUserIdStr;
        }
        return "";
    }

    public static LinkSecurityApi.VideoCaptureType LIZ() {
        Integer numValueOf;
        C0CIV c0civ = LIZJ;
        if (c0civ != null && (numValueOf = Integer.valueOf(c0civ.LIZ())) != null) {
            if (numValueOf.intValue() == 0) {
                return LinkSecurityApi.VideoCaptureType.VIDEO_CAPTURE_DEVICE_NONE;
            }
            if (numValueOf.intValue() != 1 && numValueOf.intValue() != 2) {
                if (numValueOf.intValue() == 5) {
                    return LinkSecurityApi.VideoCaptureType.VIDEO_CAPTURE_RADIO_MODE;
                }
            } else {
                return LinkSecurityApi.VideoCaptureType.VIDEO_CAPTURE_VIDEO;
            }
        }
        return LinkSecurityApi.VideoCaptureType.VIDEO_CAPTURE_DEVICE_UNKNOWN;
    }

    public static void LIZIZ(String toUserId, String str, AckFromSource fromSource) {
        String str2;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        if (!C0Q6Z.LIZJ().supportReportAckMessage() || !Intrinsics.areEqual(toUserId, LIZLLL()) || TextUtils.isEmpty(str)) {
            return;
        }
        long jLIZJ = LIZJ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkSecurityApi linkSecurityApi = (LinkSecurityApi) LiveClient.get().getService(LinkSecurityApi.class);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        Single<AbstractC19783912Ly> singleAckMessage = linkSecurityApi.ackMessage(jLIZJ, str2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        LIZIZ.add(singleAckMessage.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS3S2100100_6(toUserId, str, fromSource, jCurrentTimeMillis, 4), 130), new AConsumerS94S0100000_6((Function1) new ALambdaS3S2100100_6(toUserId, str, fromSource, jCurrentTimeMillis, 5), 130)));
    }

    public static void LJ(String requestSource, String reason, boolean z) {
        LinkSecurityApi.VideoCaptureType videoCaptureTypeLIZ;
        LinkSecurityApi.AudioCaptureType audioCaptureType;
        LinkSecurityApi.FilterReasonID filterReasonID;
        String rtcExtInfo;
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!C0Q6Z.LIZJ().supportAudienceCheckLinker()) {
            return;
        }
        if (LJ && !z) {
            ALogger.e("ttlive_link", "already start check_audience_linkers");
            return;
        }
        LJ = true;
        long jLIZJ = LIZJ();
        ILinkPlayerInfoBridge guestInfo = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getGuestInfo(LIZLLL(), "");
        if (guestInfo != null) {
            int linkType = guestInfo.getLinkType();
            int silenceStatus = guestInfo.getSilenceStatus();
            C0CIW c0ciw = LIZLLL;
            if (c0ciw != null && c0ciw.LIZ()) {
                videoCaptureTypeLIZ = LinkSecurityApi.VideoCaptureType.VIDEO_CAPTURE_RTC_BLACK_FRAME_MODE;
            } else {
                videoCaptureTypeLIZ = LIZ();
            }
            C0CIV c0civ = LIZJ;
            if (c0civ != null && c0civ.LIZJ()) {
                audioCaptureType = LinkSecurityApi.AudioCaptureType.AUDIO_CAPTURE_DEVICE_NONE;
            } else {
                audioCaptureType = LinkSecurityApi.AudioCaptureType.AUDIO_CAPTURE_DEVICE_ING;
            }
            C0CIV c0civ2 = LIZJ;
            if (c0civ2 != null && c0civ2.LIZIZ()) {
                filterReasonID = LinkSecurityApi.FilterReasonID.FilterHalfScreenPage;
            } else {
                filterReasonID = LinkSecurityApi.FilterReasonID.FilterNone;
            }
            C0CIW c0ciw2 = LIZLLL;
            if (c0ciw2 == null || (rtcExtInfo = c0ciw2.getRtcExtInfo()) == null) {
                rtcExtInfo = "";
            }
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            int iOrdinal = videoCaptureTypeLIZ.ordinal();
            int iOrdinal2 = audioCaptureType.ordinal();
            int iOrdinal3 = filterReasonID.ordinal();
            talkRoomBusinessFullLinkMonitor.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("room_id_params", jLIZJ);
            jSONObject.put("link_type_params", linkType);
            jSONObject.put("silence_status_params", silenceStatus);
            jSONObject.put("video_capture_type_params", iOrdinal);
            jSONObject.put("audio_capture_type_params", iOrdinal2);
            jSONObject.put("filter_reason_id_params", iOrdinal3);
            jSONObject.put("rtc_ext_info_params", rtcExtInfo);
            jSONObject.put("request_source_params", requestSource);
            jSONObject.put("reason_params", reason);
            C0CKT.LJIJJ(LinkMonitorData.LiveLinkStartCheckAudienceLinkers, jSONObject, 0, null, false, 28);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Single<C12M5<CheckAudienceLinkersResponse>> singleCheckAudienceLinkers = ((LinkSecurityApi) LiveClient.get().getService(LinkSecurityApi.class)).checkAudienceLinkers(jLIZJ, linkType, silenceStatus, videoCaptureTypeLIZ.ordinal(), audioCaptureType.ordinal(), filterReasonID.ordinal(), rtcExtInfo, requestSource);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            LIZIZ.add(singleCheckAudienceLinkers.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS0S2000100_5(requestSource, reason, jCurrentTimeMillis, 0), 130), new AConsumerS94S0100000_6((Function1) new ALambdaS0S2000100_5(requestSource, reason, jCurrentTimeMillis, 1), 130)));
        }
        Observable<Long> observableTimer = Observable.timer(Math.max(LIZ, 5L), TimeUnit.SECONDS);
        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
        LIZIZ.add(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS57S1000000_6(requestSource, 4), 130)));
    }
}
