package X;

import com.bytedance.android.gamecp.hybrid_impl.lynx.ui.gamecpWaveProgress.GradientDirection;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Wj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C835400Wj9 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GradientDirection.values().length];
        try {
            iArr[GradientDirection.DIAGONAL_BOTTOM_LEFT_TO_TOP_RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.ly.ui.gam104.GamecpWaveProgressView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GradientDirection.DIAGONAL_TOP_LEFT_TO_BOTTOM_RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.hyb.ly.ui.gam104.GamecpWaveProgressView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GradientDirection.HORIZONTAL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.g.hyb.ly.ui.gam104.GamecpWaveProgressView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GradientDirection.VERTICAL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.g.hyb.ly.ui.gam104.GamecpWaveProgressView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
