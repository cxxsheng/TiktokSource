package X;

import android.animation.Animator;
import android.view.SurfaceView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniSurfaceCompanionView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TwP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767180TwP {
    public final SurfaceView LIZ;
    public final InfiniSurfaceCompanionView LIZIZ;
    public float LIZJ;
    public int LIZLLL;
    public Animator LJ;

    public final Pair<Float, Integer> LIZ(C767190TwQ scaleData) {
        int i;
        float height;
        int height2;
        Intrinsics.checkNotNullParameter(scaleData, "scaleData");
        float f = 1.0f;
        if (!scaleData.LIZ) {
            if (scaleData.LJFF) {
                height = scaleData.LJI;
                height2 = scaleData.LJII;
            } else {
                height = ((this.LIZ.getHeight() - scaleData.LIZIZ) - scaleData.LIZJ) / this.LIZ.getHeight();
                height2 = (int) (((this.LIZ.getHeight() * (1.0f - height)) / 2) - scaleData.LIZIZ);
            }
            ToolsLogBusiness.PreviewScale previewScale = ToolsLogBusiness.PreviewScale.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("targetScale:");
            sb.append(height);
            sb.append(":targetTransY:");
            sb.append(height2);
            sb.append(":scaleData.topMargin:");
            sb.append(scaleData.LIZIZ);
            sb.append(":scaleData.bottomMargin:");
            sb.append(scaleData.LIZJ);
            C1G59.LJIILIIL(previewScale, StringBuilderCache.release(sb));
            return new Pair<>(Float.valueOf(height), Integer.valueOf(height2));
        }
        if (scaleData.LJFF) {
            f = scaleData.LJI;
            i = scaleData.LJII;
        } else {
            i = 0;
        }
        return new Pair<>(Float.valueOf(f), Integer.valueOf(i));
    }

    public C767180TwP(SurfaceView surfaceView, InfiniSurfaceCompanionView infiniSurfaceCompanionView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        this.LIZ = surfaceView;
        this.LIZIZ = infiniSurfaceCompanionView;
        this.LIZJ = 1.0f;
    }
}
