package com.bytedance.android.ec.common.impl.sku.module;

import X.C348090De0;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuPanelGroupModule extends QUIModule {
    public final ViewGroup a;
    public final SkuParams b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SkuPanelGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new C348090De0(fragment);
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new QUIModule[]{new HeaderModule(LJIIZILJ(R.layout.__res_0x7f0d34ab)), new BannerModule(LJIIZILJ(R.layout.__res_0x7f0d349d)), new CouponModule(LJIIZILJ(R.layout.__res_0x7f0d34a5)), new CarModelModule(LJIIZILJ(R.layout.__res_0x7f0d34a0)), new SelectModule(LJIIZILJ(R.layout.__res_0x7f0d34b6)), new CountModule(LJIIZILJ(R.layout.__res_0x7f0d34a3), this.b), new InstallmentInfoModule(LJIIZILJ(R.layout.__res_0x7f0d34af)), new ButtonModule(LJIIZILJ(R.layout.__res_0x7f0d349e)), new SkuPoiInfoModule(LJIIZILJ(R.layout.__res_0x7f0d340f))});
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
    public SkuPanelGroupModule(ViewGroup rootView, SkuParams skuParams) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.a = rootView;
        this.b = skuParams;
    }
}
