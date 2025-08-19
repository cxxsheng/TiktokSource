package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationNoticeBannerInfo;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247101CqX extends BaseBannerViewNormative {
    public static final /* synthetic */ int c = 0;
    public final AICreationNoticeBannerInfo a;
    public final Function0<Unit> b;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        super.onWindowShow();
        Function0<Unit> onShow = this.a.getOnShow();
        if (onShow != null) {
            onShow.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() {
        String str;
        NormativeBannerMobParams normativeBannerMobParams = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
        if (Intrinsics.areEqual(this.a.isFinish(), Boolean.TRUE)) {
            Map<String, String> generalParams = normativeBannerMobParams.getGeneralParams();
            if (this.a.isErrorStatus()) {
                str = "ai_failed_retry";
            } else {
                str = "ai_create_finish";
            }
            generalParams.put("chat_type", str);
            normativeBannerMobParams.getGeneralParams().put("ai_type", String.valueOf(this.a.getAiType()));
        }
        return normativeBannerMobParams;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismiss(boolean z) {
        super.onWindowDismiss(z);
        Function0<Unit> onDismiss = this.a.getOnDismiss();
        if (onDismiss != null) {
            onDismiss.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.AICreationQueueBannerView", "com_ss_android_ugc_aweme_servicimpl_aicreation_queue_AICreationQueueBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final void bindBannerContent(BannerInfo content) {
        AICreationNoticeBannerInfo aICreationNoticeBannerInfo;
        Intrinsics.checkNotNullParameter(content, "content");
        if ((content instanceof AICreationNoticeBannerInfo) && (aICreationNoticeBannerInfo = (AICreationNoticeBannerInfo) content) != null) {
            setAvatarStyle("rectangle");
            BaseBannerViewNormative.setAvatarLeftImgRes$default(this, aICreationNoticeBannerInfo.getLeftImagePath(), AvatarResType.STATIC, (String) null, 4, (Object) null);
            BaseBannerViewNormative.setTitleMain$default(this, aICreationNoticeBannerInfo.getFirstLineText(), 0, 2, null);
            BaseBannerViewNormative.setDescriptionFirst$default(this, aICreationNoticeBannerInfo.getSecondLineText(), 0, 2, null);
            String tailText = aICreationNoticeBannerInfo.getTailText();
            if (tailText != null) {
                BaseBannerViewNormative.setTailText$default(this, tailText, false, false, 6, null);
            }
            Function3<View, View, View, Unit> tailClickListener = aICreationNoticeBannerInfo.getTailClickListener();
            if (tailClickListener != null) {
                setTailTextClickListener(tailClickListener);
            }
            if (AIGCRetryConfig.LIZ() && aICreationNoticeBannerInfo.isErrorStatus()) {
                setAvatarIconImgRes(R.drawable.__res_0x7f082a4d, 1);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2247101CqX(AICreationNoticeBannerInfo bannerInfo, C417750GJm handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(bannerInfo, "bannerInfo");
        this.a = bannerInfo;
        this.b = new ALambdaS879S0100000_48(this, 507);
    }
}
