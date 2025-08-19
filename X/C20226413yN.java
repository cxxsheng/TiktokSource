package X;

import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB;
import com.ss.android.ugc.aweme.services.SurfaceSnapShotService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13yN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20226413yN {
    public static final C20226413yN LIZ = new C20226413yN();
    public static DoubleColorBallAnimationView LIZIZ;

    public static void LIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (SurfaceSnapShotService.INSTANCE.isV3Enable() && SurfaceSnapShotAB.LIZ().getNeedMaskView()) {
            DoubleColorBallAnimationView doubleColorBallAnimationView = LIZIZ;
            if (doubleColorBallAnimationView != null && doubleColorBallAnimationView.getVisibility() == 8) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeSurfaceSplashBackground() called from: ");
            sb.append(enterFrom);
            C1267060iy5.LIZ(StringBuilderCache.release(sb));
            DoubleColorBallAnimationView doubleColorBallAnimationView2 = LIZIZ;
            if (doubleColorBallAnimationView2 != null) {
                doubleColorBallAnimationView2.stopAnimate();
            }
            DoubleColorBallAnimationView doubleColorBallAnimationView3 = LIZIZ;
            if (doubleColorBallAnimationView3 == null) {
                return;
            }
            doubleColorBallAnimationView3.setVisibility(8);
        }
    }
}
