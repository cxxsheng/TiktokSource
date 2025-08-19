package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1128580fMj extends AbstractC1128730fMy {
    public View c;

    public abstract View LLZ(Context context, C1129130fNc c1129130fNc);

    public final void LLZLLLL(C1128120fLz c1128120fLz) {
        ViewParent parent;
        ViewGroup viewGroup;
        View view = this.c;
        ViewParent parent2 = null;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (!Intrinsics.areEqual(parent, c1128120fLz.LIZIZ)) {
            C1102220egD.LIZ("WithoutLottieFloatLayer", "moving view");
            View view2 = this.c;
            if (view2 != null) {
                parent2 = view2.getParent();
            }
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.c);
            }
            c1128120fLz.LIZIZ.addView(this.c);
        }
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public void LLLLJ(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> hideCallback) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(hideCallback, "hideCallback");
        viewHolder.LIZIZ(4);
        super.LLLLJ(layerContext, viewHolder, hideCallback);
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LJJLJ(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> showCallback) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        C1102220egD.LIZ("WithoutLottieFloatLayer", "onReShow");
        LLZLLLL(viewHolder);
        viewHolder.LIZIZ(0);
        super.LJJLJ(layerContext, viewHolder, showCallback);
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public void LLLLLIL(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> showCallback) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        C1102220egD.LIZ("WithoutLottieFloatLayer", "onShow");
        LLZLLLL(viewHolder);
        viewHolder.LIZIZ(0);
        super.LLLLLIL(layerContext, viewHolder, showCallback);
    }

    @Override // X.InterfaceC1129150fNe
    public final InterfaceC1128130fM0 LLLLLL(InterfaceC1128610fMm layerContext, C1129130fNc layerInfo, FloatViewLayout rootView) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View view = this.c;
        if (view != null) {
            C1102220egD.LIZ("WithoutLottieFloatLayer", "create float view by old");
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            return new C1128740fMz(view);
        }
        C1102220egD.LIZ("WithoutLottieFloatLayer", "create new view");
        C1128740fMz c1128740fMz = new C1128740fMz(LLZ(layerContext.getContext(), layerInfo));
        this.c = c1128740fMz.LIZ;
        return c1128740fMz;
    }
}
