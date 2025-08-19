package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.ECNetImageView;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.CampaignProgress;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.view.ECNewCountDownView;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0OOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623010OOy extends LinearLayout {
    public final LivePromotionCardArgument a;
    public ECUIPromotion b;
    public final ECNetImageView c;
    public final TextView d;
    public final ECNewCountDownView e;
    public StringBuilder f;
    public boolean g;
    public final C623040OPb h;
    public final C0OP5 i;

    public final void LIZIZ() {
        setVisibility(8);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
    }

    public final Drawable LIZ() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LIZIZ(Float.valueOf(2.0f)));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        gradientDrawable.setStroke(2, PluginResourcesKt.color(context, R.color.__res_0x7f06193d));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        gradientDrawable.setColor(PluginResourcesKt.color(context2, R.color.__res_0x7f061918));
        return gradientDrawable;
    }

    public final void LIZJ() {
        this.b = null;
        IPromotionCardTickManager iPromotionCardTickManagerTickManager = this.a.getContainerHandler().tickManager();
        if (iPromotionCardTickManagerTickManager == null) {
            iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
        }
        iPromotionCardTickManagerTickManager.unRegisterTickListener(this.h);
        IPromotionCardTickManager iPromotionCardTickManagerTickManager2 = this.a.getContainerHandler().tickManager();
        if (iPromotionCardTickManagerTickManager2 == null) {
            iPromotionCardTickManagerTickManager2 = C622590ONi.LIZ;
        }
        iPromotionCardTickManagerTickManager2.unRegisterTickListener(this.i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.v.ECActivityLabelView", "com_bytedance_android_livesdk_livecommerce_promotion_card_view_ECActivityLabelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0OPb] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0OP5] */
    public C623010OOy(Context context, LivePromotionCardArgs argument) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.a = argument;
        this.h = new TickListener() { // from class: X.0OPb
            @Override // com.bytedance.android.shopping.api.common.TickListener
            public final boolean onTick(long j) {
                ECUICampaign campaign;
                ECUIPromotion eCUIPromotion = this.a.b;
                if (eCUIPromotion != null && (campaign = eCUIPromotion.getCampaign()) != null) {
                    C623010OOy c623010OOy = this.a;
                    if (campaign.isCampaignNotStarted() || campaign.inCampaignTime()) {
                        c623010OOy.LIZLLL(campaign, j, c623010OOy.f);
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
        this.i = new TickListener() { // from class: X.0OP5
            @Override // com.bytedance.android.shopping.api.common.TickListener
            public final boolean onTick(long j) {
                ECUICampaign campaign;
                String promotionId;
                String promotionId2;
                ECUIPromotion eCUIPromotion = this.a.b;
                if (eCUIPromotion != null && (campaign = eCUIPromotion.getCampaign()) != null) {
                    C623010OOy c623010OOy = this.a;
                    if (campaign.isCampaignNotStarted()) {
                        c623010OOy.LJ(campaign, campaign.progressEndTime - j, c623010OOy.f);
                        c623010OOy.g = true;
                        return true;
                    }
                    String str = "";
                    if (campaign.inCampaignTime()) {
                        c623010OOy.LJ(campaign, campaign.progressEndTime - j, c623010OOy.f);
                        if (c623010OOy.g) {
                            ILivePromotionCardContainerHandler containerHandler = c623010OOy.a.getContainerHandler();
                            ECUIPromotion eCUIPromotion2 = c623010OOy.b;
                            if (eCUIPromotion2 != null && (promotionId2 = eCUIPromotion2.getPromotionId()) != null) {
                                str = promotionId2;
                            }
                            containerHandler.getPromotionById(str, 40, true);
                            c623010OOy.g = false;
                        }
                        return true;
                    }
                    if (campaign.shouldUpdateCampaign()) {
                        ILivePromotionCardContainerHandler containerHandler2 = c623010OOy.a.getContainerHandler();
                        ECUIPromotion eCUIPromotion3 = c623010OOy.b;
                        if (eCUIPromotion3 != null && (promotionId = eCUIPromotion3.getPromotionId()) != null) {
                            str = promotionId;
                        }
                        containerHandler2.getPromotionById(str, 41, false);
                    }
                }
                return false;
            }
        };
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3487, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-2, UtilityKotlinExtentionsKt.LIZJ(16)));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ECNetImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w4t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (ECNewCountDownView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public final void LIZLLL(ECUICampaign eCUICampaign, long j, StringBuilder sb) {
        float f;
        boolean z;
        if (eCUICampaign != null) {
            ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
            if (eCLiveABUtils.getECOM_LIVE_ACTIVITY_LABEL_STOCK() || eCUICampaign.stock > 0) {
                if (eCLiveABUtils.getECOM_LIVE_ACTIVITY_LABEL_STOCK() && eCUICampaign.stock <= 0) {
                    f = 0.0f;
                } else {
                    f = ((eCUICampaign.leftStock * 1.0f) / eCUICampaign.stock) * 100;
                }
                long j2 = eCUICampaign.endTime - j;
                if (eCUICampaign.startTime < j) {
                    z = true;
                } else {
                    z = false;
                }
                if (j2 >= 86400000 || (!eCLiveABUtils.getECOM_LIVE_ACTIVITY_LABEL_STOCK() && f <= 10.0f)) {
                    this.e.setText(eCUICampaign.progressText);
                    if (sb != null) {
                        sb.append(eCUICampaign.progressText);
                        return;
                    }
                    return;
                }
                if (!z) {
                    ECNewCountDownView eCNewCountDownView = this.e;
                    long j3 = eCUICampaign.startTime - j;
                    String progressText = eCUICampaign.progressText;
                    Intrinsics.checkNotNullExpressionValue(progressText, "progressText");
                    ECNewCountDownView.LJIJJ(eCNewCountDownView, j3, progressText, 10);
                    return;
                }
                ECNewCountDownView.LJIJJ(this.e, eCUICampaign.endTime - j, null, 14);
            }
        }
    }

    public final void LJ(ECUICampaign eCUICampaign, long j, StringBuilder sb) {
        if (eCUICampaign != null && eCUICampaign.progress != null && eCUICampaign.stock > 0) {
            CampaignProgress campaignProgress = eCUICampaign.progress;
            if (campaignProgress.getCountDown() == null) {
                if (!TextUtils.isEmpty(campaignProgress.getRightText())) {
                    this.e.setText(campaignProgress.getRightText());
                    if (sb != null && !StringsKt__StringsKt.contains$default((CharSequence) sb, (CharSequence) String.valueOf(campaignProgress.getRightText()), false, 2, (Object) null)) {
                        sb.append(campaignProgress.getRightText());
                    }
                    setVisibility(0);
                    this.d.setVisibility(0);
                    this.e.setVisibility(0);
                    return;
                }
                LIZIZ();
                return;
            }
            if (j > 0) {
                ECNewCountDownView eCNewCountDownView = this.e;
                String rightText = campaignProgress.getRightText();
                if (rightText == null) {
                    rightText = "";
                }
                ECNewCountDownView.LJIJJ(eCNewCountDownView, j, rightText, 10);
                setVisibility(0);
                this.d.setVisibility(0);
                this.e.setVisibility(0);
                return;
            }
            LIZIZ();
            return;
        }
        LIZIZ();
    }
}
