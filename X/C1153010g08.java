package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAdapterCatConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g08, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1153010g08 {
    public static JSONObject LIZ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("code", 1);
            jSONObject2.put("from", "lynx");
            jSONObject2.put("data", jSONObject);
            jSONObject2.put("msg", "success");
            return jSONObject2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ba.con.LuckyDogWebViewEventUtil", "getLynxOnEventResult", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogWebViewEventUtil", e.getLocalizedMessage());
            return jSONObject2;
        }
    }

    public static void LIZIZ(final String str, final JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEventToWebView() on call; eventName = ");
        sb.append(str);
        sb.append("; params = ");
        sb.append(jSONObject);
        LuckyDogLogger.i("LuckyDogWebViewEventUtil", StringBuilderCache.release(sb));
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            ILuckyDogAdapterCatConfig iLuckyDogAdapterCatConfig = C1146870fqE.LIZ.LIZLLL;
            if (iLuckyDogAdapterCatConfig != null) {
                iLuckyDogAdapterCatConfig.sendEventToLuckyCatWebView(str, jSONObject);
                return;
            }
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyDogWebViewEventUtil_sendEventToWebView");
        transmitHandler.post(new Runnable() { // from class: X.0g09
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
                String str2 = str;
                JSONObject jSONObject2 = jSONObject;
                ILuckyDogAdapterCatConfig iLuckyDogAdapterCatConfig2 = luckyDogSDKConfigManager.LIZLLL;
                if (iLuckyDogAdapterCatConfig2 != null) {
                    iLuckyDogAdapterCatConfig2.sendEventToLuckyCatWebView(str2, jSONObject2);
                }
            }
        });
    }
}
