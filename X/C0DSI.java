package X;

import Y.AObjectS147S0100000_7;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DSI, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DSI extends QFragmentPresenter {
    public SkuViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DSI(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        SkuViewModel skuViewModel = (SkuViewModel) getQContext().vmOfFragment(SkuViewModel.class);
        this.a = skuViewModel;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        skuViewModel.a.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 16));
    }
}
