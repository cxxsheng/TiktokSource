package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.power.degrade.DegradeManager;
import com.ss.android.ugc.aweme.power.monitor.ABConfig;
import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13nI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20157713nI extends C20157913nK {
    public final C20156713n8 LJ;
    public int LJFF;

    @Override // X.C20157913nK
    public final C20157213nD LJ() {
        return this.LJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.13n8] */
    public C20157713nI(C20158513nQ config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJ = new C20157213nD() { // from class: X.13n8
            public int LJIIIZ;
            public int LJIIJ;
            public int LJIIJJI;
            public int LJIIL;
            public int LJIILIIL;
            public int LJIILJJIL;
            public int LJIILL;
            public int LJIILLIIL;
            public float LJIIZILJ;
            public float LJIJ;
            public int LJIJI;
            public int LJIJJ;
            public final Map<Integer, Integer> LJIJJLI;
            public final C20156913nA LJIL;
            public final C20156913nA LJJ;
            public final Map<String, C959420axt> LJJI;
            public final List<C20157013nB> LJJIFFI;
            public final int[] LJJII;

            @Override // X.C20157213nD
            public final void LIZJ() {
                super.LIZJ();
                this.LJIIIZ = 0;
                this.LJIIJ = 0;
                this.LJIIJJI = 0;
                int i = C20037313Lk.LIZ().LIZ;
                this.LJIIL = i;
                this.LJIILIIL = i;
                this.LJIILJJIL = 0;
                this.LJIILL = 0;
                this.LJIILLIIL = 0;
                this.LJIIZILJ = 0.0f;
                this.LJIJ = 0.0f;
                this.LJIJI = 0;
                this.LJIJJ = 0;
                ((LinkedHashMap) this.LJIJJLI).clear();
                C20156913nA c20156913nA = this.LJIL;
                c20156913nA.LIZ = 0;
                c20156913nA.LIZIZ = 0;
                c20156913nA.LIZJ = 0.0f;
                c20156913nA.LIZLLL = 0.0f;
                c20156913nA.LJ = 0.0f;
                c20156913nA.LJFF = 0.0f;
                C20156913nA c20156913nA2 = this.LJJ;
                c20156913nA2.LIZ = 0;
                c20156913nA2.LIZIZ = 0;
                c20156913nA2.LIZJ = 0.0f;
                c20156913nA2.LIZLLL = 0.0f;
                c20156913nA2.LJ = 0.0f;
                c20156913nA2.LJFF = 0.0f;
                ((LinkedHashMap) this.LJJI).clear();
                ((ArrayList) this.LJJIFFI).clear();
            }

            @Override // X.C20157213nD
            public final String toString() {
                return "MainStatInfo{startTime=" + this.LIZ + ",collectCnt=" + this.LIZIZ + ",cpuUsage=" + this.LIZLLL + ",cpuSpeed=" + this.LJ + ", sceneStat:" + this.LJII + "}, chargingCnt=" + this.LJIIIZ + ", thermalMidCnt=" + this.LJIIJ + ", currentValidCnt=" + this.LJIIJJI + ", startBatteryLevel=" + this.LJIIL + ", lastStatBatteryLevel=" + this.LJIILIIL + ", batteryDecreaseCharging=" + this.LJIILJJIL + ", batteryIncreaseCharging=" + this.LJIILL + ", batteryDecreaseNoCharging=" + this.LJIILLIIL + ", current=" + this.LJIIZILJ + ", batteryTemperature=" + this.LJIJ + ", cpuByRangeCnt=" + this.LJIJJLI + ", brightness=" + this.LJIJI + ", volume=" + this.LJIJJ + ", normalModeStat:" + this.LJIL + ",powersaveStat:" + this.LJJ + ",degradeStat:" + this.LJJI + ",indexInfo:" + this.LJJIFFI;
            }

            @Override // X.C20157213nD
            public final JSONObject LIZIZ() throws JSONException {
                int i;
                JSONObject jSONObjectLIZIZ = super.LIZIZ();
                if (jSONObjectLIZIZ == null) {
                    return jSONObjectLIZIZ;
                }
                jSONObjectLIZIZ.put("charging_cnt", this.LJIIIZ);
                jSONObjectLIZIZ.put("uncharging_cnt", this.LIZIZ - this.LJIIIZ);
                jSONObjectLIZIZ.put("thermal_mid_cnt", this.LJIIJ);
                jSONObjectLIZIZ.put("battery_level_delta", this.LJIILIIL - this.LJIIL);
                jSONObjectLIZIZ.put("battery_decrease_charging", this.LJIILJJIL);
                jSONObjectLIZIZ.put("battery_increase_charging", this.LJIILL);
                jSONObjectLIZIZ.put("battery_decrease_nocharging", this.LJIILLIIL);
                int i2 = this.LIZIZ - this.LJIIIZ;
                int i3 = 0;
                if (i2 > 0 && (i = this.LJIILLIIL) > 0) {
                    jSONObjectLIZIZ.put("per_min_avg_usage", Float.valueOf(i / i2));
                    jSONObjectLIZIZ.put("stable_current_usage_time", ((this.LIZIZ - this.LJIIIZ) * this.LJJIII.LJFF) / this.LJIILLIIL);
                } else {
                    jSONObjectLIZIZ.put("per_min_avg_usage", 0);
                    jSONObjectLIZIZ.put("stable_current_usage_time", -1);
                }
                int i4 = this.LJIIJJI;
                if (i4 > 0) {
                    jSONObjectLIZIZ.put("current", Float.valueOf(this.LJIIZILJ / i4));
                } else {
                    jSONObjectLIZIZ.put("current", -1);
                }
                jSONObjectLIZIZ.put("battery_temperature", Float.valueOf(this.LJIJ / this.LIZIZ));
                jSONObjectLIZIZ.put("brightness", this.LJIJI / this.LIZIZ);
                jSONObjectLIZIZ.put("volume", this.LJIJJ / this.LIZIZ);
                if (this.LJIJJLI.size() > 0) {
                    C1289540jYL c1289540jYL = new C1289540jYL();
                    for (Map.Entry entry : ((LinkedHashMap) this.LJIJJLI).entrySet()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("");
                        sb.append(((Number) entry.getKey()).intValue());
                        c1289540jYL.LIZ(entry.getValue(), StringBuilderCache.release(sb));
                    }
                    jSONObjectLIZIZ.put("cpu_usage_by_range", c1289540jYL.LIZJ());
                }
                int i5 = this.LJIL.LIZ;
                if (i5 > 0) {
                    jSONObjectLIZIZ.put("normal_cnt", i5);
                    C20156913nA c20156913nA = this.LJIL;
                    int i6 = c20156913nA.LIZIZ;
                    if (i6 > 0) {
                        jSONObjectLIZIZ.put("normal_current", Float.valueOf(c20156913nA.LIZJ / i6));
                    } else {
                        jSONObjectLIZIZ.put("normal_current", -1);
                    }
                    jSONObjectLIZIZ.put("normal_battery_temperature", Float.valueOf(this.LJIL.LIZLLL / r0.LIZ));
                    jSONObjectLIZIZ.put("normal_cpu_usage", Float.valueOf(this.LJIL.LJ / r0.LIZ));
                    jSONObjectLIZIZ.put("normal_cpu_speed", Float.valueOf(this.LJIL.LJFF / r0.LIZ));
                }
                int i7 = this.LJJ.LIZ;
                if (i7 > 0) {
                    jSONObjectLIZIZ.put("power_save_cnt", i7);
                    C20156913nA c20156913nA2 = this.LJJ;
                    int i8 = c20156913nA2.LIZIZ;
                    if (i8 > 0) {
                        jSONObjectLIZIZ.put("power_save_current", Float.valueOf(c20156913nA2.LIZJ / i8));
                    } else {
                        jSONObjectLIZIZ.put("power_save_current", -1);
                    }
                    jSONObjectLIZIZ.put("power_save_battery_temperature", Float.valueOf(this.LJJ.LIZLLL / r0.LIZ));
                    jSONObjectLIZIZ.put("power_save_cpu_usage", Float.valueOf(this.LJJ.LJ / r0.LIZ));
                    jSONObjectLIZIZ.put("power_save_cpu_speed", Float.valueOf(this.LJJ.LJFF / r0.LIZ));
                }
                if (this.LJJI.size() > 0) {
                    if (ABConfig.LIZ()) {
                        C1289540jYL c1289540jYL2 = new C1289540jYL();
                        for (Map.Entry entry2 : ((LinkedHashMap) this.LJJI).entrySet()) {
                            C1289540jYL c1289540jYL3 = new C1289540jYL();
                            c1289540jYL3.LIZ(Integer.valueOf(((C959420axt) entry2.getValue()).LIZ), "cnt");
                            for (Map.Entry entry3 : ((LinkedHashMap) ((C959420axt) entry2.getValue()).LIZIZ).entrySet()) {
                                c1289540jYL3.LIZ(entry3.getValue(), String.valueOf(((Number) entry3.getKey()).intValue()));
                            }
                            c1289540jYL2.LIZ(c1289540jYL3.LIZJ(), (String) entry2.getKey());
                        }
                        jSONObjectLIZIZ.put("degrade_info", c1289540jYL2.LIZJ());
                    } else {
                        for (Map.Entry entry4 : ((LinkedHashMap) this.LJJI).entrySet()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("degrade_");
                            sb2.append((String) entry4.getKey());
                            sb2.append("_cnt");
                            jSONObjectLIZIZ.put(StringBuilderCache.release(sb2), ((C959420axt) entry4.getValue()).LIZ);
                            Object key = entry4.getKey();
                            for (Map.Entry entry5 : ((LinkedHashMap) ((C959420axt) entry4.getValue()).LIZIZ).entrySet()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("degrade_");
                                sb3.append((String) key);
                                sb3.append("_flag_");
                                sb3.append(((Number) entry5.getKey()).intValue());
                                sb3.append("_cnt");
                                jSONObjectLIZIZ.put(StringBuilderCache.release(sb3), ((Number) entry5.getValue()).intValue());
                            }
                        }
                    }
                }
                if (ABConfig.LIZ()) {
                    C1289540jYL c1289540jYL4 = new C1289540jYL();
                    Iterator it = ((ArrayList) this.LJJIFFI).iterator();
                    while (it.hasNext()) {
                        C20157013nB c20157013nB = (C20157013nB) it.next();
                        int i9 = i3 + 1;
                        String strValueOf = String.valueOf(i3);
                        c20157013nB.getClass();
                        C1289540jYL c1289540jYL5 = new C1289540jYL();
                        c1289540jYL5.LIZIZ(Scene.SCENE_SERVICE, c20157013nB.LIZ);
                        c1289540jYL5.LIZ(Float.valueOf(c20157013nB.LIZIZ), "cpu_usage");
                        c1289540jYL5.LIZ(Float.valueOf(c20157013nB.LIZJ), "cpu_usage_standard");
                        c1289540jYL5.LIZ(Float.valueOf(c20157013nB.LIZLLL), "cpu_speed");
                        c1289540jYL5.LIZ(Float.valueOf(c20157013nB.LJ), "cpu_speed_standard");
                        c1289540jYL5.LIZ(Float.valueOf(c20157013nB.LJFF), "coef_standard");
                        c1289540jYL5.LIZ(Float.valueOf(c20157013nB.LJI), "app_used_memory");
                        c1289540jYL5.LIZ(Float.valueOf(c20157013nB.LJII), "available_memory");
                        c1289540jYL5.LIZ(Integer.valueOf(c20157013nB.LJIIIIZZ), "brightness");
                        c1289540jYL5.LIZ(Integer.valueOf(c20157013nB.LJIIIZ), "volume");
                        c1289540jYL5.LIZ(Integer.valueOf(c20157013nB.LJIIJ), "battery_level");
                        c1289540jYL5.LIZ(Integer.valueOf(c20157013nB.LJIIJJI), "power_save_mode");
                        c1289540jYL5.LIZ(Integer.valueOf(c20157013nB.LJIIL), "thread_count");
                        c1289540jYL5.LIZ(Integer.valueOf(c20157013nB.LJIILIIL), "is_charging");
                        c1289540jYL5.LIZ(Integer.valueOf(c20157013nB.LJIILJJIL), "is_first_charging");
                        c1289540jYL5.LIZ(Float.valueOf(c20157013nB.LJIILL), "current");
                        c1289540jYL5.LIZ(Float.valueOf(c20157013nB.LJIILLIIL), "battery_temperature");
                        c1289540jYL5.LIZ(Float.valueOf(c20157013nB.LJIIZILJ), "cpu_load");
                        c1289540jYL4.LIZ(c1289540jYL5.LIZJ(), strValueOf);
                        i3 = i9;
                    }
                    jSONObjectLIZIZ.put("index_info", c1289540jYL4.LIZJ());
                }
                return jSONObjectLIZIZ;
            }

            {
                super(this.LJJIII);
                int i = C20037313Lk.LIZ().LIZ;
                this.LJIIL = i;
                this.LJIILIIL = i;
                this.LJIJJLI = new LinkedHashMap();
                this.LJIL = new C20156913nA();
                this.LJJ = new C20156913nA();
                this.LJJI = new LinkedHashMap();
                this.LJJIFFI = new ArrayList();
                this.LJJII = new int[]{5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55, 60, 65, 70, 75, 80, 85, 90, 95, 100, 105};
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C20157213nD
            public final void LIZ(C20156813n9 info) {
                int iIntValue;
                int i;
                int iIntValue2;
                Intrinsics.checkNotNullParameter(info, "info");
                super.LIZ(info);
                if (info.LIZ.equals("background")) {
                    C1282400jMp.LIZ("after main applog stat add on background");
                    return;
                }
                int i2 = 1;
                if (info.LJ) {
                    this.LJIIIZ++;
                    int i3 = info.LIZLLL;
                    int i4 = this.LJIILIIL;
                    if (i3 > i4) {
                        this.LJIILL += i3 - i4;
                    } else if (i3 < i4) {
                        this.LJIILJJIL += i4 - i3;
                    }
                } else {
                    int i5 = info.LIZLLL;
                    int i6 = this.LJIILIIL;
                    if (i5 < i6) {
                        this.LJIILLIIL += i6 - i5;
                    }
                }
                this.LJIILIIL = info.LIZLLL;
                float f = info.LIZJ;
                if (f > 0.0f) {
                    this.LJIIZILJ += f;
                    this.LJIIJJI++;
                }
                float f2 = this.LJIJ;
                float f3 = info.LJFF;
                this.LJIJ = f2 + f3;
                if (f3 > 40.0f) {
                    this.LJIIJ++;
                }
                float f4 = info.LJI;
                if (f4 > 0.0f) {
                    int i7 = (int) (f4 * 100);
                    int i8 = i7 / 5;
                    if (i7 % 5 <= 0) {
                        i8--;
                    }
                    if (i8 >= 0) {
                        if (i8 > 20) {
                            i = this.LJJII[20];
                        } else {
                            i = this.LJJII[i8];
                        }
                        if (i > 0) {
                            Integer num = (Integer) ((LinkedHashMap) this.LJIJJLI).get(Integer.valueOf(i));
                            if (num != null) {
                                iIntValue2 = num.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            this.LJIJJLI.put(Integer.valueOf(i), Integer.valueOf(iIntValue2 + 1));
                        }
                    }
                }
                int i9 = this.LJIJI;
                Object obj = ((LinkedHashMap) info.LJIILIIL).get("brightness");
                Object obj2 = obj;
                if (obj == null) {
                    obj2 = 0;
                }
                this.LJIJI = i9 + ((Integer) obj2).intValue();
                int i10 = this.LJIJJ;
                Object obj3 = ((LinkedHashMap) info.LJIILIIL).get("volume");
                Object obj4 = obj3;
                if (obj3 == null) {
                    obj4 = 0;
                }
                this.LJIJJ = i10 + ((Integer) obj4).intValue();
                PowerSavingMode.LIZ().getClass();
                int i11 = PowerSavingMode.LJIILJJIL;
                if (i11 == 0) {
                    this.LJIL.LIZ(info);
                } else {
                    this.LJJ.LIZ(info);
                }
                HashMap<String, List<Integer>> mapLIZJ = DegradeManager.LIZLLL().LIZJ();
                Intrinsics.checkNotNull(mapLIZJ);
                for (Map.Entry<String, List<Integer>> entry : mapLIZJ.entrySet()) {
                    Object obj5 = ((LinkedHashMap) this.LJJI).get(entry.getKey());
                    Object obj6 = obj5;
                    if (obj5 == null) {
                        C959420axt c959420axt = new C959420axt();
                        Map<String, C959420axt> map = this.LJJI;
                        String key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                        map.put(key, c959420axt);
                        obj6 = c959420axt;
                    }
                    C959420axt c959420axt2 = (C959420axt) obj6;
                    c959420axt2.LIZ++;
                    if (c959420axt2.LIZIZ != null) {
                        List<Integer> value = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                        for (Object obj7 : value) {
                            Integer num2 = (Integer) ((LinkedHashMap) c959420axt2.LIZIZ).get(obj7);
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            Map<Integer, Integer> map2 = c959420axt2.LIZIZ;
                            Intrinsics.checkNotNull(obj7);
                            map2.put(obj7, Integer.valueOf(iIntValue + 1));
                        }
                    }
                }
                if (ABConfig.LIZ()) {
                    C20157013nB c20157013nB = new C20157013nB();
                    String str = info.LIZ;
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    c20157013nB.LIZ = str;
                    c20157013nB.LIZIZ = info.LJI;
                    c20157013nB.LIZJ = info.LJIIIZ;
                    c20157013nB.LIZLLL = info.LJII;
                    c20157013nB.LJ = info.LJIIJ;
                    c20157013nB.LJFF = info.LJIIIIZZ;
                    Object obj8 = ((LinkedHashMap) info.LJIILIIL).get("app_used_memory");
                    Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Float");
                    c20157013nB.LJI = ((Float) obj8).floatValue();
                    Object obj9 = ((LinkedHashMap) info.LJIILIIL).get("available_memory");
                    Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Float");
                    c20157013nB.LJII = ((Float) obj9).floatValue();
                    Object obj10 = ((LinkedHashMap) info.LJIILIIL).get("brightness");
                    Object obj11 = obj10;
                    if (obj10 == null) {
                        obj11 = 0;
                    }
                    c20157013nB.LJIIIIZZ = ((Integer) obj11).intValue();
                    Object obj12 = ((LinkedHashMap) info.LJIILIIL).get("volume");
                    Object obj13 = obj12;
                    if (obj12 == null) {
                        obj13 = 0;
                    }
                    c20157013nB.LJIIIZ = ((Integer) obj13).intValue();
                    c20157013nB.LJIIJ = info.LIZLLL;
                    c20157013nB.LJIIJJI = i11;
                    c20157013nB.LJIIL = info.LJIIL;
                    boolean z = info.LJ;
                    c20157013nB.LJIILIIL = z ? 1 : 0;
                    if (!z || ((ArrayList) this.LJJIFFI).size() != 0) {
                        i2 = 0;
                    }
                    c20157013nB.LJIILJJIL = i2;
                    Object obj14 = ((LinkedHashMap) info.LJIILIIL).get("drop_x_count");
                    Object objValueOf = obj14;
                    if (obj14 == null) {
                        objValueOf = Float.valueOf(0.0f);
                    }
                    ((Float) objValueOf).floatValue();
                    float f5 = info.LIZJ;
                    if (f5 <= 0.0f) {
                        f5 = 0.0f;
                    }
                    c20157013nB.LJIILL = f5;
                    c20157013nB.LJIILLIIL = info.LJFF;
                    if (C20158213nN.LIZ.get()) {
                        Object obj15 = ((LinkedHashMap) info.LJIILIIL).get("cpu_load");
                        Object objValueOf2 = obj15;
                        if (obj15 == null) {
                            objValueOf2 = Float.valueOf(0.0f);
                        }
                        c20157013nB.LJIIZILJ = ((Float) objValueOf2).floatValue();
                    }
                    ((ArrayList) this.LJJIFFI).add(c20157013nB);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("after main applog stat add, nower power mode:");
                sb.append(i11);
                sb.append(", now power stat:");
                sb.append(this);
                C1282400jMp.LIZ(StringBuilderCache.release(sb));
            }
        };
    }

    @Override // X.C20157913nK, X.InterfaceC20158313nO
    public final void LIZIZ(C20156813n9 info) {
        int i;
        Intrinsics.checkNotNullParameter(info, "info");
        C20158713nS c20158713nS = this.LIZIZ;
        if (c20158713nS != null) {
            i = c20158713nS.LIZIZ;
        } else {
            i = 0;
        }
        this.LJFF = i;
        LIZ(info);
        LJFF(info.LIZ);
    }

    @Override // X.C20157913nK
    public final void LIZLLL(String str) throws JSONException {
        JSONObject jSONObjectLIZIZ = LIZIZ();
        if (jSONObjectLIZIZ != null) {
            if (str == null) {
                str = "unknown";
            }
            jSONObjectLIZIZ.put("upload_scene", str);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("prf_power_session_report", jSONObjectLIZIZ, "com.ss.android.ugc.aweme.power.monitor.MainPowerMonitorAppLog", "com.ss.android.ugc.aweme.power.monitor.MainPowerMonitorAppLog", "doReport", "(Ljava/lang/String;)V", "0");
        }
    }
}
