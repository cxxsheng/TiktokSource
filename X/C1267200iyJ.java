package X;

import com.bytedance.apm6.hub.config.internal.ConfigManager;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0iyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267200iyJ implements InterfaceC1267210iyK {
    public C1262160iqB LIZ;

    @Override // X.InterfaceC1267210iyK
    public final C1262160iqB getConfig() {
        return this.LIZ;
    }

    public C1267200iyJ() {
        ConfigManager.getInstance().init();
        ConfigManager.getInstance().registerConfigListener(new InterfaceC1267160iyF() { // from class: X.0iyI
            @Override // X.InterfaceC1267160iyF
            public final void LIZ(JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                C1267200iyJ c1267200iyJ = this.LIZ;
                c1267200iyJ.getClass();
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("performance_modules");
                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("memory")) != null) {
                    boolean z = true;
                    if (jSONObjectOptJSONObject.optInt("enable_alloc_collect", 0) != 1) {
                        z = false;
                    }
                    jSONObjectOptJSONObject.optInt("enable_alloc_upload", 0);
                    c1267200iyJ.LIZ = new C1262160iqB(z, jSONObjectOptJSONObject.optInt("alloc_collect_per_thousand_alloc", 0), jSONObjectOptJSONObject.optInt("alloc_dump_per_thousand_collect", 0), jSONObjectOptJSONObject.optInt("alloc_threshold_alloc_frequency", 0), jSONObjectOptJSONObject.optLong("alloc_threshold_alloc_size", 0L));
                    if (C1284350jPy.LIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parsed JavaAllocConfig=");
                        sb.append(c1267200iyJ.LIZ);
                        C1284320jPv.LIZ("APM-Config", StringBuilderCache.release(sb));
                    }
                    C1262180iqD c1262180iqD = C1261960ipr.LIZ;
                    C1262160iqB c1262160iqB = c1267200iyJ.LIZ;
                    if (c1262160iqB != null) {
                        c1262180iqD.LIZ = c1262160iqB;
                    }
                }
            }
        });
    }
}
