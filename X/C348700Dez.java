package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SkuInstallmentItemInfo;
import com.bytedance.android.ec.common.impl.sku.model.SkuTermInfo;
import com.bytedance.android.ec.common.impl.sku.model.SkuTermInfoItem;
import com.bytedance.android.ec.common.impl.sku.module.InstallmentInfoOptimizeModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348700Dez extends QFragmentPresenter {
    public SkuViewModel a;
    public LinearLayout b;
    public boolean c;

    public final void LLJLIL() {
        SkuViewModel skuViewModel = this.a;
        SkuInstallmentItemInfo installmentInfo = null;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        long jJl1 = skuViewModel.jl1();
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel3 = null;
        }
        long jIl1 = skuViewModel3.il1();
        if (jJl1 > 0 && jIl1 > 0) {
            SkuViewModel skuViewModel4 = this.a;
            if (skuViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                skuViewModel2 = skuViewModel4;
            }
            skuViewModel2.pl1();
            return;
        }
        SkuViewModel skuViewModel5 = this.a;
        if (skuViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel5 = null;
        }
        SkuInfoVO value = skuViewModel5.a.getValue();
        if (value != null) {
            installmentInfo = value.getInstallmentInfo();
        }
        LLJJL(installmentInfo, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C348700Dez(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r11) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C348700Dez.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public final void LLJL(int i, boolean z) {
        LinearLayout linearLayout = this.b;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout = null;
        }
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            LinearLayout linearLayout2 = this.b;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                linearLayout2 = null;
            }
            View childAt = linearLayout2.getChildAt(i2);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            if (childAt instanceof C348670Dew) {
                ((C348670Dew) childAt).LIZJ(z, i2, i, this);
            }
        }
    }

    public final void LLJJL(SkuInstallmentItemInfo skuInstallmentItemInfo, boolean z) {
        SkuTermInfo termInfo;
        C348670Dew c348670Dew;
        if (skuInstallmentItemInfo != null && (termInfo = skuInstallmentItemInfo.getTermInfo()) != null) {
            List<SkuTermInfoItem> itemList = termInfo.getItemList();
            SkuViewModel skuViewModel = this.a;
            if (skuViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel = null;
            }
            if (Intrinsics.areEqual(skuViewModel.I, Boolean.TRUE)) {
                getQContext().getUiManager().setVisibility(InstallmentInfoOptimizeModule.class, 0);
                if (!TextUtils.isEmpty(termInfo.getTitle())) {
                    ((TextView) getQuery().find(R.id._2_z_res_0x7f0abe2f).view()).setText(termInfo.getTitle());
                }
                if (itemList == null) {
                    itemList = CollectionsKt__CollectionsKt.emptyList();
                }
                SkuViewModel skuViewModel2 = this.a;
                if (skuViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel2 = null;
                }
                int i = skuViewModel2.W;
                if (itemList.isEmpty()) {
                    LLJL(-1, false);
                } else {
                    int size = itemList.size();
                    LinearLayout linearLayout = this.b;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                        linearLayout = null;
                    }
                    if (size == linearLayout.getChildCount()) {
                        LinearLayout linearLayout2 = this.b;
                        if (linearLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("container");
                            linearLayout2 = null;
                        }
                        int childCount = linearLayout2.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            LinearLayout linearLayout3 = this.b;
                            if (linearLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("container");
                                linearLayout3 = null;
                            }
                            View childAt = linearLayout3.getChildAt(i2);
                            if ((childAt instanceof C348670Dew) && (c348670Dew = (C348670Dew) childAt) != null) {
                                SkuTermInfoItem skuTermInfoItem = itemList.get(i2);
                                SkuViewModel skuViewModel3 = this.a;
                                if (skuViewModel3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    skuViewModel3 = null;
                                }
                                List<Integer> list = skuViewModel3.f5290O;
                                SkuViewModel skuViewModel4 = this.a;
                                if (skuViewModel4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    skuViewModel4 = null;
                                }
                                c348670Dew.LIZ(skuTermInfoItem, i2, list, skuViewModel4);
                            }
                        }
                    } else {
                        for (SkuTermInfoItem skuTermInfoItem2 : itemList) {
                            LinearLayout linearLayout4 = this.b;
                            if (linearLayout4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("container");
                                linearLayout4 = null;
                            }
                            SkuViewModel skuViewModel5 = this.a;
                            if (skuViewModel5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                skuViewModel5 = null;
                            }
                            C348670Dew c348670Dew2 = new C348670Dew(skuViewModel5, getQContext().context());
                            int iIndexOf = itemList.indexOf(skuTermInfoItem2);
                            SkuViewModel skuViewModel6 = this.a;
                            if (skuViewModel6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                skuViewModel6 = null;
                            }
                            List<Integer> list2 = skuViewModel6.f5290O;
                            SkuViewModel skuViewModel7 = this.a;
                            if (skuViewModel7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                skuViewModel7 = null;
                            }
                            c348670Dew2.LIZ(skuTermInfoItem2, iIndexOf, list2, skuViewModel7);
                            linearLayout4.addView(c348670Dew2);
                        }
                    }
                    LLJL(i, z);
                }
                if (!this.c) {
                    this.c = true;
                    SkuViewModel skuViewModel8 = this.a;
                    if (skuViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        skuViewModel8 = null;
                    }
                    SkuViewModel.hl1(skuViewModel8, "show_fxh_button_sku", new Pair[0], null, null, null, 28);
                    return;
                }
                return;
            }
            getQContext().getUiManager().setVisibility(InstallmentInfoOptimizeModule.class, 8);
            return;
        }
        getQContext().getUiManager().setVisibility(InstallmentInfoOptimizeModule.class, 8);
    }
}
