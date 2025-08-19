package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aZI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944170aZI {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZJ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Spm.Companion.getClass();
        Spm spmLIZ = C1614140rzt.LIZ("a100.a100.a313");
        spmLIZ.addArg("info", info);
        C928320a9j.LIZ(spmLIZ, "LiveAudioComment");
    }

    public static void LIZ(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        try {
            jSONObject.put("callback", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.liv304", "rsam4clacaser", "org/json/JSONException", ProfileManager.VERSION);
        }
        LiveTracingMonitor.LJIIIIZZ("ttlive_sami_create_error", LiveTracingMonitor.EventModule.DIGG, i, 0L, jSONObject);
    }

    public static void LIZIZ(int i, int i2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", i2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.liv304", "rsam4cer", "org/json/JSONException", ProfileManager.VERSION);
        }
        LiveTracingMonitor.LJIIIIZZ("ttlive_sami_create_error", LiveTracingMonitor.EventModule.DIGG, i, 0L, jSONObject);
    }
}
