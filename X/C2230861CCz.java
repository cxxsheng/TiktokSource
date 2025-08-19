package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdErrorIntercept;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONObject;

/* renamed from: X.1CCz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230861CCz implements OnAdStateChangeListener {
    public final /* synthetic */ C1CDS LIZ;
    public final /* synthetic */ AdCallback.AdCallbackProxy LIZIZ;
    public final /* synthetic */ AdErrorIntercept LIZJ;
    public final /* synthetic */ C2230851CCy LIZLLL;

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener
    public final void onAdStateChange(String str, final String str2, final JSONObject jSONObject) {
        AdErrorIntercept adErrorIntercept;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAdStateChange adUnitId=");
        sb.append(str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("state=");
        sb2.append(str2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("data=");
        sb3.append(jSONObject);
        AppBrandLogger.i("G_Ad.Video.Throttle", StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3));
        if ("loaded".equals(str2)) {
            this.LIZLLL.c.LIZ(this.LIZ, this.LIZIZ);
            return;
        }
        if ("close".equals(str2) || "error".equals(str2)) {
            this.LIZLLL.f.set(true);
        }
        if ("error".equals(str2)) {
            final JSONObject json = new SandboxJsonObject(jSONObject).toJson();
            final int iOptInt = json.optInt("errCode", 1003);
            if (!TextUtils.equals("none", ((DeviceService) this.LIZLLL.LIZLLL().getService(DeviceService.class)).getNetworkManager().getNetworkType()) && (adErrorIntercept = this.LIZJ) != null && (iOptInt == 1004 || iOptInt == 1003)) {
                adErrorIntercept.onIntercept(str, iOptInt, new Runnable() { // from class: X.1CD3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.e.LIZIZ.onFailure(iOptInt, json.optInt("errorCode", 0), json.optString("errorType"), "no ad data");
                        this.e.LIZ.onAdStateChanged(str2, jSONObject);
                    }
                });
                return;
            }
            this.LIZIZ.onFailure(iOptInt, json.optInt("errorCode", 0), json.optString("errorType"), "no ad data");
        }
        this.LIZ.onAdStateChanged(str2, jSONObject);
    }

    public C2230861CCz(C2230851CCy c2230851CCy, C1CD5 c1cd5, C1805630wyk c1805630wyk, AdErrorIntercept adErrorIntercept) {
        this.LIZLLL = c2230851CCy;
        this.LIZ = c1cd5;
        this.LIZIZ = c1805630wyk;
        this.LIZJ = adErrorIntercept;
    }
}
