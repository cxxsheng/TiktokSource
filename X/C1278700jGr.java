package X;

import com.bytedance.apm6.hub.config.internal.ConfigManager;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0jGr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1278700jGr implements InterfaceC1278710jGs {
    public C1278730jGu LIZ;

    @Override // X.InterfaceC1278710jGs
    public C1278730jGu getConfig() {
        throw null;
    }

    public C1278700jGr() {
        ConfigManager.getInstance().init();
        ConfigManager.getInstance().registerConfigListener(new InterfaceC1267160iyF() { // from class: X.0jGq
            @Override // X.InterfaceC1267160iyF
            public final void LIZ(JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                boolean z;
                C1278700jGr c1278700jGr = this.LIZ;
                c1278700jGr.getClass();
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("performance_modules");
                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("memory")) != null) {
                    long jOptLong = jSONObjectOptJSONObject.optLong("collect_interval", 120L);
                    double dOptDouble = jSONObjectOptJSONObject.optDouble("reach_top_memory_rate", 0.8d);
                    boolean z2 = true;
                    if (jSONObjectOptJSONObject.optInt("enable_upload", 0) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (jSONObjectOptJSONObject.optInt("close_memory_collect") == 1) {
                        z2 = false;
                    }
                    c1278700jGr.LIZ = new C1278730jGu(jOptLong, dOptDouble, z, z2);
                    if (C1284350jPy.LIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parsed MemoryConfig=");
                        sb.append(c1278700jGr.LIZ);
                        C1284320jPv.LIZ("APM-Config", StringBuilderCache.release(sb));
                    }
                    C1270070j2w.LIZ.LIZJ(c1278700jGr.getConfig());
                }
            }
        });
    }
}
