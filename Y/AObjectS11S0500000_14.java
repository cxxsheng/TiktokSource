package Y;

import X.C0DU9;
import X.C0NLM;
import X.C0NMG;
import X.C0NMH;
import X.C0NMI;
import X.C596920NMp;
import X.C598120NRf;
import X.C602770Ndo;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.ec.store.status.LazyStatusView;
import com.bytedance.android.shopping.store.home.presenter.ECShopAnimationPresenter;
import com.bytedance.android.shopping.store.status.ECShopAggregatePageLoadingStatusView;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class AObjectS11S0500000_14 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r0v59, types: [T, android.view.View] */
    public static final void onChanged$0(AObjectS11S0500000_14 aObjectS11S0500000_14, Object obj) {
        int i;
        LoadStatus loadStatus = (LoadStatus) obj;
        ((ViewGroup) aObjectS11S0500000_14.l0).setVisibility(0);
        if (((C596920NMp) aObjectS11S0500000_14.l1).b) {
            ((LazyStatusView) aObjectS11S0500000_14.l2).LIZ(new ECShopAggregatePageLoadingStatusView((Context) aObjectS11S0500000_14.l3).LIZ());
            ViewGroup.LayoutParams layoutParams = ((LazyStatusView) aObjectS11S0500000_14.l2).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, DimensUtilKt.getDp(36), 0, 0);
        }
        if (loadStatus == null) {
            i = -1;
        } else {
            i = C0NLM.LIZ[loadStatus.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        ((ViewGroup) aObjectS11S0500000_14.l0).setVisibility(8);
                    } else {
                        ((C596920NMp) aObjectS11S0500000_14.l1).getQuery().find(R.id._3sc_res_0x7f0ac143).view().setVisibility(8);
                        ((View) ((Ref.ObjectRef) aObjectS11S0500000_14.l4).element).setVisibility(0);
                        ((Ref.ObjectRef) aObjectS11S0500000_14.l4).element = ((C596920NMp) aObjectS11S0500000_14.l1).getQuery().find(R.id._3sd_res_0x7f0ac144).view();
                        ((View) ((Ref.ObjectRef) aObjectS11S0500000_14.l4).element).setVisibility(4);
                        ((LazyStatusView) aObjectS11S0500000_14.l2).LIZIZ(C0NMG.LIZ);
                    }
                } else {
                    ((C596920NMp) aObjectS11S0500000_14.l1).getQuery().find(R.id._3sc_res_0x7f0ac143).view().setVisibility(8);
                    ((View) ((Ref.ObjectRef) aObjectS11S0500000_14.l4).element).setVisibility(4);
                    ((LazyStatusView) aObjectS11S0500000_14.l2).LIZIZ(C0NMH.LIZ);
                }
            } else {
                ((ViewGroup) aObjectS11S0500000_14.l0).setVisibility(8);
                ((View) ((Ref.ObjectRef) aObjectS11S0500000_14.l4).element).setVisibility(0);
                ((Ref.ObjectRef) aObjectS11S0500000_14.l4).element = ((C596920NMp) aObjectS11S0500000_14.l1).getQuery().find(R.id._3sd_res_0x7f0ac144).view();
                ((C596920NMp) aObjectS11S0500000_14.l1).getQuery().find(R.id._3sc_res_0x7f0ac143).view().setVisibility(8);
            }
        } else {
            ((View) ((Ref.ObjectRef) aObjectS11S0500000_14.l4).element).setVisibility(4);
            ((C596920NMp) aObjectS11S0500000_14.l1).getQuery().find(R.id._3sc_res_0x7f0ac143).view().setVisibility(8);
            ((LazyStatusView) aObjectS11S0500000_14.l2).LIZIZ(C0NMI.LIZ);
        }
        ((C596920NMp) aObjectS11S0500000_14.l1).b = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v92, types: [T, android.widget.ImageView] */
    public static final void onChanged$1(AObjectS11S0500000_14 aObjectS11S0500000_14, Object obj) {
        boolean z;
        Float f = (Float) obj;
        C598120NRf c598120NRf = ((ECShopAnimationPresenter) aObjectS11S0500000_14.l0).d0().W;
        if (c598120NRf != null && c598120NRf.LJII()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !((ECShopAnimationPresenter) aObjectS11S0500000_14.l0).f0()) {
            ECShopAnimationPresenter eCShopAnimationPresenter = (ECShopAnimationPresenter) aObjectS11S0500000_14.l0;
            if (!eCShopAnimationPresenter.s) {
                ((Ref.ObjectRef) aObjectS11S0500000_14.l2).element = eCShopAnimationPresenter.R0((View) aObjectS11S0500000_14.l1);
                return;
            }
            if (Intrinsics.areEqual(f, 0.0f)) {
                ((C602770Ndo) aObjectS11S0500000_14.l3).LIZ();
                ((View) aObjectS11S0500000_14.l1).setVisibility(0);
                View view = (View) ((Ref.ObjectRef) aObjectS11S0500000_14.l2).element;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = (View) ((Ref.ObjectRef) aObjectS11S0500000_14.l2).element;
                if (view2 == null) {
                    return;
                }
                C602770Ndo c602770Ndo = (C602770Ndo) aObjectS11S0500000_14.l3;
                C0DU9.LJIIIIZZ(view2, c602770Ndo.LJ);
                C0DU9.LIZLLL(view2, c602770Ndo.LJFF);
                view2.setX(c602770Ndo.LJIIIIZZ);
                view2.setY(c602770Ndo.LJIIIZ);
                return;
            }
            if (Intrinsics.areEqual(f, 1.0f)) {
                View view3 = (View) ((Ref.ObjectRef) aObjectS11S0500000_14.l2).element;
                if (view3 != null) {
                    C602770Ndo c602770Ndo2 = (C602770Ndo) aObjectS11S0500000_14.l3;
                    C0DU9.LJIIIIZZ(view3, c602770Ndo2.LJI);
                    C0DU9.LIZLLL(view3, c602770Ndo2.LJII);
                    view3.setX(c602770Ndo2.LJIIJ - (view3.getWidth() / 2));
                    view3.setY(c602770Ndo2.LJIIJJI + (view3.getHeight() / 2));
                }
                C602770Ndo c602770Ndo3 = (C602770Ndo) aObjectS11S0500000_14.l3;
                c602770Ndo3.LIZLLL = C0DU9.LIZJ(c602770Ndo3.LIZIZ);
                c602770Ndo3.LJI = c602770Ndo3.LIZIZ.getWidth();
                c602770Ndo3.LJII = c602770Ndo3.LIZIZ.getHeight();
                int[] iArr = c602770Ndo3.LIZLLL;
                int[] iArr2 = null;
                if (iArr == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("targetLocationInScreen");
                    iArr = null;
                }
                c602770Ndo3.LJIIJ = iArr[0] + (c602770Ndo3.LJI / 2);
                int[] iArr3 = c602770Ndo3.LIZLLL;
                if (iArr3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("targetLocationInScreen");
                } else {
                    iArr2 = iArr3;
                }
                c602770Ndo3.LJIIJJI = iArr2[1] - (c602770Ndo3.LJII / 2);
                ((View) aObjectS11S0500000_14.l4).setVisibility(0);
                final Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS11S0500000_14.l2;
                View view4 = (View) objectRef.element;
                if (view4 == null) {
                    return;
                }
                TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.03HB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view5 = objectRef.element;
                        if (view5 != null) {
                            view5.setVisibility(8);
                        }
                    }
                });
                return;
            }
            ((View) aObjectS11S0500000_14.l4).setVisibility(4);
            ((View) aObjectS11S0500000_14.l1).setVisibility(4);
            View view5 = (View) ((Ref.ObjectRef) aObjectS11S0500000_14.l2).element;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            View view6 = (View) ((Ref.ObjectRef) aObjectS11S0500000_14.l2).element;
            if (view6 == null) {
                return;
            }
            C602770Ndo c602770Ndo4 = (C602770Ndo) aObjectS11S0500000_14.l3;
            int i = c602770Ndo4.LJI;
            int i2 = c602770Ndo4.LJ;
            int i3 = c602770Ndo4.LJII - c602770Ndo4.LJFF;
            int i4 = c602770Ndo4.LJIIJ - c602770Ndo4.LJIIIIZZ;
            int i5 = c602770Ndo4.LJIIJJI - c602770Ndo4.LJIIIZ;
            int iCoerceAtMost = i2 + ((int) ((i - i2) * RangesKt___RangesKt.coerceAtMost(f.floatValue() * 2, 1.0f)));
            int i6 = c602770Ndo4.LJFF;
            Intrinsics.checkNotNull(f);
            int iFloatValue = i6 + ((int) (i3 * f.floatValue()));
            C0DU9.LJIIIIZZ(view6, iCoerceAtMost);
            C0DU9.LIZLLL(view6, iFloatValue);
            float fFloatValue = (c602770Ndo4.LJIIIIZZ + (i4 * f.floatValue())) - (iCoerceAtMost / 2);
            float fFloatValue2 = c602770Ndo4.LJIIIZ + (i5 * f.floatValue()) + (iFloatValue / 2);
            view6.setX(fFloatValue);
            view6.setY(fFloatValue2);
            return;
        }
        ((View) aObjectS11S0500000_14.l1).setVisibility(0);
        View view7 = (View) ((Ref.ObjectRef) aObjectS11S0500000_14.l2).element;
        if (view7 != null) {
            view7.setVisibility(8);
        }
        ((View) aObjectS11S0500000_14.l1).setAlpha(1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS11S0500000_14(Object obj, ViewGroup viewGroup, C596920NMp c596920NMp, LazyStatusView lazyStatusView, Context context, Ref.ObjectRef<View> objectRef) {
        this.$t = objectRef;
        this.l0 = obj;
        this.l1 = viewGroup;
        this.l2 = c596920NMp;
        this.l3 = lazyStatusView;
        this.l4 = context;
    }
}
