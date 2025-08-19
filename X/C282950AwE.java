package X;

import com.bytedance.android.livesdkapi.distribution.ExternalRoomExitReason;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0AwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final /* synthetic */ class C282950AwE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ExternalRoomExitReason.values().length];
        try {
            iArr[ExternalRoomExitReason.LIVE_END.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.sto.ECLiveOperatorKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExternalRoomExitReason.USER_PASSIVE_KICTOUT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.sto.ECLiveOperatorKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExternalRoomExitReason.USER_PROACTIVE_LEAVE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.hos1.sto.ECLiveOperatorKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExternalRoomExitReason.LIVE_DISTRIBUTION_EXIT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.hos1.sto.ECLiveOperatorKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExternalRoomExitReason.NORMAL.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.hos1.sto.ECLiveOperatorKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExternalRoomExitReason.NEW_ROOM_CREATE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.hos1.sto.ECLiveOperatorKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExternalRoomExitReason.REPEAT_ENTER.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.com2.sd.hos1.sto.ECLiveOperatorKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExternalRoomExitReason.ROOM_ERROR.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.com2.sd.hos1.sto.ECLiveOperatorKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExternalRoomExitReason.SLIDE.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.com2.sd.hos1.sto.ECLiveOperatorKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
