package X;

import Y.AObjectS152S0100000_14;
import Y.ASListenerS7S0100000_14;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.shopping.store.search.viewmodel.ShopSearchViewModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NtR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612460NtR extends QPresenter implements ByteXGenericLifecycleObserver {
    public ShopSearchViewModel a;
    public RecyclerView b;
    public C614770NxA c;
    public long d = SystemClock.elapsedRealtime();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.a = (ShopSearchViewModel) ECQuickUtilKt.vmOfActivitySafe(getQContext(), ShopSearchViewModel.class);
        this.b = (RecyclerView) getQuery().find(R.id.xgj).view();
        ShopSearchViewModel shopSearchViewModel = this.a;
        ShopSearchViewModel shopSearchViewModel2 = null;
        if (shopSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel = null;
        }
        this.c = new C614770NxA(shopSearchViewModel, getQContext());
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getQContext().context(), 1, false));
            recyclerView.setAdapter(this.c);
            recyclerView.addOnScrollListener(new ASListenerS7S0100000_14(this, 17));
        }
        ECQuickUtilKt.lifecycleOwnerSafe(getQContext()).getLifecycle().addObserver(this);
        ShopSearchViewModel shopSearchViewModel3 = this.a;
        if (shopSearchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel3 = null;
        }
        shopSearchViewModel3.e.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 253));
        ShopSearchViewModel shopSearchViewModel4 = this.a;
        if (shopSearchViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel4 = null;
        }
        shopSearchViewModel4.h.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 254));
        ShopSearchViewModel shopSearchViewModel5 = this.a;
        if (shopSearchViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            shopSearchViewModel2 = shopSearchViewModel5;
        }
        shopSearchViewModel2.f7276m.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 255));
    }
}
