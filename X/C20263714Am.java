package X;

import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.Resolution;

/* renamed from: X.14Am, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C20263714Am {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[IEPVideoResolution.values().length];
        try {
            iArr[IEPVideoResolution.Undefine.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IEPVideoResolution.Standard.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IEPVideoResolution.High.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IEPVideoResolution.SuperHigh.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IEPVideoResolution.ExtremelyHigh.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IEPVideoResolution.FourK.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IEPVideoResolution.TwoK.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[Resolution.values().length];
        try {
            iArr2[Resolution.Undefine.ordinal()] = 1;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.Standard.ordinal()] = 2;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.High.ordinal()] = 3;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.SuperHigh.ordinal()] = 4;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.ExtremelyHigh.ordinal()] = 5;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.FourK.ordinal()] = 6;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.HDR.ordinal()] = 7;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.Auto.ordinal()] = 8;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.L_Standard.ordinal()] = 9;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.H_High.ordinal()] = 10;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.TwoK.ordinal()] = 11;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.ExtremelyHigh_50F.ordinal()] = 12;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.TwoK_50F.ordinal()] = 13;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.FourK_50F.ordinal()] = 14;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.ExtremelyHigh_60F.ordinal()] = 15;
        } catch (NoSuchFieldError e22) {
            CatcherTrace.reportThrowable(e22, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.TwoK_60F.ordinal()] = 16;
        } catch (NoSuchFieldError e23) {
            CatcherTrace.reportThrowable(e23, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.FourK_60F.ordinal()] = 17;
        } catch (NoSuchFieldError e24) {
            CatcherTrace.reportThrowable(e24, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.ExtremelyHigh_120F.ordinal()] = 18;
        } catch (NoSuchFieldError e25) {
            CatcherTrace.reportThrowable(e25, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.TwoK_120F.ordinal()] = 19;
        } catch (NoSuchFieldError e26) {
            CatcherTrace.reportThrowable(e26, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.FourK_120F.ordinal()] = 20;
        } catch (NoSuchFieldError e27) {
            CatcherTrace.reportThrowable(e27, "c.b.ie.u.aw.cla.cou6.vi.res11.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
