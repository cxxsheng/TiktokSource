package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jRB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1285100jRB {
    public static volatile boolean LIZ;

    public static void LIZ(final String str) {
        LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: X.0HGh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("rom_manu", Build.MANUFACTURER);
                    jSONObject.put("rom_api", Build.VERSION.SDK_INT);
                    jSONObject.put("rom_device", Build.DEVICE);
                    jSONObject.put("rom_model", Build.MODEL);
                    jSONObject.put("rom_product", Build.PRODUCT);
                    jSONObject.put("rom_type", Build.TYPE);
                    jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
                    ApmAgent.monitorEvent("looper_monitor_opt", jSONObject, null, null);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gc.LooperMonitorHelper$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }
}
