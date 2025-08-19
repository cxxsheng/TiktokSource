package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.course.video.speed.PlaySpeedMode;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0WvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C842990WvO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlaySpeedMode.values().length];
        try {
            iArr[PlaySpeedMode.ZERO_POINT_SEVENTY_FIVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.spe13.PlaySpeedMode$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlaySpeedMode.ONE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.cou6.vi.spe13.PlaySpeedMode$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlaySpeedMode.ONE_POINT_TWENTY_FIVE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.cla.cou6.vi.spe13.PlaySpeedMode$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlaySpeedMode.ONE_POINT_FIVE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.u.aw.cla.cou6.vi.spe13.PlaySpeedMode$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlaySpeedMode.TWO.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.ie.u.aw.cla.cou6.vi.spe13.PlaySpeedMode$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
