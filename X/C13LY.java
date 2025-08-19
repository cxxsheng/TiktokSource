package X;

import Y.AComparatorS90S0000000_40;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.power.degrade.DegradeManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.13LY, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13LY {
    public static Integer LIZ;
    public static final HashMap<String, C822350W7q> LIZIZ = new HashMap<>();
    public static boolean LIZJ = false;
    public static boolean LIZLLL = false;
    public static Integer LJ = null;
    public static Integer LJFF = null;

    public static boolean LIZJ() {
        if (LJFF == null) {
            LJFF = Integer.valueOf(ABManager.getInstance().getIntValue(true, "power_degrade_alien_card_ab", 31744, 0));
        }
        if (LJFF.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL() {
        if (LJ == null) {
            LJ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "power_degrade_anchor_ab", 31744, 0));
        }
        if (LJ.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJ() {
        if (LIZ == null) {
            LIZ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "degrade_refactor_ab", 31744, 1));
        }
        if (LIZ.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static synchronized void LIZIZ() {
        if (LIZLLL) {
            return;
        }
        LIZLLL = true;
        JsonElement jsonElement = (JsonElement) ABManager.getInstance().getValueSafely(true, "power_thermal_degrade_config", 31744, JsonElement.class, null);
        if (jsonElement == null) {
            return;
        }
        try {
            JSONObject jSONObjectLIZIZ = FastJSONObject.LIZIZ(jsonElement);
            if (jSONObjectLIZIZ != null) {
                HashMap<String, C822350W7q> map = LIZIZ;
                map.put("power_save_degrade_config", LIZ(jSONObjectLIZIZ.optJSONObject("power_save_degrade_config")));
                map.put("super_power_save_degrade_config", LIZ(jSONObjectLIZIZ.optJSONObject("super_power_save_degrade_config")));
                map.put("ai_power_save_degrade_config", LIZ(jSONObjectLIZIZ.optJSONObject("ai_power_save_degrade_config")));
                map.put("oem_power_save_degrade_config", LIZ(jSONObjectLIZIZ.optJSONObject("oem_power_save_degrade_config")));
                map.put("thermal_light_degrade_config", LIZ(jSONObjectLIZIZ.optJSONObject("thermal_light_degrade_config")));
                map.put("thermal_mid_degrade_config", LIZ(jSONObjectLIZIZ.optJSONObject("thermal_mid_degrade_config")));
                map.put("thermal_severe_degrade_config", LIZ(jSONObjectLIZIZ.optJSONObject("thermal_severe_degrade_config")));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.ab.deg2", "gpowsav3degcon", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static C822350W7q LIZ(JSONObject jSONObject) {
        Iterator<String> itKeys;
        JSONObject jSONObject2;
        if (jSONObject == null || (itKeys = jSONObject.keys()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            boolean z = objOpt instanceof JSONObject;
            C13LZ c13lz = new C13LZ();
            Integer num = DegradeManager.LIZLLL().LIZ.get(next);
            if (num != null) {
                c13lz.LIZ = num.intValue();
                c13lz.LIZIZ = next;
                c13lz.LIZJ = objOpt;
                c13lz.LIZLLL = z;
                if (z && (jSONObject2 = (JSONObject) objOpt) != null) {
                    c13lz.LJFF = new ArrayList();
                    Iterator<String> itKeys2 = jSONObject2.keys();
                    if (itKeys2 != null) {
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(next2);
                            if (next2 != null && next2.contains("condition")) {
                                try {
                                    Integer numValueOf = Integer.valueOf(Integer.parseInt(next2.split("condition")[1]));
                                    if (numValueOf.intValue() != -1 && numValueOf.intValue() >= 0 && jSONObjectOptJSONObject != null) {
                                        C20036313La c20036313La = new C20036313La();
                                        c20036313La.LIZ = numValueOf;
                                        c20036313La.LIZIZ = jSONObjectOptJSONObject.opt("value");
                                        c20036313La.LIZJ = Integer.valueOf(jSONObjectOptJSONObject.optInt("flag", 0));
                                        c20036313La.LIZLLL = Integer.valueOf(jSONObjectOptJSONObject.optInt("battery_level_min", -1));
                                        c20036313La.LJ = Integer.valueOf(jSONObjectOptJSONObject.optInt("battery_level_max", -1));
                                        c20036313La.LJFF = Integer.valueOf(jSONObjectOptJSONObject.optInt("temperature_min", -1));
                                        c20036313La.LJI = Integer.valueOf(jSONObjectOptJSONObject.optInt("temperature_max", -1));
                                        c20036313La.LJII = Integer.valueOf(jSONObjectOptJSONObject.optInt("charging", -1));
                                        c20036313La.LJIIIIZZ = Integer.valueOf(jSONObjectOptJSONObject.optInt("oem_power_save", -1));
                                        c20036313La.LJIIIZ = Integer.valueOf(jSONObjectOptJSONObject.optInt("pythia_power_save", -1));
                                        c20036313La.LJIIJ = Float.valueOf((float) jSONObjectOptJSONObject.optDouble("interest", -1.0d));
                                        c20036313La.LJIIJJI = next;
                                        ((ArrayList) c13lz.LJFF).add(c20036313La);
                                        c13lz.LJ |= c20036313La.LIZJ.intValue();
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.deg.deg7", "secon18li", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                        if (((ArrayList) c13lz.LJFF).size() > 1) {
                            Collections.sort(c13lz.LJFF, new AComparatorS90S0000000_40(6));
                        }
                    }
                }
                arrayList.add(c13lz);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        C822350W7q c822350W7q = new C822350W7q();
        c822350W7q.LIZJ = arrayList;
        return c822350W7q;
    }
}
