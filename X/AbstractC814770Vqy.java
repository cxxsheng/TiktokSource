package X;

import android.view.View;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.pad.framework.PadFeedBreakPoint;
import com.ss.android.ugc.aweme.feed.pad.framework.VerticalScale;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.PadUISizeChangeFrom;
import com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.bean.PadRightSafeAreaClazz;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vqy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC814770Vqy implements InterfaceC792930Uwq {
    public void LIZLLL(PadUISizeChangeFrom from, View root) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(root, "root");
    }

    public void LJ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
    }

    public void LJFF(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
    }

    public void LJI(View root, C807250Veq safeAreaWithHeight) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(safeAreaWithHeight, "safeAreaWithHeight");
    }

    public void LJII(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
    }

    public void LJIIIIZZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
    }

    public abstract void LJIIIZ(View view);

    public abstract void LJIIJ(View view);

    public void LJIILIIL(View root, View view, VerticalScale verticalScale) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(verticalScale, "verticalScale");
    }

    @Override // X.InterfaceC792940Uwr
    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC792940Uwr
    public final void LIZIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
    }

    public void LJIIJJI(View root, C807250Veq safeAreaWithHeight) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(safeAreaWithHeight, "safeAreaWithHeight");
        LJIIJ(root);
    }

    @Override // X.InterfaceC792930Uwq
    public final void LIZJ(PadUISizeChangeFrom from, View root, View view, C807250Veq c807250Veq) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(root, "root");
        LJIIL(from, root, view, c807250Veq);
    }

    public void LJIIL(PadUISizeChangeFrom from, View root, View view, C807250Veq c807250Veq) {
        PadRightSafeAreaClazz padRightSafeAreaClazz;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(root, "root");
        if (FeedLargeScreenAdaption.LIZJ()) {
            if (c807250Veq != null) {
                PadFeedBreakPoint.Companion.getClass();
                PadFeedBreakPoint padFeedBreakPointLIZ = C814800Vr1.LIZ(new BreakPointClass((int) c807250Veq.LIZIZ));
                LIZLLL(from, root);
                if (from == PadUISizeChangeFrom.VIEW_CREATED && view != null) {
                    root.setTag(R.id.sye, padFeedBreakPointLIZ);
                    LJIILIIL(root, view, padFeedBreakPointLIZ.getContent().LIZIZ);
                    BreakPointConfig breakPointConfig = new BreakPointConfig(view);
                    breakPointConfig.setOrientation(2);
                    C814870Vr8.LIZ(breakPointConfig, new ALambdaS242S0300000_19(root, this, view, 18));
                    return;
                }
                return;
            }
            return;
        }
        if (!C2265751DfW.LIZIZ.LIZJ()) {
            return;
        }
        if (c807250Veq != null && (padRightSafeAreaClazz = c807250Veq.LIZ) != null) {
            switch (C2265761DfX.LIZ[padRightSafeAreaClazz.ordinal()]) {
                case 1:
                    LJIIIZ(root);
                    LJIIIIZZ(root);
                    break;
                case 2:
                    LJIIIZ(root);
                    LJII(root);
                    break;
                case 3:
                    LJIIIZ(root);
                    LJI(root, c807250Veq);
                    break;
                case 4:
                    LJIIJ(root);
                    LJI(root, c807250Veq);
                    break;
                case 5:
                    LJIIJJI(root, c807250Veq);
                    LJI(root, c807250Veq);
                    break;
                case 6:
                    LJIIJJI(root, c807250Veq);
                    LJI(root, c807250Veq);
                    break;
                case 7:
                    LJIIJJI(root, c807250Veq);
                    LJFF(root);
                    break;
                case 8:
                    LJIIJJI(root, c807250Veq);
                    LJ(root);
                    break;
            }
            return;
        }
        LJIIIZ(root);
        LJIIIIZZ(root);
    }
}
