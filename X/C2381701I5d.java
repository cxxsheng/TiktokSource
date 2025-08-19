package X;

import com.bytedance.android.live.fifa.core.IChannelLinkService;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381701I5d {
    public static void LIZ(BehaviorSubject subject, C2381691I5c c2381691I5c, Integer num, Boolean bool, Boolean bool2, IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole rtcUserRole, int i) {
        C2381711I5e c2381711I5eLJ;
        IChannelLinkService.ICurrentUserLinkStatus.AudioPublishState audioPublishState;
        IChannelLinkService.ICurrentUserLinkStatus.AudioCaptureState audioCaptureState;
        IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole rtcUserRole2 = null;
        if ((i & 2) != 0) {
            c2381691I5c = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        if ((i & 16) != 0) {
            bool2 = null;
        }
        if ((i & 32) == 0) {
            rtcUserRole2 = rtcUserRole;
        }
        Intrinsics.checkNotNullParameter(subject, "subject");
        Object value = subject.getValue();
        if (value != null) {
            C2381711I5e c2381711I5e = (C2381711I5e) value;
            if (num != null) {
                if (c2381711I5e.LJFF != num.intValue()) {
                    c2381711I5eLJ = C2381711I5e.LJ(c2381711I5e, null, null, null, null, num.intValue(), -1, IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.SILENT, 31);
                } else {
                    return;
                }
            } else if (c2381691I5c != null) {
                if (c2381711I5e.LJI == c2381691I5c.LIZ.getSilenceStatus() && c2381711I5e.LJII == c2381691I5c.LIZIZ && c2381711I5e.LJFF == c2381691I5c.LIZ.getLinkStatus()) {
                    return;
                } else {
                    c2381711I5eLJ = C2381711I5e.LJ(c2381711I5e, c2381691I5c.LIZ.getRtcUserId(), null, null, null, c2381691I5c.LIZ.getLinkStatus(), c2381691I5c.LIZ.getSilenceStatus(), c2381691I5c.LIZIZ, 29);
                }
            } else if (bool != null) {
                if (bool.booleanValue()) {
                    audioCaptureState = IChannelLinkService.ICurrentUserLinkStatus.AudioCaptureState.OPEN;
                } else {
                    audioCaptureState = IChannelLinkService.ICurrentUserLinkStatus.AudioCaptureState.CLOSE;
                }
                if (c2381711I5e.LIZLLL == audioCaptureState) {
                    return;
                } else {
                    c2381711I5eLJ = C2381711I5e.LJ(c2381711I5e, null, null, audioCaptureState, null, 0, 0, null, 247);
                }
            } else if (bool2 != null) {
                if (bool2.booleanValue()) {
                    audioPublishState = IChannelLinkService.ICurrentUserLinkStatus.AudioPublishState.OPEN;
                } else {
                    audioPublishState = IChannelLinkService.ICurrentUserLinkStatus.AudioPublishState.CLOSE;
                }
                if (c2381711I5e.LJ == audioPublishState) {
                    return;
                } else {
                    c2381711I5eLJ = C2381711I5e.LJ(c2381711I5e, null, null, null, audioPublishState, 0, 0, null, 239);
                }
            } else {
                if (rtcUserRole2 == null || c2381711I5e.LIZJ == rtcUserRole2) {
                    return;
                }
                if (rtcUserRole2 != IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole.RtcVisibleUser) {
                    c2381711I5eLJ = C2381711I5e.LJ(c2381711I5e, null, rtcUserRole2, null, null, 0, -1, IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.SILENT, 27);
                } else {
                    c2381711I5eLJ = C2381711I5e.LJ(c2381711I5e, null, rtcUserRole2, null, null, 0, 0, null, 251);
                }
            }
            subject.onNext(c2381711I5eLJ);
            return;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }
}
