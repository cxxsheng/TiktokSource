package com.bytedance.android.gamecp_business_impl.service.cloudgame;

import X.C0XNL;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1024S0100000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CloudGameQueueBanner extends BaseBannerViewNormative {
    public static final /* synthetic */ int c = 0;
    public CloudGameQueueBannerInfo a;
    public final Function0<Unit> b;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        Function0<Unit> onWindowShow;
        super.onWindowShow();
        CloudGameQueueBannerInfo cloudGameQueueBannerInfo = this.a;
        if (cloudGameQueueBannerInfo != null && (onWindowShow = cloudGameQueueBannerInfo.getOnWindowShow()) != null) {
            onWindowShow.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() {
        return new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudGameQueueBanner(CloudGameQueuePush handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.b = new ALambdaS870S0100000_39(this, 170);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismiss(boolean z) {
        Function1<Boolean, Unit> onWindowDismiss;
        super.onWindowDismiss(z);
        CloudGameQueueBannerInfo cloudGameQueueBannerInfo = this.a;
        if (cloudGameQueueBannerInfo != null && (onWindowDismiss = cloudGameQueueBannerInfo.getOnWindowDismiss()) != null) {
            onWindowDismiss.invoke(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final void bindBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof CloudGameQueueBannerInfo)) {
            return;
        }
        CloudGameQueueBannerInfo cloudGameQueueBannerInfo = (CloudGameQueueBannerInfo) content;
        this.a = cloudGameQueueBannerInfo;
        BaseBannerViewNormative.setTitleMain$default(this, "云游戏排队完成", 0, 2, null);
        BaseBannerViewNormative.setDescriptionMain$default(this, "请尽快进入游戏，30s后排队失效", false, 0, 6, null);
        BaseBannerViewNormative.setTailText$default(this, "进入", false, false, 6, null);
        setAvatarStyle("square_48");
        BaseBannerViewNormative.setAvatarLeftImgRes$default(this, cloudGameQueueBannerInfo.getGameIcon(), (AvatarResType) null, (String) null, 6, (Object) null);
        setTailTextClickListener(new ALambdaS1024S0100000_39(this, 2));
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
                CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.CloudGameQueueBanner", "com_bytedance_android_gamecp_business_impl_service_cloudgame_CloudGameQueueBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
