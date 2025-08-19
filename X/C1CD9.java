package X;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdInterceptor;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.Pair;
import org.json.JSONObject;

/* renamed from: X.1CD9, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CD9 implements OnAdStateChangeListener {
    public final /* synthetic */ GameAdModel LIZ;
    public final /* synthetic */ AdCallback LIZIZ;
    public final /* synthetic */ GameAdModel LIZJ;
    public final /* synthetic */ C1CDU LIZLLL;

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener
    public final void onAdStateChange(String str, final String str2, final JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAdStateChange adUnitId=");
        sb.append(str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("state=");
        sb2.append(str2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("data=");
        sb3.append(jSONObject);
        AppBrandLogger.i("G_Ad.Interstitial.Throttle", StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3));
        if ("loaded".equals(str2)) {
            this.LIZLLL.a.e.LIZ.cleanInterceptor("ad_interstitial_type");
            this.LIZLLL.c.LJI(this.LIZ, this.LIZIZ);
            return;
        }
        if ("error".equals(str2)) {
            final JSONObject json = new SandboxJsonObject(jSONObject).toJson();
            final int iOptInt = json.optInt("errCode", 1003);
            Pair<Boolean, IAdInterceptor> pairFail = this.LIZLLL.a.e.LIZ.fail(iOptInt, json.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG), "ad_interstitial_type", this.LIZJ, new Runnable() { // from class: X.1CDF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.e.LIZIZ.onFailure(iOptInt, json.optInt("errorCode", 0), json.optString("errorType"), "no ad data");
                    this.e.LIZ.onAdStateChanged(str2, jSONObject);
                }
            });
            if (pairFail.getFirst().booleanValue()) {
                pairFail.getSecond().operate(this.LIZ, this.LIZIZ, "ad_interstitial_type");
                return;
            }
            this.LIZIZ.onFailure(iOptInt, json.optInt("errorCode", 0), json.optString("errorType"), "no ad data");
        }
        this.LIZ.onAdStateChanged(str2, jSONObject);
    }

    public C1CD9(C1CDU c1cdu, GameAdModel gameAdModel, AdCallback adCallback, GameAdModel gameAdModel2) {
        this.LIZLLL = c1cdu;
        this.LIZ = gameAdModel;
        this.LIZIZ = adCallback;
        this.LIZJ = gameAdModel2;
    }
}
