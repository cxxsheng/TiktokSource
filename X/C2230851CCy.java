package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdErrorIntercept;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.minigame.merge.miniapp.ad.model.AdType;
import com.tt.miniapphost.AppBrandLogger;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1CCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230851CCy extends C1CD2 implements C1CDQ {
    public final C1CDQ c;
    public volatile boolean d;
    public GameAdModel e;
    public final AtomicBoolean f;

    @Override // X.C1CDQ
    public final AdType getAdType() {
        return this.c.getAdType();
    }

    @Override // X.C1CDQ
    public final boolean isShowingVideoAd() {
        return this.c.isShowingVideoAd();
    }

    @Override // X.C1CDQ
    public final boolean onBackPressed() {
        return this.c.onBackPressed();
    }

    @Override // X.C1CDQ
    public final void LIZ(GameAdModel gameAdModel, AdCallback adCallback) {
        LJI(gameAdModel, adCallback, null);
    }

    @Override // X.C1CDQ
    public final void createVideoAd(GameAdModel gameAdModel, AdCallback adCallback) {
        if (LJFF(gameAdModel, adCallback)) {
            return;
        }
        this.e = gameAdModel;
        adCallback.onSuccess();
        gameAdModel.onAdStateChanged("loaded", new JSONObject());
    }

    public final boolean LJFF(GameAdModel gameAdModel, AdCallback adCallback) throws JSONException {
        if (!(LIZIZ() instanceof FragmentActivity)) {
            adCallback.onNotSupported();
            return true;
        }
        C1CDW c1cdwCheckAdUnitId = LIZJ().checkAdUnitId(gameAdModel.adUnitId, this.c.getAdType());
        if (!c1cdwCheckAdUnitId.LIZ) {
            gameAdModel.onAdError(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            adCallback.onFailure(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            C19IB.LIZ(this.b.getAppContext(), -1, true);
            return true;
        }
        return false;
    }

    public C2230851CCy(C1CDQ c1cdq, C1CD6 c1cd6, C1CDR c1cdr) {
        super(c1cd6, c1cdr);
        this.f = new AtomicBoolean(true);
        this.c = c1cdq;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.1CD5] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0wyk] */
    public final void LJI(final GameAdModel gameAdModel, final AdCallback adCallback, AdErrorIntercept adErrorIntercept) {
        if (LJFF(gameAdModel, adCallback)) {
            return;
        }
        BdpAppContext bdpAppContextLIZLLL = LIZLLL();
        String str = gameAdModel.adUnitId;
        String str2 = gameAdModel.type;
        C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContextLIZLLL);
        c1805400wyN.LIZIZ = "mp_video_ad_operate";
        if (str == null) {
            str = "";
        }
        c1805400wyN.LIZIZ(str, "ad_unit_id");
        if (str2 == null) {
            str2 = "";
        }
        c1805400wyN.LIZIZ(str2, "operation_type");
        c1805400wyN.LIZ();
        if (TextUtils.equals(gameAdModel.type, TrackLoadSettingsAtom.TYPE)) {
            adCallback.onSuccess();
            gameAdModel.onAdStateChanged("loaded", new JSONObject());
            return;
        }
        if (TextUtils.equals(gameAdModel.type, "destroy")) {
            this.c.LIZ(gameAdModel, adCallback);
            this.f.set(true);
            this.d = false;
            return;
        }
        if (TextUtils.equals(gameAdModel.type, "show")) {
            if (!this.f.getAndSet(false)) {
                adCallback.onSuccess();
                return;
            }
            final ?? r2 = new AdCallback.AdCallbackProxy(adCallback) { // from class: X.0wyk
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
                public final void onContextException() {
                    this.LIZ.f.set(true);
                    super.onContextException();
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
                public final void onNotSupported() {
                    this.LIZ.f.set(true);
                    super.onNotSupported();
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
                public final void onFailure(int i, int i2, String str3, String str4, Throwable th) {
                    this.LIZ.f.set(true);
                    super.onFailure(i, i2, str3, str4, th);
                }
            };
            ?? r1 = new C1CDS(gameAdModel) { // from class: X.1CD5
                @Override // X.C1CDS, com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel
                public final void onAdStateChanged(String str3, JSONObject jSONObject) {
                    if ("close".equals(str3) || "error".equals(str3)) {
                        this.LIZIZ.f.set(true);
                    }
                    super.onAdStateChanged(str3, jSONObject);
                }
            };
            GameAdModel gameAdModel2 = new GameAdModel(gameAdModel);
            gameAdModel2.setOnAdStateChangeListener(new C2230861CCz(this, r1, r2, adErrorIntercept));
            if (!this.d) {
                GameAdModel gameAdModel3 = this.e;
                if (gameAdModel3 != null) {
                    gameAdModel2.multiMode = gameAdModel3.multiMode;
                    gameAdModel2.multiRewardMsg = gameAdModel3.multiRewardMsg;
                    gameAdModel2.rewardAgainTimes = gameAdModel3.rewardAgainTimes;
                    gameAdModel2.multiRewardMsgArray = gameAdModel3.multiRewardMsgArray;
                    gameAdModel2.progressTip = gameAdModel3.progressTip;
                }
                this.c.createVideoAd(gameAdModel2, new AdCallback.AdCallbackProxy(r2) { // from class: X.0wyn
                    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
                    public final void onSuccess(Object obj) {
                        this.LIZ.d = true;
                        AppBrandLogger.i("G_Ad.Video.Throttle", "show trigger create/request success");
                    }
                });
                return;
            }
            gameAdModel2.type = TrackLoadSettingsAtom.TYPE;
            this.c.LIZ(gameAdModel2, new AdCallback.AdCallbackProxy(r2) { // from class: X.0wym
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback.AdCallbackProxy, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
                public final void onSuccess(Object obj) {
                    AppBrandLogger.i("G_Ad.Video.Throttle", "show trigger load/request success");
                }
            });
            return;
        }
        this.c.LIZ(gameAdModel, adCallback);
    }
}
