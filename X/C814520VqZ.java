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

/* renamed from: X.0VqZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814520VqZ extends AbstractC814770Vqy {
    @JvmStatic
    public static final float LJIILJJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = 13.0f;
        C805640VcF.LIZ(new ALambdaS544S0200000_19(floatRef, context, 60), null, null, null);
        return floatRef.element;
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIIIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.eez, root);
        Float fValueOf = Float.valueOf(61.0f);
        UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ, fValueOf, null, 2);
        Float fValueOf2 = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, fValueOf2, fValueOf2, fValueOf2, fValueOf2);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, fValueOf2, fValueOf2, fValueOf2, fValueOf2);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.comment_container, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf, Float.valueOf(50.0f), 1.0f);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.d_k, root);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf2, fValueOf2, fValueOf2, Float.valueOf(7.0f));
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, fValueOf2, Float.valueOf(-3.0f), fValueOf2, fValueOf2);
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIIJ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.eez, root);
        Float fValueOf = Float.valueOf(61.0f);
        UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ, fValueOf, null, 2);
        Float fValueOf2 = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, fValueOf2, fValueOf2, fValueOf2, fValueOf2);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, fValueOf2, fValueOf2, fValueOf2, fValueOf2);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.comment_container, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf, Float.valueOf(46.0f), 1.0f);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.d_k, root);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf2, fValueOf2, fValueOf2, Float.valueOf(5.0f));
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, fValueOf2, Float.valueOf(-2.0f), fValueOf2, fValueOf2);
    }

    @Override // X.AbstractC814770Vqy
    public final void LIZLLL(PadUISizeChangeFrom from, View root) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(root, "root");
        if (from == PadUISizeChangeFrom.VIEW_CREATED) {
            UiSizeChangeExtKt.LJIJ(UiSizeChangeExtKt.LIZ(UiSizeChangeExtKt.LJIIZILJ(R.id.comment_layout, root)));
        }
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIILIIL(View root, View view, VerticalScale verticalScale) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(verticalScale, "verticalScale");
        float fLIZJ = LargeScreenRightSizeHelper.LIZJ(verticalScale, 2);
        float fLIZJ2 = LargeScreenRightSizeHelper.LIZJ(verticalScale, 4);
        float fLIZJ3 = LargeScreenRightSizeHelper.LIZJ(verticalScale, 5);
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.eez, root);
        Float fValueOf = Float.valueOf(0.0f);
        float f = fLIZJ3 / 2;
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, fValueOf, Float.valueOf(f), fValueOf, Float.valueOf(f));
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LIZ(UiSizeChangeExtKt.LJIIL(viewLJIIZILJ, -1, -2));
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.d_j_res_0x7f0a2055, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, Float.valueOf(fLIZJ), Float.valueOf(fLIZJ), 1.0f);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        UiSizeChangeExtKt.LJ(UiSizeChangeExtKt.LJIIL(UiSizeChangeExtKt.LIZ(UiSizeChangeExtKt.LJIIZILJ(R.id.comment_container, root)), -2, -2), null, null, null, Float.valueOf(fLIZJ2));
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.d_k, root);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, fValueOf, fValueOf, fValueOf, fValueOf);
    }
}
