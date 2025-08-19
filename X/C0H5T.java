package X;

import com.bytedance.apm.ApmContext;
import com.bytedance.apm.data.type.PerfData;
import com.bytedance.apm.logging.DebugLogger;
import com.bytedance.apm.logging.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0H5T, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H5T {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public boolean LJIIL = true;
    public String LJIILIIL;
    public String LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public long LJIJJLI;
    public int LJIL;
    public int LJJ;
    public int LJJI;
    public int LJJIFFI;
    public long LJJII;

    public final void LIZ() {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJFF = 0L;
        this.LJI = 0L;
        this.LJII = 0L;
        this.LJIIIIZZ = 0L;
        this.LJIIIZ = 0L;
        this.LJIIJ = 0L;
        this.LJIIJJI = 0L;
        this.LJIIL = true;
        this.LJIILIIL = "";
        this.LJIILJJIL = "";
    }

    public final boolean LIZJ(boolean z) throws JSONException {
        boolean z2;
        JSONObject jSONObjectLIZIZ = LIZIZ(z);
        if (jSONObjectLIZIZ != null && jSONObjectLIZIZ.length() > 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_main_process", this.LJIIL);
            jSONObject.put("process_name", this.LJIILIIL);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sid", this.LJIILJJIL);
            C1284700jQX.LJI().LIZIZ(new PerfData("battery", "", jSONObjectLIZIZ, jSONObject, jSONObject2));
            if (ApmContext.isDebugMode()) {
                String str = DebugLogger.TAG_BATTERY;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stats report, processName: ");
                sb.append(this.LJIILIIL);
                Logger.i(str, StringBuilderCache.release(sb));
            }
            z2 = true;
        } else {
            z2 = false;
            if (ApmContext.isDebugMode()) {
                String str2 = DebugLogger.TAG_BATTERY;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("stats report failed, processName: ");
                sb2.append(this.LJIILIIL);
                Logger.i(str2, StringBuilderCache.release(sb2));
            }
        }
        LIZ();
        return z2;
    }

    public final JSONObject LIZIZ(boolean z) throws JSONException {
        boolean z2;
        JSONObject jSONObject = new JSONObject();
        if (this.LIZ > 60000) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            jSONObject.put("front_alarm", this.LJFF);
            jSONObject.put("front_loc_p_time", this.LIZLLL / 1000);
            jSONObject.put("front_power_p_time", this.LJ / 1000);
            long j = this.LIZJ;
            if (j < 0) {
                if (ApmContext.isDebugMode()) {
                    String str = DebugLogger.TAG_BATTERY;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" report data invalid, frontCpuMs < 0 : ");
                    sb.append(this.LIZJ);
                    Logger.w(str, StringBuilderCache.release(sb));
                }
                return null;
            }
            jSONObject.put("front_cpu_active_time_p_time", j / 1000);
            long j2 = this.LJI;
            if (j2 < 0) {
                if (ApmContext.isDebugMode()) {
                    String str2 = DebugLogger.TAG_BATTERY;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" report data invalid, mFrontTrafficBytes < 0 : ");
                    sb2.append(this.LJI);
                    Logger.i(str2, StringBuilderCache.release(sb2));
                }
                return null;
            }
            if (!z) {
                jSONObject.put("front_traffic_p_capacity", j2 / 1024);
            }
            double d = (this.LJFF * 0.002083333383779973d) + (this.LIZJ * 6.944444612599909E-5d) + (this.LIZLLL * 7.499999810534064E-6d) + (this.LJ * 6.944444521650439E-6d);
            if (!z) {
                d += this.LJI * 5.464481073431671E-4d;
            }
            if (d < 0.0d) {
                if (ApmContext.isDebugMode()) {
                    String str3 = DebugLogger.TAG_BATTERY;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" report data invalid, frontScore < 0 : ");
                    sb3.append(d);
                    Logger.w(str3, StringBuilderCache.release(sb3));
                }
                return null;
            }
            jSONObject.put("front_score", d);
            jSONObject.put("front_p_time", this.LIZ / 1000);
            float f = 60000.0f / this.LIZ;
            jSONObject.put("front_alarm_per_min", this.LJFF * f);
            jSONObject.put("front_loc_per_min_p_time", (this.LIZLLL / 1000.0f) * f);
            jSONObject.put("front_power_per_min_p_time", (this.LJ / 1000.0f) * f);
            jSONObject.put("front_cpu_active_time_per_min_p_time", (this.LIZJ / 1000.0f) * f);
            if (!z) {
                jSONObject.put("front_traffic_per_min_p_capacity", (this.LJI / 1024.0f) * f);
            }
            jSONObject.put("front_score_per_min", d * f);
            if (z) {
                this.LJIIZILJ = (int) (this.LJIIZILJ + this.LJFF);
                this.LJIJJ = (int) (this.LJIJJ + this.LIZJ);
                this.LJIJ = (int) (this.LJIJ + this.LIZLLL);
                this.LJIJI = (int) (this.LJIJI + this.LJ);
                if (this.LJIIL) {
                    this.LJIJJLI = this.LJI;
                    this.LJIILL = this.LIZ;
                }
            }
        }
        if (this.LIZIZ > 5000) {
            jSONObject.put("back_alarm", this.LJIIJ);
            jSONObject.put("back_loc_p_time", this.LJIIIIZZ / 1000);
            jSONObject.put("back_power_p_time", this.LJIIIZ / 1000);
            long j3 = this.LJII;
            if (j3 < 0) {
                if (ApmContext.isDebugMode()) {
                    Logger.w(DebugLogger.TAG_BATTERY, " report data invalid, mBackCpuMs < 0 : " + this.LJII);
                }
                return null;
            }
            jSONObject.put("back_cpu_active_time_p_time", j3 / 1000);
            long j4 = this.LJIIJJI;
            if (j4 < 0) {
                if (ApmContext.isDebugMode()) {
                    Logger.w(DebugLogger.TAG_BATTERY, " report data invalid, mBackTrafficBytes < 0 : " + this.LJIIJJI);
                }
                return null;
            }
            if (!z) {
                jSONObject.put("back_traffic_p_capacity", j4 / 1024);
            }
            double d2 = (this.LJIIJ * 0.002083333383779973d) + (this.LJII * 6.944444612599909E-5d) + (this.LJIIIIZZ * 7.499999810534064E-6d) + (this.LJIIIZ * 6.944444521650439E-6d);
            if (!z) {
                d2 += this.LJIIJJI * 5.464481073431671E-4d;
            }
            jSONObject.put("back_score", d2);
            jSONObject.put("back_p_time", this.LIZIZ / 1000);
            float f2 = 60000.0f / this.LIZIZ;
            jSONObject.put("back_alarm_per_min", this.LJIIJ * f2);
            jSONObject.put("back_loc_per_min_p_time", (this.LJIIIIZZ / 1000.0f) * f2);
            jSONObject.put("back_power_per_min_p_time", (this.LJIIIZ / 1000.0f) * f2);
            jSONObject.put("back_cpu_active_time_per_min_p_time", (this.LJII / 1000.0f) * f2);
            if (!z) {
                jSONObject.put("back_traffic_per_min_p_capacity", (this.LJIIJJI / 1024.0f) * f2);
            }
            jSONObject.put("back_score_per_min", d2 * f2);
            if (z) {
                this.LJIL = (int) (this.LJIL + this.LJIIJ);
                this.LJJIFFI = (int) (this.LJJIFFI + this.LJII);
                this.LJJ = (int) (this.LJJ + this.LJIIIIZZ);
                this.LJJI = (int) (this.LJJI + this.LJIIIZ);
                if (this.LJIIL) {
                    this.LJJII = this.LJIIJJI;
                }
                long j5 = this.LIZIZ;
                if (j5 > this.LJIILLIIL) {
                    this.LJIILLIIL = j5;
                }
            }
        }
        return jSONObject;
    }
}
