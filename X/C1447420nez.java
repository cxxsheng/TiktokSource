package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.utils.LibraryLoader;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0nez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447420nez {
    public static final C1447420nez LIZ = new C1447420nez();
    public static long LIZIZ;

    public static String LIZ() {
        String str;
        boolean zLoadLibrary;
        String str2;
        if (PluginType.PullSo.isInstalled()) {
            str = "installed";
        } else {
            str = "uninstalled";
        }
        String strConcat = "plugin-".concat(str);
        try {
            zLoadLibrary = LibraryLoader.loadLibrary("ttquic");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.api.mon.LiveBwProbeMonitor", "pluginSoState", "java/lang/Throwable", ProfileManager.VERSION);
            zLoadLibrary = false;
        }
        if (zLoadLibrary) {
            str2 = "loaded";
        } else {
            str2 = "unloaded";
        }
        return strConcat + '-' + "so-".concat(str2);
    }

    public final void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "msg", msg);
        JSONObject jSONObject2 = new JSONObject();
        BaseMonitor.LJIIL(jSONObject2, "status_code", 0);
        LIZJ(this, jSONObject2, jSONObject, 2);
    }

    public static void LIZJ(C1447420nez c1447420nez, JSONObject jSONObject, JSONObject jSONObject2, int i) {
        JSONObject jSONObject3;
        if ((i & 1) != 0) {
            jSONObject = new JSONObject();
        }
        if ((i & 2) != 0) {
            jSONObject3 = new JSONObject();
        } else {
            jSONObject3 = null;
        }
        if ((i & 4) != 0) {
            jSONObject2 = new JSONObject();
        }
        c1447420nez.getClass();
        LiveTracingMonitor.LJ("ttlive_anchor_screenshot_bw_probe_track", LiveTracingMonitor.EventModule.GAME_LIVE, jSONObject, jSONObject3, jSONObject2);
    }

    public final void LIZLLL(int i, int i2, String traceMsg, String domain, String errorMsg, boolean z) {
        Intrinsics.checkNotNullParameter(traceMsg, "traceMsg");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "msg", traceMsg);
        JSONObject jSONObject2 = new JSONObject();
        BaseMonitor.LJIIL(jSONObject2, "status_code", 102);
        BaseMonitor.LJIIL(jSONObject2, "error_code", i);
        BaseMonitor.LJIILJJIL(jSONObject2, "error_msg", errorMsg);
        BaseMonitor.LJIILJJIL(jSONObject2, "trace_msg", traceMsg);
        BaseMonitor.LJIIL(jSONObject2, "result_code", i2);
        BaseMonitor.LJIILJJIL(jSONObject2, "domain", domain);
        BaseMonitor.LJIILLIIL(jSONObject2, "is_screen_shot", z);
        BaseMonitor.LJIILJJIL(jSONObject2, "plugin_so", LIZ());
        LIZJ(this, jSONObject2, jSONObject, 2);
        LIZIZ(this, i, i2, domain, null, errorMsg, z, System.currentTimeMillis() - LIZIZ, LIZ(), 8);
    }

    public static void LIZIZ(C1447420nez c1447420nez, int i, int i2, String str, String str2, String str3, boolean z, long j, String str4, int i3) {
        String str5;
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            str = "";
        }
        if ((i3 & 8) != 0) {
            str2 = "";
        }
        if ((i3 & 16) != 0) {
            str3 = "";
        }
        if ((i3 & 32) != 0) {
            z = true;
        }
        if ((i3 & 64) != 0) {
            j = 0;
        }
        if ((i3 & 128) != 0) {
            str4 = "";
        }
        c1447420nez.getClass();
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("speed_test_duration", String.valueOf(j));
        pairArr[1] = TuplesKt.to("error_code", String.valueOf(i));
        pairArr[2] = TuplesKt.to("result_code", String.valueOf(i2));
        pairArr[3] = TuplesKt.to("domain", str);
        pairArr[4] = TuplesKt.to("probe_resolution", str2);
        pairArr[5] = TuplesKt.to("error_msg", str3);
        if (z) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        pairArr[6] = TuplesKt.to("is_screen_shot", str5);
        pairArr[7] = TuplesKt.to("plugin_so_state", str4);
        C2359291HGy.LIZLLL().sendLog("livesdk_golive_speedtest", MapsKt__MapsKt.hashMapOf(pairArr), new Object[0]);
    }
}
