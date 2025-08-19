package X;

import O.O;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$CusTextStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$LayoutStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedLinearLayout;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.product.ProductTextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N3B, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N3B extends ECRoundedLinearLayout {
    public final ProductTextView c;
    public final ECRoundedLinearLayout d;
    public final SimpleDraweeView e;
    public float f;
    public CommonModel$CusTextStyle g;
    public CommonModel$LayoutStyle h;

    @Override // com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedLinearLayout, com.bytedance.android.ec.hybrid.list.view.ECPredictHeightLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.ret3", "com_bytedance_android_shopping_mall_homepage_card_common_ReturnRewardBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setRewardLayoutBackground(String themeColor) {
        Intrinsics.checkNotNullParameter(themeColor, "themeColor");
        try {
            this.d.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(themeColor));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.ret3", "serewlayba", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, O.C("an error occurs when parsing color ", themeColor));
        }
    }

    public final void setViewScale(float f) {
        int iIntValue;
        Integer fontSize;
        this.f = f;
        ProductTextView productTextView = this.c;
        CommonModel$CusTextStyle commonModel$CusTextStyle = this.g;
        if (commonModel$CusTextStyle != null && (fontSize = commonModel$CusTextStyle.getFontSize()) != null) {
            iIntValue = fontSize.intValue();
        } else {
            iIntValue = 13;
        }
        productTextView.setTextSize(1, iIntValue * f);
        ToolsKt.LJJI(this.e, f, this.h, Integer.valueOf(C589700Mxp.LIZLLL(14)), Integer.valueOf(C589700Mxp.LIZLLL(14)), null, null, Integer.valueOf(C589700Mxp.LIZLLL(2)), null, false, null, 944);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0N3B(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = 1.0f;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3443, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qgi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ProductTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qgk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ECRoundedLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qgj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
