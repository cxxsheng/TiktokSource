package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.Resolution;

/* renamed from: X.0IP8, reason: invalid class name */
/* loaded from: classes4.dex */
public final /* synthetic */ class C0IP8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Resolution.values().length];
        LIZ = iArr;
        try {
            iArr[Resolution.Standard.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.lay1.ut.ResolutionUtil$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[Resolution.High.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.videoshop.lay1.ut.ResolutionUtil$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[Resolution.SuperHigh.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.videoshop.lay1.ut.ResolutionUtil$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[Resolution.ExtremelyHigh.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.videoshop.lay1.ut.ResolutionUtil$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
