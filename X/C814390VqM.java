package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0VqM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814390VqM extends AbstractC807080VeZ {
    @JvmStatic
    public static final int LIZLLL() {
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 12;
        C805640VcF.LIZ(null, new ALambdaS850S0100000_19(intRef, 450), null, null);
        return intRef.element;
    }

    @Override // X.AbstractC807080VeZ
    public final void LIZIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.x62, root);
        Float fValueOf = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        UiSizeChangeExtKt.LIZJ(root, R.id.share_container, Float.valueOf(65.0f), Float.valueOf(50.0f));
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.x37, root);
        Float fValueOf2 = Float.valueOf(34.0f);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf2, fValueOf2, 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, Float.valueOf(1.0f), null, null, null);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.x1__res_0x7f0a9cee, root);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, null, Float.valueOf(-6.0f), null, null);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf, fValueOf, fValueOf, Float.valueOf(6.0f));
    }

    @Override // X.AbstractC807080VeZ
    public final void LIZJ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.x62, root);
        Float fValueOf = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        UiSizeChangeExtKt.LIZJ(root, R.id.share_container, Float.valueOf(67.0f), Float.valueOf(48.0f));
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.x37, root);
        Float fValueOf2 = Float.valueOf(32.0f);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf2, fValueOf2, 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, Float.valueOf(1.0f), null, null, null);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.x1__res_0x7f0a9cee, root);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, null, Float.valueOf(-5.0f), null, null);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf, fValueOf, fValueOf, Float.valueOf(5.0f));
    }
}
