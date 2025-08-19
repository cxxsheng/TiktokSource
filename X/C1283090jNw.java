package X;

import com.bytedance.apm6.hub.config.internal.ConfigManager;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0jNw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283090jNw implements InterfaceC1283160jO3 {
    public C1283100jNx LIZ;

    @Override // X.InterfaceC1283160jO3
    public final C1283100jNx getConfig() {
        return this.LIZ;
    }

    public C1283090jNw() {
        if (C1284350jPy.LIZ()) {
            C1284320jPv.LIZ("APM-FD", "FdConfigManager:");
        }
        ConfigManager.getInstance().init();
        ConfigManager.getInstance().registerConfigListener(new InterfaceC1267160iyF() { // from class: X.0jNu
            @Override // X.InterfaceC1267160iyF
            public final void LIZ(JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                boolean z;
                C1283090jNw c1283090jNw = this.LIZ;
                c1283090jNw.getClass();
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("performance_modules");
                if (C1284350jPy.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parseConfig:");
                    sb.append(jSONObjectOptJSONObject2);
                    C1284320jPv.LIZ("APM-FD", StringBuilderCache.release(sb));
                }
                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("fd")) != null) {
                    if (C1284350jPy.LIZ()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("parseConfig:");
                        sb2.append(jSONObjectOptJSONObject);
                        C1284320jPv.LIZ("APM-FD", StringBuilderCache.release(sb2));
                    }
                    if (jSONObjectOptJSONObject.optInt("enable_upload", 0) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long jOptInt = jSONObjectOptJSONObject.optInt("fd_count_threshold", 800);
                    long jOptLong = jSONObjectOptJSONObject.optLong("collect_interval", 10L) * 60000;
                    if (jOptLong < 10) {
                        jOptLong = 600000;
                    }
                    C1283100jNx c1283100jNx = new C1283100jNx(jOptInt, jOptLong, z);
                    if (C1284350jPy.LIZ()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("parseConfig:");
                        sb3.append(c1283100jNx);
                        C1284320jPv.LIZ("APM-FD", StringBuilderCache.release(sb3));
                    }
                    c1283090jNw.LIZ = c1283100jNx;
                    C1283030jNq.LJI.LIZIZ(c1283100jNx);
                }
            }
        });
    }
}
