package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.v2;

import X.AbstractC1680730tjI;
import X.AbstractC1680750tjK;
import X.C1680550tj0;
import X.C1680630tj8;
import X.C1680640tj9;
import X.C1680690tjE;
import X.C1680710tjG;
import X.C1680720tjH;
import X.C1680880tjX;
import X.C1680890tjY;
import X.C1680930tjc;
import X.C1680990tji;
import X.C1EWE;
import X.C646030PFm;
import X.InterfaceC1680580tj3;
import X.InterfaceC197443126s;
import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.service.ILiveCloudGameTraceMonitor;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectPlayCloudGameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.SubcategorySubscribeInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.SubscribeStatus;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.SubscriptionConfig;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.instance.DirectPlayCGDataManager;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.instance.DirectPlayCGUiManager;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.LaunchStage;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.v2.DirectPlayCloudGameInstanceV2;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.viewmodel.DirectPlayCGCardViewModel;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class DirectPlayCloudGameInstanceV2 implements InterfaceC1680580tj3 {
    public final C1680720tjH LIZ;
    public IXPlayApiForLive LIZIZ;
    public final CompositeDisposable LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final C1680880tjX LJFF;
    public final C1680690tjE LJI;

    @Override // X.InterfaceC1680580tj3
    public final C1680690tjE LIZIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1680580tj3
    public final C1680720tjH LIZLLL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1680580tj3
    public final boolean LJ() {
        return LJIILL().LIZLLL;
    }

    @Override // X.InterfaceC1680580tj3
    public final boolean LJI() {
        return LJIILL().LIZIZ;
    }

    @Override // X.InterfaceC1680580tj3
    public final boolean LJIIJ() {
        return LJIILL().LIZJ;
    }

    @Override // X.InterfaceC1680580tj3
    public final Bitmap LJII() {
        return ((DirectPlayCGUiManager) this.LIZLLL.getValue()).LJFF;
    }

    @Override // X.InterfaceC1680580tj3
    public final void LJIIJJI() throws JSONException {
        ((DirectPlayCGUiManager) this.LIZLLL.getValue()).LIZIZ();
    }

    public final String LJIILJJIL() {
        Aweme aweme = this.LIZ.LIZIZ;
        if (aweme != null) {
            return aweme.getAid();
        }
        return null;
    }

    public final DirectPlayCGDataManager LJIILL() {
        return (DirectPlayCGDataManager) this.LJ.getValue();
    }

    @Override // X.InterfaceC1680580tj3
    public final void pause() {
        IXPlayApiForLive iXPlayApiForLive = this.LIZIZ;
        if (iXPlayApiForLive != null && iXPlayApiForLive.isPlaying()) {
            iXPlayApiForLive.pausePlay();
        }
    }

    @Override // X.InterfaceC1680580tj3
    public final void resume() {
        IXPlayApiForLive iXPlayApiForLive = this.LIZIZ;
        if (iXPlayApiForLive != null && !iXPlayApiForLive.isPlaying()) {
            iXPlayApiForLive.resumePlay();
        }
    }

    @Override // X.InterfaceC1680580tj3
    public final View getRenderView() {
        IXPlayApiForLive iXPlayApiForLive = this.LIZIZ;
        if (iXPlayApiForLive != null && iXPlayApiForLive.hasInit()) {
            IXPlayApiForLive iXPlayApiForLive2 = this.LIZIZ;
            if (iXPlayApiForLive2 == null) {
                return null;
            }
            return iXPlayApiForLive2.getView();
        }
        C1EWE.LIZIZ(6, "DirectPlayInstanceV2", "getRenderView ->>> xplay is null or xplay is not init.");
        return null;
    }

    @Override // X.InterfaceC1680580tj3
    public final void LIZ() {
        if (!LJIILL().LIZIZ) {
            LJIILL().LIZIZ = true;
        }
        IXPlayApiForLive iXPlayApiForLive = this.LIZIZ;
        if (iXPlayApiForLive != null && !iXPlayApiForLive.isEnableAudio()) {
            C1EWE.LIZIZ(4, "DirectPlayInstanceV2", "开启音频 ->>>");
            IXPlayApiForLive iXPlayApiForLive2 = this.LIZIZ;
            if (iXPlayApiForLive2 != null) {
                iXPlayApiForLive2.enableAudio(true);
            }
        }
    }

    @Override // X.InterfaceC1680580tj3
    public final void LJFF() {
        Object c1680630tj8;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBackupState ->>> aid = ");
        sb.append(LJIILJJIL());
        C1EWE.LIZIZ(4, "DirectPlayInstanceV2", StringBuilderCache.release(sb));
        String strLJIILJJIL = LJIILJJIL();
        if (LJIILL().LIZIZ) {
            c1680630tj8 = new C1680630tj8(true);
        } else {
            c1680630tj8 = C1680640tj9.LIZ;
        }
        C1680550tj0.LIZ(c1680630tj8, strLJIILJJIL);
        LJIIIIZZ();
    }

    @Override // X.InterfaceC1680580tj3
    public final void release() {
        Bitmap bitmap;
        Bitmap bitmap2;
        LJIIIIZZ();
        DirectPlayCGUiManager directPlayCGUiManager = (DirectPlayCGUiManager) this.LIZLLL.getValue();
        directPlayCGUiManager.LJ.clear();
        if (directPlayCGUiManager.LJFF != null && (bitmap = directPlayCGUiManager.LJFF) != null && !bitmap.isRecycled() && (bitmap2 = directPlayCGUiManager.LJFF) != null) {
            bitmap2.recycle();
        }
        directPlayCGUiManager.LJFF = null;
        this.LIZJ.dispose();
    }

    @Override // X.InterfaceC1680580tj3
    public final void unsubscribe() {
        QLiveData<Pair<String, Boolean>> qLiveData;
        GameInfo gameInfo = this.LIZ.LIZJ.getGameInfo();
        if (gameInfo != null) {
            gameInfo.setSubscribeStatus(SubscribeStatus.UNSUBSCRIBE.getValue());
        }
        DirectPlayCGCardViewModel directPlayCGCardViewModelLIZLLL = C1680550tj0.LIZLLL();
        if (directPlayCGCardViewModelLIZLLL != null && (qLiveData = directPlayCGCardViewModelLIZLLL.f) != null) {
            qLiveData.setValue(new Pair<>(LJIILJJIL(), Boolean.FALSE));
        }
    }

    @Override // X.InterfaceC1680580tj3
    public final void LIZJ() {
        AbstractC1680730tjI abstractC1680730tjILIZ;
        boolean z;
        C1680990tji<String, AbstractC1680730tjI> c1680990tji;
        Activity topActivity = HostProxy.getHostService().getHostAppService().getTopActivity();
        if (topActivity == null) {
            return;
        }
        DirectPlayCGCardViewModel directPlayCGCardViewModelLIZLLL = C1680550tj0.LIZLLL();
        IXPlayApiForLive iXPlayApiForLive = null;
        if (directPlayCGCardViewModelLIZLLL != null && (c1680990tji = directPlayCGCardViewModelLIZLLL.d) != null) {
            abstractC1680730tjILIZ = c1680990tji.LIZ(LJIILJJIL());
        } else {
            abstractC1680730tjILIZ = null;
        }
        if ((abstractC1680730tjILIZ instanceof C1680630tj8) && !((C1680630tj8) abstractC1680730tjILIZ).LIZ) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterGame ->>> aid = ");
        sb.append(LJIILJJIL());
        sb.append(", needInjected = ");
        sb.append(z);
        C1EWE.LIZIZ(4, "DirectPlayInstanceV2", StringBuilderCache.release(sb));
        IGameCpCloudGameService iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService != null) {
            String strLIZ = LJIILL().LIZ(this.LIZ.LIZLLL, true);
            if (z) {
                iXPlayApiForLive = this.LIZIZ;
            }
            iGameCpCloudGameService.openCloudGame(topActivity, strLIZ, null, null, iXPlayApiForLive, null);
        }
    }

    @Override // X.InterfaceC1680580tj3
    public final void LJIIIIZZ() {
        String gameId;
        if (this.LIZIZ == null) {
            C1EWE.LIZIZ(6, "DirectPlayInstanceV2", "clearXPlayRelative ->>> xplayImpl is null.");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearXPlayRelative ->>>> ");
        sb.append(this);
        C1EWE.LIZIZ(4, "DirectPlayInstanceV2", StringBuilderCache.release(sb));
        IXPlayApiForLive iXPlayApiForLive = this.LIZIZ;
        if (iXPlayApiForLive != null) {
            iXPlayApiForLive.stop(true);
        }
        IGameCpCloudGameService iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService != null) {
            GameInfo gameInfo = this.LIZ.LIZJ.getGameInfo();
            if (gameInfo == null || (gameId = gameInfo.getGameId()) == null) {
                gameId = "";
            }
            iGameCpCloudGameService.clearRuntime(gameId);
        }
        this.LIZIZ = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    @Override // X.InterfaceC1680580tj3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> LJIIIZ() {
        /*
            r4 = this;
            com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.instance.DirectPlayCGDataManager r0 = r4.LJIILL()
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r2 = r0.LJ
            java.lang.Object r0 = r2.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r1 == 0) goto L25
            if (r0 == 0) goto L25
            com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.instance.DirectPlayCGDataManager r0 = r4.LJIILL()
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r0 = r0.LJ
            return r0
        L25:
            java.lang.Class<com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService> r0 = com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService.class
            X.0PEI r1 = X.C646030PFm.LIZ(r0)
            com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService r1 = (com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService) r1
            if (r1 == 0) goto L57
            X.0tjH r0 = r4.LIZ
            com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectPlayCloudGameInfo r0 = r0.LIZJ
            com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameInfo r0 = r0.getGameInfo()
            if (r0 == 0) goto L3f
            java.lang.String r0 = r0.getGameId()
            if (r0 != 0) goto L41
        L3f:
            java.lang.String r0 = ""
        L41:
            X.0eU9 r0 = r1.getDirectPlayCardInfo(r0)
            if (r0 == 0) goto L57
            kotlin.Pair r2 = r0.LIZ()
            if (r2 == 0) goto L57
        L4d:
            com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.instance.DirectPlayCGDataManager r0 = r4.LJIILL()
            r0.getClass()
            r0.LJ = r2
            return r2
        L57:
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostAppService r0 = r0.getHostAppService()
            android.app.Activity r3 = r0.getResumedActivity()
            X.0tjH r0 = r4.LIZ
            com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectPlayCloudGameInfo r0 = r0.LIZJ
            com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameInfo r0 = r0.getGameInfo()
            if (r0 == 0) goto La5
            int r1 = r0.getGameOrientation()
        L71:
            com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameOrientation r0 = com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameOrientation.LANDSCAPE
            int r0 = r0.getValue()
            if (r1 != r0) goto La3
            r1 = 1
        L7a:
            int r2 = com.bytedance.android.live.core.utils.ScreenUtils.getRealScreenWidth(r3)
            int r0 = com.bytedance.android.live.core.utils.ScreenUtils.getRealScreenHeight(r3)
            if (r1 == 0) goto L9a
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r2, r0)
        L8c:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
            goto L4d
        L9a:
            int r1 = kotlin.ranges.RangesKt.coerceAtMost(r2, r0)
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
            goto L8c
        La3:
            r1 = 0
            goto L7a
        La5:
            com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameOrientation r0 = com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameOrientation.UNKNOWN
            int r1 = r0.getValue()
            goto L71
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.v2.DirectPlayCloudGameInstanceV2.LJIIIZ():kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL() {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.v2.DirectPlayCloudGameInstanceV2.LJIILLIIL():void");
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0tjX] */
    public DirectPlayCloudGameInstanceV2(C1680720tjH feedPlayContext) {
        Intrinsics.checkNotNullParameter(feedPlayContext, "feedPlayContext");
        this.LIZ = feedPlayContext;
        this.LIZJ = new CompositeDisposable();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 3));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 2));
        this.LJFF = new InterfaceC197443126s() { // from class: X.0tjX
            @Override // X.InterfaceC197443126s
            public final void onInitReqSuccess() throws JSONException {
                DirectPlayCloudGameInstanceV2 directPlayCloudGameInstanceV2 = this.LIZ;
                if (!directPlayCloudGameInstanceV2.LJIILL().LIZJ) {
                    C1EWE.LIZIZ(4, "DirectPlayInstanceV2", "onInitReqSuccess");
                    C1680890tjY.LIZLLL(LaunchStage.CLOUDGAME_INIT_REQ, directPlayCloudGameInstanceV2.LIZ.LIZJ.getGameInfo());
                }
            }

            @Override // X.InterfaceC197443126s
            public final void onInitSuccess() throws JSONException {
                DirectPlayCloudGameInstanceV2 directPlayCloudGameInstanceV2 = this.LIZ;
                if (!directPlayCloudGameInstanceV2.LJIILL().LIZJ) {
                    C1EWE.LIZIZ(4, "DirectPlayInstanceV2", "onInitSuccess");
                    C1680890tjY.LIZLLL(LaunchStage.CLOUDGAME_INIT, directPlayCloudGameInstanceV2.LIZ.LIZJ.getGameInfo());
                }
            }

            @Override // X.InterfaceC197443126s
            public final void onPlaySuccess() {
                DirectPlayCloudGameInstanceV2 directPlayCloudGameInstanceV2 = this.LIZ;
                if (!directPlayCloudGameInstanceV2.LJIILL().LIZJ) {
                    C1EWE.LIZIZ(4, "DirectPlayInstanceV2", "onPlaySuccess ->>> 设置音频流静音");
                    IXPlayApiForLive iXPlayApiForLive = directPlayCloudGameInstanceV2.LIZIZ;
                    if (iXPlayApiForLive != null) {
                        iXPlayApiForLive.enableAudio(false);
                    }
                }
            }

            @Override // X.InterfaceC197443126s
            public final void onCommonNotify(Map<String, ? extends Object> map) throws JSONException {
                Object obj;
                Object obj2;
                String aid;
                String aid2;
                GameInfo gameInfo;
                String str;
                if (map != null) {
                    obj = map.get("biz");
                } else {
                    obj = null;
                }
                if (obj == null) {
                    C1EWE.LIZIZ(6, "DirectPlayInstanceV2", "onCommonNotify ->>> biz is null");
                    return;
                }
                if (Intrinsics.areEqual(obj, "gamecp_custom")) {
                    if (map != null) {
                        obj2 = map.get("type");
                    } else {
                        obj2 = null;
                    }
                    if ((obj2 instanceof String) && obj2 != null) {
                        if (Intrinsics.areEqual(obj2, "game_scene_ready")) {
                            if (this.LIZ.LJIILL().LIZJ) {
                                C1EWE.LIZIZ(4, "DirectPlayInstanceV2", "onRestartInCloudGameRuntime ->>> ");
                                return;
                            }
                            C1EWE.LIZIZ(4, "DirectPlayInstanceV2", "onCommonNotify ->>> scene ready");
                            C1680690tjE c1680690tjE = this.LIZ.LJI;
                            c1680690tjE.getClass();
                            String currentUserId = HostProxy.getHostService().getUserService().user().getCurrentUserId();
                            Aweme aweme = c1680690tjE.LIZ;
                            if (aweme != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ = C1680550tj0.LIZIZ(aid);
                            Map mapLIZ = C1680690tjE.LIZ(c1680690tjE.LIZ, directPlayCloudGameInfoLIZIZ);
                            mapLIZ.put("user_id", currentUserId);
                            mapLIZ.put("enter_from", "homepage_hot");
                            Set<String> set = C1675600tb1.LIZ;
                            if (C1675600tb1.LJII(c1680690tjE.LIZ) && directPlayCloudGameInfoLIZIZ != null && (gameInfo = directPlayCloudGameInfoLIZIZ.getGameInfo()) != null) {
                                if (gameInfo.getSubscribeStatus() == SubscribeStatus.SUBSCRIBED.getValue()) {
                                    str = ProfileManager.VERSION;
                                } else {
                                    str = "0";
                                }
                                mapLIZ.put("main_is_subscribed", str);
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_cg_feed_tap_client_show", (Map<String, String>) mapLIZ, "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker", "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker", "trackDirectPlayCardClientCanShow", "()V", "0");
                            c1680690tjE.LJ(true);
                            C1680550tj0.LIZ(new C1680630tj8(false), this.LIZ.LJIILJJIL());
                            this.LIZ.LJIILL().LIZJ = true;
                            GameInfo gameInfo2 = this.LIZ.LIZ.LIZJ.getGameInfo();
                            C1680890tjY.LIZLLL(LaunchStage.CLOUDGAME_PLAY, gameInfo2);
                            JSONObject jSONObjectLIZ = C1680890tjY.LIZ(gameInfo2);
                            try {
                                jSONObjectLIZ.put("status", 0);
                                jSONObjectLIZ.put("error_code", 0);
                                Result.m1866constructorimpl(jSONObjectLIZ.put("error_msg", ""));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.fee7.ins2.rep1.dir1", "modir1plcarlausu", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            LiveTracingMonitor.LIZLLL("ttlive_cg_launch_success_feed_tap", LiveTracingMonitor.EventModule.CLOUD_GAME, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, jSONObjectLIZ, new JSONObject(), new JSONObject());
                            C1680720tjH c1680720tjH = this.LIZ.LIZ;
                            Aweme aweme2 = c1680720tjH.LIZIZ;
                            GameInfo gameInfo3 = c1680720tjH.LIZJ.getGameInfo();
                            JSONObject jSONObjectLIZJ = C1680710tjG.LIZJ(aweme2, gameInfo3);
                            ILiveCloudGameTraceMonitor cloudGameTraceMonitor = HostProxy.getHostService().getLiveService().getCloudGameTraceMonitor();
                            if (cloudGameTraceMonitor != null) {
                                if (gameInfo3 == null || (aid2 = gameInfo3.getTraceId()) == null) {
                                    if (aweme2 != null) {
                                        aid2 = aweme2.getAid();
                                    } else {
                                        aid2 = null;
                                    }
                                }
                                cloudGameTraceMonitor.reportTraceEvent("directplay", "", "card_can_show", aid2, null, C1680710tjG.LIZLLL(gameInfo3, null, null), jSONObjectLIZJ, null, null);
                            }
                            IXPlayApiForLive iXPlayApiForLive = this.LIZ.LIZIZ;
                            if (iXPlayApiForLive != null) {
                                iXPlayApiForLive.pausePlay();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C1EWE.LIZIZ(6, "DirectPlayInstanceV2", "onCommonNotify ->>> type is null");
                }
            }

            @Override // X.InterfaceC197443126s
            public void onPlayEvent(IXPlayApiForLive.PlayerEvent event) throws JSONException {
                String aid;
                String gamecpPlaceholderUrl;
                Integer numValueOf;
                QLiveData<Pair<String, Boolean>> qLiveData;
                QLiveData<Pair<String, Boolean>> qLiveData2;
                Intrinsics.checkNotNullParameter(event, "event");
                int code = event.getCode();
                if (code != 8) {
                    if (code != 17) {
                        if (code == 22) {
                            this.LIZ.getClass();
                            DirectPlayCGCardViewModel directPlayCGCardViewModelLIZLLL = C1680550tj0.LIZLLL();
                            if (directPlayCGCardViewModelLIZLLL != null && (qLiveData2 = directPlayCGCardViewModelLIZLLL.g) != null) {
                                qLiveData2.postValue(new Pair<>(this.LIZ.LJIILJJIL(), Boolean.TRUE));
                            }
                            this.LIZ.LJFF();
                            return;
                        }
                        return;
                    }
                    JSONObject data = event.getData();
                    if (data == null || (numValueOf = Integer.valueOf(data.optInt(MiPushCommandMessage.KEY_REASON, 3))) == null || numValueOf.intValue() != 3) {
                        return;
                    }
                    this.LIZ.getClass();
                    DirectPlayCGCardViewModel directPlayCGCardViewModelLIZLLL2 = C1680550tj0.LIZLLL();
                    if (directPlayCGCardViewModelLIZLLL2 != null && (qLiveData = directPlayCGCardViewModelLIZLLL2.g) != null) {
                        qLiveData.postValue(new Pair<>(this.LIZ.LJIILJJIL(), Boolean.TRUE));
                    }
                    this.LIZ.LJFF();
                    return;
                }
                if (this.LIZ.LJIILL().LIZJ) {
                    C1EWE.LIZIZ(4, "DirectPlayInstanceV2", "onRestartInCloudGameRuntime ->>> ");
                    C1680550tj0.LIZ(new C1680630tj8(false), this.LIZ.LJIILJJIL());
                    return;
                }
                final DirectPlayCGUiManager directPlayCGUiManager = (DirectPlayCGUiManager) this.LIZ.LIZLLL.getValue();
                GameInfo gameInfo = directPlayCGUiManager.LIZIZ.LIZJ.getGameInfo();
                if (gameInfo != null && (gamecpPlaceholderUrl = gameInfo.getGamecpPlaceholderUrl()) != null) {
                    ImageLoader.LJIJ(gamecpPlaceholderUrl, new BaseBitmapDataSubscriber() { // from class: X.0aZm
                        @Override // com.facebook.datasource.BaseDataSubscriber
                        public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                            C1EWE.LIZIZ(6, "DirectPlayCGUiManager", "onFailureImpl ->>> ");
                        }

                        @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                        public final void onNewResultImpl(Bitmap bitmap) {
                            Bitmap bitmapCopy;
                            Bitmap bitmap2;
                            Bitmap bitmap3;
                            try {
                                C1EWE.LIZIZ(4, "DirectPlayCGUiManager", "onNewResultImpl ->>> bitmap = " + bitmap);
                                if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.RGB_565, true)) != null) {
                                    DirectPlayCGUiManager directPlayCGUiManager2 = directPlayCGUiManager;
                                    if (directPlayCGUiManager2.LJFF != null && (bitmap2 = directPlayCGUiManager2.LJFF) != null && !bitmap2.isRecycled() && (bitmap3 = directPlayCGUiManager2.LJFF) != null) {
                                        bitmap3.recycle();
                                    }
                                    directPlayCGUiManager2.LJFF = bitmapCopy;
                                    directPlayCGUiManager2.LIZLLL.onNext(bitmapCopy);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.fee7.ins2.ins3.DirectPlayCGUiManager$prefetchBackupImage$1$1", "oneresimp", "java/lang/Throwable", ProfileManager.VERSION);
                                C1EWE.LIZIZ(6, "DirectPlayCGUiManager", "onNewResultImpl ->>> catch error: " + th);
                            }
                        }
                    });
                }
                C1680890tjY.LIZLLL(LaunchStage.CLOUDGAME_FIRST_FRAME, this.LIZ.LIZ.LIZJ.getGameInfo());
                C1680720tjH c1680720tjH = this.LIZ.LIZ;
                Aweme aweme = c1680720tjH.LIZIZ;
                GameInfo gameInfo2 = c1680720tjH.LIZJ.getGameInfo();
                JSONObject jSONObjectLIZJ = C1680710tjG.LIZJ(aweme, gameInfo2);
                ILiveCloudGameTraceMonitor cloudGameTraceMonitor = HostProxy.getHostService().getLiveService().getCloudGameTraceMonitor();
                if (cloudGameTraceMonitor == null) {
                    return;
                }
                if (gameInfo2 == null || (aid = gameInfo2.getTraceId()) == null) {
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                }
                cloudGameTraceMonitor.reportTraceEvent("directplay", "", "launch_success", aid, null, C1680710tjG.LIZLLL(gameInfo2, null, null), jSONObjectLIZJ, null, null);
            }

            @Override // X.InterfaceC197443126s
            public void onCommonBizEvent(int i, Map<String, String> map) {
                C1680920tjb.onCommonBizEvent(this, i, map);
            }

            @Override // X.InterfaceC197443126s
            public final void onError(String str, String str2) {
                DirectPlayCloudGameInstanceV2 directPlayCloudGameInstanceV2 = this.LIZ;
                if (!directPlayCloudGameInstanceV2.LJIILL().LIZJ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onError ->>>> msg = ");
                    sb.append(str2);
                    C1EWE.LIZIZ(6, "DirectPlayInstanceV2", StringBuilderCache.release(sb));
                    directPlayCloudGameInstanceV2.LJIIZILJ(new C1680850tjU(str, 2, 0));
                }
            }

            @Override // X.InterfaceC197443126s
            public final void onInitFail(int i, String str) {
                if (this.LIZ.LJIILL().LIZJ) {
                    this.LIZ.LJFF();
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onInitFail ->>> ");
                sb.append(str);
                C1EWE.LIZIZ(6, "DirectPlayInstanceV2", StringBuilderCache.release(sb));
                this.LIZ.LJIIZILJ(new C1680850tjU(str, i));
            }

            @Override // X.InterfaceC197443126s
            public final void onPlayFail(int i, String str) {
                if (this.LIZ.LJIILL().LIZJ) {
                    this.LIZ.LJFF();
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayFail ->>> ");
                sb.append(str);
                C1EWE.LIZIZ(6, "DirectPlayInstanceV2", StringBuilderCache.release(sb));
                this.LIZ.LJIIZILJ(new C1680850tjU(str, i));
            }
        };
        this.LJI = new C1680690tjE(feedPlayContext.LIZIZ);
    }

    public final void LJIIZILJ(AbstractC1680750tjK abstractC1680750tjK) {
        this.LJI.LIZLLL(abstractC1680750tjK);
        LJIILL().LIZLLL = true;
        C1680890tjY.LIZJ(abstractC1680750tjK.LIZ, abstractC1680750tjK.LIZIZ, this.LIZ.LIZJ.getGameInfo());
        C1680720tjH c1680720tjH = this.LIZ;
        C1680710tjG.LIZIZ(c1680720tjH.LIZIZ, c1680720tjH.LIZJ.getGameInfo(), abstractC1680750tjK);
    }

    @Override // X.InterfaceC1680580tj3
    public final String LJIILIIL(String str) {
        boolean z;
        String businessId;
        FeedEventCardInfo feedEventCardInfo;
        String str2;
        String businessId2;
        String str3;
        String imprId;
        LogPbBean logPbBean;
        FeedEventCardInfo feedEventCardInfo2;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedEventCardInfo feedEventCardInfo3;
        FeedEventCardInfo feedEventCardInfo4;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        String sceneName;
        Object objRelease;
        Object serviceAccountId;
        List<SubcategorySubscribeInfo> subcategorySubscribeInfos;
        String str4 = str;
        Aweme aweme = this.LIZ.LIZIZ;
        String strLIZ = C1680930tjc.LIZ.getValue().LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        DirectPlayCGDataManager directPlayCGDataManagerLJIILL = LJIILL();
        directPlayCGDataManagerLJIILL.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            SubscriptionConfig subscriptionConfig = directPlayCGDataManagerLJIILL.LIZ.LIZJ.getSubscriptionConfig();
            JSONObject jSONObjectPut = null;
            if (subscriptionConfig == null || (objRelease = subscriptionConfig.getNoticeTitle()) == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("是否取消「");
                GameInfo gameInfo = directPlayCGDataManagerLJIILL.LIZ.LIZJ.getGameInfo();
                if (gameInfo != null) {
                    sceneName = gameInfo.getSceneName();
                } else {
                    sceneName = null;
                }
                sb.append(sceneName);
                sb.append("」的订阅");
                objRelease = StringBuilderCache.release(sb);
            }
            jSONObject.put("notice", objRelease);
            SubscriptionConfig subscriptionConfig2 = directPlayCGDataManagerLJIILL.LIZ.LIZJ.getSubscriptionConfig();
            if (subscriptionConfig2 == null || (serviceAccountId = subscriptionConfig2.getServiceAccountId()) == null) {
                serviceAccountId = "";
            }
            jSONObject.put("service_account_id", serviceAccountId);
            SubscriptionConfig subscriptionConfig3 = directPlayCGDataManagerLJIILL.LIZ.LIZJ.getSubscriptionConfig();
            if (subscriptionConfig3 != null && (subcategorySubscribeInfos = subscriptionConfig3.getSubcategorySubscribeInfos()) != null) {
                JSONArray jSONArray = new JSONArray();
                for (SubcategorySubscribeInfo subcategorySubscribeInfo : subcategorySubscribeInfos) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("subcategory_id", subcategorySubscribeInfo.getSubcategoryId());
                    jSONObject2.put("sub_channel", subcategorySubscribeInfo.getSubChannel());
                    jSONArray.put(jSONObject2);
                }
                jSONObjectPut = jSONObject.put("subcategory_subscribe_infos", jSONArray);
            }
            Result.m1866constructorimpl(jSONObjectPut);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.fee7.ins2.ins3.dir2", "gcan1sub4con", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        Aweme aweme2 = LJIILL().LIZ.LIZIZ;
        JSONObject jSONObject3 = new JSONObject();
        if (str4 == null) {
            str4 = "";
        }
        try {
            jSONObject3.put("enter_from", str4);
            jSONObject3.put("main_card_type", "subscribe_card");
            jSONObject3.put("main_is_subscribed", 1);
            jSONObject3.put("subscribeStatus", 2);
            if (aweme2 == null || (feedEventCardInfo4 = aweme2.feedEventCardInfo) == null || (feedCardTemplateInfo2 = feedEventCardInfo4.feedCardTemplate) == null || (str2 = feedCardTemplateInfo2.containerType) == null) {
                str2 = "";
            }
            jSONObject3.put("main_container_type", str2);
            if (aweme2 == null || (feedEventCardInfo3 = aweme2.feedEventCardInfo) == null || (businessId2 = feedEventCardInfo3.businessId) == null) {
                businessId2 = BusinessIdModel.CLOUD_GAME_INSTANT_PLAY.getBusinessId();
            }
            jSONObject3.put("business_id", businessId2);
            if (aweme2 == null || (feedEventCardInfo2 = aweme2.feedEventCardInfo) == null || (feedCardTemplateInfo = feedEventCardInfo2.feedCardTemplate) == null || (str3 = feedCardTemplateInfo.frameCardUniqueId) == null) {
                str3 = "";
            }
            jSONObject3.put("card_unique_id", str3);
            if (aweme2 == null || (logPbBean = aweme2.logPb) == null || (imprId = logPbBean.getImprId()) == null) {
                imprId = "";
            }
            jSONObject3.put("impr_id", imprId);
            jSONObject3.put("is_pitaya", 0);
            jSONObject3.put("enter_type", "click_card");
            jSONObject3.put("business_extra", "");
            Result.m1866constructorimpl(jSONObject3);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.gam3.se.clo1.fee7.ins2.ins3.dir2", "gcan1sub4rpra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        Uri.Builder builderBuildUpon = Uri.parse(strLIZ).buildUpon();
        if (aweme == null || (feedEventCardInfo = aweme.feedEventCardInfo) == null || (businessId = feedEventCardInfo.businessId) == null) {
            businessId = BusinessIdModel.CLOUD_GAME_INSTANT_PLAY.getBusinessId();
        }
        String string = builderBuildUpon.appendQueryParameter("business_id", businessId).appendQueryParameter("config", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).appendQueryParameter("log_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.InterfaceC1680580tj3
    public final void LJIIL(Function1 onCaptureResult, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(onCaptureResult, "onCaptureResult");
        ((DirectPlayCGUiManager) this.LIZLLL.getValue()).LJ(onCaptureResult, z);
    }
}
