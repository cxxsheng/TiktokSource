package X;

import android.content.Context;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.utils.OneTimeEnum;
import java.util.Iterator;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19919112pu {
    public static volatile long LIZ;
    public static volatile boolean LIZIZ;

    static {
        C19905412nh.LIZ.LIZ(OneTimeEnum.VIDEO_REQ);
        LIZ = -1L;
        LIZIZ = false;
    }

    public static boolean LIZ() {
        if (LIZIZ) {
            return true;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        if (LIZ <= 0) {
            LIZ = KevaSpAopHook.getSharedPreferences(applicationContext, "ies_log_flag", 0).getLong("first_install_time_key", 1L);
            if (LIZ <= 0) {
                LIZ = System.currentTimeMillis();
                KevaSpAopHook.getSharedPreferences(appContextManager.getApplicationContext(), "ies_log_flag", 0).edit().putLong("first_install_time_key", System.currentTimeMillis()).apply();
            }
        }
        if (LIZ + 172800000 > System.currentTimeMillis()) {
            return false;
        }
        if (!LIZIZ) {
            LIZIZ = true;
            KevaSpAopHook.getSharedPreferences(applicationContext, "ies_log_flag", 0).edit().putLong("first_install_time_key", 1L).apply();
        }
        return true;
    }

    public static void LIZIZ(long j, final String str, final JSONObject jSONObject) throws JSONException {
        if (LIZ()) {
            return;
        }
        final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        try {
            jSONObject.put("local_time", j / 1000);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.ies4.low1", "l", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Task.callInBackground(new Callable() { // from class: X.0izu
            public final /* synthetic */ String c = "low_retain";

            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                JSONObject jSONObject2 = jSONObject;
                String str2 = str;
                String str3 = this.c;
                Context context = applicationContext;
                JSONObject jSONObject3 = new JSONObject();
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    try {
                        String next = itKeys.next();
                        jSONObject3.put(next, jSONObject2.get(next));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.met2.ies4.low1", "lam57", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                jSONObject3.put("event", str2);
                AbstractC1633080sUR<C790930Utc> abstractC1633080sUR = C21684219mv.LIZ;
                jSONObject3.put("session_id", C21684219mv.LIZIZ);
                jSONObject3.put(Scene.SCENE_SERVICE, str3);
                AppLog.recordMiscLog(context, "app_perf", jSONObject3);
                return null;
            }
        });
    }
}
