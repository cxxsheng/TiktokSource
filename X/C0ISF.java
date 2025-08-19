package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ISF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ISF {
    public static JSONObject LIZ = new JSONObject();
    public static String LIZIZ = "";
    public static long LIZJ;

    public static JSONObject LJII() {
        LJIIJJI();
        return LIZ;
    }

    public static Float LIZ() {
        LJIIJJI();
        Number numberLIZJ = C620002Nf.LIZJ(LIZ.opt("pre"));
        if (numberLIZJ != null) {
            return Float.valueOf(numberLIZJ.floatValue());
        }
        return null;
    }

    public static Float LIZIZ() {
        LJIIJJI();
        Number numberLIZJ = C620002Nf.LIZJ(LIZ.opt("prs"));
        if (numberLIZJ != null) {
            return Float.valueOf(numberLIZJ.floatValue());
        }
        return null;
    }

    public static Long LIZJ() {
        LJIIJJI();
        Number numberLIZJ = C620002Nf.LIZJ(LIZ.opt("reftime"));
        if (numberLIZJ != null) {
            return Long.valueOf(numberLIZJ.longValue());
        }
        return null;
    }

    public static Float LIZLLL() {
        LJIIJJI();
        Number numberLIZJ = C620002Nf.LIZJ(LIZ.opt("rhu"));
        if (numberLIZJ != null) {
            return Float.valueOf(numberLIZJ.floatValue());
        }
        return null;
    }

    public static Float LJ() {
        LJIIJJI();
        Number numberLIZJ = C620002Nf.LIZJ(LIZ.opt("tem"));
        if (numberLIZJ != null) {
            return Float.valueOf(numberLIZJ.floatValue());
        }
        return null;
    }

    public static Float LJFF() {
        LJIIJJI();
        Number numberLIZJ = C620002Nf.LIZJ(LIZ.opt("vis"));
        if (numberLIZJ != null) {
            return Float.valueOf(numberLIZJ.floatValue());
        }
        return null;
    }

    public static Integer LJI() {
        LJIIJJI();
        Number numberLIZJ = C620002Nf.LIZJ(LIZ.opt("weather"));
        if (numberLIZJ != null) {
            return Integer.valueOf(numberLIZJ.intValue());
        }
        return null;
    }

    public static Integer LJIIIZ() {
        LJIIJJI();
        Number numberLIZJ = C620002Nf.LIZJ(LIZ.opt("wind"));
        if (numberLIZJ != null) {
            return Integer.valueOf(numberLIZJ.intValue());
        }
        return null;
    }

    public static Integer LJIIJ() {
        LJIIJJI();
        Number numberLIZJ = C620002Nf.LIZJ(LIZ.opt("wins"));
        if (numberLIZJ != null) {
            return Integer.valueOf(numberLIZJ.intValue());
        }
        return null;
    }

    public static void LJIIJJI() {
        String str;
        if (System.currentTimeMillis() - LIZJ > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            Object objLJFF = C19939412tB.b.LJFF("weather_info", null);
            if (!(objLJFF instanceof String) || (str = (String) objLJFF) == null) {
                str = "";
            }
            LIZJ = System.currentTimeMillis();
            if (Intrinsics.areEqual(str, LIZIZ)) {
                return;
            }
            try {
                LIZ = LJIIIIZZ(new JSONObject(str));
                LIZIZ = str;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mlw", "refwea1i", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refreshWeatherInfo error.error:");
                sb.append(e);
                StringBuilderCache.release(sb);
            }
        }
    }

    public static JSONObject LJIIIIZZ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next != null) {
                try {
                    switch (next.hashCode()) {
                        case 111267:
                            if (next.equals("pre")) {
                                jSONObject2.put(next, Float.valueOf((float) jSONObject.optDouble("pre")));
                                break;
                            } else {
                                continue;
                            }
                        case 111281:
                            if (next.equals("prs")) {
                                jSONObject2.put(next, Float.valueOf((float) jSONObject.optDouble("prs")));
                                break;
                            } else {
                                continue;
                            }
                        case 112895:
                            if (next.equals("rhu")) {
                                jSONObject2.put(next, Float.valueOf((float) jSONObject.optDouble("rhu")));
                                break;
                            } else {
                                continue;
                            }
                        case 114716:
                            if (next.equals("tem")) {
                                jSONObject2.put(next, Float.valueOf((float) jSONObject.optDouble("tem")));
                                break;
                            } else {
                                continue;
                            }
                        case 116768:
                            if (next.equals("vis")) {
                                jSONObject2.put(next, Float.valueOf((float) jSONObject.optDouble("vis")));
                                break;
                            } else {
                                continue;
                            }
                        case 3649544:
                            if (next.equals("wind")) {
                                jSONObject2.put(next, jSONObject.optInt("wind"));
                                break;
                            } else {
                                continue;
                            }
                        case 3649559:
                            if (next.equals("wins")) {
                                jSONObject2.put(next, jSONObject.optInt("wins"));
                                break;
                            } else {
                                continue;
                            }
                        case 1085508064:
                            if (next.equals("reftime")) {
                                jSONObject2.put(next, jSONObject.optLong("reftime"));
                                break;
                            } else {
                                continue;
                            }
                        case 1223440372:
                            if (next.equals("weather")) {
                                jSONObject2.put(next, jSONObject.optInt("weather"));
                                break;
                            } else {
                                continue;
                            }
                        default:
                            continue;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mlw", "gwea1jsonob", "java/lang/Exception", ProfileManager.VERSION);
                }
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mlw", "gwea1jsonob", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jSONObject2;
    }
}
