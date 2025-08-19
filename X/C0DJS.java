package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct.BaseMainProductView;
import com.bytedance.android.shopping.feed.photofindsimilar.enums.InflowMainCardLocationType;
import com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DJS, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DJS extends BaseMainProductView {
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f1505m;
    public boolean n;

    @Override // com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct.BaseMainProductView
    public int getLayout() {
        return R.layout.__res_0x7f0d1d3c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DJS(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setInflowMainCardLocationType(InflowMainCardLocationType.BOTTOM_MAIN_CARD.getType());
    }

    @Override // com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct.BaseMainProductView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.cardlist.an.v.mainproduct.BottomMainProductView", "com_bytedance_android_shopping_feed_cardlist_anchor_view_mainproduct_BottomMainProductView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct.BaseMainProductView
    public final void LIZ(C0DE8 c0de8, C0DKQ c0dkq, Map<String, String> logExtra) {
        PromotionProductStruct promotionInfo;
        PriceView priceView;
        String title;
        PromotionProductBaseStruct baseInfo;
        Promotion promotionLJFF;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        super.LIZ(c0de8, c0dkq, logExtra);
        C0DE8 data = getData();
        if (data != null && (promotionLJFF = data.LJFF()) != null) {
            promotionInfo = promotionLJFF.getPromotionInfo();
        } else {
            promotionInfo = null;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.axh);
        this.l = textView;
        if (textView != null) {
            C0D55.LIZJ(textView, 2, 14.0f);
        }
        this.f1505m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ms0);
        TextView textView2 = this.l;
        if (textView2 != null) {
            if (promotionInfo == null || (baseInfo = promotionInfo.getBaseInfo()) == null || (title = baseInfo.getTitle()) == null) {
                title = "";
            }
            textView2.setText(title);
        }
        InflowFeedBottomBarView buyButton = getBuyButton();
        if (buyButton != null) {
            buyButton.setRadius(C357840Dtj.LIZIZ(100));
            buyButton.setBuyButtonTextSize(13.0f);
            ViewGroup.LayoutParams layoutParams = buyButton.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -2;
                float f = C0D55.LIZ;
                layoutParams.height = (int) C0D55.LIZ(C357840Dtj.LIZIZ(28));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(buyButton, layoutParams);
            }
            buyButton.setbuttonContainerWidth(-2);
        }
        if (C0DCA.LJIJ() && (priceView = getPriceView()) != null) {
            priceView.updateBasePriceTextSize(19.0f);
        }
        if (C0DCA.LJFF()) {
            ViewGroup container = getContainer();
            if (container != null) {
                C0DU9.LIZLLL(container, C357840Dtj.LIZ(98));
            }
            ImageView imageView = this.f1505m;
            if (imageView != null) {
                C0DU9.LIZLLL(imageView, C357840Dtj.LIZ(86));
                return;
            }
            return;
        }
        if (C20624015gJ.LIZ(getContext()) <= 0) {
            return;
        }
        ViewGroup container2 = getContainer();
        if (container2 != null) {
            C0DU9.LIZLLL(container2, C357840Dtj.LIZ(80));
        }
        ImageView imageView2 = this.f1505m;
        if (imageView2 == null) {
            return;
        }
        C0DU9.LIZLLL(imageView2, C357840Dtj.LIZ(68));
    }
}
