package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0BHu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289910BHu {
    public static final SharedPreferences LIZ = KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), "live_sdk_core", 0);
    public static final Map<String, Object> LIZIZ = new HashMap();
    public static final Gson LIZJ;

    static {
        Gson gson = C345750DaE.LIZ;
        LIZJ = C345750DaE.LIZ;
    }

    public static <T> T LIZJ(C289860BHp<T> c289860BHp) {
        if (c289860BHp == null || C442650HHg.LIZ() == null) {
            return null;
        }
        HashMap map = (HashMap) LIZIZ;
        if (map.containsKey(c289860BHp.getName())) {
            return (T) map.get(c289860BHp.getName());
        }
        if (!LIZ.contains(c289860BHp.getName())) {
            return c289860BHp.LIZJ;
        }
        InterfaceC289920BHv interfaceC289920BHvLJ = C936980aNh.LJ();
        if (interfaceC289920BHvLJ != null) {
            interfaceC289920BHvLJ.isLocalTest();
        }
        C936980aNh.LIZJ();
        try {
            return (T) LIZLLL(c289860BHp);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sha24.plu3", "gva", "java/lang/ClassCastException", ProfileManager.VERSION);
            return (T) LIZIZ(c289860BHp.getName(), c289860BHp.LIZJ, c289860BHp.LIZLLL);
        }
    }

    public static <T> T LIZLLL(C289860BHp<T> c289860BHp) {
        T t2;
        T t3;
        T t4;
        T t5;
        T t6;
        Type type = c289860BHp.LIZLLL;
        boolean z = false;
        int i = 0;
        if (type != Boolean.class && type != Boolean.TYPE) {
            if (type != Integer.class && type != Short.class && type != Integer.TYPE && type != Short.TYPE) {
                if (type != Float.class && type != Float.TYPE) {
                    if (type != Long.class && type != Long.TYPE) {
                        if (type != Double.class && type != Double.TYPE) {
                            if (type == String.class) {
                                String name = c289860BHp.getName();
                                String str = (T) ((String) c289860BHp.LIZJ);
                                Object obj = str;
                                if (C442650HHg.LIZ() != null) {
                                    obj = (T) LIZ.getString(name, str);
                                }
                                if (obj == null) {
                                    ((HashMap) LIZIZ).remove(c289860BHp.getName());
                                    return (T) obj;
                                }
                                ((HashMap) LIZIZ).put(c289860BHp.getName(), obj);
                                return (T) obj;
                            }
                            return (T) LIZIZ(c289860BHp.getName(), c289860BHp.LIZJ, c289860BHp.LIZLLL);
                        }
                        if (c289860BHp.LIZJ == null) {
                            t6 = (T) Double.valueOf(LIZ(c289860BHp.getName(), 0.0d));
                        } else {
                            t6 = (T) Double.valueOf(LIZ(c289860BHp.getName(), ((Double) c289860BHp.LIZJ).doubleValue()));
                        }
                        ((HashMap) LIZIZ).put(c289860BHp.getName(), t6);
                        return t6;
                    }
                    if (c289860BHp.LIZJ == null) {
                        String name2 = c289860BHp.getName();
                        long j = 0;
                        if (C442650HHg.LIZ() != null) {
                            j = LIZ.getLong(name2, 0L);
                        }
                        t5 = (T) Long.valueOf(j);
                    } else {
                        String name3 = c289860BHp.getName();
                        long jLongValue = ((Long) c289860BHp.LIZJ).longValue();
                        if (C442650HHg.LIZ() != null) {
                            jLongValue = LIZ.getLong(name3, jLongValue);
                        }
                        t5 = (T) Long.valueOf(jLongValue);
                    }
                    ((HashMap) LIZIZ).put(c289860BHp.getName(), t5);
                    return t5;
                }
                if (c289860BHp.LIZJ == null) {
                    String name4 = c289860BHp.getName();
                    float f = 0.0f;
                    if (C442650HHg.LIZ() != null) {
                        f = LIZ.getFloat(name4, 0.0f);
                    }
                    t4 = (T) Float.valueOf(f);
                } else {
                    String name5 = c289860BHp.getName();
                    float fFloatValue = ((Float) c289860BHp.LIZJ).floatValue();
                    if (C442650HHg.LIZ() != null) {
                        fFloatValue = LIZ.getFloat(name5, fFloatValue);
                    }
                    t4 = (T) Float.valueOf(fFloatValue);
                }
                ((HashMap) LIZIZ).put(c289860BHp.getName(), t4);
                return t4;
            }
            if (c289860BHp.LIZJ == null) {
                String name6 = c289860BHp.getName();
                if (C442650HHg.LIZ() != null) {
                    i = LIZ.getInt(name6, 0);
                }
                t3 = (T) Integer.valueOf(i);
            } else {
                String name7 = c289860BHp.getName();
                int iIntValue = ((Integer) c289860BHp.LIZJ).intValue();
                if (C442650HHg.LIZ() != null) {
                    iIntValue = LIZ.getInt(name7, iIntValue);
                }
                t3 = (T) Integer.valueOf(iIntValue);
            }
            ((HashMap) LIZIZ).put(c289860BHp.getName(), t3);
            return t3;
        }
        if (c289860BHp.LIZJ == null) {
            String name8 = c289860BHp.getName();
            if (C442650HHg.LIZ() != null) {
                z = LIZ.getBoolean(name8, false);
            }
            t2 = (T) Boolean.valueOf(z);
        } else {
            String name9 = c289860BHp.getName();
            boolean zBooleanValue = ((Boolean) c289860BHp.LIZJ).booleanValue();
            if (C442650HHg.LIZ() != null) {
                zBooleanValue = LIZ.getBoolean(name9, zBooleanValue);
            }
            t2 = (T) Boolean.valueOf(zBooleanValue);
        }
        ((HashMap) LIZIZ).put(c289860BHp.getName(), t2);
        return t2;
    }

    public static double LIZ(String str, double d) {
        if (C442650HHg.LIZ() == null) {
            return d;
        }
        try {
            return Double.parseDouble(LIZ.getString(str, String.valueOf(d)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sha24.plu3", "gdou1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return d;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void LJ(C289860BHp c289860BHp, T t2) {
        if (c289860BHp == null || C442650HHg.LIZ() == null) {
            return;
        }
        if (t2 == 0) {
            ((HashMap) LIZIZ).remove(c289860BHp.getName());
            LIZ.edit().remove(c289860BHp.getName()).apply();
            return;
        }
        ((HashMap) LIZIZ).put(c289860BHp.getName(), t2);
        Type type = c289860BHp.LIZLLL;
        if (type != Boolean.class && type != Boolean.TYPE) {
            if (type != Integer.class && type != Integer.TYPE) {
                if (type != Float.class && type != Float.TYPE) {
                    if (type != Long.class && type != Long.TYPE) {
                        if (type != Double.class && type != Double.TYPE) {
                            if (type == String.class) {
                                LIZ.edit().putString(c289860BHp.getName(), (String) t2).apply();
                                return;
                            } else {
                                LIZ.edit().putString(c289860BHp.getName(), GsonProtectorUtils.toJson(LIZJ, t2)).apply();
                                return;
                            }
                        }
                        LIZ.edit().putString(c289860BHp.getName(), t2.toString()).apply();
                        return;
                    }
                    LIZ.edit().putLong(c289860BHp.getName(), ((Long) t2).longValue()).apply();
                    return;
                }
                LIZ.edit().putFloat(c289860BHp.getName(), ((Float) t2).floatValue()).apply();
                return;
            }
            LIZ.edit().putInt(c289860BHp.getName(), ((Integer) t2).intValue()).apply();
            return;
        }
        LIZ.edit().putBoolean(c289860BHp.getName(), ((Boolean) t2).booleanValue()).apply();
    }

    public static Object LIZIZ(String str, Object obj, Type type) {
        try {
            Map<String, Object> map = LIZIZ;
            if (((HashMap) map).containsKey(str)) {
                return ((HashMap) map).get(str);
            }
            Object objFromJson = LIZJ.fromJson(LIZ.getString(str, ""), type);
            if (objFromJson == null) {
                ((HashMap) map).remove(str);
                return objFromJson;
            }
            ((HashMap) map).put(str, objFromJson);
            return objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sha24.plu3", "gob", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            ((HashMap) LIZIZ).remove(str);
            return obj;
        }
    }
}
