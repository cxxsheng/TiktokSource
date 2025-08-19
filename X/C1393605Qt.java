package X;

import Y.AObjectS116S0300000_2;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.window.shop.search.viewmodel.WindowSearchViewModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Qt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1393605Qt extends QPresenter implements ByteXGenericLifecycleObserver {
    public WindowSearchViewModel a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.a = (WindowSearchViewModel) ECQuickUtilKt.vmOfActivitySafe(getQContext(), WindowSearchViewModel.class);
        ECQuickUtilKt.lifecycleOwnerSafe(getQContext()).getLifecycle().addObserver(this);
        LinearLayout linearLayout = (LinearLayout) getQuery().find(R.id.xcg).view();
        RecyclerView recyclerView = (RecyclerView) getQuery().find(R.id.xgj).view();
        WindowSearchViewModel windowSearchViewModel = this.a;
        if (windowSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            windowSearchViewModel = null;
        }
        windowSearchViewModel.e.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS116S0300000_2(linearLayout, this, recyclerView, 0));
    }
}
