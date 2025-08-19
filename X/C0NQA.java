package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.hybridproduct.module.ShopMemberModule;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NQA, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NQA {
    public static C0NQD LIZ(ViewGroup parent, ECShopHybridProductViewModel viewModel, ECStoreViewModel storeViewModel, Fragment fragment, LayoutTypes layoutTypes) {
        View view;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(layoutTypes, "layoutTypes");
        QUIManager qUIManager = new QUIManager();
        if (layoutTypes == LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE) {
            ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view = companion.get(context).getView(R.layout.__res_0x7f0d3483, null, false);
        } else {
            ShoppingAsyncInflater.Companion companion2 = ShoppingAsyncInflater.Companion;
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            view = companion2.get(context2).getView(R.layout.__res_0x7f0d3484, null, false);
        }
        ShopMemberModule shopMemberModule = new ShopMemberModule(fragment, view, layoutTypes);
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        C0NO8.LIZ(qUIManager, shopMemberModule, context3, fragment);
        return new C0NQD(qUIManager, view, storeViewModel);
    }
}
