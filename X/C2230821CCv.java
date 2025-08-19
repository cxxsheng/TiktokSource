package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.minigame.merge.miniapp.ad.model.AdType;
import com.minigame.merge.miniapp.ad.service.BdpPangolinAdDependService;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1CCv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230821CCv extends C1CD2 implements C1CDQ {
    @Override // X.C1CDQ
    public final boolean isShowingVideoAd() {
        return false;
    }

    @Override // X.C1CDQ
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.C1CDQ
    public final AdType getAdType() {
        return AdType.GAME_EXCITING_VIDEO;
    }

    public C2230821CCv(C1CD6 c1cd6, C1CDR c1cdr) {
        super(c1cd6, c1cdr);
    }

    @Override // X.C1CDQ
    public final void LIZ(GameAdModel gameAdModel, final AdCallback adCallback) throws JSONException {
        C1808260x2z c1808260x2z = new C1808260x2z() { // from class: X.0x35
            @Override // X.C1808260x2z, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onFailure(int i, int i2, String str, String str2, Throwable th) {
                adCallback.onFailure(i, i2, str, str2);
            }
        };
        C1CDW c1cdwCheckAdUnitId = LIZJ().checkAdUnitId(gameAdModel.adUnitId, AdType.GAME_EXCITING_VIDEO);
        if (!c1cdwCheckAdUnitId.LIZ) {
            gameAdModel.onAdError(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            c1808260x2z.onFailure(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            return;
        }
        BdpLogger.d("VideoAdServiceImplPangolin", "operateVideoAd", "adUnitId", gameAdModel.adUnitId, "type", gameAdModel.type);
        if (TextUtils.equals(gameAdModel.type, TrackLoadSettingsAtom.TYPE)) {
            gameAdModel.onAdStateChanged("loaded", new JSONObject());
        } else if (TextUtils.equals(gameAdModel.type, "show")) {
            ((BdpPangolinAdDependService) BdpManager.getInst().getService(BdpPangolinAdDependService.class)).startExcitingVideoAd(LIZLLL().getApplicationContext(), this.b.getAppContext().getAppInfo().getAppId(), null, new C11GN() { // from class: X.1CDe
            });
            return;
        } else if (!TextUtils.equals(gameAdModel.type, "destroy")) {
            c1808260x2z.onFailure(1001, 93, "F", "operate type is invalid");
            return;
        }
        adCallback.onSuccess();
    }

    @Override // X.C1CDQ
    public final void createVideoAd(GameAdModel gameAdModel, AdCallback adCallback) throws JSONException {
        final C1805660wyn c1805660wyn = (C1805660wyn) adCallback;
        C1808260x2z c1808260x2z = new C1808260x2z() { // from class: X.0x2y
            @Override // X.C1808260x2z, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onContextException() {
                c1805660wyn.onContextException();
            }

            @Override // X.C1808260x2z, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onNotSupported() {
                c1805660wyn.onNotSupported();
            }

            @Override // X.C1808260x2z, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onSuccess(Object obj) {
                c1805660wyn.onSuccess(obj);
            }

            @Override // X.C1808260x2z, com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback
            public final void onFailure(int i, int i2, String str, String str2, Throwable th) {
                c1805660wyn.onFailure(i, i2, str, str2);
            }
        };
        C1CDW c1cdwCheckAdUnitId = LIZJ().checkAdUnitId(gameAdModel.adUnitId, AdType.GAME_EXCITING_VIDEO);
        if (!c1cdwCheckAdUnitId.LIZ) {
            gameAdModel.onAdError(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            c1808260x2z.onFailure(c1cdwCheckAdUnitId.LIZIZ, c1cdwCheckAdUnitId.LIZJ, c1cdwCheckAdUnitId.LIZLLL, c1cdwCheckAdUnitId.LJ);
            C19IB.LIZ(this.b.getAppContext(), -1, true);
        } else {
            BdpLogger.d("VideoAdServiceImplPangolin", "createVideoAd", "adUnitId", gameAdModel.adUnitId);
            ((BdpPangolinAdDependService) BdpManager.getInst().getService(BdpPangolinAdDependService.class)).loadExcitingVideoAd(LIZLLL().getApplicationContext(), this.b.getAppContext().getAppInfo().getAppId(), null, null);
            gameAdModel.onAdStateChanged("loaded", new JSONObject());
            adCallback.onSuccess();
        }
    }
}
