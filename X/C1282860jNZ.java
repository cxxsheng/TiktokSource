package X;

import com.bytedance.apm.ApmContext;
import com.bytedance.apm.util.Pair;
import com.bytedance.apm6.cpu.collect.CpuCacheItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0jNZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282860jNZ extends AbstractC1283080jNv {
    public final CpuCacheItem.CpuDataType LIZIZ;
    public final C1282020jMD LIZJ;
    public final String LIZLLL;
    public final double LJ;
    public final double LJFF;
    public final double LJI;
    public final double LJII;
    public float LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final List<Pair<String, Double>> LJIIJJI;

    @Override // X.InterfaceC1283950jPK
    public final boolean isValid() {
        return true;
    }

    @Override // X.AbstractC1283080jNv
    public final String LJ() {
        List<Pair<String, Double>> list = this.LJIIJJI;
        if (list != null && !((ArrayList) list).isEmpty()) {
            return "cpu_thread";
        }
        return "cpu";
    }

    @Override // X.AbstractC1283080jNv
    public final JSONObject LIZIZ() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("process_name", ApmContext.getCurrentProcessName());
            jSONObject.put("is_main_process", ApmContext.isMainProcess());
            jSONObject.put(Scene.SCENE_SERVICE, this.LIZLLL);
            int i = C1282910jNe.LIZ[this.LIZIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        jSONObject.put("data_type", "front");
                        return jSONObject;
                    }
                } else {
                    jSONObject.put("data_type", "back");
                    return jSONObject;
                }
            } else {
                jSONObject.put("data_type", "mix");
            }
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.col.CpuReportEvent", "getExtraStatus", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.AbstractC1283080jNv
    public final JSONObject LIZLLL() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_auto_sample", this.LJIIIZ);
            if (this.LIZJ != null) {
                jSONObject.put("network_type", NetworkUtils.getNetworkTypeFast(ApmContext.getContext()));
                jSONObject.put("battery_level", this.LIZJ.LIZJ);
                jSONObject.put("cpu_hardware", this.LIZJ.LIZ);
                jSONObject.put("is_charging", this.LIZJ.LIZIZ);
                jSONObject.put("power_save_mode", this.LIZJ.LJ);
                jSONObject.put("thermal_status", this.LIZJ.LIZLLL);
                jSONObject.put("battery_thermal", this.LIZJ.LJFF);
                jSONObject.put("is_normal_sample_state", this.LJIIJ);
            }
            float f = this.LJIIIIZZ;
            if (f > 0.0f) {
                jSONObject.put("battery_current", f);
            }
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.col.CpuReportEvent", "getFilters", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1283080jNv
    public final JSONObject LIZJ() {
        boolean z;
        F f;
        S s;
        try {
            JSONObject jSONObject = new JSONObject();
            List<Pair<String, Double>> list = this.LJIIJJI;
            if (list != null && !((ArrayList) list).isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Iterator it = ((ArrayList) this.LJIIJJI).iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    if (pair != null && (f = pair.first) != 0 && !((String) f).isEmpty() && (s = pair.second) != 0 && ((Double) s).doubleValue() != 0.0d) {
                        jSONObject.put((String) pair.first, pair.second);
                    }
                }
            } else {
                double d = this.LJ;
                if (d > -1.0d && this.LJFF > -1.0d) {
                    jSONObject.put("app_usage_rate", d);
                    jSONObject.put("app_max_usage_rate", this.LJFF);
                }
                double d2 = this.LJI;
                if (d2 > -1.0d && this.LJII > -1.0d) {
                    jSONObject.put("app_stat_speed", d2);
                    jSONObject.put("app_max_stat_speed", this.LJII);
                }
            }
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.col.CpuReportEvent", "getExtraValues", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public C1282860jNZ(CpuCacheItem.CpuDataType cpuDataType, String str, List<Pair<String, Double>> list, C1282020jMD c1282020jMD) {
        this.LJ = -1.0d;
        this.LJFF = -1.0d;
        this.LJI = -1.0d;
        this.LJII = -1.0d;
        this.LJIIIIZZ = -1.0f;
        this.LJIIIZ = true;
        this.LJIIJ = true;
        this.LJIIJJI = new ArrayList(list);
        this.LIZIZ = cpuDataType;
        this.LIZLLL = str;
        this.LIZJ = c1282020jMD;
    }

    public C1282860jNZ(CpuCacheItem.CpuDataType cpuDataType, String str, double d, double d2, double d3, double d4, C1282020jMD c1282020jMD) {
        this.LJ = -1.0d;
        this.LJFF = -1.0d;
        this.LJI = -1.0d;
        this.LJII = -1.0d;
        this.LJIIIIZZ = -1.0f;
        this.LJIIIZ = true;
        this.LJIIJ = true;
        this.LIZIZ = cpuDataType;
        this.LIZLLL = str;
        this.LJ = d;
        this.LJFF = d2;
        this.LJI = d3;
        this.LJII = d4;
        this.LIZJ = c1282020jMD;
    }
}
