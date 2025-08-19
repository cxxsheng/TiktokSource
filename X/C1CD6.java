package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdErrorIntercept;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.minigame.merge.appbase.service.protocol.game.AbsMinigameContextService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.minigame.merge.miniapp.ad.context.AdContextService;
import com.minigame.merge.miniapp.ad.model.AdType;
import com.minigame.merge.miniapp.ad.service.BdpAdDependService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.excitingvideo.BannerAdView;
import com.ss.android.excitingvideo.FeedBannerAdView;
import com.ss.android.excitingvideo.sdk.IBannerCloseListener;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1CD6, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CD6 extends C1CDZ {
    public final C1CDH a;
    public final C1CD0 b;
    public final C1CD4 c;
    public final C1CDJ d;
    public final C1CDC e;

    public C1CD6(C1CDR c1cdr) {
        new InterfaceC1805310wyE(c1cdr) { // from class: X.1CDZ
        };
        this.a = new C1CDH(this, c1cdr);
        this.b = new C1CD0(this, c1cdr);
        this.c = new C1CD4(this, c1cdr);
        this.d = new C1CDJ(this, c1cdr);
        this.e = new C1CDC();
    }

    @Override // X.InterfaceC1805310wyE
    public final void createVideoAd(GameAdModel gameAdModel, AdCallback adCallback) {
        this.b.createVideoAd(gameAdModel, adCallback);
    }

    @Override // X.InterfaceC1805310wyE
    public final void updateBannerView(GameAdModel gameAdModel, final AdCallback adCallback) throws JSONException {
        if (this.e.LIZ(gameAdModel, adCallback)) {
            return;
        }
        C1CDH c1cdh = this.a;
        if (c1cdh.LIZ == null) {
            adCallback.onNotSupported();
            return;
        }
        C1CDB c1cdb = c1cdh.LIZ;
        c1cdb.getClass();
        C1808260x2z c1808260x2z = new C1808260x2z() { // from class: X.0x36
            @Override // X.C1808260x2z, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onFailure(int i, int i2, String str, String str2, Throwable th) {
                adCallback.onFailure(i, i2, str, str2);
            }
        };
        C1CDW c1cdwCheckAdUnitId = c1cdb.LIZJ().checkAdUnitId(gameAdModel.adUnitId, AdType.GAME_BANNER);
        if (!c1cdwCheckAdUnitId.LIZ) {
            gameAdModel.onAdError(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            c1808260x2z.onFailure(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            return;
        }
        BdpLogger.d("G_Ad.Banner.Impl", "updateBannerView", "adUnitId", gameAdModel.adUnitId);
        C1CDA c1cda = c1cdb.d.get(gameAdModel.adUnitId);
        if (c1cda == null) {
            c1808260x2z.onFailure(1003, 91, "F", "internal error");
        } else {
            c1cda.LJI(gameAdModel);
            adCallback.onSuccess();
        }
    }

    @Override // X.InterfaceC1805310wyE
    public final void operateBannerView(GameAdModel gameAdModel, final AdCallback adCallback) throws JSONException {
        if (this.e.LIZ(gameAdModel, adCallback)) {
            return;
        }
        C1CDH c1cdh = this.a;
        if (c1cdh.LIZ == null) {
            adCallback.onNotSupported();
            return;
        }
        C1CDB c1cdb = c1cdh.LIZ;
        c1cdb.getClass();
        C1808260x2z c1808260x2z = new C1808260x2z() { // from class: X.0x37
            @Override // X.C1808260x2z, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onFailure(int i, int i2, String str, String str2, Throwable th) {
                adCallback.onFailure(i, i2, str, str2);
            }
        };
        C1CDW c1cdwCheckAdUnitId = c1cdb.LIZJ().checkAdUnitId(gameAdModel.adUnitId, AdType.GAME_BANNER);
        if (!c1cdwCheckAdUnitId.LIZ) {
            gameAdModel.onAdError(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            c1808260x2z.onFailure(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            return;
        }
        BdpLogger.d("G_Ad.Banner.Impl", "operateBannerView", "adUnitId", gameAdModel.adUnitId, "type", gameAdModel.type);
        BdpAppContext bdpAppContextLIZLLL = c1cdb.LIZLLL();
        String str = gameAdModel.adUnitId;
        String str2 = gameAdModel.type;
        C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContextLIZLLL);
        c1805400wyN.LIZIZ = "mp_game_ad_operate";
        if (str == null) {
            str = "";
        }
        c1805400wyN.LIZIZ(str, "ad_unit_id");
        if (str2 == null) {
            str2 = "";
        }
        c1805400wyN.LIZIZ(str2, "operation_type");
        c1805400wyN.LIZ();
        C1CDA c1cda = c1cdb.d.get(gameAdModel.adUnitId);
        if (c1cda != null) {
            c1cda.LIZJ(gameAdModel);
        } else if (!TextUtils.equals(gameAdModel.type, "destroy")) {
            c1808260x2z.onFailure(1003, 91, "F", "internal error");
            return;
        }
        adCallback.onSuccess();
    }

    @Override // X.InterfaceC1805310wyE
    public final void operateInterstitialAd(GameAdModel gameAdModel, final AdCallback adCallback) throws JSONException {
        AdType adType;
        C1CD4 c1cd4 = this.c;
        if (c1cd4.LIZ == null) {
            adCallback.onNotSupported();
            if (gameAdModel == null) {
                return;
            }
        } else {
            C1CDU c1cdu = c1cd4.LIZ;
            AdContextService adContextServiceLIZJ = c1cdu.LIZJ();
            String str = gameAdModel.adUnitId;
            if (c1cdu.c.LIZLLL().getAppInfo().isGame()) {
                adType = AdType.GAME_INTERSTITIAL;
            } else {
                adType = AdType.APP_INTERSTITIAL;
            }
            C1CDW c1cdwCheckAdUnitId = adContextServiceLIZJ.checkAdUnitId(str, adType);
            if (!c1cdwCheckAdUnitId.LIZ) {
                gameAdModel.onAdError(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
                adCallback.onFailure(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            } else if (!"create".equals(gameAdModel.type) && !TrackLoadSettingsAtom.TYPE.equals(gameAdModel.type)) {
                if ("show".equals(gameAdModel.type)) {
                    if (c1cdu.c.LJFF(adCallback)) {
                        AppBrandLogger.e("G_Ad.Interstitial.Throttle", "showAfterRequest: invalid show call filtered");
                    } else {
                        final GameAdModel gameAdModel2 = new GameAdModel(gameAdModel);
                        gameAdModel2.setOnAdStateChangeListener(new C1CD9(c1cdu, gameAdModel, adCallback, gameAdModel2));
                        C2230811CCu c2230811CCu = c1cdu.c;
                        String str2 = gameAdModel.adUnitId;
                        if (str2 == null) {
                            c2230811CCu.getClass();
                        } else {
                            C1CDV c1cdv = c2230811CCu.c.get(str2);
                            if (c1cdv != null) {
                                if (c1cdv.LIZJ == 0 && !c1cdv.LIZLLL) {
                                    gameAdModel2.onAdStateChanged("loaded", null);
                                } else {
                                    gameAdModel2.type = TrackLoadSettingsAtom.TYPE;
                                }
                            }
                            c1cdu.c.LJI(gameAdModel2, new AdCallback.AdCallbackProxy(adCallback) { // from class: X.0wyo
                                @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
                                public final void onSuccess(Object obj) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("show trigger ");
                                    sb.append(gameAdModel2.type);
                                    sb.append("/request success");
                                    AppBrandLogger.i("G_Ad.Interstitial.Throttle", StringBuilderCache.release(sb));
                                }
                            });
                        }
                        gameAdModel2.type = "create";
                        c1cdu.c.LJI(gameAdModel2, new AdCallback.AdCallbackProxy(adCallback) { // from class: X.0wyo
                            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
                            public final void onSuccess(Object obj) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("show trigger ");
                                sb.append(gameAdModel2.type);
                                sb.append("/request success");
                                AppBrandLogger.i("G_Ad.Interstitial.Throttle", StringBuilderCache.release(sb));
                            }
                        });
                    }
                } else {
                    c1cdu.c.LJI(gameAdModel, adCallback);
                }
            } else {
                adCallback.onSuccess();
                gameAdModel.onAdStateChanged("loaded", new JSONObject());
            }
        }
        if ("create".equals(gameAdModel.type)) {
            this.e.LIZIZ(gameAdModel, "ad_interstitial_type");
        }
    }

    @Override // X.InterfaceC1805310wyE
    public final void createBannerView(final GameAdModel gameAdModel, final AdCallback adCallback) throws JSONException {
        int i;
        final C1CD7 c1cd7;
        C1CDH c1cdh = this.a;
        if (c1cdh.LIZ == null) {
            adCallback.onNotSupported();
        } else {
            final C1CDB c1cdb = c1cdh.LIZ;
            BdpAppContext bdpAppContextLIZLLL = c1cdb.LIZLLL();
            String str = gameAdModel.adUnitId;
            C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContextLIZLLL);
            c1805400wyN.LIZIZ = "mp_game_ad_create";
            if (str == null) {
                str = "";
            }
            c1805400wyN.LIZIZ(str, "ad_unit_id");
            c1805400wyN.LIZ();
            C1808260x2z c1808260x2z = new C1808260x2z() { // from class: X.0x39
                @Override // X.C1808260x2z, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
                public final void onFailure(int i2, int i3, String str2, String str3, Throwable th) throws JSONException {
                    adCallback.onFailure(i2, i3, str2, str3);
                    C1808370x3A.LIZIZ(c1cdb.LIZLLL(), i2, gameAdModel.adUnitId, str3);
                }
            };
            if (c1cdb.LIZLLL().getCurrentActivity() == null) {
                gameAdModel.onAdError(1003, 1, "F", "current activity is null, can not create game banner");
                c1808260x2z.onFailure(1003, 1, "F", "current activity is null, can not create game banner");
            } else {
                C1CDW c1cdwCheckAdUnitId = c1cdb.LIZJ().checkAdUnitId(gameAdModel.adUnitId, AdType.GAME_BANNER);
                if (!c1cdwCheckAdUnitId.LIZ) {
                    gameAdModel.onAdError(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
                    c1808260x2z.onFailure(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
                } else {
                    BdpLogger.d("G_Ad.Banner.Impl", "createBannerView", "adUnitId", gameAdModel.adUnitId);
                    Bundle adConfig = ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).getAdConfig();
                    if (adConfig != null) {
                        i = adConfig.getInt("key.game.banner.ad.style", 1);
                    } else {
                        i = 1;
                    }
                    if (c1cdb.LIZLLL().getAppInfo().isLandScape() || i == 0 || i != 1) {
                        c1cd7 = new C1CD7<BannerAdView>(c1cdb) { // from class: X.1CDM
                            @Override // X.C1CD7
                            public final BannerAdView LJIIIIZZ() {
                                return new BannerAdView(LIZIZ().getCurrentActivity());
                            }
                        };
                    } else {
                        c1cd7 = new C1CD7<FeedBannerAdView>(c1cdb) { // from class: X.1CDL
                            @Override // X.C1CD7
                            public final BannerAdView LJIIIIZZ() {
                                return new FeedBannerAdView(LIZIZ().getCurrentActivity());
                            }
                        };
                    }
                    c1cdb.d.put(gameAdModel.adUnitId, c1cd7);
                    c1cd7.LIZIZ = gameAdModel;
                    BannerAdView bannerAdViewLJIIIIZZ = c1cd7.LJIIIIZZ();
                    c1cd7.LIZJ = bannerAdViewLJIIIIZZ;
                    bannerAdViewLJIIIIZZ.setBannerCloseListener(new IBannerCloseListener() { // from class: X.1CDI
                        @Override // com.ss.android.excitingvideo.sdk.IBannerCloseListener
                        public final void close() {
                            gameAdModel.onAdStateChanged("initiative_close", new JSONObject());
                            TransmitHandler transmitHandler = c1cd7.LIZLLL;
                            if (transmitHandler != null) {
                                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                            }
                        }
                    });
                    c1cd7.LIZJ.setWidth(c1cd7.LIZIZ.width);
                    if (c1cd7.LIZIZ != null && c1cd7.LIZJ != null) {
                        c1cd7.LJIIIZ(new InterfaceC2230891CDc() { // from class: X.1CD8
                            @Override // X.InterfaceC2230891CDc
                            public final void onSuccess(int i2, int i3) throws JSONException {
                                C1CD7 c1cd72 = c1cd7;
                                c1cd72.LJ = true;
                                int[] iArrLJII = c1cd72.LJII(i2, i3);
                                C1CD7 c1cd73 = c1cd7;
                                GameAdModel gameAdModel2 = c1cd73.LIZIZ;
                                gameAdModel2.width = iArrLJII[0];
                                gameAdModel2.height = iArrLJII[1];
                                ((C1CD2) c1cd73.LIZ).a.e.LIZ.cleanInterceptor("ad_banner_type");
                                BdpLogger.d("G_Ad.Banner.Impl", "onBannerAdStateChange: loaded", "adUnitId", gameAdModel2.adUnitId);
                                gameAdModel2.onAdStateChanged("loaded", new JSONObject());
                                C1CD7 c1cd74 = c1cd7;
                                ((C1CDB) c1cd74.LIZ).LJFF(c1cd74.LIZIZ);
                                C1808370x3A.LIZLLL(c1cd7.LIZIZ(), c1cd7.LIZIZ.adUnitId, "onCreateBanner");
                                if (!c1cd7.LJFF.getAndSet(true)) {
                                    BdpAppContext bdpAppContextLIZIZ = c1cd7.LIZIZ();
                                    String str2 = c1cd7.LIZIZ.adUnitId;
                                    C1805400wyN c1805400wyN2 = new C1805400wyN(bdpAppContextLIZIZ);
                                    c1805400wyN2.LIZIZ = "mp_game_ad_create_result";
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    c1805400wyN2.LIZIZ(str2, "ad_unit_id");
                                    c1805400wyN2.LIZIZ("success", "result_type");
                                    c1805400wyN2.LIZ();
                                }
                                if (c1cd7.LIZJ.getVisibility() == 0) {
                                    c1cd7.LIZJ.show();
                                }
                            }

                            @Override // X.InterfaceC2230891CDc
                            public final void LIZ(final int i2, final int i3, final String str2, final String str3) throws JSONException {
                                C1CD7 c1cd72 = c1cd7;
                                Object obj = c1cd72.LIZ;
                                final GameAdModel gameAdModel2 = c1cd72.LIZIZ;
                                C1CD2 c1cd2 = (C1CD2) obj;
                                c1cd2.getClass();
                                Runnable runnable = new Runnable() { // from class: X.1CDG
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        GameAdModel gameAdModel3 = gameAdModel2;
                                        if (gameAdModel3 == null) {
                                            return;
                                        }
                                        BdpLogger.d("G_Ad.Banner.Impl", "onBannerAdStateChange: error", "adUnitId", gameAdModel3.adUnitId, "code", Integer.valueOf(i2), "message", str3);
                                        gameAdModel2.onAdError(i2, i3, str2, str3);
                                    }
                                };
                                if (!c1cd2.a.e.LIZ.fail(i2, str3, "ad_banner_type", gameAdModel2, runnable).getFirst().booleanValue()) {
                                    runnable.run();
                                }
                                C1808370x3A.LIZJ(c1cd7.LIZIZ(), c1cd7.LIZIZ.adUnitId, i2, "onCreateBanner", str3);
                                if (!c1cd7.LJFF.getAndSet(true)) {
                                    C1808370x3A.LIZIZ(c1cd7.LIZIZ(), i2, c1cd7.LIZIZ.adUnitId, str3);
                                }
                            }
                        }, true);
                    }
                    C1CDK c1cdk = new C1CDK(c1cdb, c1cd7);
                    if (!c1cdk.LIZ()) {
                        c1cdb.e.add(c1cdk);
                    }
                    adCallback.onSuccess();
                }
            }
        }
        this.e.LIZIZ(gameAdModel, "ad_banner_type");
    }

    @Override // X.InterfaceC1805310wyE
    public final void operateVideoAd(GameAdModel gameAdModel, AdCallback adCallback, AdErrorIntercept adErrorIntercept) {
        C1CD0 c1cd0 = this.b;
        if (c1cd0.a == null) {
            adCallback.onNotSupported();
        } else {
            c1cd0.a.LJI(gameAdModel, adCallback, adErrorIntercept);
        }
    }

    @Override // X.InterfaceC1805310wyE
    public final void showECommerceAd(final String str, int i, JSONObject jSONObject, final AdCallback adCallback) {
        C1CDJ c1cdj = this.d;
        if (c1cdj.LIZ == null) {
            adCallback.onNotSupported();
            return;
        }
        final C1CDY c1cdy = c1cdj.LIZ;
        Activity activityLIZIZ = c1cdy.LIZIZ();
        if (activityLIZIZ == null) {
            adCallback.onFailure(1003, 1, "D", "activity is null");
            return;
        }
        if (((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).getIECLandingPageExecutor() == null) {
            adCallback.onNotSupported();
            return;
        }
        C1CDW c1cdwCheckAdUnitId = c1cdy.LIZJ().checkAdUnitId(str, AdType.GAME_ECOMMERCE);
        if (!c1cdwCheckAdUnitId.LIZ) {
            if (adCallback == null) {
                return;
            }
            adCallback.onFailure(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            return;
        }
        final boolean[] zArr = {false};
        Uri.Builder builderBuildUpon = Uri.parse("https://i.snssdk.com/luban/ad/gamify").buildUpon();
        builderBuildUpon.appendQueryParameter("banner_type", String.valueOf(i)).appendQueryParameter("creator_id", c1cdy.LIZLLL().getAppInfo().getTtId()).appendQueryParameter("device_id", HostAppInfoUtil.getInstance().getDeviceId()).appendQueryParameter("group_id", c1cdy.LIZJ().getGroupId());
        Iterator<Map.Entry<String, Object>> it = c1cdy.LIZJ().getMpParamsDataMap(str).entrySet().iterator();
        while (true) {
            String string = "";
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, Object> next = it.next();
            String key = next.getKey();
            Object value = next.getValue();
            if (value != null) {
                string = value.toString();
            }
            builderBuildUpon.appendQueryParameter(key, string);
        }
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next2 = itKeys.next();
                builderBuildUpon.appendQueryParameter(next2, jSONObject.optString(next2));
            }
        }
        ProcessIpcUtil.fillCrossProcessCallbackUri(builderBuildUpon, new IpcCallback() { // from class: X.0x2x
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                adCallback.onFailure(1003, 91, "F", "ipc connect error");
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) throws JSONException {
                JSONObject jSONObject2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onIpcCallback() called with: callbackData = [");
                sb.append(bundle);
                sb.append("], callback: ");
                sb.append(adCallback);
                BdpLogger.i("G_Ad.ECommerce.Impl", StringBuilderCache.release(sb));
                AdCallback adCallback2 = adCallback;
                if (adCallback2 == null) {
                    return;
                }
                String str2 = "";
                if (bundle != null) {
                    String string2 = bundle.getString("miniGameOpenSchemaResult");
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.min1.ad.eco1.ECommerceServiceImpl$1", "onIpcCallback", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (bundle.getString("jsbRewardTypeResult") != null) {
                        jSONObject2 = new JSONObject(bundle.getString("jsbRewardTypeResult"));
                    } else {
                        jSONObject2 = null;
                    }
                    Boolean boolValueOf = Boolean.valueOf(bundle.getBoolean("closeECLandingPage", false));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("result: ");
                    sb2.append(string2);
                    sb2.append(", rewardData: ");
                    sb2.append(jSONObject2);
                    sb2.append(", closeECH5");
                    sb2.append(boolValueOf);
                    BdpLogger.d("G_Ad.ECommerce.Impl", StringBuilderCache.release(sb2));
                    if (!TextUtils.isEmpty(string2)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("result: ");
                        sb3.append(string2);
                        BdpLogger.d("G_Ad.ECommerce.Impl", StringBuilderCache.release(sb3));
                        if ("success".equals(string2)) {
                            BdpAppContext bdpAppContextLIZLLL = LIZLLL();
                            String str3 = str;
                            C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContextLIZLLL);
                            c1805400wyN.LIZIZ = "mp_e_c_ad_open_result";
                            if (str3 != null) {
                                str2 = str3;
                            }
                            c1805400wyN.LIZIZ(str2, "ad_unit_id");
                            c1805400wyN.LIZIZ("success", "result_type");
                            c1805400wyN.LIZ();
                            return;
                        }
                        return;
                    }
                    if (jSONObject2 != null) {
                        zArr[0] = true;
                        BdpAppContext bdpAppContextLIZLLL2 = LIZLLL();
                        String str4 = str;
                        C1805400wyN c1805400wyN2 = new C1805400wyN(bdpAppContextLIZLLL2);
                        c1805400wyN2.LIZIZ = "mp_e_c_ad_reward_result";
                        if (str4 != null) {
                            str2 = str4;
                        }
                        c1805400wyN2.LIZIZ(str2, "ad_unit_id");
                        c1805400wyN2.LIZIZ("success", "result_type");
                        c1805400wyN2.LIZ();
                        adCallback.onSuccess(jSONObject2);
                        return;
                    }
                    if (boolValueOf.booleanValue() && !zArr[0]) {
                        BdpAppContext bdpAppContextLIZLLL3 = LIZLLL();
                        String str5 = str;
                        C1805400wyN c1805400wyN3 = new C1805400wyN(bdpAppContextLIZLLL3);
                        c1805400wyN3.LIZIZ = "mp_e_c_ad_reward_result";
                        if (str5 != null) {
                            str2 = str5;
                        }
                        c1805400wyN3.LIZIZ(str2, "ad_unit_id");
                        c1805400wyN3.LIZIZ("fail", "result_type");
                        c1805400wyN3.LIZ();
                        adCallback.onFailure(1009, 1, "F", "landing page closed");
                        return;
                    }
                    return;
                }
                adCallback2.onFailure(1003, 2, "F", "open schema failed");
                BdpAppContext bdpAppContextLIZLLL4 = LIZLLL();
                String str6 = str;
                C1805400wyN c1805400wyN4 = new C1805400wyN(bdpAppContextLIZLLL4);
                c1805400wyN4.LIZIZ = "mp_e_c_ad_open_result";
                if (str6 != null) {
                    str2 = str6;
                }
                c1805400wyN4.LIZIZ(str2, "ad_unit_id");
                c1805400wyN4.LIZIZ("fail", "result_type");
                c1805400wyN4.LIZIZ(1003, "err_code");
                c1805400wyN4.LIZIZ("open schema failed", "err_msg");
                c1805400wyN4.LIZ();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("hostProcess");
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startBrowserMiddleActivity() activity=");
        sb.append(activityLIZIZ);
        sb.append(" schema: ");
        sb.append("https://i.snssdk.com/luban/ad/gamify");
        AppBrandLogger.i("G_Ad.ECommerce.Impl", StringBuilderCache.release(sb));
        Intent intent = new Intent(activityLIZIZ, ((AbsMinigameContextService) c1cdy.LIZLLL().getService(AbsMinigameContextService.class)).getHostStackOpenSchemaActivity());
        intent.putExtra("open_exciting_web_url", builderBuildUpon.toString());
        intent.putExtra("from_app_id", c1cdy.LIZLLL().getAppInfo().getAppId());
        intent.putExtra("open_e_c_page", true);
        String queryParameter = Uri.parse("https://i.snssdk.com/luban/ad/gamify").getQueryParameter("launchflag");
        if (TextUtils.isEmpty(queryParameter)) {
            queryParameter = C485420Iu1.LJIIIZ("", GameSettings.TT_TMA_SWITCH, GameSettings.TmaSwitch.LAUNCH_FLAG);
        }
        intent.putExtra("launchflag", queryParameter);
        if (!"currentTask".equalsIgnoreCase(queryParameter)) {
            intent.addFlags(268435456);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityLIZIZ, intent);
    }
}
