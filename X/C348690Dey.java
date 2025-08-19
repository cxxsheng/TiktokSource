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
import com.bytedance.android.ec.common.impl.sku.module.InstallmentInfoModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348690Dey extends QFragmentPresenter {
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

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005f, code lost:
    
        if (r0.getDiscountInfo() != null) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLILLLLZIIL() {
        /*
            r7 = this;
            com.bytedance.android.ec.common.impl.sku.SkuViewModel r0 = r7.a
            java.lang.String r6 = "viewModel"
            r1 = 0
            if (r0 != 0) goto Lb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r1
        Lb:
            long r4 = r0.il1()
            com.bytedance.android.ec.common.impl.sku.SkuViewModel r0 = r7.a
            if (r0 != 0) goto L17
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r1
        L17:
            java.lang.String r0 = r0.A
            boolean r0 = com.bytedance.android.ec.core.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L6e
            r2 = 0
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto L6e
            com.bytedance.android.ec.common.impl.sku.SkuViewModel r0 = r7.a
            if (r0 != 0) goto L2d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r1
        L2d:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO> r0 = r0.a
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO r0 = (com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO) r0
            if (r0 == 0) goto L43
            com.bytedance.android.ec.common.impl.sku.model.SkuInstallmentItemInfo r0 = r0.getInstallmentInfo()
            if (r0 == 0) goto L43
            com.bytedance.android.ec.common.impl.sku.model.SkuTermInfo r0 = r0.getTermInfo()
            if (r0 != 0) goto L61
        L43:
            com.bytedance.android.ec.common.impl.sku.SkuViewModel r0 = r7.a
            if (r0 != 0) goto L4b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r1
        L4b:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO> r0 = r0.a
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO r0 = (com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO) r0
            if (r0 == 0) goto L6e
            com.bytedance.android.ec.common.impl.sku.model.SkuInstallmentItemInfo r0 = r0.getInstallmentInfo()
            if (r0 == 0) goto L6e
            com.bytedance.android.ec.common.impl.sku.model.SkuDiscountInfo r0 = r0.getDiscountInfo()
            if (r0 == 0) goto L6e
        L61:
            com.bytedance.android.ec.common.impl.sku.SkuViewModel r0 = r7.a
            if (r0 != 0) goto L6c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
        L68:
            r1.pl1()
            return
        L6c:
            r1 = r0
            goto L68
        L6e:
            com.bytedance.android.ec.common.impl.sku.SkuViewModel r0 = r7.a
            if (r0 != 0) goto L76
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r1
        L76:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO> r0 = r0.a
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO r0 = (com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO) r0
            if (r0 == 0) goto L84
            com.bytedance.android.ec.common.impl.sku.model.SkuInstallmentItemInfo r1 = r0.getInstallmentInfo()
        L84:
            r0 = 1
            r7.LLJJL(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C348690Dey.LLJLILLLLZIIL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C348690Dey(Fragment fragment) {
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
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C348690Dey.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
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
            if (childAt instanceof C348680Dex) {
                ((C348680Dex) childAt).LIZJ(z, i2, i, this);
            }
        }
    }

    public final void LLJJL(SkuInstallmentItemInfo skuInstallmentItemInfo, boolean z) {
        SkuTermInfo termInfo;
        C348680Dex c348680Dex;
        if (skuInstallmentItemInfo != null && (termInfo = skuInstallmentItemInfo.getTermInfo()) != null) {
            List<SkuTermInfoItem> itemList = termInfo.getItemList();
            SkuViewModel skuViewModel = this.a;
            if (skuViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel = null;
            }
            if (Intrinsics.areEqual(skuViewModel.I, Boolean.TRUE)) {
                getQContext().getUiManager().setVisibility(InstallmentInfoModule.class, 0);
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
                            if ((childAt instanceof C348680Dex) && (c348680Dex = (C348680Dex) childAt) != null) {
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
                                c348680Dex.LIZ(skuTermInfoItem, i2, list, skuViewModel4);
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
                            C348680Dex c348680Dex2 = new C348680Dex(skuViewModel5, getQContext().context());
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
                            c348680Dex2.LIZ(skuTermInfoItem2, iIndexOf, list2, skuViewModel7);
                            linearLayout4.addView(c348680Dex2);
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
            getQContext().getUiManager().setVisibility(InstallmentInfoModule.class, 8);
            return;
        }
        getQContext().getUiManager().setVisibility(InstallmentInfoModule.class, 8);
    }
}
