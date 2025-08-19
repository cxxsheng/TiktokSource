package X;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462360Hxv {
    public static void LIZ(String str, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("schema", str);
            jSONObject2.put("stackTrace", Log.getStackTraceString(new Throwable()));
            BdpAppMonitor.event(null, "mp_open_miniapp_failed", jSONObject, null, jSONObject2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.ut.min150", "moopmiappfai", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
