package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.02Ho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C605302Ho {
    public final Map<String, String> LIZ = new LinkedHashMap();
    public boolean LIZIZ;

    public final void LIZ(String event, String str, Map map) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (map != null) {
            obj = map.get("node_tag");
        } else {
            obj = null;
        }
        if (!Intrinsics.areEqual(obj, "default_status_view")) {
            if (map != null) {
                obj2 = map.get("node_tag");
            } else {
                obj2 = null;
            }
            if (!Intrinsics.areEqual(obj2, "goods_detail_status_view")) {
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
                for (Map.Entry entry2 : ((LinkedHashMap) this.LIZ).entrySet()) {
                    C1022980ccP.LIZJ(linkedHashMap, entry2.getKey(), entry2.getValue());
                }
                C1002310c54.LIZJ("poi_goods_detail_error", linkedHashMap);
                ALog.e("poi_goods_detail_error", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C600502Fs.LIZLLL(linkedHashMap).put("detail", str)));
                if (this.LIZIZ) {
                    return;
                }
                try {
                    ApmAgent.monitorEvent("poi_goods_detail_error", new JSONObject(TypeIntrinsics.asMutableMap(linkedHashMap)), null, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.mob.abn", "m", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("poi_goods_detail_error", "error when use Apm to monitorEvent", e);
                }
            }
        }
    }
}
