package com.bytedance.android.ec.core.widget;

import X.C048U;
import X.C0XNL;
import X.C1886380z4z;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoBindConfig;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.model.live.LiveListSkinConfig;
import com.bytedance.android.ec.model.response.ECPromotionBottomBanner;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes7.dex */
public class ECPromotionImageView extends RoundedFrameLayout {
    public ECNetImageView eivBottomArrow;
    public String explainLottieFile;
    public LinearLayout explainingLayoutDouyinOrHotsoon;
    public int forceRadius;
    public ECLottieAnimationView lottieAnimationView;
    public LinearLayout mExplainingLayout;
    public ECExplainingView mExplainingView;
    public View mFgView;
    public ECNetImageView mPromotionBorderView;
    public ECDraweeView mPromotionImageView;
    public TextView mStatusTextView;
    public ECFrescoBindConfig promotionImageBindConfig;
    public TextView tvExplainBottom;

    public boolean com_bytedance_android_ec_core_widget_ECPromotionImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.android.ec.core.widget.RoundedFrameLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ec_core_widget_ECPromotionImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public View getExplaingingLayout() {
        return this.explainingLayoutDouyinOrHotsoon;
    }

    public static boolean isDouyinOrHotsoon() {
        return ECAppInfoService.INSTANCE.isAweme();
    }

    public int getImageRadius() {
        int i = this.forceRadius;
        if (i >= 0) {
            return i;
        }
        if (ECAppInfoService.INSTANCE.isHuoshan()) {
            return 8;
        }
        return 2;
    }

    public void setAnimation(String str) {
        this.explainLottieFile = str;
    }

    public void setPromotionImageBindConfig(ECFrescoBindConfig eCFrescoBindConfig) {
        this.promotionImageBindConfig = eCFrescoBindConfig;
    }

    public void setCallerContext(C1886380z4z c1886380z4z) {
        ImageExtensionsKt.LJJIIZ(this.mPromotionImageView, c1886380z4z);
    }

    public ECPromotionImageView(Context context) {
        super(context);
        this.forceRadius = -1;
        this.explainLottieFile = "ec_live_explain_lottie.json";
        init(context);
    }

    public void loadImage(String str) {
        ECFrescoHelper.LIZIZ(this.mPromotionImageView, str, -1, -1, this.promotionImageBindConfig);
        this.mStatusTextView.setVisibility(8);
        this.mExplainingLayout.setVisibility(8);
        this.explainingLayoutDouyinOrHotsoon.setVisibility(8);
    }

    public void loadImageWithBlock(String str) {
        loadImage(str);
        this.mStatusTextView.setText(R.string.__res_0x7f112745);
        this.mStatusTextView.setVisibility(0);
    }

    public void loadImageWithNoStock(String str) {
        loadImage(str);
        this.mStatusTextView.setText(R.string.__res_0x7f11288a);
        this.mStatusTextView.setVisibility(0);
    }

    public void loadImageWithPreheat(String str) {
        loadImage(str);
        this.mStatusTextView.setText(R.string.__res_0x7f112994);
        this.mStatusTextView.setVisibility(0);
    }

    public void loadImageWithSellOut(String str) {
        loadImage(str);
        this.mStatusTextView.setText(R.string.__res_0x7f1128d5);
        this.mStatusTextView.setVisibility(0);
    }

    public void loadImageWithSoldOut(String str) {
        loadImage(str);
        this.mStatusTextView.setText(R.string.__res_0x7f11293b);
        this.mStatusTextView.setVisibility(0);
    }

    public void loadImageWithUnderStock(String str) {
        loadImage(str);
        this.mStatusTextView.setText(R.string.__res_0x7f11298d);
        this.mStatusTextView.setVisibility(0);
    }

    public void setForceRadius(int i) {
        this.forceRadius = i;
        setRadius(DimensUtilKt.dp2Px(getContext(), this.forceRadius));
    }

    public void setPauseStatus(boolean z) {
        if (isDouyinOrHotsoon() && this.lottieAnimationView.getVisibility() == 0) {
            if (z) {
                this.lottieAnimationView.pauseAnimation();
            } else {
                this.lottieAnimationView.resumeAnimation();
            }
        }
    }

    public void loadBorderImage(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mPromotionBorderView.setVisibility(0);
            ECLiveImageUtils.loadPromotionSmallImage(this.mPromotionBorderView, str, getImageRadius(), android.R.color.transparent, null);
        } else {
            ECNetImageView eCNetImageView = this.mPromotionBorderView;
            if (eCNetImageView == null) {
                return;
            }
            eCNetImageView.setVisibility(8);
        }
    }

    private void init(Context context) {
        View.inflate(context, R.layout.__res_0x7f0d0dfe, this);
        this.mPromotionImageView = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kv2);
        this.mPromotionBorderView = (ECNetImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kv1);
        this.mStatusTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xh6);
        this.mExplainingLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ph2);
        this.mExplainingView = (ECExplainingView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gzb);
        this.explainingLayoutDouyinOrHotsoon = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h3o);
        this.lottieAnimationView = (ECLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h3n);
        this.mFgView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4ov_res_0x7f0ac6fe);
        this.eivBottomArrow = (ECNetImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hkw);
        this.tvExplainBottom = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1_x_res_0x7f0ab78d);
        this.explainingLayoutDouyinOrHotsoon.setVisibility(8);
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isHuoshan()) {
            this.mExplainingLayout.setBackgroundResource(R.drawable.__res_0x7f081a3c);
            this.mFgView.setBackgroundResource(R.drawable.__res_0x7f0819ed);
        } else if (eCAppInfoService.isDouyinAndDefault()) {
            this.mExplainingLayout.setVisibility(8);
            this.mStatusTextView.setTextSize(1, 13.0f);
        } else {
            this.mExplainingLayout.setBackgroundResource(R.drawable.__res_0x7f081a3b);
            this.mFgView.setBackgroundResource(R.drawable.__res_0x7f0819ec);
        }
        if (ECSettingKeys.getEC_PROMOTION_CARD_REMOVE_MASK()) {
            this.mFgView.setVisibility(8);
            ECDraweeView eCDraweeView = this.mPromotionImageView;
            if (eCDraweeView != null) {
                eCDraweeView.setBackgroundDrawable(null);
                this.mPromotionImageView.setPlaceholderImage(R.color.__res_0x7f061a07, ScalingUtils.ScaleType.CENTER_INSIDE);
            }
        }
        setRadius(DimensUtilKt.dp2Px(context, getImageRadius()));
    }

    public ECPromotionImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.forceRadius = -1;
        this.explainLottieFile = "ec_live_explain_lottie.json";
        init(context);
    }

    public static boolean com_bytedance_android_ec_core_widget_ECPromotionImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ECPromotionImageView eCPromotionImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(eCPromotionImageView.com_bytedance_android_ec_core_widget_ECPromotionImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, eCPromotionImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.ECPromotionImageView", "com_bytedance_android_ec_core_widget_ECPromotionImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void loadImageWithHint(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            loadImageWithSoldOut(str);
            return;
        }
        loadImage(str);
        TextView textView = this.mStatusTextView;
        textView.setText(textView.getContext().getString(R.string.__res_0x7f11293a, str2));
        this.mStatusTextView.setVisibility(0);
    }

    public void setBottomBannerInfo(boolean z, ECPromotionBottomBanner eCPromotionBottomBanner) {
        if (z && eCPromotionBottomBanner != null) {
            this.eivBottomArrow.setVisibility(0);
            this.tvExplainBottom.setText(eCPromotionBottomBanner.getText());
            ECLiveImageUtils.bindImageToTargetSize((SimpleDraweeView) this.eivBottomArrow, eCPromotionBottomBanner.getRightIcon(), true);
        } else {
            this.eivBottomArrow.setVisibility(8);
            TextView textView = this.tvExplainBottom;
            textView.setText(PluginResourcesKt.string(textView.getContext(), R.string.__res_0x7f1127c9));
        }
    }

    public void setStatusOnExplaining(boolean z, int i) {
        if (isDouyinOrHotsoon()) {
            this.explainingLayoutDouyinOrHotsoon.setVisibility(0);
            if (z) {
                this.lottieAnimationView.setVisibility(8);
                this.lottieAnimationView.clearAnimation();
                return;
            }
            this.lottieAnimationView.setVisibility(0);
            this.lottieAnimationView.setAnimation(this.explainLottieFile);
            if (i == 1) {
                return;
            }
            this.lottieAnimationView.playAnimation();
            this.lottieAnimationView.loop(true);
            return;
        }
        this.mExplainingLayout.setVisibility(0);
        if (i == 0) {
            C048U c048u = this.mExplainingView.a;
            c048u.k = true;
            c048u.invalidate();
        } else {
            if (i != 1) {
                return;
            }
            this.mExplainingView.a.k = false;
        }
    }

    public void setLiveListSkin(LiveListSkinConfig liveListSkinConfig, int i) {
        if (liveListSkinConfig.getBkgColor() != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(liveListSkinConfig.getBkgColor().intValue());
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 2.0f, 2.0f, 2.0f, 2.0f, 0.0f, 0.0f});
            this.explainingLayoutDouyinOrHotsoon.setBackgroundDrawable(gradientDrawable);
        }
        if (liveListSkinConfig.getTextColor() != null) {
            this.tvExplainBottom.setTextColor(liveListSkinConfig.getTextColor().intValue());
        }
        if (liveListSkinConfig.getFilePath() != null && this.lottieAnimationView.getVisibility() == 0) {
            ECLottieAnimationView eCLottieAnimationView = this.lottieAnimationView;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(liveListSkinConfig.getFilePath());
            sb.append(".json");
            eCLottieAnimationView.setAnimation(StringBuilderCache.release(sb));
            if (i != 1) {
                this.lottieAnimationView.playAnimation();
                this.lottieAnimationView.loop(true);
            }
        }
    }

    public ECPromotionImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.forceRadius = -1;
        this.explainLottieFile = "ec_live_explain_lottie.json";
        init(context);
    }
}
