package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.response.anchorv3.PriceDescription;
import com.bytedance.android.ec.model.response.anchorv3.PriceV2;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStructV2;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS24S0200100_7;
import kotlin.jvm.internal.ALambdaS36S0100100_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DJU, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0DJU extends FrameLayout {
    public PriceView a;
    public PriceView b;
    public TextView c;
    public final RelativeLayout d;
    public PromotionProductPriceStructV2 e;

    public abstract void LIZIZ(Context context);

    public final PriceView getMainPriceView() {
        return this.a;
    }

    public final TextView getPriceDescriptionView() {
        return this.c;
    }

    public final PriceView getSubPriceView() {
        return this.b;
    }

    public final void setMainPriceView(PriceView priceView) {
        this.a = priceView;
    }

    public final void setPriceDescriptionView(TextView textView) {
        this.c = textView;
    }

    public final void setSubPriceView(PriceView priceView) {
        this.b = priceView;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.bas145", "com_bytedance_android_shopping_feed_widget_BasePriceViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(PromotionProductPriceStructV2 promotionProductStruct) {
        PriceV2 subPrice;
        long jLongValue;
        long jLongValue2;
        PriceDescription priceDescription;
        Long minPrice;
        Long minPrice2;
        Intrinsics.checkNotNullParameter(promotionProductStruct, "promotionProductStruct");
        this.e = promotionProductStruct;
        PriceV2 mainPrice = promotionProductStruct.getMainPrice();
        PromotionProductPriceStructV2 promotionProductPriceStructV2 = this.e;
        String text = null;
        if (promotionProductPriceStructV2 != null) {
            subPrice = promotionProductPriceStructV2.getSubPrice();
        } else {
            subPrice = null;
        }
        if (mainPrice != null && (minPrice2 = mainPrice.getMinPrice()) != null) {
            jLongValue = minPrice2.longValue();
        } else {
            jLongValue = 0;
        }
        if (subPrice != null && (minPrice = subPrice.getMinPrice()) != null) {
            jLongValue2 = minPrice.longValue();
        } else {
            jLongValue2 = 0;
        }
        if (jLongValue > 0) {
            PriceView priceView = this.a;
            if (priceView != null) {
                priceView.updatePrice(new ALambdaS36S0100100_7(jLongValue, this, 2));
            }
            if (!ECAppInfoService.INSTANCE.fontLargeScale()) {
                PriceView priceView2 = this.a;
                if (priceView2 != null) {
                    ViewGroup.LayoutParams layoutParams = priceView2.getLayoutParams();
                    layoutParams.height = C357840Dtj.LIZ(26);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(priceView2, layoutParams);
                }
                RelativeLayout relativeLayout = this.d;
                if (relativeLayout != null) {
                    ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
                    layoutParams2.height = C357840Dtj.LIZ(26);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams2);
                }
            }
            PromotionProductPriceStructV2 promotionProductPriceStructV22 = this.e;
            if (promotionProductPriceStructV22 != null && (priceDescription = promotionProductPriceStructV22.getPriceDescription()) != null) {
                text = priceDescription.getText();
            }
            if (!TextUtils.isEmpty(text)) {
                PriceView priceView3 = this.b;
                if (priceView3 != null) {
                    priceView3.setVisibility(8);
                }
                TextView textView = this.c;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = this.c;
                if (textView2 != null) {
                    textView2.setText(text);
                    return;
                }
                return;
            }
            if (jLongValue2 > 0) {
                PriceView priceView4 = this.b;
                if (priceView4 != null) {
                    priceView4.setVisibility(0);
                }
                TextView textView3 = this.c;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                PriceView priceView5 = this.b;
                if (priceView5 == null) {
                    return;
                }
                priceView5.updatePrice(new ALambdaS24S0200100_7(jLongValue2, this, subPrice, 6));
                return;
            }
            PriceView priceView6 = this.b;
            if (priceView6 != null) {
                priceView6.setVisibility(8);
            }
            TextView textView4 = this.c;
            if (textView4 == null) {
                return;
            }
            textView4.setVisibility(8);
            return;
        }
        setVisibility(8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0DJU(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DJU(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LIZIZ(context);
        this.a = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qe__res_0x7f0a6d2b);
        this.b = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zcu);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.umn);
        this.d = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g0f);
        PriceView priceView = this.a;
        if (priceView != null) {
            PriceView.setTypeFace$default(priceView, "DouyinNumberABC", 0, false, 6, null);
        }
        PriceView priceView2 = this.b;
        if (priceView2 != null) {
            PriceView.setTypeFace$default(priceView2, "DouyinNumberABC", 0, false, 6, null);
        }
        if (C0DCA.LJIJ()) {
            PriceView priceView3 = this.a;
            if (priceView3 != null) {
                priceView3.updateBasePriceTextSize(C0D55.LIZ(26.0f));
            }
            PriceView priceView4 = this.b;
            if (priceView4 != null) {
                priceView4.updateBasePriceTextSize(C0D55.LIZ(13.0f));
            }
        }
    }
}
