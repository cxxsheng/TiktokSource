package X;

import Y.AObjectS119S0300000_7;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.shopping.store.search.viewmodel.ShopSearchViewModel;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E4y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363010E4y extends QPresenter implements ByteXGenericLifecycleObserver {
    public ShopSearchViewModel a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.a = (ShopSearchViewModel) ECQuickUtilKt.vmOfActivitySafe(getQContext(), ShopSearchViewModel.class);
        ECQuickUtilKt.lifecycleOwnerSafe(getQContext()).getLifecycle().addObserver(this);
        LinearLayout linearLayout = (LinearLayout) getQuery().find(R.id.xcg).view();
        if (ECShopABSettings.getEC_SHOP_SEARCH_GUIDE_STYLE() != 0) {
            C363000E4x.LJII(linearLayout, true, 20.0f, 20.0f, 0.0f, 0.0f);
        }
        RecyclerView recyclerView = (RecyclerView) getQuery().find(R.id.xgj).view();
        ShopSearchViewModel shopSearchViewModel = this.a;
        if (shopSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel = null;
        }
        shopSearchViewModel.e.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS119S0300000_7(linearLayout, this, recyclerView, 1));
    }
}
