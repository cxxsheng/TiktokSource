package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.VideoScaleType;

/* renamed from: X.0UOG, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UOG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoScaleType.values().length];
        try {
            iArr[VideoScaleType.BOTTOM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.gen15.VideoScalingForSurfacePresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoScaleType.CENTER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.con6.gen15.VideoScalingForSurfacePresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoScaleType.TOP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.pla1.bu.con6.gen15.VideoScalingForSurfacePresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
