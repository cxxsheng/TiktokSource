package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.minigame.merge.cpapi.impl.handler.ad.InterstitialAdShowFrequencyController;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.minigame.merge.miniapp.ad.context.AdContextService;
import com.minigame.merge.miniapp.ad.model.AdType;
import com.ss.android.excitingvideo.InsertScreenView;
import com.ss.android.excitingvideo.interstitial.IInterstitialAd;
import com.ss.android.excitingvideo.interstitial.InterstitialAdFactory;
import com.ss.android.excitingvideo.interstitial.InterstitialAdLoadCallback;
import com.ss.android.excitingvideo.interstitial.InterstitialAdParams;
import com.tt.miniapphost.util.TimeMeter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1CCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230811CCu extends C1CD2 {
    public static volatile long h = -1;
    public final ConcurrentHashMap<String, C1CDV> c;
    public volatile IInterstitialAd d;
    public volatile boolean e;
    public final long f;
    public final AtomicBoolean g;

    public final void LJIIIZ() {
        h = TimeMeter.currentMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLastAdTime:");
        sb.append(h);
        BdpLogger.d("G_Ad.Interstitial.Impl", StringBuilderCache.release(sb));
    }

    public static void LJIIIIZZ(C1CDV c1cdv) {
        if (c1cdv.LIZIZ == null) {
            return;
        }
        c1cdv.LIZIZ.hide();
        c1cdv.LIZIZ.release();
    }

    public final boolean LJFF(AdCallback adCallback) {
        String str;
        if (TimeMeter.nowDiff(this.f) <= 30000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Just started the ");
            if (LIZLLL().getAppInfo().isGame()) {
                str = "game";
            } else {
                str = "app";
            }
            sb.append(str);
            sb.append(", can't show now!");
            adCallback.onFailure(2001, 23, "D", StringBuilderCache.release(sb));
            return true;
        }
        if (h > 0 && TimeMeter.nowDiff(h) <= 60000) {
            adCallback.onFailure(2002, 86, "D", "Just shown an Ad, can't show now!");
            return true;
        }
        if (this.a.b.isShowingVideoAd()) {
            adCallback.onFailure(2003, 22, "D", "Video is playing, can't show now!");
            return true;
        }
        if (this.e) {
            adCallback.onFailure(2003, 22, "D", "Another Ad is showing, can't show now!");
            return true;
        }
        if (!InterstitialAdShowFrequencyController.Companion.checkAdFrequencyIsAvailable()) {
            adCallback.onFailure(2002, 86, "D", "Just shown an Ad, can't show now!");
            return true;
        }
        return false;
    }

    public final void LJII(final GameAdModel gameAdModel) {
        String str;
        if (LIZIZ() == null) {
            return;
        }
        if (this.c.get(gameAdModel.adUnitId) != null) {
            BdpLogger.e("G_Ad.Interstitial.Impl", "create: repeat！");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create: ");
        sb.append(gameAdModel.adUnitId);
        BdpLogger.d("G_Ad.Interstitial.Impl", StringBuilderCache.release(sb));
        final C1CDV c1cdv = new C1CDV(gameAdModel.adUnitId);
        boolean z = !LIZLLL().getAppInfo().isLandScape();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isVertical=");
        sb2.append(z);
        BdpLogger.d("G_Ad.Interstitial.Impl", StringBuilderCache.release(sb2));
        InsertScreenView.IViewDismissListenerV2 iViewDismissListenerV2 = new InsertScreenView.IViewDismissListenerV2() { // from class: X.1CD1
            @Override // com.ss.android.excitingvideo.InsertScreenView.IViewDismissListenerV2
            public final void onDismiss(String str2) throws JSONException {
                String str3;
                this.LIZJ.LJIIJ(false, c1cdv);
                if (!"dialog_cancel".equals(str2) && !"click_close_button".equals(str2)) {
                    str3 = "close";
                } else {
                    str3 = "initiative_close";
                }
                gameAdModel.onAdStateChanged(str3, new JSONObject());
                BdpAppContext bdpAppContextLIZLLL = this.LIZJ.LIZLLL();
                String str4 = gameAdModel.adUnitId;
                C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContextLIZLLL);
                c1805400wyN.LIZIZ = "mp_game_interstitial_ad_show_over";
                if (str4 == null) {
                    str4 = "";
                }
                c1805400wyN.LIZIZ(str4, "ad_unit_id");
                c1805400wyN.LIZ();
            }
        };
        InsertScreenView.IViewShowListener iViewShowListener = new InsertScreenView.IViewShowListener() { // from class: X.1CDX
            @Override // com.ss.android.excitingvideo.InsertScreenView.IViewShowListener
            public final void onShow() {
                this.LIZIZ.LJIIJ(true, c1cdv);
            }
        };
        InsertScreenView.IToastListener iToastListener = new InsertScreenView.IToastListener() { // from class: X.1CCs
            @Override // com.ss.android.excitingvideo.InsertScreenView.IToastListener
            public final void show(String str2) {
                ((BasicUiService) this.LIZ.LIZLLL().getService(BasicUiService.class)).showToast(str2);
            }
        };
        this.c.put(gameAdModel.adUnitId, c1cdv);
        C2230881CDb c2230881CDb = new C2230881CDb();
        if (LIZLLL().getAppInfo().isGame()) {
            str = "game_insert_screen";
        } else {
            str = "applet_insert_screen";
        }
        c2230881CDb.LIZ.setAdFrom(str);
        c2230881CDb.LIZ.setCreatorId(LIZLLL().getAppInfo().getTtId());
        c2230881CDb.LIZ.setMpParamsDataMap(LIZJ().getMpParamsDataMap(gameAdModel.adUnitId));
        c2230881CDb.LIZ.setGroupId(LIZJ().getGroupId());
        InterstitialAdFactory.INSTANCE.create(LIZIZ(), new InterstitialAdParams(c2230881CDb.LIZ.build(), z, iViewDismissListenerV2, iViewShowListener, iToastListener), new InterstitialAdLoadCallback() { // from class: X.1CCx
            @Override // com.ss.android.excitingvideo.interstitial.InterstitialAdLoadCallback
            public final void onSuccess(IInterstitialAd iInterstitialAd) throws JSONException {
                c1cdv.LIZIZ = iInterstitialAd;
                c1cdv.LIZJ = 0;
                gameAdModel.onAdStateChanged("loaded", new JSONObject());
                BdpAppContext bdpAppContextLIZLLL = this.LIZJ.LIZLLL();
                String str2 = gameAdModel.adUnitId;
                C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContextLIZLLL);
                c1805400wyN.LIZIZ = "mp_game_interstitial_ad_request_result";
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                c1805400wyN.LIZIZ(str2, "ad_unit_id");
                c1805400wyN.LIZIZ("success", "result_type");
                c1805400wyN.LIZ();
                if (!this.LIZJ.g.getAndSet(true)) {
                    BdpAppContext bdpAppContextLIZLLL2 = this.LIZJ.LIZLLL();
                    String str4 = gameAdModel.adUnitId;
                    C1805400wyN c1805400wyN2 = new C1805400wyN(bdpAppContextLIZLLL2);
                    c1805400wyN2.LIZIZ = "mp_game_interstitial_ad_create_result";
                    if (str4 != null) {
                        str3 = str4;
                    }
                    c1805400wyN2.LIZIZ(str3, "ad_unit_id");
                    c1805400wyN2.LIZIZ("success", "result_type");
                    c1805400wyN2.LIZ();
                }
            }

            @Override // com.ss.android.excitingvideo.interstitial.InterstitialAdLoadCallback
            public final void onError(int i, String str2) throws JSONException {
                BdpLogger.w("G_Ad.Interstitial.Impl", "request: load error");
                C1CDW c1cdwLIZIZ = C21556219Hp.LIZIZ(i, str2);
                c1cdv.LIZJ = c1cdwLIZIZ.LIZIZ;
                gameAdModel.onAdError(c1cdwLIZIZ.LIZIZ, c1cdwLIZIZ.LIZJ, c1cdwLIZIZ.LIZLLL, c1cdwLIZIZ.LJ);
                BdpAppContext bdpAppContextLIZLLL = this.LIZJ.LIZLLL();
                String str3 = gameAdModel.adUnitId;
                int i2 = c1cdwLIZIZ.LIZIZ;
                String str4 = c1cdwLIZIZ.LJ;
                C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContextLIZLLL);
                c1805400wyN.LIZIZ = "mp_game_interstitial_ad_request_result";
                if (str3 == null) {
                    str3 = "";
                }
                c1805400wyN.LIZIZ(str3, "ad_unit_id");
                c1805400wyN.LIZIZ("fail", "result_type");
                c1805400wyN.LIZIZ(Integer.valueOf(i2), "err_code");
                if (str4 == null) {
                    str4 = "";
                }
                c1805400wyN.LIZIZ(str4, "err_msg");
                c1805400wyN.LIZ();
                if (!this.LIZJ.g.getAndSet(true)) {
                    C1808370x3A.LJ(this.LIZJ.LIZLLL(), c1cdwLIZIZ.LIZIZ, gameAdModel.adUnitId, c1cdwLIZIZ.LJ);
                }
            }
        });
    }

    public C2230811CCu(C1CD6 c1cd6, C1CDR c1cdr) {
        super(c1cd6, c1cdr);
        this.g = new AtomicBoolean(false);
        this.c = new ConcurrentHashMap<>();
        this.f = TimeMeter.currentMillis();
    }

    public final void LJIIJ(boolean z, C1CDV c1cdv) {
        String str;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateShownView: ");
        if (z) {
            str = "shown";
        } else {
            str = "hidden";
        }
        sb.append(str);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.d("G_Ad.Interstitial.Impl", objArr);
        if (z) {
            this.d = c1cdv.LIZIZ;
            c1cdv.LIZLLL = true;
        } else {
            this.d = null;
            this.e = false;
        }
        if (InterstitialAdShowFrequencyController.Companion.getAdFrequency() == null) {
            LJIIIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0x32, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback] */
    public final void LJI(final GameAdModel gameAdModel, final AdCallback adCallback) {
        AdType adType;
        final ?? r3 = new C1808260x2z() { // from class: X.0x32
            @Override // X.C1808260x2z, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onFailure(int i, int i2, String str, String str2, Throwable th) {
                adCallback.onFailure(i, i2, str, str2);
            }
        };
        AdContextService adContextServiceLIZJ = LIZJ();
        String str = gameAdModel.adUnitId;
        if (LIZLLL().getAppInfo().isGame()) {
            adType = AdType.GAME_INTERSTITIAL;
        } else {
            adType = AdType.APP_INTERSTITIAL;
        }
        C1CDW c1cdwCheckAdUnitId = adContextServiceLIZJ.checkAdUnitId(str, adType);
        if (!c1cdwCheckAdUnitId.LIZ) {
            gameAdModel.onAdError(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            r3.onFailure(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            return;
        }
        BdpLogger.d("G_Ad.Interstitial.Impl", "operateInterstitialAd", "adUnitId", gameAdModel.adUnitId, "type", gameAdModel.type);
        C1808370x3A.LJFF(LIZLLL(), gameAdModel.adUnitId, gameAdModel.type);
        if ("create".equals(gameAdModel.type)) {
            this.g.set(false);
            C1808260x2z c1808260x2z = new C1808260x2z() { // from class: X.0x31
                @Override // X.C1808260x2z, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
                public final void onFailure(int i, int i2, String str2, String str3, Throwable th) throws JSONException {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("create: ");
                    sb.append(str3);
                    BdpLogger.d("G_Ad.Interstitial.Impl", StringBuilderCache.release(sb));
                    r3.onFailure(i, i2, str2, str3, th);
                    C1808370x3A.LJ(this.LIZLLL(), i, gameAdModel.adUnitId, str3);
                }
            };
            C1CDV c1cdv = this.c.get(gameAdModel.adUnitId);
            if (c1cdv != null) {
                if (c1cdv.LIZJ == -1) {
                    c1808260x2z.onFailure(1003, 23, "D", "Create repeated");
                    return;
                } else if (c1cdv.LIZJ == 0 && !c1cdv.LIZLLL) {
                    c1808260x2z.onFailure(1003, 24, "D", "A usable ad already exists");
                    return;
                } else {
                    LJIIIIZZ(this.c.remove(c1cdv.LIZ));
                    BdpLogger.i("G_Ad.Interstitial.Impl", "create: destroy first");
                }
            }
            C1808370x3A.LJFF(LIZLLL(), gameAdModel.adUnitId, TrackLoadSettingsAtom.TYPE);
            LJII(gameAdModel);
        } else if (TrackLoadSettingsAtom.TYPE.equals(gameAdModel.type)) {
            C1CDV c1cdv2 = this.c.get(gameAdModel.adUnitId);
            if (c1cdv2 == null) {
                BdpLogger.e("G_Ad.Interstitial.Impl", "load: no object");
                r3.onFailure(2005, 25, "D", "There is no ad object to reload!");
                return;
            } else if ((c1cdv2.LIZJ != 0 || c1cdv2.LIZLLL) && -1 != c1cdv2.LIZJ) {
                LJIIIIZZ(this.c.remove(gameAdModel.adUnitId));
                LJII(gameAdModel);
            } else {
                BdpLogger.d("G_Ad.Interstitial.Impl", "load: need not");
                r3.onFailure(1003, 8, "D", "Needn't load again!");
                return;
            }
        } else if ("show".equals(gameAdModel.type)) {
            C1808260x2z c1808260x2z2 = new C1808260x2z() { // from class: X.0x30
                @Override // X.C1808260x2z, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
                public final void onSuccess(Object obj) throws JSONException {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("show: showView ");
                    sb.append(gameAdModel.adUnitId);
                    BdpLogger.d("G_Ad.Interstitial.Impl", StringBuilderCache.release(sb));
                    BdpAppContext bdpAppContextLIZLLL = this.LIZLLL();
                    String str2 = gameAdModel.adUnitId;
                    C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContextLIZLLL);
                    c1805400wyN.LIZIZ = "mp_game_interstitial_ad_show_result";
                    if (str2 == null) {
                        str2 = "";
                    }
                    c1805400wyN.LIZIZ(str2, "ad_unit_id");
                    c1805400wyN.LIZIZ("success", "result_type");
                    c1805400wyN.LIZ();
                }

                @Override // X.C1808260x2z, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
                public final void onFailure(int i, int i2, String str2, String str3, Throwable th) throws JSONException {
                    String str4 = str3;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("show: ");
                    sb.append(str4);
                    BdpLogger.d("G_Ad.Interstitial.Impl", StringBuilderCache.release(sb));
                    r3.onFailure(i, i2, str2, str4, th);
                    BdpAppContext bdpAppContextLIZLLL = this.LIZLLL();
                    String str5 = gameAdModel.adUnitId;
                    C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContextLIZLLL);
                    c1805400wyN.LIZIZ = "mp_game_interstitial_ad_show_result";
                    if (str5 == null) {
                        str5 = "";
                    }
                    c1805400wyN.LIZIZ(str5, "ad_unit_id");
                    c1805400wyN.LIZIZ("fail", "result_type");
                    c1805400wyN.LIZIZ(Integer.valueOf(i), "err_code");
                    if (str4 == null) {
                        str4 = "";
                    }
                    c1805400wyN.LIZIZ(str4, "err_msg");
                    c1805400wyN.LIZ();
                }
            };
            if (LJFF(c1808260x2z2)) {
                return;
            }
            C1CDV c1cdv3 = this.c.get(gameAdModel.adUnitId);
            if (c1cdv3 != null && c1cdv3.LIZIZ != null && c1cdv3.LIZJ == 0) {
                if (c1cdv3.LIZLLL) {
                    c1808260x2z2.onFailure(2005, 24, "D", "An ad can only be displayed once!");
                    return;
                } else {
                    c1cdv3.LIZIZ.show();
                    this.e = true;
                    c1808260x2z2.onSuccess();
                }
            } else {
                c1808260x2z2.onFailure(2005, 26, "F", "There is no Ad to show!");
                return;
            }
        } else if ("destroy".equals(gameAdModel.type)) {
            C1CDV c1cdv4 = this.c.get(gameAdModel.adUnitId);
            if (c1cdv4 == null) {
                BdpLogger.i("G_Ad.Interstitial.Impl", "destroy: null obj");
            } else {
                if (c1cdv4.LIZJ == 0 && !c1cdv4.LIZLLL) {
                    BdpLogger.e("G_Ad.Interstitial.Impl", "destroy: ad not shown");
                    r3.onFailure(2005, 27, "D", "Can't destroy a NOT shown ad!");
                    return;
                }
                LJIIIIZZ(this.c.remove(gameAdModel.adUnitId));
            }
        } else {
            r3.onFailure(1001, 93, "F", "operate type is invalid");
            return;
        }
        adCallback.onSuccess();
    }
}
