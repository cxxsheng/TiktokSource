package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Vu7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816720Vu7 extends C818150VwQ {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter, X.InterfaceC791860Uv7, X.InterfaceC791880Uv9
    public void onLifecycleEvent(FluxComponentLifecycle.Event event) {
        InterfaceC818090VwK componentContext;
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onLifecycleEvent(event);
        if (event == FluxComponentLifecycle.Event.ON_CREATE && (componentContext = getComponentContext()) != null && (view = componentContext.getView()) != null) {
            C816550Vtq.LIZ(view);
        }
    }

    public final void T(boolean z) {
        int i;
        int iRoundToInt;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        Integer numLJIILIIL = c21620319cc.LIZJ().LJIILIIL();
        int iRoundToInt2 = 0;
        if (numLJIILIIL != null && numLJIILIIL.intValue() > 0) {
            i = 0;
        } else {
            i = -4;
        }
        if (z) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = 0;
        }
        Integer numLJIILIIL2 = c21620319cc.LIZJ().LJIILIIL();
        if (numLJIILIIL2 != null && numLJIILIIL2.intValue() > 0) {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        View view = getQuery().find(R.id._0i2_res_0x7f0aacd2).view();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = iRoundToInt;
            marginLayoutParams.bottomMargin = iRoundToInt2;
        }
        view.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x013c  */
    @Override // X.C818150VwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel r12) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C816720Vu7.onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
