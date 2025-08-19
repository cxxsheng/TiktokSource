package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView;
import com.bytedance.android.shopping.feed.widget.inflowcardtitle.InFlowCardTitleView;
import com.bytedance.android.shopping.feed.widget.inflowsellingpoint.InFlowSellingPointAreaView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DJO, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0DJO extends FrameLayout {
    public C0DKY a;
    public Map<String, String> b;
    public C0DE8 c;
    public AnchorV3Param d;
    public ViewGroup e;
    public ECDraweeView f;
    public InFlowCardTitleView g;
    public InFlowSellingPointAreaView h;
    public PriceView i;
    public InflowFeedBottomBarView j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1504m;

    public abstract int getLayout();

    public final AnchorV3Param getAnchorV3Param() {
        return this.d;
    }

    public final boolean getCheckFullTopBarType() {
        return this.l;
    }

    public final ViewGroup getContainer() {
        return this.e;
    }

    public final C0DE8 getData() {
        return this.c;
    }

    public final String getInflowMainCardLocationType() {
        return this.k;
    }

    public final InflowFeedBottomBarView getInflowSearchBuyBtn() {
        return this.j;
    }

    public final PriceView getInflowSearchPrice() {
        return this.i;
    }

    public final ECDraweeView getInflowSearchProductPic() {
        return this.f;
    }

    public final InFlowSellingPointAreaView getInflowSearchProductSellingPoint() {
        return this.h;
    }

    public final InFlowCardTitleView getInflowSearchProductTitle() {
        return this.g;
    }

    public final Map<String, String> getLogExtra() {
        return this.b;
    }

    public final C0DKY getViewListener() {
        return this.a;
    }

    public void LIZJ() {
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        InFlowSellingPointAreaView inFlowSellingPointAreaView;
        C0DE8 c0de8 = this.c;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (inFlowSellingPointAreaView = this.h) != null) {
            inFlowSellingPointAreaView.setContentColor(R.color.__res_0x7f060b03);
            inFlowSellingPointAreaView.setSellTextSize(11.0f);
            inFlowSellingPointAreaView.setSellTextStyle(400);
            inFlowSellingPointAreaView.LIZ(c0de8, promotionInfo, this.d);
        }
    }

    public final Drawable getBackGroundDrawable() {
        try {
            InflowFeedBottomBarView inflowFeedBottomBarView = this.j;
            boolean z = false;
            if (inflowFeedBottomBarView != null && inflowFeedBottomBarView.getBuyButtonActivityType() == 8) {
                z = true;
            }
            if (!z) {
                return getResources().getDrawable(R.drawable.__res_0x7f0818e5);
            }
            return getResources().getDrawable(R.drawable.__res_0x7f080418);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pho7.v.top.bas143", "gbacgrodra1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void setAnchorV3Param(AnchorV3Param anchorV3Param) {
        this.d = anchorV3Param;
    }

    public final void setCheckFullTopBarType(boolean z) {
        this.l = z;
    }

    public final void setContainer(ViewGroup viewGroup) {
        this.e = viewGroup;
    }

    public final void setData(C0DE8 c0de8) {
        this.c = c0de8;
    }

    public final void setInflowSearchBuyBtn(InflowFeedBottomBarView inflowFeedBottomBarView) {
        this.j = inflowFeedBottomBarView;
    }

    public final void setInflowSearchPrice(PriceView priceView) {
        this.i = priceView;
    }

    public final void setInflowSearchProductPic(ECDraweeView eCDraweeView) {
        this.f = eCDraweeView;
    }

    public final void setInflowSearchProductSellingPoint(InFlowSellingPointAreaView inFlowSellingPointAreaView) {
        this.h = inFlowSellingPointAreaView;
    }

    public final void setInflowSearchProductTitle(InFlowCardTitleView inFlowCardTitleView) {
        this.g = inFlowCardTitleView;
    }

    public final void setLogExtra(Map<String, String> map) {
        this.b = map;
    }

    public final void setViewListener(C0DKY c0dky) {
        this.a = c0dky;
    }

    public final void setInflowMainCardLocationType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.k = str;
    }

    public final void setContainerAlpha(float f) {
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.setAlpha(f);
        }
        if (f == 1.0f && !this.f1504m) {
            this.f1504m = true;
            C0DKY c0dky = this.a;
            if (c0dky != null) {
                c0dky.LIZIZ(this.c, this.k);
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pho7.v.top.bas143", "com_bytedance_android_shopping_feed_photofindsimilar_view_topview_BaseTopView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r1 = r2.k
            com.bytedance.android.shopping.feed.photofindsimilar.enums.InflowMainCardLocationType r0 = com.bytedance.android.shopping.feed.photofindsimilar.enums.InflowMainCardLocationType.FULL_TOP_BAR
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r1 = ""
            if (r0 == 0) goto L15
            boolean r0 = r2.l
            if (r0 == 0) goto L15
            return r1
        L15:
            if (r4 == 0) goto L42
            int r0 = r4.length()
            if (r0 == 0) goto L3b
            if (r3 == 0) goto L39
            int r0 = r3.length()
            if (r0 == 0) goto L39
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = "  "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L38:
            return r3
        L39:
            if (r4 == 0) goto L42
        L3b:
            int r0 = r4.length()
            if (r0 == 0) goto L42
            return r4
        L42:
            if (r3 == 0) goto L4a
            int r0 = r3.length()
            if (r0 != 0) goto L38
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DJO.LIZIZ(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DJO(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = "";
        this.l = true;
        ShoppingAsyncInflater.Companion.get(context).getView(getLayout(), this, true);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        this.f = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ltf);
        this.g = (InFlowCardTitleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lth);
        this.h = (InFlowSellingPointAreaView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ltg);
        this.i = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lte);
        this.j = (InflowFeedBottomBarView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ltc);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZ(X.C0DE8 r25, X.C340760DHj r26, java.util.Map r27) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DJO.LIZ(X.0DE8, X.0DHj, java.util.Map):void");
    }
}
