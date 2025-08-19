package X;

import Y.AObjectS147S0100000_7;
import android.content.Context;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.model.ProductPriceInfo;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Deb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348460Deb extends QFragmentPresenter {
    public SkuViewModel a;
    public LinearLayout b;
    public C348470Dec c;
    public String d;

    public final void LLJJL() {
        this.b = (LinearLayout) getQuery().find(R.id.pr9).view();
        Context context = getQContext().context();
        SkuViewModel skuViewModel = this.a;
        C348470Dec c348470Dec = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        C348470Dec c348470Dec2 = new C348470Dec(context, skuViewModel.P4);
        this.c = c348470Dec2;
        c348470Dec2.setSpecGroupLogEventLogger(new InterfaceC349280Dfv() { // from class: X.0Deq
            @Override // X.InterfaceC349280Dfv
            public final void LIZIZ() {
                String str;
                SkuViewModel skuViewModel2 = this.LIZ.a;
                SkuViewModel skuViewModel3 = null;
                if (skuViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel2 = null;
                }
                C348150De6 c348150De6Ql1 = skuViewModel2.ql1();
                SkuViewModel skuViewModel4 = this.LIZ.a;
                if (skuViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel4 = null;
                }
                Pair[] pairArr = new Pair[4];
                SkuViewModel skuViewModel5 = this.LIZ.a;
                if (skuViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    skuViewModel3 = skuViewModel5;
                }
                if (skuViewModel3.b.isFromAnchorV3()) {
                    str = "product_detail";
                } else {
                    str = "live_room_sku";
                }
                pairArr[0] = TuplesKt.to("page_name", str);
                pairArr[1] = TuplesKt.to("is_product_recommand", String.valueOf(c348150De6Ql1.LIZIZ));
                pairArr[2] = TuplesKt.to("is_user_input", String.valueOf(c348150De6Ql1.LIZJ));
                pairArr[3] = TuplesKt.to("is_size_recommand", String.valueOf(c348150De6Ql1.LIZLLL));
                SkuViewModel.hl1(skuViewModel4, "pd_size_chart_tab_click", pairArr, null, null, null, 28);
            }

            @Override // X.InterfaceC349280Dfv
            public final void LIZ(int i) {
                Object obj;
                String str;
                SkuViewModel skuViewModel2 = this.LIZ.a;
                SkuViewModel skuViewModel3 = null;
                if (skuViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel2 = null;
                }
                boolean zYl1 = skuViewModel2.yl1();
                String str2 = ProfileManager.VERSION;
                if (!zYl1) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                SkuViewModel skuViewModel4 = this.LIZ.a;
                if (skuViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel4 = null;
                }
                SkuInfoVO value = skuViewModel4.a.getValue();
                if (value == null || value.getSkuBanner() == null) {
                    str2 = "0";
                }
                SkuViewModel skuViewModel5 = this.LIZ.a;
                if (skuViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel5 = null;
                }
                Pair[] pairArr = new Pair[5];
                SkuViewModel skuViewModel6 = this.LIZ.a;
                if (skuViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel6 = null;
                }
                pairArr[0] = TuplesKt.to("previous_page", skuViewModel6.getPreviousPage());
                pairArr[1] = TuplesKt.to("is_exist_size_tab", obj);
                SkuViewModel skuViewModel7 = this.LIZ.a;
                if (skuViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel7 = null;
                }
                pairArr[2] = TuplesKt.to("source_3d", skuViewModel7.b.getEventParams().get("source_3d"));
                pairArr[3] = TuplesKt.to("with_comment", str2);
                SkuViewModel skuViewModel8 = this.LIZ.a;
                if (skuViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    skuViewModel3 = skuViewModel8;
                }
                if (skuViewModel3.xl1(i)) {
                    str = "true";
                } else {
                    str = "false";
                }
                pairArr[4] = TuplesKt.to("with_presell_sku", str);
                SkuViewModel.hl1(skuViewModel5, "params_sku_click", pairArr, null, null, null, 28);
            }
        });
        C348470Dec c348470Dec3 = this.c;
        if (c348470Dec3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
            c348470Dec3 = null;
        }
        c348470Dec3.setCheckedChangeListener(new InterfaceC349260Dft() { // from class: X.0Des
            @Override // X.InterfaceC349260Dft
            public final void LIZ(String[] checkIdArray) {
                boolean z;
                long jLongValue;
                Intrinsics.checkNotNullParameter(checkIdArray, "checkIdArray");
                this.LIZ.LLJL();
                SkuViewModel skuViewModel2 = this.LIZ.a;
                SkuViewModel skuViewModel3 = null;
                if (skuViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel2 = null;
                }
                SkuRestoreState skuRestoreState = skuViewModel2.p1;
                if (skuRestoreState != null) {
                    skuRestoreState.setSelectSkuKeys(checkIdArray);
                }
                SkuViewModel skuViewModel4 = this.LIZ.a;
                if (skuViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel4 = null;
                }
                skuViewModel4.Al1();
                SkuViewModel skuViewModel5 = this.LIZ.a;
                if (skuViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel5 = null;
                }
                Function1<? super SkuProductDetailInfo, Unit> function1 = skuViewModel5.L1;
                if (function1 != null) {
                    C348470Dec c348470Dec4 = this.LIZ.c;
                    if (c348470Dec4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                        c348470Dec4 = null;
                    }
                    String checkSkuImageUrl = c348470Dec4.getCheckSkuImageUrl();
                    C348470Dec c348470Dec5 = this.LIZ.c;
                    if (c348470Dec5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                        c348470Dec5 = null;
                    }
                    Long checkSkuPrice = c348470Dec5.getCheckSkuPrice();
                    C348470Dec c348470Dec6 = this.LIZ.c;
                    if (c348470Dec6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                        c348470Dec6 = null;
                    }
                    Long checkSkuOriginPrice = c348470Dec6.getCheckSkuOriginPrice();
                    C348470Dec c348470Dec7 = this.LIZ.c;
                    if (c348470Dec7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                        c348470Dec7 = null;
                    }
                    Long checkSkuDiscountPrice = c348470Dec7.getCheckSkuDiscountPrice();
                    if (checkSkuDiscountPrice != null) {
                        jLongValue = checkSkuDiscountPrice.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Long lValueOf = Long.valueOf(jLongValue);
                    C348470Dec c348470Dec8 = this.LIZ.c;
                    if (c348470Dec8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                        c348470Dec8 = null;
                    }
                    String checkSkuDiscountPriceText = c348470Dec8.getCheckSkuDiscountPriceText();
                    if (checkSkuDiscountPriceText == null) {
                        checkSkuDiscountPriceText = "";
                    }
                    ProductPriceInfo productPriceInfo = new ProductPriceInfo(checkSkuPrice, checkSkuOriginPrice, new PromotionDiscountPrice(lValueOf, null, checkSkuDiscountPriceText, ""), null, null, 24, null);
                    C348470Dec c348470Dec9 = this.LIZ.c;
                    if (c348470Dec9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
                        c348470Dec9 = null;
                    }
                    Object selectEPInfo = c348470Dec9.getSelectEPInfo();
                    String str = this.LIZ.d;
                    Object[] objArrCopyOf = Arrays.copyOf(checkIdArray, checkIdArray.length);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    function1.invoke(new SkuProductDetailInfo(checkSkuImageUrl, productPriceInfo, selectEPInfo, str, false, (String[]) objArrCopyOf, false, 64, null));
                }
                SkuViewModel skuViewModel6 = this.LIZ.a;
                if (skuViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel6 = null;
                }
                SkuViewModel skuViewModel7 = this.LIZ.a;
                if (skuViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    skuViewModel3 = skuViewModel7;
                }
                Long value = skuViewModel3.g.getValue();
                if (value != null && value.longValue() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                skuViewModel6.P1 = z;
            }
        });
        LinearLayout linearLayout = this.b;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("skuBox");
            linearLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        LinearLayout linearLayout2 = this.b;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("skuBox");
            linearLayout2 = null;
        }
        C348470Dec c348470Dec4 = this.c;
        if (c348470Dec4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("specItemGroupLayout");
        } else {
            c348470Dec = c348470Dec4;
        }
        linearLayout2.addView(c348470Dec);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJL() {
        /*
            Method dump skipped, instructions count: 1955
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C348460Deb.LLJL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C348460Deb(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (SkuViewModel) getQContext().vmOfFragment(SkuViewModel.class);
        LLJJL();
        SkuViewModel skuViewModel = this.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        skuViewModel.a.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 10));
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel3 = null;
        }
        skuViewModel3.q.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 12));
        SkuViewModel skuViewModel4 = this.a;
        if (skuViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel2 = skuViewModel4;
        }
        skuViewModel2.g1.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 15));
    }
}
