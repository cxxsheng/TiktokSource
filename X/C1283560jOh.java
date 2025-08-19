package X;

import com.bytedance.apm.util.ParseUtils;
import com.bytedance.apm6.hub.config.internal.ConfigManager;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0jOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283560jOh implements InterfaceC1283150jO2 {
    public C1283610jOm LIZ;

    @Override // X.InterfaceC1283150jO2
    public final C1283610jOm getConfig() {
        return this.LIZ;
    }

    public C1283560jOh() {
        ConfigManager.getInstance().init();
        ConfigManager.getInstance().registerConfigListener(new InterfaceC1267160iyF() { // from class: X.0jOl
            @Override // X.InterfaceC1267160iyF
            public final void LIZ(JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                C1283560jOh c1283560jOh = this.LIZ;
                c1283560jOh.getClass();
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("performance_modules");
                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("disk")) != null) {
                    if (C1284350jPy.LIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parseConfig:");
                        sb.append(jSONObjectOptJSONObject);
                        C1284320jPv.LIZ("APM-Disk", StringBuilderCache.release(sb));
                    }
                    C1283610jOm c1283610jOm = new C1283610jOm();
                    boolean z = false;
                    c1283610jOm.LIZ = jSONObjectOptJSONObject.optBoolean("enable_collect_apm6", false);
                    if (jSONObjectOptJSONObject.optInt("enable_upload", 0) == 1) {
                        z = true;
                    }
                    c1283610jOm.LJIIL = z;
                    if (jSONObjectOptJSONObject.optInt("dump_threshold") > 0) {
                        c1283610jOm.LIZIZ = jSONObjectOptJSONObject.optInt("dump_threshold") * 1024 * 1024;
                    }
                    if (jSONObjectOptJSONObject.optInt("abnormal_folder_size") > 0) {
                        c1283610jOm.LIZJ = jSONObjectOptJSONObject.optInt("abnormal_folder_size") * 1024 * 1024;
                    }
                    c1283610jOm.LIZLLL = jSONObjectOptJSONObject.optInt("abnormal_file_size", 100) * 1024;
                    if (jSONObjectOptJSONObject.optInt("dump_top_count") > 0) {
                        c1283610jOm.LJ = jSONObjectOptJSONObject.optInt("dump_top_count");
                    }
                    c1283610jOm.LJFF = jSONObjectOptJSONObject.optInt("dump_outdated_count", 50);
                    c1283610jOm.LJI = jSONObjectOptJSONObject.optInt("dump_top_file_count", 20);
                    c1283610jOm.LJII = jSONObjectOptJSONObject.optInt("dump_exception_dir_count", 50);
                    if (jSONObjectOptJSONObject.optInt("outdated_days") > 0) {
                        c1283610jOm.LJIIIIZZ = jSONObjectOptJSONObject.optInt("outdated_days") * 86400000;
                    }
                    c1283610jOm.LJIIIZ = ParseUtils.parseMapList(jSONObjectOptJSONObject, "disk_customed_paths");
                    c1283610jOm.LJIIJ = ParseUtils.parseList(jSONObjectOptJSONObject, "ignored_relative_paths");
                    c1283610jOm.LJIIJJI = ParseUtils.parseList(jSONObjectOptJSONObject, "compliance_relative_paths");
                    c1283560jOh.LIZ = c1283610jOm;
                    if (C1284350jPy.LIZ()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("parseConfig:");
                        sb2.append(jSONObjectOptJSONObject);
                        C1284320jPv.LIZ("APM-Disk", StringBuilderCache.release(sb2));
                    }
                    C1283060jNt.LJ.LIZIZ(c1283560jOh.LIZ);
                }
            }
        });
    }
}
