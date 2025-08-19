package com.bytedance.android.ec.common.impl.sku.presenter;

import O.O;
import X.C1886380z4z;
import X.C347150DcU;
import Y.ACListenerS44S0100000_7;
import Y.AObjectS142S0100000_2;
import Y.AObjectS147S0100000_7;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuDiscountDescText;
import com.bytedance.android.ec.common.impl.sku.model.SkuHighlightItem;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SkuItemInfoVO;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.widget.PriceView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.api.accessibility.AccessibilityDelegateCompatImpl;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class HeaderPresenter extends QFragmentPresenter {
    public SkuViewModel a;
    public boolean b;
    public boolean c;
    public String d;

    /* JADX WARN: Removed duplicated region for block: B:167:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x039a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LLJJL() {
        /*
            Method dump skipped, instructions count: 927
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter.LLJJL():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJZIJLIL() {
        /*
            Method dump skipped, instructions count: 1028
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter.LLJZIJLIL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = "";
    }

    public final int LLJL(int i) {
        View view = getQuery().find(i).view();
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredWidth();
    }

    public static SpannableStringBuilder LLJZ(SkuDiscountDescText skuDiscountDescText) {
        if (skuDiscountDescText != null && skuDiscountDescText.getText() != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(skuDiscountDescText.getText());
            List<SkuHighlightItem> highlightItems = skuDiscountDescText.getHighlightItems();
            if (highlightItems != null) {
                for (SkuHighlightItem skuHighlightItem : highlightItems) {
                    Integer startIndex = skuHighlightItem.getStartIndex();
                    Integer endIndex = skuHighlightItem.getEndIndex();
                    if (startIndex != null && endIndex != null) {
                        int iIntValue = endIndex.intValue();
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55")), startIndex.intValue(), iIntValue, 17);
                    }
                }
            }
            return spannableStringBuilder;
        }
        return new SpannableStringBuilder("");
    }

    public final void LLJLLL(String str) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Integer campaignSubType;
        String atmosphereHeader;
        long depositPrice;
        int i;
        LinearLayout.LayoutParams layoutParams;
        Map<String, SkuItemInfoVO> skuList;
        SkuItemInfoVO skuItemInfoVO;
        SkuViewModel skuViewModel = this.a;
        ECUrlModel activityIcon = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuInfoVO value = skuViewModel.a.getValue();
        if (value != null && (skuList = value.getSkuList()) != null && (skuItemInfoVO = skuList.get(str)) != null) {
            boolValueOf = Boolean.valueOf(skuItemInfoVO.isSecKill());
            boolValueOf2 = Boolean.valueOf(skuItemInfoVO.isDepositPresale());
            activityIcon = skuItemInfoVO.getActivityIcon();
            campaignSubType = skuItemInfoVO.getCampaignSubType();
            atmosphereHeader = skuItemInfoVO.getAtmosphereHeader();
            depositPrice = skuItemInfoVO.getDepositPrice();
        } else {
            SkuViewModel skuViewModel2 = this.a;
            if (skuViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel2 = null;
            }
            SkuInfoVO value2 = skuViewModel2.a.getValue();
            boolValueOf = Boolean.valueOf(this.b);
            boolValueOf2 = Boolean.valueOf(this.c);
            if (value2 != null) {
                activityIcon = value2.getActivityIcon();
                campaignSubType = value2.getCampaignSubType();
                atmosphereHeader = value2.getAtmosphereHeader();
                depositPrice = value2.getDepositPrice();
            } else {
                campaignSubType = null;
                atmosphereHeader = null;
                depositPrice = 0;
            }
        }
        View view = getQuery().find(R.id.psh).view();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolValueOf, bool) && activityIcon == null) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (Intrinsics.areEqual(boolValueOf, bool) && (campaignSubType == null || campaignSubType.intValue() == 0)) {
            getQuery().find(R.id.xjq).visibility(0);
            Query queryFind = getQuery().find(R.id.xjr);
            queryFind.text(R.string.__res_0x7f118331);
            queryFind.visibility(0);
        } else {
            getQuery().find(R.id.xjq).visibility(8);
            if (atmosphereHeader != null && (!StringsKt__StringsKt.isBlank(atmosphereHeader))) {
                getQuery().find(R.id.psh).visibility(0);
                Query queryFind2 = getQuery().find(R.id.xjr);
                queryFind2.text(atmosphereHeader);
                queryFind2.visibility(0);
            } else {
                getQuery().find(R.id.psh).visibility(8);
                getQuery().find(R.id.xjr).visibility(8);
            }
        }
        GenericDraweeView genericDraweeView = (GenericDraweeView) getQuery().find(R.id.yii).view();
        if (activityIcon != null) {
            genericDraweeView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams2 = genericDraweeView.getLayoutParams();
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.width = DimensUtilKt.getDp(Integer.valueOf(activityIcon.getWidth()));
                layoutParams.height = DimensUtilKt.getDp(Integer.valueOf(activityIcon.getHeight()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(genericDraweeView, layoutParams);
            }
            ECFrescoHelper.bindImage(genericDraweeView, activityIcon);
        } else {
            genericDraweeView.setVisibility(8);
        }
        if (Intrinsics.areEqual(boolValueOf2, bool)) {
            TextView textView = (TextView) getQuery().find(R.id._2_o_res_0x7f0abe24).view();
            textView.setVisibility(0);
            String strLIZIZ = C347150DcU.LIZIZ(depositPrice);
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            textView.setText(ResUtilKt.format(R.string.__res_0x7f1182e1, CollectionsKt__CollectionsJVMKt.listOf(strLIZIZ)));
            return;
        }
        getQuery().find(R.id._2_o_res_0x7f0abe24).view().setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ConstraintLayout.LayoutParams layoutParams;
        this.a = (SkuViewModel) getQContext().vmOfFragment(SkuViewModel.class);
        SkuViewModel skuViewModel = null;
        if (ECAppInfoService.INSTANCE.fontLargeScale()) {
            ViewGroup.LayoutParams layoutParams2 = getQuery().find(R.id.w0b).view().getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.bottomToBottom = -1;
            }
        }
        View view = getQuery().find(R.id.w0c).view();
        if (view != null) {
            AccessibilityDelegateCompatImpl accessibilityDelegateCompatImpl = new AccessibilityDelegateCompatImpl(view, null, null, 6, null);
            accessibilityDelegateCompatImpl.b = "商品图片";
            ViewCompat.setAccessibilityDelegate(view, accessibilityDelegateCompatImpl);
        }
        ImageExtensionsKt.LJJIIZ((GenericDraweeView) getQuery().find(R.id.w0c).view(), new C1886380z4z("ec_sku", "ec_sku_product_image"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.w0c).view(), new ACListenerS44S0100000_7(this, 5));
        SkuViewModel skuViewModel2 = this.a;
        if (skuViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel2 = null;
        }
        skuViewModel2.g.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 55));
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel3 = null;
        }
        skuViewModel3.U.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 58));
        SkuViewModel skuViewModel4 = this.a;
        if (skuViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel4 = null;
        }
        skuViewModel4.T.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 62));
        SkuViewModel skuViewModel5 = this.a;
        if (skuViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel5 = null;
        }
        skuViewModel5.f.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 64));
        SkuViewModel skuViewModel6 = this.a;
        if (skuViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel6 = null;
        }
        skuViewModel6.e.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 66));
        SkuViewModel skuViewModel7 = this.a;
        if (skuViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel7 = null;
        }
        skuViewModel7.q.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 69));
        SkuViewModel skuViewModel8 = this.a;
        if (skuViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel8 = null;
        }
        skuViewModel8.D.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS142S0100000_2(this, 0));
        SkuViewModel skuViewModel9 = this.a;
        if (skuViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel9 = null;
        }
        skuViewModel9.J4.observe(getQContext().lifecycleOwner(), new AObjectS147S0100000_7(this, 76));
        SkuViewModel skuViewModel10 = this.a;
        if (skuViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel = skuViewModel10;
        }
        skuViewModel.a.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 14));
    }

    public static boolean LLJLILLLLZIIL(long j, long j2, String str) {
        if (1 <= j && j < j2 && str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public final void LLL(int i, long j, Long l) {
        PriceView priceView = (PriceView) getQuery().find(R.id.u_q_res_0x7f0a8b48).view();
        if (l != null && l.longValue() != j && i == 0) {
            priceView.setExtraText(PluginResourcesKt.string(getQContext().context(), R.string.__res_0x7f118367));
        } else {
            priceView.setExtraText(null);
        }
        priceView.setPriceText(C347150DcU.LIZIZ(j));
        if (i == 1 && l != null && l.longValue() > j) {
            priceView.setMaxPriceText(C347150DcU.LIZIZ(l.longValue()));
        } else {
            priceView.setMaxPriceText(null);
        }
    }

    public final void LLJLIL(long j, String str, boolean z) {
        String strString;
        SkuViewModel skuViewModel = this.a;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuInfoVO value = skuViewModel.a.getValue();
        if (value == null) {
            return;
        }
        getQuery().find(R.id.oa__res_0x7f0a5ff2).view().setVisibility(0);
        getQuery().find(R.id.u_o_res_0x7f0a8b46).view().setVisibility(8);
        ((TextView) getQuery().find(R.id._2_q_res_0x7f0abe26).view()).setText(str);
        String strLIZIZ = C347150DcU.LIZIZ(j);
        if (!z && value.getMaxPrice() != value.getMinPrice() && value.getShowPriceStyle() != 1) {
            strString = PluginResourcesKt.string(getQContext().context(), R.string.__res_0x7f118367);
        } else {
            strString = "";
        }
        PriceView priceView = (PriceView) getQuery().find(R.id._2_p_res_0x7f0abe25).view();
        priceView.setPriceText(strLIZIZ);
        priceView.setExtraText(strString);
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            String strString2 = PluginResourcesKt.string(getQContext().context(), R.string.__res_0x7f118276);
            View view = getQuery().find(R.id.oa__res_0x7f0a5ff2).view();
            view.setContentDescription(O.C(str, strLIZIZ, strString2, strString));
            view.setFocusable(true);
            getQuery().find(R.id._2_q_res_0x7f0abe26).view().setImportantForAccessibility(2);
            getQuery().find(R.id._2_p_res_0x7f0abe25).view().setImportantForAccessibility(2);
            return;
        }
        getQuery().find(R.id.oa__res_0x7f0a5ff2).view().setContentDescription(null);
    }
}
