package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStructV2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.fullproductinflow.view.abilityview.InflowFullAbilityContainerView;
import com.bytedance.android.shopping.feed.fullproductinflow.view.buybuttonsview.InflowFullBuyButtonsView;
import com.bytedance.android.shopping.feed.fullproductinflow.view.priceview.InflowFullPriceView;
import com.bytedance.android.shopping.feed.fullproductinflow.view.priceviewv2.InflowFullPriceViewV2;
import com.bytedance.android.shopping.feed.fullproductinflow.view.sellingpointview.InflowFullSellingPointView;
import com.bytedance.android.shopping.feed.fullproductinflow.view.titleview.InflowFullCardTitleView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC339610DCy extends FrameLayout {
    public InflowFullPriceView a;
    public InflowFullPriceViewV2 b;
    public TextView c;
    public InflowFullCardTitleView d;
    public InflowFullSellingPointView e;
    public InflowFullAbilityContainerView f;
    public InflowFullBuyButtonsView g;
    public C339620DCz h;

    public abstract int getLayout();

    public final InflowFullAbilityContainerView getInflowFullAbilityContainerView() {
        return this.f;
    }

    public final InflowFullBuyButtonsView getInflowFullBuyButtons() {
        return this.g;
    }

    public final InflowFullPriceView getInflowFullPrice() {
        return this.a;
    }

    public final InflowFullPriceViewV2 getInflowFullPriceV2() {
        return this.b;
    }

    public final TextView getInflowFullSellCountDesc() {
        return this.c;
    }

    public final InflowFullSellingPointView getInflowFullSellPoint() {
        return this.e;
    }

    public final InflowFullCardTitleView getInflowFullTitle() {
        return this.d;
    }

    public final C339620DCz getInnerFlowProduct() {
        return this.h;
    }

    public final void setInflowFullAbilityContainerView(InflowFullAbilityContainerView inflowFullAbilityContainerView) {
        this.f = inflowFullAbilityContainerView;
    }

    public final void setInflowFullBuyButtons(InflowFullBuyButtonsView inflowFullBuyButtonsView) {
        this.g = inflowFullBuyButtonsView;
    }

    public final void setInflowFullPrice(InflowFullPriceView inflowFullPriceView) {
        this.a = inflowFullPriceView;
    }

    public final void setInflowFullPriceV2(InflowFullPriceViewV2 inflowFullPriceViewV2) {
        this.b = inflowFullPriceViewV2;
    }

    public final void setInflowFullSellCountDesc(TextView textView) {
        this.c = textView;
    }

    public final void setInflowFullSellPoint(InflowFullSellingPointView inflowFullSellingPointView) {
        this.e = inflowFullSellingPointView;
    }

    public final void setInflowFullTitle(InflowFullCardTitleView inflowFullCardTitleView) {
        this.d = inflowFullCardTitleView;
    }

    public final void setInnerFlowProduct(C339620DCz c339620DCz) {
        this.h = c339620DCz;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ful.v.combinationview.descview.BaseDescView", "com_bytedance_android_shopping_feed_fullproductinflow_view_combinationview_descview_BaseDescView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C339620DCz innerFlowProduct) {
        InflowFullPriceView inflowFullPriceView;
        InflowFullBuyButtonsView inflowFullBuyButtonsView;
        InflowFullAbilityContainerView inflowFullAbilityContainerView;
        InflowFullSellingPointView inflowFullSellingPointView;
        InflowFullCardTitleView inflowFullCardTitleView;
        String strLJIIJ;
        PromotionProductPriceStructV2 promotionProductPriceStructV2LJIIIIZZ;
        InflowFullPriceViewV2 inflowFullPriceViewV2;
        Intrinsics.checkNotNullParameter(innerFlowProduct, "innerFlowProduct");
        this.h = innerFlowProduct;
        int measuredWidth = 0;
        if (C0DCA.LJIIZILJ() && innerFlowProduct.LJIIIIZZ() != null) {
            InflowFullPriceView inflowFullPriceView2 = this.a;
            if (inflowFullPriceView2 != null) {
                inflowFullPriceView2.setVisibility(8);
            }
            InflowFullPriceViewV2 inflowFullPriceViewV22 = this.b;
            if (inflowFullPriceViewV22 != null) {
                inflowFullPriceViewV22.setVisibility(0);
            }
            C339620DCz c339620DCz = this.h;
            if (c339620DCz != null && (promotionProductPriceStructV2LJIIIIZZ = c339620DCz.LJIIIIZZ()) != null && (inflowFullPriceViewV2 = this.b) != null) {
                inflowFullPriceViewV2.LIZ(promotionProductPriceStructV2LJIIIIZZ);
            }
        } else {
            InflowFullPriceView inflowFullPriceView3 = this.a;
            if (inflowFullPriceView3 != null) {
                inflowFullPriceView3.setVisibility(0);
            }
            InflowFullPriceViewV2 inflowFullPriceViewV23 = this.b;
            if (inflowFullPriceViewV23 != null) {
                inflowFullPriceViewV23.setVisibility(8);
            }
            C339620DCz c339620DCz2 = this.h;
            if (c339620DCz2 != null && (inflowFullPriceView = this.a) != null) {
                inflowFullPriceView.LIZ(c339620DCz2);
            }
        }
        TextView textView = this.c;
        if (textView != null) {
            C339620DCz c339620DCz3 = this.h;
            if (c339620DCz3 == null || (strLJIIJ = c339620DCz3.LJIIJ()) == null) {
                strLJIIJ = "";
            }
            textView.setText(strLJIIJ);
        }
        C339620DCz c339620DCz4 = this.h;
        if (c339620DCz4 != null && (inflowFullCardTitleView = this.d) != null) {
            inflowFullCardTitleView.LIZ(c339620DCz4);
        }
        C339620DCz c339620DCz5 = this.h;
        if (c339620DCz5 != null && (inflowFullSellingPointView = this.e) != null) {
            inflowFullSellingPointView.LIZ(c339620DCz5);
        }
        C339620DCz c339620DCz6 = this.h;
        if (c339620DCz6 != null && (inflowFullAbilityContainerView = this.f) != null) {
            inflowFullAbilityContainerView.LIZ(c339620DCz6);
        }
        InflowFullAbilityContainerView inflowFullAbilityContainerView2 = this.f;
        if (inflowFullAbilityContainerView2 != null) {
            inflowFullAbilityContainerView2.measure(0, 0);
        }
        C339620DCz c339620DCz7 = this.h;
        if (c339620DCz7 != null && (inflowFullBuyButtonsView = this.g) != null) {
            InflowFullAbilityContainerView inflowFullAbilityContainerView3 = this.f;
            if (inflowFullAbilityContainerView3 != null) {
                measuredWidth = inflowFullAbilityContainerView3.getMeasuredWidth();
            }
            inflowFullBuyButtonsView.LIZ(c339620DCz7, measuredWidth);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC339610DCy(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(getLayout(), this, true);
        this.a = (InflowFullPriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ls8);
        this.b = (InflowFullPriceViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ls9);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ls_);
        this.d = (InflowFullCardTitleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ls__res_0x7f0a4fda);
        this.e = (InflowFullSellingPointView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ls__res_0x7f0a4fd9);
        this.f = (InflowFullAbilityContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ls3);
        this.g = (InflowFullBuyButtonsView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ls6);
    }
}
