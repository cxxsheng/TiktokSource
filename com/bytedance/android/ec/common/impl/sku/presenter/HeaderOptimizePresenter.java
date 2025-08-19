package com.bytedance.android.ec.common.impl.sku.presenter;

import X.C1886380z4z;
import X.C321390Cc2;
import Y.ACListenerS44S0100000_7;
import Y.AObjectS144S0100000_4;
import Y.AObjectS147S0100000_7;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.TouchDelegate;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.view.SkuBenefitLabelGroupOptimizeLayout;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.widget.PriceView;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.shopping.api.accessibility.AccessibilityDelegateCompatImpl;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class HeaderOptimizePresenter extends QFragmentPresenter {
    public SkuViewModel a;

    /* JADX WARN: Removed duplicated region for block: B:304:0x07e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLILLLLZIIL() {
        /*
            Method dump skipped, instructions count: 2073
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.presenter.HeaderOptimizePresenter.LLJLILLLLZIIL():void");
    }

    public final void LLJLLL() {
        boolean z;
        int screenWidth = UIUtils.getScreenWidth(getQContext().context());
        if (getQuery().find(R.id.psa).view().getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((TextView) getQuery().find(R.id._2_3_res_0x7f0abe33).view()).setMaxWidth(((((screenWidth - DimensUtilKt.getDp(56)) - DimensUtilKt.getDp(24)) - DimensUtilKt.getDp(8)) - LLJL(R.id.psa)) - DimensUtilKt.getDp(8));
        } else {
            ((TextView) getQuery().find(R.id._2_3_res_0x7f0abe33).view()).setMaxWidth(((screenWidth - DimensUtilKt.getDp(56)) - DimensUtilKt.getDp(24)) - DimensUtilKt.getDp(8));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0267 A[Catch: JSONException -> 0x02d3, TryCatch #2 {JSONException -> 0x02d3, blocks: (B:156:0x025b, B:158:0x0267, B:159:0x026b, B:161:0x0273, B:168:0x0281), top: B:228:0x025b }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0273 A[Catch: JSONException -> 0x02d3, TryCatch #2 {JSONException -> 0x02d3, blocks: (B:156:0x025b, B:158:0x0267, B:159:0x026b, B:161:0x0273, B:168:0x0281), top: B:228:0x025b }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0400  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LLJJL() {
        /*
            Method dump skipped, instructions count: 1029
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.presenter.HeaderOptimizePresenter.LLJJL():java.lang.String");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderOptimizePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final int LLJL(int i) {
        View view = getQuery().find(i).view();
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredWidth();
    }

    public final void LLJZ(int i) {
        ((TextView) getQuery().find(R.id.u_l_res_0x7f0a8b43).view()).setTextColor(i);
        ((TextView) getQuery().find(R.id.u_u_res_0x7f0a8b4c).view()).setTextColor(i);
        ((TextView) getQuery().find(R.id.u_p_res_0x7f0a8b47).view()).setTextColor(i);
    }

    public final void LLJLIL(int i) {
        GradientDrawable gradientDrawable;
        PriceView priceView = (PriceView) getQuery().find(R.id.u_k_res_0x7f0a8b42).view();
        priceView.setPriceTextColor(i);
        priceView.setExtraTextColor(i);
        priceView.setPrefixTextColor(i);
        AppCompatTextView appCompatTextView = (AppCompatTextView) getQuery().find(R.id.u_t_res_0x7f0a8b4b).view();
        Drawable background = appCompatTextView.getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setColor(i);
            appCompatTextView.setBackgroundDrawable(gradientDrawable);
        }
        ((PriceView) getQuery().find(R.id.u_n_res_0x7f0a8b45).view()).setPriceTextColor(i);
        ((PriceView) getQuery().find(R.id.u_m_res_0x7f0a8b44).view()).setPriceTextColor(i);
        ((TextView) getQuery().find(R.id._2_t_res_0x7f0abe29).view()).setTextColor(i);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (SkuViewModel) getQContext().vmOfFragment(SkuViewModel.class);
        View view = getQuery().find(R.id.w0c).view();
        if (view != null) {
            AccessibilityDelegateCompatImpl accessibilityDelegateCompatImpl = new AccessibilityDelegateCompatImpl(view, null, null, 6, null);
            accessibilityDelegateCompatImpl.b = "商品图片";
            ViewCompat.setAccessibilityDelegate(view, accessibilityDelegateCompatImpl);
        }
        ImageExtensionsKt.LJJIIZ((GenericDraweeView) getQuery().find(R.id.w0c).view(), new C1886380z4z("ec_sku", "ec_sku_product_image"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.w0c).view(), new ACListenerS44S0100000_7(this, 6));
        SkuViewModel skuViewModel = this.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        List<PromotionBenefitLabel> benefitLabels = skuViewModel.b.getBenefitLabels();
        if (benefitLabels != null && (!benefitLabels.isEmpty())) {
            SkuBenefitLabelGroupOptimizeLayout skuBenefitLabelGroupOptimizeLayout = (SkuBenefitLabelGroupOptimizeLayout) getQuery().find(R.id.pr8).view();
            skuBenefitLabelGroupOptimizeLayout.setVisibility(0);
            SkuViewModel viewModel = this.a;
            if (viewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                viewModel = null;
            }
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            skuBenefitLabelGroupOptimizeLayout.c = viewModel;
            ((ArrayList) skuBenefitLabelGroupOptimizeLayout.a).clear();
            ((ArrayList) skuBenefitLabelGroupOptimizeLayout.b).clear();
            for (Object obj : benefitLabels) {
                ((ArrayList) skuBenefitLabelGroupOptimizeLayout.a).add(obj);
                ((ArrayList) skuBenefitLabelGroupOptimizeLayout.b).add(obj);
            }
            skuBenefitLabelGroupOptimizeLayout.LIZ();
            if (ECExperiments.LJJIJLIJ() == 5) {
                getQuery().find(R.id.nji).view().setVisibility(0);
                C321390Cc2.LIZIZ(getQuery().find(R.id.e_k_res_0x7f0a2679).view(), null, null, new ALambdaS891S0100000_7(this, 24));
                final View view2 = getQuery().find(R.id.e_k_res_0x7f0a2679).view();
                final int dp = DimensUtilKt.getDp(14);
                final int dp2 = DimensUtilKt.getDp(14);
                Intrinsics.checkNotNullParameter(view2, "<this>");
                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0Lwh
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ int d = 0;
                    public final /* synthetic */ int e = 0;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Rect rect = new Rect();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view2, rect);
                        rect.top -= dp;
                        rect.bottom += dp2;
                        rect.left -= this.d;
                        rect.right += this.e;
                        TouchDelegate touchDelegate = new TouchDelegate(rect, view2);
                        if (View.class.isInstance(view2.getParent())) {
                            Object parent = view2.getParent();
                            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                            ((View) parent).setTouchDelegate(touchDelegate);
                        }
                    }
                });
                SkuViewModel skuViewModel3 = this.a;
                if (skuViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    skuViewModel3 = null;
                }
                SkuViewModel.hl1(skuViewModel3, "sku_panel_module_show", new Pair[]{TuplesKt.to("module_name", "discount_info")}, null, null, null, 28);
            } else {
                getQuery().find(R.id.nji).view().setVisibility(8);
            }
        }
        if (ECExperiments.LJJIJLIJ() != 4 && ECExperiments.LJJIJLIJ() != 5) {
            getQuery().find(R.id._2_3_res_0x7f0abe33).view().setVisibility(8);
        } else {
            getQuery().find(R.id._2_3_res_0x7f0abe33).view().setVisibility(0);
            LLJLLL();
        }
        SkuViewModel skuViewModel4 = this.a;
        if (skuViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel4 = null;
        }
        skuViewModel4.g.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 36));
        SkuViewModel skuViewModel5 = this.a;
        if (skuViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel5 = null;
        }
        skuViewModel5.e.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 39));
        SkuViewModel skuViewModel6 = this.a;
        if (skuViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel6 = null;
        }
        skuViewModel6.D.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS144S0100000_4(this, 5));
        SkuViewModel skuViewModel7 = this.a;
        if (skuViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel7 = null;
        }
        skuViewModel7.a.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 44));
        SkuViewModel skuViewModel8 = this.a;
        if (skuViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel8 = null;
        }
        skuViewModel8.v.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS144S0100000_4(this, 6));
        SkuViewModel skuViewModel9 = this.a;
        if (skuViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel2 = skuViewModel9;
        }
        skuViewModel2.V3.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 50));
    }
}
