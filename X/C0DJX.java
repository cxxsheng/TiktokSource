package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.ec.core.widget.AutoResizePriceContainer;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.response.anchorv3.CommonGirdleStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionSubsidizedActivity;
import com.bytedance.android.ec.model.response.anchorv3.SpecDetail;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.activities.view.ActivityBarBackgroundLayout;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.widget.PriceView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0DJX, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DJX extends C0DJW implements InterfaceC339800DDr {
    public Map<Integer, View> e;
    public UICountDown f;
    public PromotionProductStruct g;
    public View h;

    @Override // X.C0DJW
    public int getLayout() {
        return R.layout.__res_0x7f0d0d65;
    }

    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    @Override // X.C0DJW, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final String getAppointDate() {
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str = new SimpleDateFormat(companion.getString(context, R.string.__res_0x7f11172b, new Object[0]), Locale.getDefault()).format(Long.valueOf(getMEndTime() * 1000));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String getPreSaleDate() {
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str = new SimpleDateFormat(companion.getString(context, R.string.__res_0x7f11186f, new Object[0]), Locale.getDefault()).format(Long.valueOf(getMEndTime() * 1000));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String getSecKillDate() {
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str = new SimpleDateFormat(companion.getString(context, R.string.__res_0x7f1118b3, new Object[0]), Locale.getDefault()).format(Long.valueOf(getMEndTime() * 1000));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DJX(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new LinkedHashMap();
    }

    public final View LJFF(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.e.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C0DJW, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.v.ActivityBarShopLayout", "com_bytedance_android_shopping_inflow_view_ActivityBarShopLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setTagText(String str) {
        if (str != null) {
            ((TextView) LJFF(R.id.wsd)).setText(str);
            TextView textView = (TextView) LJFF(R.id.wsd);
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(companion.getColor(context, R.color.__res_0x7f060864));
            LJFF(R.id.pb_).setBackgroundResource(R.color.transparent);
            LJFF(R.id.pb_).setPadding(0, 0, 0, 0);
            ((ImageView) LJFF(R.id.miw)).setVisibility(8);
            LJFF(R.id.pb_).setVisibility(0);
            return;
        }
        LJFF(R.id.pb_).setVisibility(8);
    }

    public final void LJII(ActivityVO activityVO) {
        PromotionProductBaseStruct baseInfo;
        int sales = activityVO.getSales();
        if (activityVO.getActivityType() == 3) {
            sales = activityVO.getStickSales();
        }
        TextView textView = (TextView) LJFF(R.id.ak2);
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strLIZ = C345000DXr.LIZ(sales);
        int i = 0;
        textView.setText(companion.getString(context, R.string.__res_0x7f118300, strLIZ));
        View viewLJFF = LJFF(R.id.ak2);
        PromotionProductStruct promotionProductStruct = this.g;
        if (promotionProductStruct != null && (baseInfo = promotionProductStruct.getBaseInfo()) != null && Intrinsics.areEqual(baseInfo.getHideSales(), Boolean.TRUE)) {
            i = 8;
        }
        viewLJFF.setVisibility(i);
    }

    public final void setSpecPrice(SpecDetail specDetail) {
        Long effectivePrice;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        boolean z;
        if (specDetail != null && (effectivePrice = specDetail.getEffectivePrice()) != null && effectivePrice.longValue() > 0) {
            Long effectivePrice2 = specDetail.getEffectivePrice();
            if (effectivePrice2 != null) {
                jLongValue = effectivePrice2.longValue();
            } else {
                jLongValue = 0;
            }
            Long marketPrice = specDetail.getMarketPrice();
            if (marketPrice != null) {
                jLongValue2 = marketPrice.longValue();
            } else {
                jLongValue2 = 0;
            }
            Long discountPrice = specDetail.getDiscountPrice();
            if (discountPrice != null) {
                jLongValue3 = discountPrice.longValue();
            } else {
                jLongValue3 = 0;
            }
            LJFF(R.id._0c0_res_0x7f0aabdb).setVisibility(0);
            ((PriceView) LJFF(R.id._0c0_res_0x7f0aabdb)).setPriceText(C347140DcT.LJ(jLongValue));
            ((PriceView) LJFF(R.id._0c0_res_0x7f0aabdb)).setExtraText(null);
            View viewLJFF = LJFF(R.id.e1o);
            if (viewLJFF != null) {
                TimonTransmit.android_view_View_post(viewLJFF, new Runnable() { // from class: X.0DJv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context;
                        View viewLJFF2 = this.a.LJFF(R.id._0c0_res_0x7f0aabdb);
                        if (viewLJFF2 != null) {
                            context = viewLJFF2.getContext();
                        } else {
                            context = null;
                        }
                        float screenWidth = ((UIUtils.getScreenWidth(context) - this.a.LJFF(R.id.pq7).getMeasuredWidth()) - this.a.LJFF(R.id._2zl_res_0x7f0abc14).getMeasuredWidth()) - UIUtils.dip2Px(this.a.LJFF(R.id._0c0_res_0x7f0aabdb).getContext(), 40.0f);
                        AutoResizePriceContainer autoResizePriceContainer = (AutoResizePriceContainer) this.a.LJFF(R.id.e1o);
                        if (autoResizePriceContainer != null) {
                            autoResizePriceContainer.setIsMeasureChildFullWidth(true);
                        }
                        AutoResizePriceContainer autoResizePriceContainer2 = (AutoResizePriceContainer) this.a.LJFF(R.id.e1o);
                        if (autoResizePriceContainer2 != null) {
                            autoResizePriceContainer2.setMaxWidth((int) screenWidth);
                        }
                    }
                });
            }
            View viewLJFF2 = LJFF(R.id.ezi);
            if (viewLJFF2 != null && viewLJFF2.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (jLongValue3 > 0) {
                    PriceView priceView = (PriceView) LJFF(R.id._15t_res_0x7f0ab6c0);
                    if (priceView != null) {
                        priceView.setPriceText(C347140DcT.LJ(jLongValue3));
                    }
                    PriceView priceView2 = (PriceView) LJFF(R.id._15t_res_0x7f0ab6c0);
                    if (priceView2 != null) {
                        priceView2.setExtraText(null);
                    }
                } else {
                    View viewLJFF3 = LJFF(R.id.ezi);
                    if (viewLJFF3 != null) {
                        viewLJFF3.setVisibility(8);
                    }
                }
            }
            View viewLJFF4 = LJFF(R.id.r___res_0x7f0a78fa);
            if (viewLJFF4 != null && viewLJFF4.getVisibility() == 0) {
                if (jLongValue2 > 0) {
                    PriceView priceView3 = (PriceView) LJFF(R.id.r___res_0x7f0a78fa);
                    if (priceView3 != null) {
                        priceView3.setPriceText(C347140DcT.LJ(jLongValue2));
                    }
                    PriceView priceView4 = (PriceView) LJFF(R.id.r___res_0x7f0a78fa);
                    if (priceView4 != null) {
                        priceView4.setExtraText(null);
                        return;
                    }
                    return;
                }
                View viewLJFF5 = LJFF(R.id.r___res_0x7f0a78fa);
                if (viewLJFF5 == null) {
                    return;
                }
                viewLJFF5.setVisibility(8);
            }
        }
    }

    private final void setCommonGirdleLayout(ActivityVO activityVO) {
        long jLongValue;
        Long endTime;
        Long serverTime;
        String headerText;
        ECUrlModel rightBackground;
        RelativeLayout.LayoutParams layoutParams;
        ECUrlModel background;
        Long serverTime2;
        if (activityVO.getCommonGirdleStruct() == null) {
            return;
        }
        CommonGirdleStruct commonGirdleStruct = activityVO.getCommonGirdleStruct();
        long jLongValue2 = 0;
        if (commonGirdleStruct != null && (serverTime2 = commonGirdleStruct.getServerTime()) != null) {
            jLongValue = serverTime2.longValue();
        } else {
            jLongValue = 0;
        }
        LIZJ(jLongValue, activityVO.getEndTime());
        CommonGirdleStruct commonGirdleStruct2 = activityVO.getCommonGirdleStruct();
        if (commonGirdleStruct2 != null && (background = commonGirdleStruct2.getBackground()) != null) {
            ((ImageView) LJFF(R.id.ap__res_0x7f0a0922)).setVisibility(0);
            ECFrescoHelper.bindImage((GenericDraweeView) LJFF(R.id.ap__res_0x7f0a0922), background);
        } else {
            ((ImageView) LJFF(R.id.ap__res_0x7f0a0922)).setVisibility(8);
        }
        CommonGirdleStruct commonGirdleStruct3 = activityVO.getCommonGirdleStruct();
        String effectivePriceDesc = null;
        if (commonGirdleStruct3 != null && (rightBackground = commonGirdleStruct3.getRightBackground()) != null) {
            ((ImageView) LJFF(R.id.apy)).setVisibility(0);
            View viewLJFF = LJFF(R.id.apy);
            ViewGroup.LayoutParams layoutParams2 = LJFF(R.id.apy).getLayoutParams();
            if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.width = C357840Dtj.LIZIZ(Integer.valueOf(rightBackground.getWidth()));
                layoutParams.height = C357840Dtj.LIZIZ(Integer.valueOf(rightBackground.getHeight()));
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJFF, layoutParams);
            ECFrescoHelper.bindImage((GenericDraweeView) LJFF(R.id.apy), rightBackground);
        } else {
            ((ImageView) LJFF(R.id.apy)).setVisibility(8);
        }
        CommonGirdleStruct commonGirdleStruct4 = activityVO.getCommonGirdleStruct();
        if (commonGirdleStruct4 != null && (headerText = commonGirdleStruct4.getHeaderText()) != null) {
            setTagText(headerText);
        } else {
            CommonGirdleStruct commonGirdleStruct5 = activityVO.getCommonGirdleStruct();
            if (commonGirdleStruct5 != null) {
                effectivePriceDesc = commonGirdleStruct5.getEffectivePriceDesc();
            }
            setTagText(effectivePriceDesc);
        }
        CommonGirdleStruct commonGirdleStruct6 = activityVO.getCommonGirdleStruct();
        if (commonGirdleStruct6 != null && (endTime = commonGirdleStruct6.getEndTime()) != null) {
            long jLongValue3 = endTime.longValue();
            CommonGirdleStruct commonGirdleStruct7 = activityVO.getCommonGirdleStruct();
            if (commonGirdleStruct7 != null && (serverTime = commonGirdleStruct7.getServerTime()) != null) {
                jLongValue2 = serverTime.longValue();
            }
            if (jLongValue3 > jLongValue2) {
                LJFF(R.id.pq7).setVisibility(0);
                return;
            } else {
                LJFF(R.id.pq7).setVisibility(8);
                return;
            }
        }
        LJFF(R.id.pq7).setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setIPActivity(com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO r15) {
        /*
            Method dump skipped, instructions count: 799
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DJX.setIPActivity(com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO):void");
    }

    private final void setSubsidizedActivity(ActivityVO activityVO) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        TextView textView2;
        com.bytedance.android.ec.core.widget.PriceView priceView;
        long jLongValue;
        ConstraintLayout.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        GenericDraweeView genericDraweeView;
        ViewGroup.LayoutParams layoutParams3;
        GenericDraweeView genericDraweeView2;
        GenericDraweeView genericDraweeView3;
        ECUrlModel logoBackground;
        View viewInflate;
        FrameLayout.LayoutParams layoutParams4;
        PromotionSubsidizedActivity subsidizedActivity = activityVO.getSubsidizedActivity();
        if (subsidizedActivity != null) {
            ViewGroup.LayoutParams layoutParams5 = LJFF(R.id.r6y).getLayoutParams();
            TextView textView3 = null;
            if ((layoutParams5 instanceof FrameLayout.LayoutParams) && (layoutParams4 = (FrameLayout.LayoutParams) layoutParams5) != null) {
                layoutParams4.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJFF(R.id.r6y), layoutParams4);
            }
            LJFF(R.id.pq7).setVisibility(8);
            LJFF(R.id.pb_).setVisibility(8);
            LJFF(R.id.ak2).setVisibility(8);
            LJFF(R.id.e1o).setVisibility(8);
            View view = this.h;
            if (view == null) {
                ViewStub viewStub = (ViewStub) LJFF(R.id.gw9);
                if (viewStub != null) {
                    viewInflate = viewStub.inflate();
                } else {
                    viewInflate = null;
                }
                this.h = viewInflate;
            } else {
                view.setVisibility(0);
            }
            View view2 = this.h;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ap7);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            View view3 = this.h;
            if (view3 != null) {
                textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ap4);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
                ResourceHelper.Companion companion = ResourceHelper.Companion;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView3.setText(companion.getString(context, R.string.__res_0x7f118300, C345000DXr.LIZ(activityVO.getSales())));
            }
            View view4 = this.h;
            if (view4 != null && (genericDraweeView3 = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.aqp)) != null && (logoBackground = subsidizedActivity.getLogoBackground()) != null) {
                ViewGroup.LayoutParams layoutParams6 = genericDraweeView3.getLayoutParams();
                if (layoutParams6 != null) {
                    layoutParams6.width = C357840Dtj.LIZIZ(Integer.valueOf(logoBackground.getWidth()));
                    layoutParams6.height = C357840Dtj.LIZIZ(Integer.valueOf(logoBackground.getHeight()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(genericDraweeView3, layoutParams6);
                }
                ECFrescoHelper.bindImage(genericDraweeView3, logoBackground);
            }
            View view5 = this.h;
            if (view5 != null && (genericDraweeView2 = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ap8)) != null) {
                ECFrescoHelper.bindImage(genericDraweeView2, subsidizedActivity.getBeltBackground());
            }
            View view6 = this.h;
            if (view6 != null && (genericDraweeView = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.ap6)) != null) {
                ECUrlModel sellPriceIcon = subsidizedActivity.getSellPriceIcon();
                if (sellPriceIcon != null && (layoutParams3 = genericDraweeView.getLayoutParams()) != null) {
                    layoutParams3.width = C357840Dtj.LIZIZ(Integer.valueOf(sellPriceIcon.getWidth()));
                    layoutParams3.height = C357840Dtj.LIZIZ(Integer.valueOf(sellPriceIcon.getHeight()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(genericDraweeView, layoutParams3);
                }
                ECFrescoHelper.bindImage(genericDraweeView, subsidizedActivity.getSellPriceIcon());
            }
            View view7 = this.h;
            if (view7 != null && (priceView = (com.bytedance.android.ec.core.widget.PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.ap5)) != null) {
                Long sellPrice = subsidizedActivity.getSellPrice();
                if (sellPrice != null) {
                    jLongValue = sellPrice.longValue();
                } else {
                    jLongValue = 0;
                }
                priceView.setPriceText(C347140DcT.LJ(jLongValue));
                if (subsidizedActivity.getSellPrice() != null && subsidizedActivity.getMaxSellPrice() != null && !Intrinsics.areEqual(subsidizedActivity.getMaxSellPrice(), subsidizedActivity.getSellPrice())) {
                    priceView.setExtraText(getResources().getString(R.string.__res_0x7f11193c));
                }
                ECUrlModel logoBackground2 = subsidizedActivity.getLogoBackground();
                if (logoBackground2 != null) {
                    int width = logoBackground2.getWidth();
                    Long sellPrice2 = subsidizedActivity.getSellPrice();
                    if (sellPrice2 != null) {
                        if (sellPrice2.longValue() / 100 > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                            ViewGroup.LayoutParams layoutParams7 = priceView.getLayoutParams();
                            if ((layoutParams7 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams7) != null) {
                                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = 0;
                                layoutParams2.startToStart = 0;
                                layoutParams2.endToEnd = 0;
                            }
                        } else {
                            ViewGroup.LayoutParams layoutParams8 = priceView.getLayoutParams();
                            if ((layoutParams8 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams8) != null) {
                                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = C357840Dtj.LIZIZ(16);
                                layoutParams.startToStart = 0;
                                layoutParams.endToEnd = -1;
                            }
                        }
                    }
                    priceView.setMaxWidth(C357840Dtj.LIZIZ(Integer.valueOf(width)) - C357840Dtj.LIZIZ(18));
                }
            }
            if (C337620D5h.LIZJ(subsidizedActivity.getSubsidizedPriceDesc())) {
                View view8 = this.h;
                if (view8 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.ard)) != null) {
                    textView2.setText(subsidizedActivity.getSubsidizedPriceDesc());
                }
                View view9 = this.h;
                if (view9 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.ard)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                }
            } else {
                View view10 = this.h;
                if (view10 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.ard)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
            }
            View view11 = this.h;
            if (view11 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.aqz)) != null) {
                textView.setText(subsidizedActivity.getMarketPriceDesc());
                return;
            }
            return;
        }
        View view12 = this.h;
        if (view12 == null) {
            return;
        }
        view12.setVisibility(8);
    }

    @Override // X.C0DJW
    public final void LIZIZ(UICountDown uiCountDown) {
        Intrinsics.checkNotNullParameter(uiCountDown, "uiCountDown");
        this.f = uiCountDown;
        ActivityVO mActivityVO = getMActivityVO();
        if (mActivityVO != null && mActivityVO.getIpActivityInfo() != null) {
            LJI(getMActivityVO(), uiCountDown);
            ((TextView) LJFF(R.id._2f0_res_0x7f0ab8f9)).setText(uiCountDown.getHourString());
            ((TextView) LJFF(R.id._2o3_res_0x7f0aba6b)).setText(uiCountDown.getMinuteString());
            ((TextView) LJFF(R.id._29a_res_0x7f0abd9e)).setText(uiCountDown.getSecondString());
            return;
        }
        ActivityVO mActivityVO2 = getMActivityVO();
        if (mActivityVO2 == null) {
            return;
        }
        if ((mActivityVO2.getActivityType() != 1 && mActivityVO2.getActivityType() != 6 && mActivityVO2.getActivityType() != 14) || 1 == 0) {
            return;
        }
        if (!mActivityVO2.isOnActivity()) {
            if (uiCountDown.getDay() > 0) {
                TextView textView = (TextView) LJFF(R.id._29b_res_0x7f0abd9f);
                ResourceHelper.Companion companion = ResourceHelper.Companion;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setText(companion.getString(context, R.string.__res_0x7f1118b7, getSecKillDate()));
                LJFF(R.id._29b_res_0x7f0abd9f).setVisibility(0);
                LJFF(R.id.pq8).setVisibility(8);
                return;
            }
            TextView textView2 = (TextView) LJFF(R.id._29b_res_0x7f0abd9f);
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setText(companion2.getString(context2, R.string.__res_0x7f1118ba, new Object[0]));
            LJFF(R.id.pq8).setVisibility(0);
            ((TextView) LJFF(R.id._2f0_res_0x7f0ab8f9)).setText(uiCountDown.getHourString());
            ((TextView) LJFF(R.id._2o3_res_0x7f0aba6b)).setText(uiCountDown.getMinuteString());
            ((TextView) LJFF(R.id._29a_res_0x7f0abd9e)).setText(uiCountDown.getSecondString());
            return;
        }
        String string = "";
        if (uiCountDown.getDay() > 0) {
            TextView textView3 = (TextView) LJFF(R.id._29b_res_0x7f0abd9f);
            ActivityVO mActivityVO3 = getMActivityVO();
            if (mActivityVO3 == null || mActivityVO3.getActivityType() != 14) {
                ResourceHelper.Companion companion3 = ResourceHelper.Companion;
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                string = companion3.getString(context3, R.string.__res_0x7f1118b6, Integer.valueOf(uiCountDown.getDay()));
            }
            textView3.setText(string);
            TextView textView4 = (TextView) LJFF(R.id.ak2);
            ResourceHelper.Companion companion4 = ResourceHelper.Companion;
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            textView4.setText(companion4.getString(context4, R.string.__res_0x7f118300, C345000DXr.LIZ(mActivityVO2.getSales())));
            LJFF(R.id.pq8).setVisibility(0);
            ActivityVO mActivityVO4 = getMActivityVO();
            if (mActivityVO4 != null && mActivityVO4.getActivityType() == 14) {
                TextView textView5 = (TextView) LJFF(R.id.aqw);
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                textView5.setText(companion4.getString(context5, R.string.__res_0x7f118352, Integer.valueOf(uiCountDown.getDay())));
                LJFF(R.id.aqw).setVisibility(0);
            }
            ((TextView) LJFF(R.id._2f0_res_0x7f0ab8f9)).setText(uiCountDown.getHourString());
            ((TextView) LJFF(R.id._2o3_res_0x7f0aba6b)).setText(uiCountDown.getMinuteString());
            ((TextView) LJFF(R.id._29a_res_0x7f0abd9e)).setText(uiCountDown.getSecondString());
            return;
        }
        TextView textView6 = (TextView) LJFF(R.id._29b_res_0x7f0abd9f);
        ActivityVO mActivityVO5 = getMActivityVO();
        if (mActivityVO5 == null || mActivityVO5.getActivityType() != 14) {
            Context context6 = getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            string = PluginResourcesKt.pluginContext(context6, true).getString(R.string.__res_0x7f1118b5);
            Intrinsics.checkNotNull(string);
        }
        textView6.setText(string);
        TextView textView7 = (TextView) LJFF(R.id.ak2);
        ResourceHelper.Companion companion5 = ResourceHelper.Companion;
        Context context7 = getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        textView7.setText(companion5.getString(context7, R.string.__res_0x7f118300, C345000DXr.LIZ(mActivityVO2.getSales())));
        LJFF(R.id.pq8).setVisibility(0);
        ((TextView) LJFF(R.id._2f0_res_0x7f0ab8f9)).setText(uiCountDown.getHourString());
        ((TextView) LJFF(R.id._2o3_res_0x7f0aba6b)).setText(uiCountDown.getMinuteString());
        ((TextView) LJFF(R.id._29a_res_0x7f0abd9e)).setText(uiCountDown.getSecondString());
    }

    public final void setPrice(ActivityVO activityVO) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        int i;
        String priceDesc;
        String strLJ;
        PromotionProductPriceStruct productPrice;
        Long minPrice;
        PromotionDiscountPrice groupDiscountPrice;
        long jLongValue;
        Intrinsics.checkNotNullParameter(activityVO, "activityVO");
        Long minPrice2 = activityVO.getMinPrice();
        Long maxPrice = activityVO.getMaxPrice();
        if (minPrice2 != null) {
            LJFF(R.id._0c0_res_0x7f0aabdb).setVisibility(0);
            ((PriceView) LJFF(R.id._0c0_res_0x7f0aabdb)).setPriceText(C347140DcT.LJ(minPrice2.longValue()));
            String priceDesc2 = null;
            if (minPrice2.longValue() > 0 && !Intrinsics.areEqual(maxPrice, minPrice2) && maxPrice != null) {
                ((PriceView) LJFF(R.id._0c0_res_0x7f0aabdb)).setExtraText(getResources().getString(R.string.__res_0x7f11193c));
            } else {
                ((PriceView) LJFF(R.id._0c0_res_0x7f0aabdb)).setExtraText(null);
            }
            TimonTransmit.android_view_View_post(LJFF(R.id.e1o), new Runnable() { // from class: X.0DJu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float screenWidth = ((UIUtils.getScreenWidth(this.a.LJFF(R.id._0c0_res_0x7f0aabdb).getContext()) - this.a.LJFF(R.id.pq7).getMeasuredWidth()) - this.a.LJFF(R.id._2zl_res_0x7f0abc14).getMeasuredWidth()) - UIUtils.dip2Px(this.a.LJFF(R.id._0c0_res_0x7f0aabdb).getContext(), 40.0f);
                    ((AutoResizePriceContainer) this.a.LJFF(R.id.e1o)).setIsMeasureChildFullWidth(true);
                    ((AutoResizePriceContainer) this.a.LJFF(R.id.e1o)).setMaxWidth((int) screenWidth);
                }
            });
            int activityType = activityVO.getActivityType();
            if (activityType != 1) {
                if (activityType != 2) {
                    if (activityType != 7) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060892);
                    } else {
                        ResourceHelper.Companion companion = ResourceHelper.Companion;
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = companion.getColor(context, R.color.__res_0x7f061928);
                    }
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f06088a);
                }
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060892);
            }
            int activityType2 = activityVO.getActivityType();
            if (activityType2 != 1 && activityType2 == 2) {
                i = R.drawable.__res_0x7f0810be;
            } else {
                i = R.drawable.__res_0x7f0810bf;
            }
            if (activityVO.getIpActivityInfo() != null) {
                ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = companion2.getColor(context2, R.color.__res_0x7f061928);
                i = R.drawable.__res_0x7f0810bc;
            }
            ((PriceView) LJFF(R.id._15t_res_0x7f0ab6c0)).setPriceTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            ((PriceView) LJFF(R.id._15t_res_0x7f0ab6c0)).setExtraTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            ((TextView) LJFF(R.id._15u_res_0x7f0ab6c1)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            if ((!C0D9W.LJIJJLI(minPrice2, activityVO.getDiscountPrice(), null) || (!activityVO.isOnActivity() && (activityVO.isOnActivity() || (activityVO.getActivityType() != 1 && activityVO.getActivityType() != 14)))) && !C0D9W.LJJ(minPrice2, activityVO.getGroupDiscountPrice())) {
                LJFF(R.id.ezi).setVisibility(8);
                LJFF(R.id.ezi).setContentDescription(null);
                Long marketPrice = activityVO.getMarketPrice();
                if (Intrinsics.areEqual(activityVO.getActivityName(), "seckill_appointment")) {
                    LJFF(R.id.r___res_0x7f0a78fa).setVisibility(0);
                    PriceView priceView = (PriceView) LJFF(R.id.r___res_0x7f0a78fa);
                    PromotionProductStruct promotionProductStruct = this.g;
                    if (promotionProductStruct != null && (productPrice = promotionProductStruct.getProductPrice()) != null && (minPrice = productPrice.getMinPrice()) != null) {
                        strLJ = C347140DcT.LJ(minPrice.longValue());
                    } else {
                        strLJ = null;
                    }
                    priceView.setPriceText(strLJ);
                    ((PriceView) LJFF(R.id.r___res_0x7f0a78fa)).setExtraText(null);
                } else if (marketPrice != null && !Intrinsics.areEqual(activityVO.getMinPrice(), activityVO.getMarketPrice()) && marketPrice.longValue() > 0) {
                    LJFF(R.id.r___res_0x7f0a78fa).setVisibility(0);
                    ((PriceView) LJFF(R.id.r___res_0x7f0a78fa)).setPriceText(C347140DcT.LJ(marketPrice.longValue()));
                    ((PriceView) LJFF(R.id.r___res_0x7f0a78fa)).setExtraText(null);
                }
                CommonGirdleStruct commonGirdleStruct = activityVO.getCommonGirdleStruct();
                if (commonGirdleStruct != null) {
                    priceDesc = commonGirdleStruct.getPriceDesc();
                } else {
                    priceDesc = null;
                }
                if (C337620D5h.LIZJ(priceDesc)) {
                    LJFF(R.id.ao__res_0x7f0a08fa).setVisibility(0);
                    TextView textView = (TextView) LJFF(R.id.ao__res_0x7f0a08f9);
                    CommonGirdleStruct commonGirdleStruct2 = activityVO.getCommonGirdleStruct();
                    if (commonGirdleStruct2 != null) {
                        priceDesc2 = commonGirdleStruct2.getPriceDesc();
                    }
                    textView.setText(priceDesc2);
                    return;
                }
                LJFF(R.id.ao__res_0x7f0a08fa).setVisibility(8);
                return;
            }
            LJFF(R.id.ezi).setVisibility(0);
            LJFF(R.id.ezi).setBackgroundResource(R.drawable.__res_0x7f0818fd);
            if (C0D9W.LJIJJLI(minPrice2, activityVO.getDiscountPrice(), null)) {
                groupDiscountPrice = activityVO.getDiscountPrice();
            } else if (C0D9W.LJJ(minPrice2, activityVO.getGroupDiscountPrice())) {
                groupDiscountPrice = activityVO.getGroupDiscountPrice();
            } else {
                return;
            }
            ((TextView) LJFF(R.id._15u_res_0x7f0ab6c1)).setText(groupDiscountPrice.getHeader());
            ((ImageView) LJFF(R.id.mvn)).setImageResource(i);
            Long minPrice3 = groupDiscountPrice.getMinPrice();
            if (minPrice3 != null) {
                jLongValue = minPrice3.longValue();
            } else {
                jLongValue = 0;
            }
            String strLJ2 = C347140DcT.LJ(jLongValue);
            ((PriceView) LJFF(R.id._15t_res_0x7f0ab6c0)).setPriceText(strLJ2);
            StringBuilder sb = new StringBuilder();
            String header = groupDiscountPrice.getHeader();
            if (header != null && StringsKt__StringsKt.isBlank(header)) {
                sb.append(header);
            }
            sb.append(strLJ2);
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            sb.append(PluginResourcesKt.string(context3, R.string.__res_0x7f118276));
            if (C0D9W.LJIL(groupDiscountPrice)) {
                ((PriceView) LJFF(R.id._15t_res_0x7f0ab6c0)).setExtraText(getResources().getString(R.string.__res_0x7f11193c));
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                sb.append(PluginResourcesKt.string(context4, R.string.__res_0x7f11193c));
            } else {
                ((PriceView) LJFF(R.id._15t_res_0x7f0ab6c0)).setExtraText(null);
            }
            LJFF(R.id.r___res_0x7f0a78fa).setVisibility(8);
            LJFF(R.id.ezi).setFocusable(true);
            LJFF(R.id._15u_res_0x7f0ab6c1).setImportantForAccessibility(2);
            LJFF(R.id._15t_res_0x7f0ab6c0).setImportantForAccessibility(2);
            LJFF(R.id.ezi).setContentDescription(sb.toString());
            return;
        }
        LJFF(R.id.e1o).setVisibility(8);
    }

    public final void LJI(ActivityVO activityVO, UICountDown uICountDown) {
        Integer numValueOf;
        if (activityVO != null && activityVO.getActivityType() == 3) {
            return;
        }
        LJFF(R.id.pq8).setVisibility(0);
        if (activityVO != null) {
            numValueOf = Integer.valueOf(activityVO.getActivityType());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 2) {
                if (uICountDown.getDay() > 0) {
                    TextView textView = (TextView) LJFF(R.id.aqw);
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView.setText(companion.getString(context, R.string.__res_0x7f118358, Integer.valueOf(uICountDown.getDay())));
                    return;
                }
                return;
            }
            if (numValueOf == null) {
                return;
            }
            if (numValueOf.intValue() == 1) {
                if (activityVO.isOnActivity()) {
                    if (uICountDown.getDay() <= 0) {
                        return;
                    }
                    TextView textView2 = (TextView) LJFF(R.id.aqw);
                    ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    textView2.setText(companion2.getString(context2, R.string.__res_0x7f11835b, Integer.valueOf(uICountDown.getDay())));
                    return;
                }
                if (uICountDown.getDay() <= 0) {
                    return;
                }
                TextView textView3 = (TextView) LJFF(R.id.aqw);
                ResourceHelper.Companion companion3 = ResourceHelper.Companion;
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                textView3.setText(companion3.getString(context3, R.string.__res_0x7f118352, Integer.valueOf(uICountDown.getDay())));
                return;
            }
            if (numValueOf.intValue() != 7 || uICountDown.getDay() <= 0) {
                return;
            }
            TextView textView4 = (TextView) LJFF(R.id.aqw);
            ResourceHelper.Companion companion4 = ResourceHelper.Companion;
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            textView4.setText(companion4.getString(context4, R.string.__res_0x7f118352, Integer.valueOf(uICountDown.getDay())));
        }
    }

    @Override // X.C0DJW
    public final void LIZLLL(ActivityVO activityVO, Long l, PromotionProductStruct promotionProductStruct) throws Resources.NotFoundException {
        int i;
        int i2;
        PromotionProductBaseStruct baseInfo;
        PromotionProductBaseStruct baseInfo2;
        PromotionProductBaseStruct baseInfo3;
        String effectivePriceDesc;
        ECUrlModel rightBackground;
        LinearLayout.LayoutParams layoutParams;
        ECUrlModel rightBackground2;
        ECUrlModel background;
        String strValueOf;
        Intrinsics.checkNotNullParameter(activityVO, "activityVO");
        View view = this.h;
        if (view != null) {
            view.setVisibility(8);
        }
        this.g = promotionProductStruct;
        setPrice(activityVO);
        int activityType = activityVO.getActivityType();
        int i3 = 0;
        if (activityType != 1) {
            if (activityType != 2) {
                if (activityType != 3) {
                    if (activityType != 6) {
                        if (activityType != 7) {
                            if (activityType != 12) {
                                if (activityType == 14) {
                                    setCommonGirdleLayout(activityVO);
                                }
                            } else {
                                setSubsidizedActivity(activityVO);
                            }
                        } else {
                            setIPActivity(activityVO);
                        }
                    } else {
                        LJFF(R.id.r6y).setBackgroundResource(R.drawable.__res_0x7f081906);
                        ((ActivityBarBackgroundLayout) LJFF(R.id.r6y)).LIZ(R.drawable.__res_0x7f0810ad);
                        LJFF(R.id.pb_).setBackgroundResource(R.color.transparent);
                        LJFF(R.id.pb_).setPadding(0, 0, 0, 0);
                        TextView textView = (TextView) LJFF(R.id.wsd);
                        ResourceHelper.Companion companion = ResourceHelper.Companion;
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        textView.setText(companion.getString(context, R.string.__res_0x7f11185b, new Object[0]));
                        ((ImageView) LJFF(R.id.miw)).setVisibility(8);
                        TextView textView2 = (TextView) LJFF(R.id.wsd);
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        textView2.setTextColor(companion.getColor(context2, R.color.__res_0x7f060b61));
                        LJFF(R.id._2zl_res_0x7f0abc14).setVisibility(8);
                        LJFF(R.id.pcv).setVisibility(8);
                        LJFF(R.id.pq7).setVisibility(0);
                        LJII(activityVO);
                        LJFF(R.id.f_0_res_0x7f0a2c82).setVisibility(8);
                        if (activityVO.isOnActivity()) {
                            TextView textView3 = (TextView) LJFF(R.id._29b_res_0x7f0abd9f);
                            Context context3 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            textView3.setText(companion.getString(context3, R.string.__res_0x7f1118b5, new Object[0]));
                        }
                    }
                } else {
                    LJFF(R.id.r6y).setBackgroundResource(R.drawable.__res_0x7f0818fa);
                    ((ActivityBarBackgroundLayout) LJFF(R.id.r6y)).LIZ(R.drawable.__res_0x7f0810ac);
                    LJFF(R.id.r6y).setBackgroundResource(R.drawable.__res_0x7f0818fe);
                    LJFF(R.id.pb_).setBackgroundResource(R.drawable.__res_0x7f0818f9);
                    LJFF(R.id.pb_).setPadding(getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702d2), getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702d3), getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702d2), getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702d3));
                    ((ImageView) LJFF(R.id.miw)).setImageResource(R.drawable.__res_0x7f0810ab);
                    ((TextView) LJFF(R.id.wsd)).setText(activityVO.getTitle());
                    ((TextView) LJFF(R.id.wsd)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00AE86"));
                    LJFF(R.id._2zl_res_0x7f0abc14).setVisibility(8);
                    LJFF(R.id.pcv).setVisibility(0);
                    LJFF(R.id.pq7).setVisibility(8);
                    LJFF(R.id.ak2).setVisibility(8);
                    LJFF(R.id.f_0_res_0x7f0a2c82).setVisibility(8);
                    if (activityVO.getIpActivityInfo() == null) {
                        LJFF(R.id.aot).setVisibility(0);
                    } else {
                        LJFF(R.id.aot).setVisibility(8);
                    }
                    TextView textView4 = (TextView) LJFF(R.id.wu_);
                    ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                    Context context4 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    textView4.setText(companion2.getString(context4, R.string.__res_0x7f111858, getAppointDate()));
                    int sales = activityVO.getSales();
                    if (sales >= 0) {
                        i3 = sales;
                    }
                    TextView textView5 = (TextView) LJFF(R.id._1o__res_0x7f0ab427);
                    if (i3 > 99999) {
                        strValueOf = "99999+";
                    } else {
                        strValueOf = String.valueOf(i3);
                    }
                    textView5.setText(strValueOf);
                }
            } else {
                LJFF(R.id.r6y).setBackgroundResource(R.drawable.__res_0x7f0818fc);
                ((ActivityBarBackgroundLayout) LJFF(R.id.r6y)).LIZ(R.drawable.__res_0x7f0810af);
                ((ImageView) LJFF(R.id.miw)).setImageResource(R.drawable.__res_0x7f0810b1);
                LJFF(R.id.pb_).setBackgroundResource(R.drawable.__res_0x7f0818f9);
                LJFF(R.id.pb_).setPadding(getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702d2), getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702d3), getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702d2), getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702d3));
                ((TextView) LJFF(R.id.wsd)).setText(activityVO.getTitle());
                TextView textView6 = (TextView) LJFF(R.id.wsd);
                ResourceHelper.Companion companion3 = ResourceHelper.Companion;
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                textView6.setTextColor(companion3.getColor(context5, R.color.__res_0x7f060009));
                LJFF(R.id.pcv).setVisibility(8);
                LJII(activityVO);
                LJFF(R.id.f_0_res_0x7f0a2c82).setVisibility(8);
                if (activityVO.getIpActivityInfo() == null) {
                    LJFF(R.id._2zl_res_0x7f0abc14).setVisibility(0);
                    TextView textView7 = (TextView) LJFF(R.id._2zl_res_0x7f0abc14);
                    Context context6 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    textView7.setText(companion3.getString(context6, R.string.__res_0x7f111871, getPreSaleDate()));
                    LJFF(R.id.pq7).setVisibility(8);
                } else {
                    LJFF(R.id.pq7).setVisibility(0);
                    LJFF(R.id._2zl_res_0x7f0abc14).setVisibility(8);
                }
            }
        } else {
            if (activityVO.getCommonGirdleStruct() != null) {
                CommonGirdleStruct commonGirdleStruct = activityVO.getCommonGirdleStruct();
                if (commonGirdleStruct != null && (background = commonGirdleStruct.getBackground()) != null) {
                    ((ImageView) LJFF(R.id.ap__res_0x7f0a0922)).setVisibility(0);
                    ECFrescoHelper.bindImage((GenericDraweeView) LJFF(R.id.ap__res_0x7f0a0922), background);
                } else {
                    ((ImageView) LJFF(R.id.ap__res_0x7f0a0922)).setVisibility(8);
                }
                CommonGirdleStruct commonGirdleStruct2 = activityVO.getCommonGirdleStruct();
                if (commonGirdleStruct2 != null && (rightBackground = commonGirdleStruct2.getRightBackground()) != null) {
                    ((ImageView) LJFF(R.id.aqa)).setVisibility(0);
                    View viewLJFF = LJFF(R.id.aqa);
                    ViewGroup.LayoutParams layoutParams2 = LJFF(R.id.aqa).getLayoutParams();
                    if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.width = C357840Dtj.LIZIZ(Integer.valueOf(rightBackground.getWidth()));
                        layoutParams.height = C357840Dtj.LIZIZ(Integer.valueOf(rightBackground.getHeight()));
                        layoutParams.bottomMargin = C357840Dtj.LIZIZ(0);
                    } else {
                        layoutParams = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJFF, layoutParams);
                    GenericDraweeView genericDraweeView = (GenericDraweeView) LJFF(R.id.aqa);
                    CommonGirdleStruct commonGirdleStruct3 = activityVO.getCommonGirdleStruct();
                    if (commonGirdleStruct3 != null) {
                        rightBackground2 = commonGirdleStruct3.getRightBackground();
                    } else {
                        rightBackground2 = null;
                    }
                    ECFrescoHelper.bindImage(genericDraweeView, rightBackground2);
                } else {
                    ((ImageView) LJFF(R.id.aqa)).setVisibility(8);
                }
                TextView textView8 = (TextView) LJFF(R.id.wsd);
                CommonGirdleStruct commonGirdleStruct4 = activityVO.getCommonGirdleStruct();
                if (commonGirdleStruct4 != null) {
                    effectivePriceDesc = commonGirdleStruct4.getEffectivePriceDesc();
                } else {
                    effectivePriceDesc = null;
                }
                textView8.setText(effectivePriceDesc);
                LJFF(R.id._29b_res_0x7f0abd9f).setVisibility(8);
                LJFF(R.id.aqw).setVisibility(0);
            } else {
                LJFF(R.id._29b_res_0x7f0abd9f).setVisibility(0);
                LJFF(R.id.r6y).setBackgroundResource(R.drawable.__res_0x7f0818fb);
                ((ActivityBarBackgroundLayout) LJFF(R.id.r6y)).LIZ(R.drawable.__res_0x7f0810ae);
            }
            LJFF(R.id.pb_).setBackgroundResource(R.drawable.__res_0x7f0818f9);
            LJFF(R.id.pb_).setPadding(getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702d2), getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702d3), getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702d2), getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702d3));
            ((ImageView) LJFF(R.id.miw)).setImageResource(R.drawable.__res_0x7f0810b0);
            ((TextView) LJFF(R.id.wsd)).setText(activityVO.getTitle());
            TextView textView9 = (TextView) LJFF(R.id.wsd);
            ResourceHelper.Companion companion4 = ResourceHelper.Companion;
            Context context7 = getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            textView9.setTextColor(companion4.getColor(context7, R.color.__res_0x7f060156));
            LJFF(R.id._2zl_res_0x7f0abc14).setVisibility(8);
            LJFF(R.id.pcv).setVisibility(8);
            View viewLJFF2 = LJFF(R.id.pq7);
            if (promotionProductStruct != null && (baseInfo3 = promotionProductStruct.getBaseInfo()) != null && baseInfo3.isSoldOut() && activityVO.isOnActivity()) {
                i = 8;
            } else {
                i = 0;
            }
            viewLJFF2.setVisibility(i);
            TextView textView10 = (TextView) LJFF(R.id.ak2);
            Context context8 = getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
            textView10.setText(companion4.getString(context8, R.string.__res_0x7f118300, C345000DXr.LIZ(activityVO.getSales())));
            View viewLJFF3 = LJFF(R.id.ak2);
            if (promotionProductStruct != null && (baseInfo2 = promotionProductStruct.getBaseInfo()) != null && Intrinsics.areEqual(baseInfo2.getHideSales(), Boolean.TRUE)) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            viewLJFF3.setVisibility(i2);
            LJFF(R.id.f_0_res_0x7f0a2c82).setVisibility(8);
            if (!activityVO.isOnActivity()) {
                if ((promotionProductStruct != null && (baseInfo = promotionProductStruct.getBaseInfo()) != null && baseInfo.isSoldOut()) || activityVO.getIpActivityInfo() != null) {
                    setVisibility(0);
                    TextView textView11 = (TextView) LJFF(R.id.wsd);
                    Context context9 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                    textView11.setText(companion4.getString(context9, R.string.__res_0x7f111939, new Object[0]));
                } else {
                    setVisibility(8);
                    stopCountDown();
                }
            }
        }
        if (activityVO.getActivityType() != 7 && activityVO.getActivityType() != 12 && activityVO.getActivityType() != 14) {
            setIPActivity(activityVO);
        }
        if (promotionProductStruct != null) {
            promotionProductStruct.setActivityLabel(((TextView) LJFF(R.id.wsd)).getText().toString());
        }
    }
}
