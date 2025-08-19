package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.pad.framework.VerticalScale;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.PadUISizeChangeFrom;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.v2.LargeScreenRightSizeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0VqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814510VqY extends AbstractC814770Vqy {
    @JvmStatic
    public static final float LJIILJJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = 13.0f;
        C805640VcF.LIZ(new ALambdaS544S0200000_19(floatRef, context, 64), null, null, null);
        return floatRef.element;
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIIIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.x62, root);
        Float fValueOf = Float.valueOf(61.0f);
        UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ, fValueOf, null, 2);
        Float fValueOf2 = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, fValueOf2, fValueOf2, fValueOf2, fValueOf2);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        UiSizeChangeExtKt.LJIILLIIL(viewLJIIZILJ);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.share_container, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf, Float.valueOf(40.0f), 1.0f);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.x1__res_0x7f0a9cee, root);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, null, Float.valueOf(2.0f), null, null);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf2, fValueOf2, fValueOf2, Float.valueOf(9.0f));
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIIJ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.x62, root);
        Float fValueOf = Float.valueOf(61.0f);
        UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ, fValueOf, null, 2);
        Float fValueOf2 = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, fValueOf2, fValueOf2, fValueOf2, fValueOf2);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        UiSizeChangeExtKt.LJIILLIIL(viewLJIIZILJ);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.share_container, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf, Float.valueOf(40.0f), 1.0f);
        Float fValueOf3 = Float.valueOf(5.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, null, fValueOf3, null, null);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.x1__res_0x7f0a9cee, root);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, null, Float.valueOf(1.0f), null, null);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf2, fValueOf2, fValueOf2, fValueOf3);
    }

    @Override // X.AbstractC814770Vqy
    public final void LIZLLL(PadUISizeChangeFrom from, View root) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(root, "root");
        if (from == PadUISizeChangeFrom.VIEW_CREATED) {
            UiSizeChangeExtKt.LJIJ(UiSizeChangeExtKt.LJIIZILJ(R.id.w6m, root));
            UiSizeChangeExtKt.LJIIL(UiSizeChangeExtKt.LJIIZILJ(R.id.x1__res_0x7f0a9cee, root), -2, -2);
        }
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIILIIL(View root, View view, VerticalScale verticalScale) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(verticalScale, "verticalScale");
        float fLIZJ = LargeScreenRightSizeHelper.LIZJ(verticalScale, 2);
        float fLIZJ2 = LargeScreenRightSizeHelper.LIZJ(verticalScale, 5) / 2;
        float fLIZJ3 = LargeScreenRightSizeHelper.LIZJ(verticalScale, 4);
        UiSizeChangeExtKt.LJIIJ(UiSizeChangeExtKt.LJIIZILJ(R.id.x37, root), Float.valueOf(fLIZJ), Float.valueOf(fLIZJ));
        View viewLJIJ = UiSizeChangeExtKt.LJIJ(UiSizeChangeExtKt.LJIIZILJ(R.id.x62, root));
        UiSizeChangeExtKt.LJ(viewLJIJ, null, Float.valueOf(fLIZJ2), null, Float.valueOf(fLIZJ2));
        View viewLIZ = UiSizeChangeExtKt.LIZ(viewLJIJ);
        UiSizeChangeExtKt.LJIILL(viewLIZ);
        UiSizeChangeExtKt.LJIILLIIL(viewLIZ);
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.share_container, root);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, null, null, null, Float.valueOf(fLIZJ3));
        UiSizeChangeExtKt.LJIIL(viewLJIIZILJ, -2, -2);
        UiSizeChangeExtKt.LJIILL(UiSizeChangeExtKt.LIZ(viewLJIIZILJ));
    }
}
