package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.ttvideoengine.Resolution;

/* renamed from: X.14Aj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C20263414Aj {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[IResolution.values().length];
        try {
            iArr[IResolution.Undefine.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.Standard.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.High.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.SuperHigh.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.ExtremelyHigh.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.FourK.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.HDR.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.Auto.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.L_Standard.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.H_High.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.TwoK.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.ExtremelyHigh_50F.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.TwoK_50F.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.FourK_50F.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.ExtremelyHigh_60F.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.TwoK_60F.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.FourK_60F.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.ExtremelyHigh_120F.ordinal()] = 18;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.TwoK_120F.ordinal()] = 19;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.FourK_120F.ordinal()] = 20;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.QuadHigh.ordinal()] = 21;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IResolution.UltraHigh.ordinal()] = 22;
        } catch (NoSuchFieldError e22) {
            CatcherTrace.reportThrowable(e22, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[Resolution.values().length];
        try {
            iArr2[Resolution.Undefine.ordinal()] = 1;
        } catch (NoSuchFieldError e23) {
            CatcherTrace.reportThrowable(e23, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.Standard.ordinal()] = 2;
        } catch (NoSuchFieldError e24) {
            CatcherTrace.reportThrowable(e24, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.High.ordinal()] = 3;
        } catch (NoSuchFieldError e25) {
            CatcherTrace.reportThrowable(e25, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.SuperHigh.ordinal()] = 4;
        } catch (NoSuchFieldError e26) {
            CatcherTrace.reportThrowable(e26, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.ExtremelyHigh.ordinal()] = 5;
        } catch (NoSuchFieldError e27) {
            CatcherTrace.reportThrowable(e27, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.FourK.ordinal()] = 6;
        } catch (NoSuchFieldError e28) {
            CatcherTrace.reportThrowable(e28, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.HDR.ordinal()] = 7;
        } catch (NoSuchFieldError e29) {
            CatcherTrace.reportThrowable(e29, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.Auto.ordinal()] = 8;
        } catch (NoSuchFieldError e30) {
            CatcherTrace.reportThrowable(e30, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.L_Standard.ordinal()] = 9;
        } catch (NoSuchFieldError e31) {
            CatcherTrace.reportThrowable(e31, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.H_High.ordinal()] = 10;
        } catch (NoSuchFieldError e32) {
            CatcherTrace.reportThrowable(e32, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.TwoK.ordinal()] = 11;
        } catch (NoSuchFieldError e33) {
            CatcherTrace.reportThrowable(e33, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.ExtremelyHigh_50F.ordinal()] = 12;
        } catch (NoSuchFieldError e34) {
            CatcherTrace.reportThrowable(e34, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.TwoK_50F.ordinal()] = 13;
        } catch (NoSuchFieldError e35) {
            CatcherTrace.reportThrowable(e35, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.FourK_50F.ordinal()] = 14;
        } catch (NoSuchFieldError e36) {
            CatcherTrace.reportThrowable(e36, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.ExtremelyHigh_60F.ordinal()] = 15;
        } catch (NoSuchFieldError e37) {
            CatcherTrace.reportThrowable(e37, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.TwoK_60F.ordinal()] = 16;
        } catch (NoSuchFieldError e38) {
            CatcherTrace.reportThrowable(e38, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.FourK_60F.ordinal()] = 17;
        } catch (NoSuchFieldError e39) {
            CatcherTrace.reportThrowable(e39, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.ExtremelyHigh_120F.ordinal()] = 18;
        } catch (NoSuchFieldError e40) {
            CatcherTrace.reportThrowable(e40, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.TwoK_120F.ordinal()] = 19;
        } catch (NoSuchFieldError e41) {
            CatcherTrace.reportThrowable(e41, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.FourK_120F.ordinal()] = 20;
        } catch (NoSuchFieldError e42) {
            CatcherTrace.reportThrowable(e42, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.QuadHigh.ordinal()] = 21;
        } catch (NoSuchFieldError e43) {
            CatcherTrace.reportThrowable(e43, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[Resolution.UltraHigh.ordinal()] = 22;
        } catch (NoSuchFieldError e44) {
            CatcherTrace.reportThrowable(e44, "c.s.a.u.aw.vi.pre1.eng2.ResolutionUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
