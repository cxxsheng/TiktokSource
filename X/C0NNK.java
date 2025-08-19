package X;

import Y.AObjectS152S0100000_14;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import com.bytedance.android.ec.store.setting.SettingKeys;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0NNK, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NNK extends QFragmentPresenter {
    public ShopAggregatePageProductViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NNK(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (ShopAggregatePageProductViewModel) getQContext().vmOfFragment(ShopAggregatePageProductViewModel.class);
        TextView textView = (TextView) getQuery().find(R.id._20l_res_0x7f0abc3c).view();
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel = this.a;
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel2 = null;
        if (shopAggregatePageProductViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopAggregatePageProductViewModel = null;
        }
        shopAggregatePageProductViewModel.getClass();
        textView.setText(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(SettingKeys.getSTORE_V2_PUBLICITY_TEXT(), "newline_placeholder", "\n", false, 4, (Object) null), "\\n", "\n", false, 4, (Object) null), "name_placeholder", "", false, 4, (Object) null));
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel3 = this.a;
        if (shopAggregatePageProductViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopAggregatePageProductViewModel3 = null;
        }
        LLJJL(shopAggregatePageProductViewModel3.e.getValue());
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel4 = this.a;
        if (shopAggregatePageProductViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            shopAggregatePageProductViewModel2 = shopAggregatePageProductViewModel4;
        }
        shopAggregatePageProductViewModel2.e.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 28));
    }

    public final void LLJJL(LoadStatus loadStatus) {
        int i;
        if (loadStatus == null) {
            i = -1;
        } else {
            i = C0NMC.LIZ[loadStatus.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    ((LoadMoreStatusView) getQuery().find(R.id.zk5).view()).resetEC();
                    getQuery().find(R.id.wc3).view().setVisibility(8);
                    return;
                } else {
                    ((LoadMoreStatusView) getQuery().find(R.id.zk5).view()).resetEC();
                    getQuery().find(R.id.wc3).view().setVisibility(8);
                    ECToast.showToast$default(ECToast.INSTANCE, getQContext().context(), R.string.__res_0x7f11827d, null, 4, null);
                    return;
                }
            }
            ((LoadMoreStatusView) getQuery().find(R.id.zk5).view()).showECLoading();
            getQuery().find(R.id.wc3).view().setVisibility(8);
            getQuery().find(R.id.wc3).view().setVisibility(8);
            return;
        }
        getQuery().find(R.id.zk5).view().setVisibility(8);
        getQuery().find(R.id._08p_res_0x7f0ab0ed).view().setVisibility(8);
        getQuery().find(R.id.wc3).view().setVisibility(0);
        ((TextView) getQuery().find(R.id.uul).view()).setText(R.string.__res_0x7f11828a);
        getQuery().find(R.id._20l_res_0x7f0abc3c).view().setVisibility(8);
    }
}
