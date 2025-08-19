package X;

import android.app.Application;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.property.VideoCoverEditUsePixelTemplateAB;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.FusionVideoCoverEditWindowSizeStrategy;
import com.ss.android.ugc.aweme.tools.infini.core.window.ImageCoverEditWindowSizeStrategy;
import com.ss.android.ugc.aweme.tools.infini.core.window.ImagePreviewWindowSizeStrategy;
import com.ss.android.ugc.aweme.tools.infini.core.window.VideoCoverEditWindowSizeStrategy;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dwx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2276561Dwx {
    public static Pair LIZ() {
        int iLIZJ;
        Pair pair;
        WindowMetrics windowMetricsLJIILJJIL;
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        int iLJIILIIL = C706770RhA.LJIILIIL(applicationLIZIZ);
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        int iLJIILJJIL = aVScreenAdaptPresenter.LJIILJJIL(null);
        Context previousActivity = ActivityStack.getPreviousActivity();
        if (previousActivity == null && (previousActivity = ActivityStack.getValidTopActivity()) == null) {
            previousActivity = C2268221DjV.LIZIZ();
        }
        int iLJFF = C706770RhA.LJFF(previousActivity);
        aVScreenAdaptPresenter.LJFF(iLJFF);
        int iLJIIIZ = C706770RhA.LJIIIZ(applicationLIZIZ);
        Intrinsics.checkNotNull(applicationLIZIZ);
        if (Build.VERSION.SDK_INT >= 30 && (windowMetricsLJIILJJIL = C706770RhA.LJIILJJIL(applicationLIZIZ)) != null) {
            WindowInsets windowInsets = windowMetricsLJIILJJIL.getWindowInsets();
            Intrinsics.checkNotNullExpressionValue(windowInsets, "getWindowInsets(...)");
            Rect bounds = windowMetricsLJIILJJIL.getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
            iLIZJ = bounds.height();
            iLJFF = insetsIgnoringVisibility.bottom;
        } else {
            iLIZJ = C706770RhA.LIZJ(applicationLIZIZ);
        }
        int i = iLIZJ - iLJFF;
        switch (aVScreenAdaptPresenter.LJIIIZ()) {
            case 1:
            case 4:
                pair = TuplesKt.to(Integer.valueOf(iLJIIIZ), Integer.valueOf((i - iLJIILIIL) - iLJIILJJIL));
                break;
            case 2:
            case 5:
                pair = TuplesKt.to(Integer.valueOf(iLJIIIZ), Integer.valueOf(i - iLJIILJJIL));
                break;
            case 3:
            case 6:
                pair = TuplesKt.to(Integer.valueOf(iLJIIIZ), Integer.valueOf(i - iLJIILIIL));
                break;
            default:
                pair = TuplesKt.to(Integer.valueOf(iLJIIIZ), Integer.valueOf(i));
                break;
        }
        Rect rectLIZ = C2276581Dwz.LIZ(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
        return TuplesKt.to(Integer.valueOf(rectLIZ.width()), Integer.valueOf(rectLIZ.height()));
    }

    public static Pair LIZJ(boolean z) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        if (z) {
            Intrinsics.checkNotNull(applicationLIZIZ);
            C736530So4 c736530So4LIZ = C736520So3.LIZ("measureSurfaceSize", applicationLIZIZ, C2276571Dwy.LIZ);
            return TuplesKt.to(Integer.valueOf(c736530So4LIZ.LIZLLL.LIZJ), Integer.valueOf(c736530So4LIZ.LIZLLL.LIZLLL));
        }
        Intrinsics.checkNotNull(applicationLIZIZ);
        C736530So4 c736530So4LIZ2 = C736520So3.LIZ("measureSurfaceSize", applicationLIZIZ, C2276551Dww.LIZ);
        return TuplesKt.to(Integer.valueOf(c736530So4LIZ2.LIZLLL.LIZJ), Integer.valueOf(c736530So4LIZ2.LIZLLL.LIZLLL));
    }

    public static Pair LIZIZ(CreationData creationData) {
        InterfaceC736660SoH interfaceC736660SoH;
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        boolean zLLLZ = CreationReviewerExtKt.LLLZ(creationData);
        if (CoverExtKt.LJIJJ(creationData)) {
            Intrinsics.checkNotNull(applicationLIZIZ);
            if (VideoCoverEditUsePixelTemplateAB.LIZ() && CoverExtKt.LJIIJJI(creationData)) {
                if (CoverFusionExperiment.INSTANCE.coverEditEnable()) {
                    interfaceC736660SoH = FusionVideoCoverEditWindowSizeStrategy.LIZ;
                } else {
                    interfaceC736660SoH = VideoCoverEditWindowSizeStrategy.LIZ;
                }
            } else {
                interfaceC736660SoH = ImageCoverEditWindowSizeStrategy.LIZ;
            }
            C736530So4 c736530So4LIZ = C736520So3.LIZ("measureSurfaceSize", applicationLIZIZ, interfaceC736660SoH);
            return TuplesKt.to(Integer.valueOf(c736530So4LIZ.LIZLLL.LIZJ), Integer.valueOf(c736530So4LIZ.LIZLLL.LIZLLL));
        }
        if (zLLLZ) {
            if (creationData == null || !creationData.isCoverEditPage()) {
                Intrinsics.checkNotNull(applicationLIZIZ);
                C736530So4 c736530So4LIZ2 = C736520So3.LIZ("measureSurfaceSize", applicationLIZIZ, C2276571Dwy.LIZ);
                return TuplesKt.to(Integer.valueOf(c736530So4LIZ2.LIZLLL.LIZJ), Integer.valueOf(c736530So4LIZ2.LIZLLL.LIZLLL));
            }
        } else {
            if (creationData != null) {
            }
            Intrinsics.checkNotNull(applicationLIZIZ);
            C736530So4 c736530So4LIZ3 = C736520So3.LIZ("measureSurfaceSize", applicationLIZIZ, C2276551Dww.LIZ);
            return TuplesKt.to(Integer.valueOf(c736530So4LIZ3.LIZLLL.LIZJ), Integer.valueOf(c736530So4LIZ3.LIZLLL.LIZLLL));
        }
        if (C1920960zyl.LIZIZ(creationData)) {
            Intrinsics.checkNotNull(applicationLIZIZ);
            C736530So4 c736530So4LIZ4 = C736520So3.LIZ("measureSurfaceSize", applicationLIZIZ, ImagePreviewWindowSizeStrategy.LIZ);
            return TuplesKt.to(Integer.valueOf(c736530So4LIZ4.LIZLLL.LIZJ), Integer.valueOf(c736530So4LIZ4.LIZLLL.LIZLLL));
        }
        Intrinsics.checkNotNull(applicationLIZIZ);
        C736530So4 c736530So4LIZ32 = C736520So3.LIZ("measureSurfaceSize", applicationLIZIZ, C2276551Dww.LIZ);
        return TuplesKt.to(Integer.valueOf(c736530So4LIZ32.LIZLLL.LIZJ), Integer.valueOf(c736530So4LIZ32.LIZLLL.LIZLLL));
    }
}
