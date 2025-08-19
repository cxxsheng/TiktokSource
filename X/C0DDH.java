package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.event.goodprice.enums.LocationType;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS5S2400000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDH, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DDH extends FrameLayout {
    public C0DE8 a;
    public String b;
    public final LinearLayout c;
    public final ECDraweeView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DDH(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d87, this, true);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xf5);
        this.d = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xf6);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.sea261.sea262", "com_bytedance_android_shopping_feed_widget_searchsimilar_SearchSimilarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C0DE8 c0de8, String str, View view, C339650DDc c339650DDc) {
        String imgSearchSchema;
        String productId;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        PromotionProductStruct promotionInfo2;
        PromotionProductExtraStruct extraInfo;
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = c0de8;
        this.b = str;
        Promotion promotionLJFF = c0de8.LJFF();
        if (promotionLJFF != null && (promotionInfo2 = promotionLJFF.getPromotionInfo()) != null && (extraInfo = promotionInfo2.getExtraInfo()) != null) {
            imgSearchSchema = extraInfo.getImgSearchSchema();
        } else {
            imgSearchSchema = null;
        }
        Promotion promotionLJFF2 = c0de8.LJFF();
        if (promotionLJFF2 == null || (promotionInfo = promotionLJFF2.getPromotionInfo()) == null || (baseInfo = promotionInfo.getBaseInfo()) == null || (productId = baseInfo.getProductId()) == null) {
            productId = "";
        }
        ECDraweeView eCDraweeView = this.d;
        if (eCDraweeView != null) {
            ImageHelper.LJ(eCDraweeView, str, new C1886380z4z("ec_goods_feed", "ec_goods_feed_default"), null, null, 120);
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            C321390Cc2.LIZIZ(linearLayout, null, null, new ALambdaS5S2400000_7(this, imgSearchSchema, view, c0de8, productId, c339650DDc, 0));
        }
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        String jSONString = ECHybridGsonUtilKt.toJSONString(CollectionsKt__CollectionsKt.emptyList());
        String type = LocationType.INFLOW_MAIN_CARD_IMAGE_WIDTH_FEEDBACK.getType();
        String str2 = c0de8.LJIJJ;
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJ("inflow_low_price_entrance_show", c0de8, jSONString, type, "c12364.d714373", productId, str2);
    }
}
