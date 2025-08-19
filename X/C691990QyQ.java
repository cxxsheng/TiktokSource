package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.livephoto.LivePhotoState;

/* renamed from: X.0QyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C691990QyQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LivePhotoState.values().length];
        try {
            iArr[LivePhotoState.PHOTO_TAKING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv219.StopPreRecordLivePhotoSuccessEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LivePhotoState.AFTER_RECORDING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.liv219.StopPreRecordLivePhotoSuccessEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LivePhotoState.PHOTO_TAKING_NO_AFTER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.liv219.StopPreRecordLivePhotoSuccessEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LivePhotoState.SWITCHING_TO_NORMAL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.liv219.StopPreRecordLivePhotoSuccessEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LivePhotoState.EXITING_SHOOT_PAGE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.liv219.StopPreRecordLivePhotoSuccessEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
