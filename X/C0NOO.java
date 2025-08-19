package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.store.product.ProductTabFirstScreenOpt;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopGuessLikeCardModule;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NOO, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NOO {
    public static C0NON LIZ(Fragment fragment, ViewGroup parent, ECStoreViewModel storeViewModel, boolean z, boolean z2) {
        int i;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        QUIManager qUIManager = new QUIManager();
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ShoppingAsyncInflater shoppingAsyncInflater = companion.get(context);
        if (z2) {
            i = ProductTabFirstScreenOpt.LIZJ;
        } else {
            i = ProductTabFirstScreenOpt.LIZIZ;
        }
        ECShopGuessLikeCardModule eCShopGuessLikeCardModule = new ECShopGuessLikeCardModule(IAsyncInflater.DefaultImpls.getView$default(shoppingAsyncInflater, i, parent, false, 4, null), storeViewModel, z);
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C0NO8.LIZ(qUIManager, eCShopGuessLikeCardModule, context2, fragment);
        return new C0NON(qUIManager, qUIManager.rootView(), storeViewModel);
    }
}
