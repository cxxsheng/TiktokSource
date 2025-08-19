package X;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionMarketFloor;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.widget.InflowFeedServiceView;
import com.bytedance.android.shopping.feed.widget.SellPointView;
import com.bytedance.android.shopping.feed.widget.TinyCardPriceView;
import com.bytedance.android.shopping.product.flow.view.info.ProductFlowCardTitleView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0DC3, reason: invalid class name */
/* loaded from: classes53.dex */
public class C0DC3 extends FrameLayout {
    public final int a;
    public View b;
    public ECDraweeView c;
    public ProductFlowCardTitleView d;
    public SellPointView e;
    public InflowFeedServiceView f;
    public TinyCardPriceView g;
    public TextView h;
    public C0DE8 i;
    public String j;

    public final C0DE8 getAnchorInflowFeedItem() {
        return this.i;
    }

    public final TextView getBuyButtonView() {
        return this.h;
    }

    public final int getImageSize() {
        return this.a;
    }

    public final TinyCardPriceView getPriceView() {
        return this.g;
    }

    public final View getProductCardRootView() {
        return this.b;
    }

    public final ECDraweeView getProductImage() {
        return this.c;
    }

    public final ProductFlowCardTitleView getProductTitle() {
        return this.d;
    }

    public final SellPointView getSellPointView() {
        return this.e;
    }

    public final InflowFeedServiceView getServiceView() {
        return this.f;
    }

    public final String getTestText() {
        return this.j;
    }

    public final void setAnchorInflowFeedItem(C0DE8 c0de8) {
        this.i = c0de8;
    }

    public final void setBuyButtonView(TextView textView) {
        this.h = textView;
    }

    public final void setPriceView(TinyCardPriceView tinyCardPriceView) {
        this.g = tinyCardPriceView;
    }

    public final void setProductCardRootView(View view) {
        this.b = view;
    }

    public final void setProductImage(ECDraweeView eCDraweeView) {
        this.c = eCDraweeView;
    }

    public final void setProductTitle(ProductFlowCardTitleView productFlowCardTitleView) {
        this.d = productFlowCardTitleView;
    }

    public final void setSellPointView(SellPointView sellPointView) {
        this.e = sellPointView;
    }

    public final void setServiceView(InflowFeedServiceView inflowFeedServiceView) {
        Intrinsics.checkNotNullParameter(inflowFeedServiceView, "<set-?>");
        this.f = inflowFeedServiceView;
    }

    public final void setTestText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.j = str;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pro104.doublefeedproductcard.v.BaseDoubleFeedProductCardView", "com_bytedance_android_shopping_feed_productcard_doublefeedproductcard_view_BaseDoubleFeedProductCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LIZ(C0DE8 c0de8) {
        ECUrlModel eCUrlModel;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductStruct promotionInfo2;
        ProductFlowCardTitleView productFlowCardTitleView;
        String title;
        PromotionProductActivitiesStruct activities;
        PromotionMarketFloor platformTextActivity;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo3;
        PromotionProductBaseStruct baseInfo;
        List<ECUrlModel> images;
        this.i = c0de8;
        ECUrlModel icon = null;
        if (c0de8 != null && (promotionLJFF2 = c0de8.LJFF()) != null && (promotionInfo3 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo = promotionInfo3.getBaseInfo()) != null && (images = baseInfo.getImages()) != null) {
            eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images);
        } else {
            eCUrlModel = null;
        }
        ECFrescoHelper.bindImage(this.c, eCUrlModel);
        if (c0de8 != null) {
            Promotion promotionLJFF3 = c0de8.LJFF();
            if (promotionLJFF3 != null && (promotionInfo2 = promotionLJFF3.getPromotionInfo()) != null && (productFlowCardTitleView = this.d) != null) {
                productFlowCardTitleView.setArrowStyleVisible(false);
                PromotionProductBaseStruct baseInfo2 = promotionInfo2.getBaseInfo();
                if (baseInfo2 != null) {
                    title = baseInfo2.getTitle();
                } else {
                    title = null;
                }
                PromotionProductPrivilegesStruct privilegeInfo = promotionInfo2.getPrivilegeInfo();
                if (privilegeInfo != null && (activities = privilegeInfo.getActivities()) != null && (platformTextActivity = activities.getPlatformTextActivity()) != null) {
                    icon = platformTextActivity.getIcon();
                }
                productFlowCardTitleView.LIZ(title, icon, C0D9W.LIZJ(promotionInfo2));
            }
            SellPointView sellPointView = this.e;
            if (sellPointView != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
                sellPointView.LIZ(promotionInfo);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DC3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        int screenWidth = ((ScreenUtils.getScreenWidth(context) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 2;
        this.a = screenWidth;
        this.j = "Nike AirJordan联帆蝉翼半透明情侣运动篮球鞋";
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d2b, this, true);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gb1);
        this.c = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gwa);
        ProductFlowCardTitleView productFlowCardTitleView = (ProductFlowCardTitleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gwc);
        this.d = productFlowCardTitleView;
        if (productFlowCardTitleView != null) {
            productFlowCardTitleView.setTextAndIconSizeDP(14.0f);
        }
        ProductFlowCardTitleView productFlowCardTitleView2 = this.d;
        if (productFlowCardTitleView2 != null) {
            productFlowCardTitleView2.setTextStyle(false);
        }
        ProductFlowCardTitleView productFlowCardTitleView3 = this.d;
        if (productFlowCardTitleView3 != null) {
            productFlowCardTitleView3.setLineSpacingExtra(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        this.e = (SellPointView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xrq);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xvf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        InflowFeedServiceView inflowFeedServiceView = (InflowFeedServiceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = inflowFeedServiceView;
        inflowFeedServiceView.setDesiredChildHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        this.f.setTextSizeDP(10.0f);
        this.f.setTextColor(ResourceHelper.Companion.getColor(context, R.color.__res_0x7f06083e));
        this.g = (TinyCardPriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gwb);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gb0);
        ECDraweeView eCDraweeView = this.c;
        ViewGroup.LayoutParams layoutParams = eCDraweeView != null ? eCDraweeView.getLayoutParams() : null;
        if ((layoutParams instanceof ViewGroup.LayoutParams) && layoutParams != null) {
            layoutParams.width = screenWidth;
            layoutParams.height = screenWidth;
            ECDraweeView eCDraweeView2 = this.c;
            if (eCDraweeView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView2, layoutParams);
            }
        }
    }
}
