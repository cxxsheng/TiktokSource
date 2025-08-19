package X;

import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14aI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20331914aI {
    public static volatile SDKMonitor LIZ;
    public static volatile boolean LIZIZ;
    public static String LIZJ = "";

    @JvmStatic
    public static final void LIZLLL(Throwable e, String str) {
        Intrinsics.checkNotNullParameter(e, "e");
        JSONObject jSONObject = new JSONObject();
        C1756960viF.LIZJ(BgAudioManagerClient.API_CALLBACK_ERRMSG, str, jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        C1756960viF.LIZJ("stack", Log.getStackTraceString(e), jSONObject2);
        C1756960viF.LIZJ("type", e.getClass().getName(), jSONObject2);
        C20332614aP.LIZ(Intrinsics.stringPlus("[Monitor] -> syncsdk_exception,", jSONObject));
        try {
            EnsureManager.ensureNotReachHere(e, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.SyncMonitor", "moexc", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @JvmStatic
    public static final void LIZJ(int i, int i2, int i3) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("compress_ratio", i / i2);
            jSONObject.put("compress_msg_type", i3);
            LIZ("sync_sdk_compress", jSONObject, null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.SyncMonitor", "monitorCompressRatio", "java/lang/Exception", ProfileManager.VERSION);
            LIZLLL(e, null);
        }
    }

    @JvmStatic
    public static final void LIZ(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        String strStringPlus;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        if (LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Monitor] ");
            sb.append(serviceName);
            sb.append(", ");
            sb.append(jSONObject);
            sb.append(", ");
            sb.append(jSONObject2);
            sb.append(", ");
            sb.append(jSONObject3);
            C20332614aP.LIZJ(StringBuilderCache.release(sb));
            SDKMonitor sDKMonitor = LIZ;
            Intrinsics.checkNotNull(sDKMonitor);
            if (TextUtils.isEmpty(LIZJ)) {
                strStringPlus = "";
            } else {
                strStringPlus = Intrinsics.stringPlus("_", LIZJ);
            }
            sDKMonitor.monitorEvent(Intrinsics.stringPlus(serviceName, strStringPlus), jSONObject, jSONObject2, jSONObject3);
        }
    }
}
