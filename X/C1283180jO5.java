package X;

import com.GlobalProxyLancet;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jO5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283180jO5 extends AbstractC1283080jNv {
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final boolean LJFF;
    public final long LJI;
    public final long LJII;
    public final long LJIIIIZZ;
    public final long LJIIIZ;
    public final long LJIIJ;
    public final long LJIIJJI;
    public final double LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public Map<Object, Object> LJIILL;

    @Override // X.AbstractC1283080jNv
    public final String LJ() {
        return "memory";
    }

    @Override // X.InterfaceC1283950jPK
    public final boolean isValid() {
        return true;
    }

    @Override // X.AbstractC1283080jNv
    public final JSONObject LIZIZ() {
        boolean z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, C0HTA.LIZ().LJ());
            jSONObject.put("process_name", ApmContext.getCurrentProcessName());
            if (!this.LJFF) {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("is_front", z);
            jSONObject.put("is_main_process", ApmContext.LJIIIIZZ());
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.mem.monitorable.MemoryPerfDataEvent", "getExtraStatus", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.AbstractC1283080jNv
    public final JSONObject LIZLLL() throws JSONException {
        JSONObject jSONObjectLIZIZ = C0HTA.LIZ().LIZIZ();
        if (this.LJIILJJIL) {
            try {
                C1267400iyd.LIZ(jSONObjectLIZIZ, C0HTA.LIZ().LIZLLL());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.mem.monitorable.MemoryPerfDataEvent", "getFilters", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C0HTC c0htc = (C0HTC) C1283360jON.LIZ(C0HTC.class);
        if (c0htc != null) {
            try {
                C1267400iyd.LIZ(jSONObjectLIZIZ, c0htc.getDeviceInfo());
                return jSONObjectLIZIZ;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.apm6.mem.monitorable.MemoryPerfDataEvent", "getFilters", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jSONObjectLIZIZ;
    }

    public final C1283190jO6 LJI() {
        C1283190jO6 c1283190jO6 = new C1283190jO6();
        c1283190jO6.LIZ = this.LIZIZ;
        c1283190jO6.LIZIZ = this.LIZJ;
        c1283190jO6.LIZJ = this.LIZLLL;
        c1283190jO6.LIZLLL = this.LJ;
        c1283190jO6.LJ = this.LJFF;
        c1283190jO6.LJFF = this.LJI;
        c1283190jO6.LJI = this.LJII;
        c1283190jO6.LJII = this.LJIIIIZZ;
        c1283190jO6.LJIIIIZZ = this.LJIIIZ;
        c1283190jO6.LJIIIZ = this.LJIIJ;
        c1283190jO6.LJIIJ = this.LJIIJJI;
        c1283190jO6.LJIIJJI = this.LJIILIIL;
        return c1283190jO6;
    }

    @Override // X.AbstractC1283080jNv
    public final JSONObject LIZJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("gc_count", this.LIZIZ);
            jSONObject.put("gc_time", this.LIZJ);
            jSONObject.put("block_gc_count", this.LIZLLL);
            jSONObject.put("block_gc_time", this.LJ);
            if (this.LJFF) {
                jSONObject.put("dalvik_pss_background", this.LJIIIZ);
                jSONObject.put("native_pss_background", this.LJI);
                jSONObject.put("total_pss_background", this.LJII);
                jSONObject.put("java_heap_background", this.LJIIIIZZ);
                jSONObject.put("java_heap_background_used_rate", this.LJIIL);
                jSONObject.put("vm_size_background", this.LJIIJJI);
                jSONObject.put("graphics_background", this.LJIIJ);
            } else {
                jSONObject.put("dalvik_pss_foreground", this.LJIIIZ);
                jSONObject.put("native_pss_foreground", this.LJI);
                jSONObject.put("total_pss_foreground", this.LJII);
                jSONObject.put("java_heap_foreground", this.LJIIIIZZ);
                jSONObject.put("java_heap_foreground_used_rate", this.LJIIL);
                jSONObject.put("vm_size_foreground", this.LJIIJJI);
                jSONObject.put("graphics_foreground", this.LJIIJ);
            }
            if (this.LJIILIIL) {
                jSONObject.put("reach_top_java", 1);
            }
            LJFF(jSONObject);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.mem.monitorable.MemoryPerfDataEvent", "getExtraValues", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryPerfMonitorable{gcCount=");
        sb.append(this.LIZIZ);
        sb.append(", gcTime=");
        sb.append(this.LIZJ);
        sb.append(", blockingGcCount=");
        sb.append(this.LIZLLL);
        sb.append(", blockingGcTime=");
        sb.append(this.LJ);
        sb.append(", background=");
        sb.append(this.LJFF);
        sb.append(", nativePss=");
        sb.append(this.LJI);
        sb.append(", totalPss=");
        sb.append(this.LJII);
        sb.append(", javaUsedMemory=");
        sb.append(this.LJIIIIZZ);
        sb.append(", dalvikUsedSize=");
        sb.append(this.LJIIIZ);
        sb.append(", graphics=");
        sb.append(this.LJIIJ);
        sb.append(", vmSize=");
        sb.append(this.LJIIJJI);
        sb.append(", javaUsedMemoryRate=");
        sb.append(this.LJIIL);
        sb.append(", isMemoryReachTop=");
        sb.append(this.LJIILIIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJFF(JSONObject jSONObject) throws JSONException {
        try {
            Map<Object, Object> map = this.LJIILL;
            if (map == null) {
                return;
            }
            for (Map.Entry<Object, Object> entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), Long.parseLong((String) entry.getValue()));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.mem.monitorable.MemoryPerfDataEvent", "calMapsInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C1283180jO5(long j, long j2, long j3, long j4, boolean z, long j5, long j6, long j7, long j8, long j9, long j10, double d, boolean z2, boolean z3) {
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = j4;
        this.LJFF = z;
        this.LJI = j5;
        this.LJII = j6;
        this.LJIIIIZZ = j7;
        this.LJIIIZ = j8;
        this.LJIIJ = j9;
        this.LJIIJJI = j10;
        this.LJIIL = d;
        this.LJIILIIL = z2;
        this.LJIILJJIL = z3;
    }
}
