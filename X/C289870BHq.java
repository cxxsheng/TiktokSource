package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0BHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289870BHq {
    public static final Map<String, Map<String, Object>> LIZ = new HashMap();
    public static final Gson LIZIZ;

    static {
        Gson gson = C345750DaE.LIZ;
        LIZIZ = C345750DaE.LIZ;
    }

    public static SharedPreferences LIZ(String str) {
        return KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), str, 0);
    }

    public static <T> T LIZIZ(C289860BHp<T> c289860BHp) {
        if (c289860BHp == null) {
            return null;
        }
        Type type = c289860BHp.LIZLLL;
        if (type == Boolean.class) {
            String str = c289860BHp.LIZIZ;
            return (T) Boolean.valueOf(LIZ(str).getBoolean(c289860BHp.getName(), ((Boolean) c289860BHp.LIZJ).booleanValue()));
        }
        if (type != Integer.class && type != Short.class) {
            if (type == Float.class) {
                String str2 = c289860BHp.LIZIZ;
                return (T) Float.valueOf(LIZ(str2).getFloat(c289860BHp.getName(), ((Float) c289860BHp.LIZJ).floatValue()));
            }
            if (type == Long.class) {
                String str3 = c289860BHp.LIZIZ;
                return (T) Long.valueOf(LIZ(str3).getLong(c289860BHp.getName(), ((Long) c289860BHp.LIZJ).longValue()));
            }
            if (type == Double.class) {
                String str4 = c289860BHp.LIZIZ;
                String name = c289860BHp.getName();
                double dDoubleValue = ((Double) c289860BHp.LIZJ).doubleValue();
                try {
                    dDoubleValue = Double.parseDouble(LIZ(str4).getString(name, String.valueOf(dDoubleValue)));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.pre26.pro50", "gdou1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                return (T) Double.valueOf(dDoubleValue);
            }
            if (type == String.class) {
                String str5 = c289860BHp.LIZIZ;
                return (T) LIZ(str5).getString(c289860BHp.getName(), (String) c289860BHp.LIZJ);
            }
            String str6 = c289860BHp.LIZIZ;
            String name2 = c289860BHp.getName();
            Type type2 = c289860BHp.LIZLLL;
            T t2 = c289860BHp.LIZJ;
            HashMap map = (HashMap) LIZ;
            Map map2 = (Map) map.get(str6);
            if (map2 == null) {
                map2 = new HashMap();
                map.put(str6, map2);
            }
            try {
                if (map2.containsKey(name2)) {
                    return (T) map2.get(name2);
                }
                T t3 = (T) LIZIZ.fromJson(LIZ(str6).getString(name2, ""), type2);
                if (t3 == null) {
                    map2.remove(name2);
                    return t2;
                }
                map2.put(name2, t3);
                return t3;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.liv4.dep.pre26.pro50", "gob", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                map2.remove(name2);
                return t2;
            }
        }
        String str7 = c289860BHp.LIZIZ;
        return (T) Integer.valueOf(LIZ(str7).getInt(c289860BHp.getName(), ((Integer) c289860BHp.LIZJ).intValue()));
    }
}
