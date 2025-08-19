package com.bytedance.android.ec.common.impl.sku.module;

import X.C348080Ddz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuPanelGroupOptimizeModule extends QUIModule {
    public final ViewGroup a;
    public final SkuParams b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SkuPanelGroupOptimizeModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new C348080Ddz(fragment);
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        boolean z;
        int i;
        QUIModule[] qUIModuleArr = new QUIModule[12];
        String detailUrl = this.b.getDetailUrl();
        if (detailUrl != null && detailUrl.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (ECExperiments.LJJIJLIJ() == 1 || ECExperiments.LJJIJLIJ() == 2)) {
            i = R.layout.__res_0x7f0d34ac;
        } else {
            i = R.layout.__res_0x7f0d34ad;
        }
        qUIModuleArr[0] = new HeaderOptimizeModule(LJIIZILJ(i));
        qUIModuleArr[1] = new BannerModule(LJIIZILJ(R.layout.__res_0x7f0d349d));
        qUIModuleArr[2] = new CarModelOptimizeModule(LJIIZILJ(R.layout.__res_0x7f0d34a1));
        qUIModuleArr[3] = new SelectOptimizeModule(LJIIZILJ(R.layout.__res_0x7f0d34b7));
        qUIModuleArr[4] = new CountOptimizeModule(LJIIZILJ(R.layout.__res_0x7f0d34a4), this.b);
        qUIModuleArr[5] = new InstallmentInfoOptimizeModule(LJIIZILJ(R.layout.__res_0x7f0d34b1));
        qUIModuleArr[6] = new ButtonOptimizeModule(LJIIZILJ(R.layout.__res_0x7f0d349f));
        qUIModuleArr[7] = new SkuPoiInfoOptimizeModule(LJIIZILJ(R.layout.__res_0x7f0d3410));
        qUIModuleArr[8] = new TradeModeModule(LJIIZILJ(R.layout.__res_0x7f0d34bb));
        qUIModuleArr[9] = new SafeguardModeModule(LJIIZILJ(R.layout.__res_0x7f0d34b5));
        qUIModuleArr[10] = new TopBannerModeModule(LJIIZILJ(R.layout.__res_0x7f0d34b9));
        qUIModuleArr[11] = new TrustTagsModule(LJIIZILJ(R.layout.__res_0x7f0d34bc));
        return CollectionsKt__CollectionsKt.listOf((Object[]) qUIModuleArr);
    }

    public final View LJIIZILJ(int i) {
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return companion.get(context).getView(i, this.a, false);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkuPanelGroupOptimizeModule(ViewGroup rootView, SkuParams skuParams) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.a = rootView;
        this.b = skuParams;
    }
}
