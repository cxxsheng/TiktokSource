package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.01zW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C556701zW {
    public static final Map<String, String> LIZ = new LinkedHashMap();

    public static void LIZ(String event, Map map) {
        Intrinsics.checkNotNullParameter(event, "event");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    linkedHashMap.put(key, value);
                }
            }
        }
        linkedHashMap.put("event", event);
        for (Map.Entry entry2 : ((LinkedHashMap) LIZ).entrySet()) {
            C1022980ccP.LIZJ(linkedHashMap, entry2.getKey(), entry2.getValue());
        }
        try {
            ApmAgent.monitorEvent("life_multi_tab_error", new JSONObject(TypeIntrinsics.asMutableMap(linkedHashMap)), null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mul.con.mul123", "m", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("life_multi_tab_error", "error when use Apm to monitorEvent", e);
        }
    }
}
