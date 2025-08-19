package X;

import Y.AObjectS14S0100001_14;
import Y.AObjectS152S0100000_14;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.store.home.frame.container.ShopContainerType;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C601360NbX extends ECShopBasePresenter {
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f1866t;
    public View u;
    public SimpleDraweeView v;
    public int w;
    public final C601370NbY x;

    public final void Q0() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (this.w <= 0) {
            return;
        }
        float fR0 = 1.0f - r0(0.5f);
        float fZ0 = z0();
        int i = (int) (fZ0 - (fR0 * fZ0));
        View view = this.s;
        if (view != null) {
            view.setPadding(0, i, 0, 0);
        }
        View view2 = this.r;
        if (view2 != null && (layoutParams2 = view2.getLayoutParams()) != null) {
            layoutParams2.height = this.w - i;
        }
        View view3 = this.u;
        if (view3 != null && (layoutParams = view3.getLayoutParams()) != null) {
            layoutParams.height = this.w - i;
        }
        View view4 = this.s;
        if (view4 != null) {
            view4.requestLayout();
        }
    }

    public final void R0() {
        float fQ0 = q0();
        boolean zL0 = L0();
        if (fQ0 < 0.0f) {
            return;
        }
        float f = (1.0f - fQ0) * 12.0f;
        if (!e0()) {
            return;
        }
        View view = this.r;
        if (view != null) {
            C363000E4x.LJII(view, true, f, f, 0.0f, 0.0f);
        }
        View view2 = this.u;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        if (zL0) {
            Integer value = d0().y.getValue();
            if (value != null) {
                int iIntValue = value.intValue();
                M0(f, 16777215 & iIntValue, iIntValue);
            } else {
                d0().y.LIZIZ(i0(), new AObjectS14S0100001_14(this, f, 0), false);
            }
        } else {
            M0(f, 16119545, -657671);
        }
        Q0();
        if (zL0) {
            ECUrlModel eCUrlModelV0 = v0();
            if (eCUrlModelV0 != null) {
                if (fQ0 < 1.0f) {
                    SimpleDraweeView simpleDraweeView = this.v;
                    if (simpleDraweeView != null) {
                        simpleDraweeView.setVisibility(0);
                    }
                } else {
                    SimpleDraweeView simpleDraweeView2 = this.v;
                    if (simpleDraweeView2 != null) {
                        simpleDraweeView2.setVisibility(8);
                    }
                }
                SimpleDraweeView simpleDraweeView3 = this.v;
                if (simpleDraweeView3 != null) {
                    ECShopBasePresenter.p0(this, simpleDraweeView3, eCUrlModelV0);
                }
            }
            View view3 = this.f1866t;
            if (view3 != null) {
                view3.setVisibility(8);
                return;
            }
            return;
        }
        View view4 = this.f1866t;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        View view5 = this.f1866t;
        if (view5 == null) {
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        C363000E4x.LJFF(gradientDrawable, d0().ml1());
        view5.setBackground(gradientDrawable);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0NbY] */
    public C601360NbX(Fragment fragment) {
        super(fragment);
        this.x = new C0NXD() { // from class: X.0NbY
            @Override // X.C0NXD
            public final void LIZ(ShopContainerType shopContainerType, C0NXG containerConfig) {
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.LayoutParams layoutParams2;
                Intrinsics.checkNotNullParameter(shopContainerType, "shopContainerType");
                Intrinsics.checkNotNullParameter(containerConfig, "containerConfig");
                if (shopContainerType == ShopContainerType.SHOP_INFO_CONTAINER) {
                    C601360NbX c601360NbX = this.LIZ;
                    int iLIZ = containerConfig.LIZ();
                    if (iLIZ > 0) {
                        if (iLIZ != c601360NbX.w) {
                            c601360NbX.w = iLIZ;
                            c601360NbX.Q0();
                            View view = c601360NbX.f1866t;
                            if (view != null && (layoutParams2 = view.getLayoutParams()) != null) {
                                layoutParams2.height = c601360NbX.J0();
                            }
                            SimpleDraweeView simpleDraweeView = c601360NbX.v;
                            if (simpleDraweeView != null && (layoutParams = simpleDraweeView.getLayoutParams()) != null) {
                                layoutParams.height = c601360NbX.J0();
                            }
                            View view2 = c601360NbX.s;
                            if (view2 != null) {
                                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                                if (layoutParams3 != null) {
                                    layoutParams3.height = iLIZ;
                                }
                                view2.requestLayout();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    c601360NbX.getClass();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        View view;
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 82), false);
        this.r = getView();
        Object parent = getView().getParent();
        if (parent instanceof ViewGroup) {
            view = (View) parent;
        } else {
            view = null;
        }
        this.s = view;
        this.f1866t = getQuery().find(R.id.g8x).view();
        this.u = getQuery().find(R.id.g8w).view();
        this.v = (SimpleDraweeView) getQuery().find(R.id.g8v).view();
        d0().Fl1(ShopContainerType.SHOP_INFO_CONTAINER, this.x, false);
        d0().C1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 83), false);
        d0().n4.LIZJ(i0(), new AObjectS152S0100000_14(this, 84));
    }

    public final void M0(float f, int i, int i2) {
        View view = this.u;
        if (view != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            C363000E4x.LJFF(gradientDrawable, new int[]{i, i2});
            gradientDrawable.setCornerRadii(C363000E4x.LIZIZ(f, f, 0.0f, 0.0f));
            view.setBackground(gradientDrawable);
        }
    }
}
