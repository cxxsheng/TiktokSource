package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.CertRuleStatusMap;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0idr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254520idr {
    public static C1254490ido LIZ(JSONObject jSONObject) {
        List<String> listEmptyList;
        try {
            C1254490ido c1254490ido = new C1254490ido();
            c1254490ido.LIZ = jSONObject.optLong("hook_version");
            String strOptString = jSONObject.optString("customs_switch", "off");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "optString(\"customs_switch\", \"off\")");
            c1254490ido.LIZIZ = strOptString;
            c1254490ido.LIZJ = jSONObject.optLong("cert_version");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ignore_condition_key_list");
            if (jSONArrayOptJSONArray != null) {
                listEmptyList = C599902Fm.LIZLLL(jSONArrayOptJSONArray);
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            c1254490ido.LIZLLL = listEmptyList;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("cert_data");
            if (jSONObjectOptJSONObject != null) {
                CertRuleStatusMap certRuleStatusMap = c1254490ido.LJ;
                CertRuleStatusMap.Companion.getClass();
                certRuleStatusMap.mergeWithStatus$route_monitor_release(C1254540idt.LIZ(jSONObjectOptJSONObject), "parseFromJson");
                return c1254490ido;
            }
            return c1254490ido;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.be.ControlRuleResponseData$Companion", "parseFromJson$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
            return null;
        }
    }
}
