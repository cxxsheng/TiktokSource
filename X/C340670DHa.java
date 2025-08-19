package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.resourcecard.view.ImageWithPrice;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340670DHa extends FrameLayout {
    public static final /* synthetic */ int l = 0;
    public C0DI0 a;
    public final ECDraweeView b;
    public C0DE8 c;
    public final TextView d;
    public final View e;
    public final TextView f;
    public final ViewGroup g;
    public final View h;
    public final ImageWithPrice i;
    public final ImageWithPrice j;
    public final ImageWithPrice k;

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.WindowNodeView", "com_bytedance_android_shopping_feed_resourcecard_view_WindowNodeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C340670DHa(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0f24, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_2_res_0x7f0acad3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_1_res_0x7f0acad2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_4_res_0x7f0acad5), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jfn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vkn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kl3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_3_res_0x7f0acad4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lia);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.i = (ImageWithPrice) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lib);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.j = (ImageWithPrice) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lic);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.k = (ImageWithPrice) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        C0DI0 c0di0;
        String strLIZLLL;
        super.onMeasure(i, i2);
        if (this.d.getMeasuredWidth() + C357840Dtj.LIZIZ(8) + C357840Dtj.LIZIZ(16) + C357840Dtj.LIZIZ(40) + C357840Dtj.LIZIZ(64) > this.g.getMeasuredWidth() && (c0di0 = this.a) != null && (strLIZLLL = c0di0.LIZLLL()) != null) {
            TextView textView = this.d;
            String strSubstring = strLIZLLL.substring(0, Math.min(8, strLIZLLL.length()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            textView.setText(strSubstring);
            TextView textView2 = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) this.d.getText());
            sb.append("...的橱窗");
            textView2.setText(StringBuilderCache.release(sb));
        }
    }

    public final void LIZ(C0DE8 c0de8, String str, String str2, Promotion promotion) {
        String strLJIILIIL;
        String productId;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        String link;
        String str3 = "pic";
        if (Intrinsics.areEqual(str, "pic")) {
            ECRouterService eCRouterService = ECRouterService.INSTANCE;
            Context context = getContext();
            if (promotion != null) {
                link = promotion.getLink();
            } else {
                link = null;
            }
            eCRouterService.openSchema(context, link);
        } else {
            C0DHV c0dhvLJIIIIZZ = c0de8.LJIIIIZZ();
            if (c0dhvLJIIIIZZ != null && (strLJIILIIL = c0dhvLJIIIIZZ.LJIILIIL()) != null) {
                ECRouterService.INSTANCE.openSchema(getContext(), strLJIILIIL);
            }
        }
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        if (!Intrinsics.areEqual(str, "pic")) {
            str3 = "others";
        }
        Boolean bool = Boolean.FALSE;
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJIIJJI(c0de8, str3, null, null, bool, null, null);
        Context context2 = getContext();
        if (promotion != null && (promotionInfo = promotion.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        FeedProductEventTracker.LJJJJJL(c0de8, context2, null, "product_flow_under", str2, str, "window", productId);
    }
}
