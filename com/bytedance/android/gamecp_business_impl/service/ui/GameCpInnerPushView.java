package com.bytedance.android.gamecp_business_impl.service.ui;

import X.C0XNL;
import X.C12XM;
import android.view.MotionEvent;
import com.bytedance.android.gamecp_business_impl.service.model.GameCpInnerPushInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS1024S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameCpInnerPushView extends BaseBannerViewNormative {
    public static final C12XM Companion = new C12XM();
    public GameCpInnerPushInfo mInfo;
    public final Function0<Unit> mRootViewClickListener;

    public boolean com_bytedance_android_gamecp_business_impl_service_ui_GameCpInnerPushView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_gamecp_business_impl_service_ui_GameCpInnerPushView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.PUSH;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.mRootViewClickListener;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        logInnerPush("show");
    }

    private final Map<String, String> getTrackExtra() {
        String gameId;
        String gameName;
        GameCpInnerPushInfo gameCpInnerPushInfo = this.mInfo;
        String str = "";
        if (gameCpInnerPushInfo == null || (gameId = gameCpInnerPushInfo.getGameId()) == null) {
            gameId = "";
        }
        GameCpInnerPushInfo gameCpInnerPushInfo2 = this.mInfo;
        if (gameCpInnerPushInfo2 != null && (gameName = gameCpInnerPushInfo2.getGameName()) != null) {
            str = gameName;
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("game_id", gameId), TuplesKt.to("game_name", str), TuplesKt.to("copy_writing", "clean_cache"));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public NormativeBannerMobParams providerMobParams() {
        return new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
    }

    public final void logInnerPush(String str) {
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).logInnerPush(new InnerPushMobParams(str, getTrackExtra(), ""), null);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public void bindBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof GameCpInnerPushInfo)) {
            return;
        }
        GameCpInnerPushInfo gameCpInnerPushInfo = (GameCpInnerPushInfo) content;
        this.mInfo = gameCpInnerPushInfo;
        String title = gameCpInnerPushInfo.getTitle();
        if (title != null) {
            BaseBannerViewNormative.setTitleMain$default(this, title, 0, 2, null);
        }
        BaseBannerViewNormative.setDescriptionMain$default(this, gameCpInnerPushInfo.getContent(), false, 0, 6, null);
        String buttonText = gameCpInnerPushInfo.getButtonText();
        if (buttonText != null) {
            BaseBannerViewNormative.setTailText$default(this, buttonText, false, false, 6, null);
        }
        setAvatarStyle("square_42");
        BaseBannerViewNormative.setAvatarLeftImgRes$default(this, gameCpInnerPushInfo.getIconUrl(), (AvatarResType) null, (String) null, 6, (Object) null);
        setTailTextClickListener(new ALambdaS1024S0100000_39(this, 3));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameCpInnerPushView(IInnerPushHandler handler, Function0<Unit> mRootViewClickListener) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(mRootViewClickListener, "mRootViewClickListener");
        this.mRootViewClickListener = mRootViewClickListener;
    }

    public static boolean com_bytedance_android_gamecp_business_impl_service_ui_GameCpInnerPushView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(GameCpInnerPushView gameCpInnerPushView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(gameCpInnerPushView.com_bytedance_android_gamecp_business_impl_service_ui_GameCpInnerPushView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, gameCpInnerPushView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ui.GameCpInnerPushView", "com_bytedance_android_gamecp_business_impl_service_ui_GameCpInnerPushView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
