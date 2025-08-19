package com.bytedance.android.live.livepkaudience.linksecurity;

import X.AbstractC19783912Ly;
import X.C0CJR;
import X.C12M5;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC317180COr;
import Y.AConsumerS94S0100000_6;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.linksecurity.CheckAudienceLinkersResponse;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.livepkaudience.linksecurity.LinkSecurityApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_LINK_CAMERA_BACKUP_SWITCH;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS1S1300100_6;
import kotlin.jvm.internal.ALambdaS3S2100100_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkSecurityManager {
    public static C0CJR LIZJ;
    public static long LIZ = 20;
    public static final CompositeDisposable LIZIZ = new CompositeDisposable();
    public static LinkSecurityApi.VideoCaptureType LIZLLL = LinkSecurityApi.VideoCaptureType.VIDEO_CAPTURE_DEVICE_UNKNOWN;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AckFromSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AckFromSource[] $VALUES;
        public static final AckFromSource KTV_CAMERA_API;
        public static final AckFromSource KTV_CAMERA_MESSAGE;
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
            AckFromSource[] ackFromSourceArr = {ackFromSource, ackFromSource2, ackFromSource3, ackFromSource4, ackFromSource5, ackFromSource6, ackFromSource7, ackFromSource8, ackFromSource9, ackFromSource10, ackFromSource11, ackFromSource12};
            $VALUES = ackFromSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(ackFromSourceArr);
        }

        public static AckFromSource valueOf(String str) {
            return (AckFromSource) Enum.valueOf(AckFromSource.class, str);
        }

        public AckFromSource(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CheckAudienceLinkersAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CheckAudienceLinkersAction[] $VALUES;
        public static final CheckAudienceLinkersAction CheckAudienceLinkersAction_Leave;
        public static final CheckAudienceLinkersAction CheckAudienceLinkersAction_None;
        public static final CheckAudienceLinkersAction CheckAudienceLinkersAction_Silence;
        public static final CheckAudienceLinkersAction CheckAudienceLinkersAction_UnSilence;

        public static EnumEntries<CheckAudienceLinkersAction> getEntries() {
            return $ENTRIES;
        }

        public static CheckAudienceLinkersAction[] values() {
            return (CheckAudienceLinkersAction[]) $VALUES.clone();
        }

        static {
            CheckAudienceLinkersAction checkAudienceLinkersAction = new CheckAudienceLinkersAction("CheckAudienceLinkersAction_None", 0);
            CheckAudienceLinkersAction_None = checkAudienceLinkersAction;
            CheckAudienceLinkersAction checkAudienceLinkersAction2 = new CheckAudienceLinkersAction("CheckAudienceLinkersAction_Silence", 1);
            CheckAudienceLinkersAction_Silence = checkAudienceLinkersAction2;
            CheckAudienceLinkersAction checkAudienceLinkersAction3 = new CheckAudienceLinkersAction("CheckAudienceLinkersAction_UnSilence", 2);
            CheckAudienceLinkersAction_UnSilence = checkAudienceLinkersAction3;
            CheckAudienceLinkersAction checkAudienceLinkersAction4 = new CheckAudienceLinkersAction("CheckAudienceLinkersAction_Leave", 3);
            CheckAudienceLinkersAction_Leave = checkAudienceLinkersAction4;
            CheckAudienceLinkersAction[] checkAudienceLinkersActionArr = {checkAudienceLinkersAction, checkAudienceLinkersAction2, checkAudienceLinkersAction3, checkAudienceLinkersAction4};
            $VALUES = checkAudienceLinkersActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(checkAudienceLinkersActionArr);
        }

        public static CheckAudienceLinkersAction valueOf(String str) {
            return (CheckAudienceLinkersAction) Enum.valueOf(CheckAudienceLinkersAction.class, str);
        }

        public CheckAudienceLinkersAction(String str, int i) {
        }
    }

    public static long LIZJ() {
        Room currentRoomFromRoomContext = ((ILiveRoomService) ServiceManager.LJIIJ(ILiveRoomService.class)).getCurrentRoomFromRoomContext();
        if (currentRoomFromRoomContext != null) {
            return currentRoomFromRoomContext.getRoomId();
        }
        return 0L;
    }

    public static String LIZLLL() {
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        return currentUserIdStr;
    }

    public static LinkSecurityApi.VideoCaptureType LIZ() {
        Integer numValueOf;
        C0CJR c0cjr = LIZJ;
        if (c0cjr != null && (numValueOf = Integer.valueOf(c0cjr.LIZ())) != null) {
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

    public static void LJ() {
        LinkSecurityApi.AudioCaptureType audioCaptureType;
        String rtcExtInfo;
        if (!LIVE_LINK_CAMERA_BACKUP_SWITCH.INSTANCE.getValue().supportAudienceCheckLinker()) {
            return;
        }
        long jLIZJ = LIZJ();
        String strLIZLLL = LIZLLL();
        InterfaceC317180COr pkLinkUserInfoCenter = ((IPkAudienceLinkOutService) ServiceManager.LJIIJ(IPkAudienceLinkOutService.class)).getPkLinkUserInfoCenter();
        if (pkLinkUserInfoCenter != null) {
            String str = "";
            ILinkPlayerInfoBridge guestInfo = pkLinkUserInfoCenter.getGuestInfo(strLIZLLL, "");
            if (guestInfo != null) {
                LinkSecurityApi.VideoCaptureType videoCaptureTypeLIZ = LIZ();
                C0CJR c0cjr = LIZJ;
                if (c0cjr != null && c0cjr.LIZJ()) {
                    audioCaptureType = LinkSecurityApi.AudioCaptureType.AUDIO_CAPTURE_DEVICE_NONE;
                } else {
                    audioCaptureType = LinkSecurityApi.AudioCaptureType.AUDIO_CAPTURE_DEVICE_ING;
                }
                C0CJR c0cjr2 = LIZJ;
                if (c0cjr2 != null) {
                    c0cjr2.LIZIZ();
                }
                LinkSecurityApi.FilterReasonID filterReasonID = LinkSecurityApi.FilterReasonID.FilterNone;
                C0CJR c0cjr3 = LIZJ;
                if (c0cjr3 != null && (rtcExtInfo = c0cjr3.getRtcExtInfo()) != null) {
                    str = rtcExtInfo;
                }
                Single<C12M5<CheckAudienceLinkersResponse>> singleCheckAudienceLinkers = ((LinkSecurityApi) LiveClient.get().getService(LinkSecurityApi.class)).checkAudienceLinkers(jLIZJ, guestInfo.getLinkType(), guestInfo.getSilenceStatus(), videoCaptureTypeLIZ.ordinal(), audioCaptureType.ordinal(), filterReasonID.ordinal(), str);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                LIZIZ.add(singleCheckAudienceLinkers.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS1S1300100_6(jLIZJ, strLIZLLL, videoCaptureTypeLIZ, audioCaptureType, filterReasonID, 1), 236), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(165), 236)));
            }
        }
        Observable<Long> observableTimer = Observable.timer(Math.max(LIZ, 5L), TimeUnit.SECONDS);
        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
        LIZIZ.add(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(164), 236)));
    }

    public static void LJFF(String reqSrc) {
        C0CJR c0cjr;
        String rtcExtInfo;
        InterfaceC317180COr pkLinkUserInfoCenter;
        LinkSecurityApi.VideoCaptureType videoCaptureTypeLIZ;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        if (!new SSettingKey<Boolean>() { // from class: X.0CJS
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() || (c0cjr = LIZJ) == null || (rtcExtInfo = c0cjr.getRtcExtInfo()) == null || (pkLinkUserInfoCenter = ((IPkAudienceLinkOutService) ServiceManager.LJIIJ(IPkAudienceLinkOutService.class)).getPkLinkUserInfoCenter()) == null || (videoCaptureTypeLIZ = LIZ()) == LIZLLL) {
            return;
        }
        long jLIZJ = LIZJ();
        ILinkPlayerInfoBridge guestInfo = pkLinkUserInfoCenter.getGuestInfo(LIZLLL(), "");
        if (guestInfo == null) {
            return;
        }
        LIZLLL = videoCaptureTypeLIZ;
        Single<AbstractC19783912Ly> singleGuestMediaInfoChangeCallBack = ((LinkSecurityApi) LiveClient.get().getService(LinkSecurityApi.class)).guestMediaInfoChangeCallBack(jLIZJ, guestInfo.getInteractId(), rtcExtInfo, 0L, videoCaptureTypeLIZ.ordinal(), reqSrc);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        LIZIZ.add(singleGuestMediaInfoChangeCallBack.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(166), 236), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(167), 236)));
    }

    public static void LIZIZ(String toUserId, String str, AckFromSource fromSource) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        if (!LIVE_LINK_CAMERA_BACKUP_SWITCH.INSTANCE.getValue().supportReportAckMessage() || !Intrinsics.areEqual(toUserId, LIZLLL()) || TextUtils.isEmpty(str)) {
            return;
        }
        long jLIZJ = LIZJ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<AbstractC19783912Ly> singleAckMessage = ((LinkSecurityApi) LiveClient.get().getService(LinkSecurityApi.class)).ackMessage(jLIZJ, str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        LIZIZ.add(singleAckMessage.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS3S2100100_6(toUserId, str, fromSource, jCurrentTimeMillis, 10), 236), new AConsumerS94S0100000_6((Function1) new ALambdaS3S2100100_6(toUserId, str, fromSource, jCurrentTimeMillis, 11), 236)));
    }
}
