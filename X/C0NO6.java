package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.store.product.ProductTabFirstScreenOpt;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopProductCardModule;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NO6, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NO6 {
    public static C597220NNt LIZ(Fragment fragment, ViewGroup parent, ECStoreViewModel storeViewModel, LayoutTypes layoutTypes) {
        View view$default;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        Intrinsics.checkNotNullParameter(layoutTypes, "layoutTypes");
        QUIManager qUIManager = new QUIManager();
        if (C0NO7.LIZ[layoutTypes.ordinal()] == 1) {
            ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view$default = IAsyncInflater.DefaultImpls.getView$default(companion.get(context), ProductTabFirstScreenOpt.LIZJ, parent, false, 4, null);
        } else {
            ShoppingAsyncInflater.Companion companion2 = ShoppingAsyncInflater.Companion;
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            view$default = IAsyncInflater.DefaultImpls.getView$default(companion2.get(context2), ProductTabFirstScreenOpt.LIZIZ, parent, false, 4, null);
        }
        C0NNH c0nnh = new C0NNH();
        ECShopProductCardModule eCShopProductCardModule = new ECShopProductCardModule(view$default, storeViewModel, layoutTypes, c0nnh);
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        C0NO8.LIZ(qUIManager, eCShopProductCardModule, context3, fragment);
        return new C597220NNt(qUIManager, qUIManager.rootView(), c0nnh, storeViewModel);
    }
}
