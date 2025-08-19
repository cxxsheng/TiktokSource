package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aaK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944810aaK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPerfAndStabilityMonitorTag, key:");
        sb.append(str);
        sb.append(", value:");
        sb.append(str2);
        sb.append(' ');
        ALog.i("FlowMonitor", StringBuilderCache.release(sb));
        ApmAgent.addPerfTag(str, str2);
        Npth.addTag(str, str2);
    }

    public static void LIZ(long j, boolean z, boolean z2) throws JSONException {
        String str;
        Object obj;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        LIZIZ("flow_plugin_loaded", str);
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", obj);
        ApmAgent.monitorEvent("flow_plugin_loaded", jSONObject, null, null);
        Pair[] pairArr = new Pair[3];
        if (!z) {
            str2 = "0";
        }
        pairArr[0] = TuplesKt.to("is_load_success", str2);
        pairArr[1] = TuplesKt.to("load_cost", Long.valueOf(System.currentTimeMillis() - j));
        pairArr[2] = TuplesKt.to("is_already_load", Boolean.valueOf(z2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("flow_plugin_loaded", new JSONObject(MapsKt__MapsKt.mapOf(pairArr)), "com.ss.android.ugc.flow.impl.monitor.FlowPerfAndStabilityMonitor", "com.ss.android.ugc.flow.impl.monitor.FlowPerfAndStabilityMonitor", "setFlowPluginLoaded", "(ZJZ)V", "0");
    }
}
