package X;

import Y.AObjectS144S0100000_4;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.view.SkuBenefitLabelGroupLayout;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08nU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2265708nU extends QFragmentPresenter {
    public SkuViewModel a;
    public boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2265708nU(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (SkuViewModel) getQContext().vmOfFragment(SkuViewModel.class);
        SkuViewModel skuViewModel = null;
        if (!this.b) {
            this.b = true;
            getQuery().find(R.id.pr8).view().setVisibility(0);
            SkuViewModel skuViewModel2 = this.a;
            if (skuViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel2 = null;
            }
            List<PromotionBenefitLabel> benefitLabels = skuViewModel2.b.getBenefitLabels();
            if (benefitLabels != null && (true ^ benefitLabels.isEmpty())) {
                SkuBenefitLabelGroupLayout skuBenefitLabelGroupLayout = (SkuBenefitLabelGroupLayout) getQuery().find(R.id.pr8).view();
                skuBenefitLabelGroupLayout.getClass();
                ((ArrayList) skuBenefitLabelGroupLayout.a).clear();
                ((ArrayList) skuBenefitLabelGroupLayout.b).clear();
                for (Object obj : benefitLabels) {
                    ((ArrayList) skuBenefitLabelGroupLayout.a).add(obj);
                    ((ArrayList) skuBenefitLabelGroupLayout.b).add(obj);
                }
                skuBenefitLabelGroupLayout.LIZ();
                C321390Cc2.LIZIZ(getView(), null, null, new ALambdaS891S0100000_7(this, 23));
            }
        }
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel = skuViewModel3;
        }
        skuViewModel.v.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS144S0100000_4(this, 4));
    }
}
