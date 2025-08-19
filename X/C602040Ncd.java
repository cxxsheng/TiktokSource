package X;

import Y.AObjectS152S0100000_14;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.frame.container.ShopContainerType;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ncd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602040Ncd extends ECShopBasePresenter {
    public int A;
    public int B;
    public final C602050Nce C;
    public ViewGroup r;
    public SimpleDraweeView s;

    /* renamed from: t, reason: collision with root package name */
    public View f1869t;
    public View u;
    public View v;
    public View w;
    public SimpleDraweeView x;
    public final float y;
    public int z;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Nce] */
    public C602040Ncd(Fragment fragment) {
        super(fragment);
        this.y = 0.5f;
        this.C = new C0NXD() { // from class: X.0Nce
            @Override // X.C0NXD
            public final void LIZ(ShopContainerType shopContainerType, C0NXG containerConfig) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                Intrinsics.checkNotNullParameter(shopContainerType, "shopContainerType");
                Intrinsics.checkNotNullParameter(containerConfig, "containerConfig");
                if (shopContainerType == ShopContainerType.SHOP_TOPBAR_CONTAINER) {
                    this.LIZ.z = containerConfig.LIZ();
                } else if (shopContainerType == ShopContainerType.SHOP_INFO_CONTAINER) {
                    this.LIZ.A = containerConfig.LIZ();
                }
                C602040Ncd c602040Ncd = this.LIZ;
                int i = c602040Ncd.A + c602040Ncd.z;
                View view = null;
                if (i != c602040Ncd.B) {
                    c602040Ncd.B = i;
                    ViewGroup viewGroup = c602040Ncd.r;
                    if (viewGroup == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("backgroundWrapper");
                        viewGroup = null;
                    }
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = c602040Ncd.B;
                    }
                    View view2 = c602040Ncd.f1869t;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("gradient");
                        view2 = null;
                    }
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams.topMargin = c602040Ncd.B;
                    }
                    c602040Ncd.getView().requestLayout();
                }
                C602040Ncd c602040Ncd2 = this.LIZ;
                View view3 = c602040Ncd2.v;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("promotionTopBarBackgroundWrapperWithoutTips");
                    view3 = null;
                }
                C602040Ncd.M0(c602040Ncd2.z, view3);
                int i2 = c602040Ncd2.z + c602040Ncd2.A;
                SimpleDraweeView simpleDraweeView = c602040Ncd2.x;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("promotionTopBarBackgroundView");
                    simpleDraweeView = null;
                }
                C602040Ncd.M0(i2, simpleDraweeView);
                View view4 = c602040Ncd2.w;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("promotionTopBarBackgroundWithoutTipsMask");
                } else {
                    view = view4;
                }
                C602040Ncd.M0(i2, view);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 140), false);
    }

    public static void M0(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && layoutParams.height == i) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = i;
        }
        view.requestLayout();
    }
}
