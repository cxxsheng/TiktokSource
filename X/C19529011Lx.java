package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19529011Lx implements IHttpCallback {
    public final /* synthetic */ JSONObject LIZ;
    public final /* synthetic */ C19529111Ly LIZIZ;

    @Override // com.ss.android.download.api.config.IHttpCallback
    public final void onError(Throwable th) {
    }

    @Override // com.ss.android.download.api.config.IHttpCallback
    public final void onResponse(final String str) {
        this.LIZIZ.LIZIZ.post(new Runnable() { // from class: X.11Lw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    this.b.LIZIZ.getClass();
                    if (jSONObject.optInt("code", -1) == 0 && jSONObject.optInt("status") == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("enable_feature");
                    if (z) {
                        if (GameCenterBase.LJIIIIZZ().LJII().optInt("enable_cancel_reserve", 0) == 1) {
                            C19529011Lx c19529011Lx = this.b;
                            C19529111Ly c19529111Ly = c19529011Lx.LIZIZ;
                            JSONObject jSONObject2 = c19529011Lx.LIZ;
                            c19529111Ly.getClass();
                            String strOptString = jSONObject2.optString("cancel_reserve_url");
                            if (!TextUtils.isEmpty(strOptString)) {
                                HashMap map = new HashMap();
                                map.put("unified_game_id", jSONObject2.optString("order_id"));
                                DownloadComponentManager.getInstance().submitCPUTask(new RunnableC19529211Lz(strOptString, map, new C19528511Ls(c19529111Ly, jSONObject2, jSONObjectOptJSONObject)));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C19529011Lx c19529011Lx2 = this.b;
                    c19529011Lx2.LIZIZ.LIZIZ(c19529011Lx2.LIZ, jSONObjectOptJSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.GAppOrderManager$2$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    public C19529011Lx(C19529111Ly c19529111Ly, JSONObject jSONObject) {
        this.LIZIZ = c19529111Ly;
        this.LIZ = jSONObject;
    }
}
