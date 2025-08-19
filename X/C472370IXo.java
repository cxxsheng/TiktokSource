package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0IXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472370IXo {
    public static final Map<String, Object> LIZ;
    public static final Map<String, Integer> LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final int LJ;
    public static final int LJFF;

    public static boolean LIZIZ() {
        if (((Integer) LIZ("runtime", 2)).intValue() == 0) {
            return true;
        }
        return false;
    }

    static {
        Map<String, Object> map = C472380IXp.LIZ;
        HashMap map2 = new HashMap(map.size() * 2);
        LIZ = map2;
        map2.putAll(map);
        LIZIZ = new HashMap(map.size() * 2);
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            ((HashMap) LIZIZ).put(entry.getKey(), 0);
        }
        LIZJ = 1;
        LIZLLL = 4;
        LJ = 8;
        LJFF = 16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T LIZ(String str, T t2) {
        String string;
        Map<String, Object> map = LIZ;
        if (((HashMap) map).containsKey(str)) {
            try {
                T t3 = (T) ((HashMap) map).get(str);
                if (t3.getClass() == t2.getClass()) {
                    return t3;
                }
                if (t2 instanceof Number) {
                    Class<?> cls = t2.getClass();
                    Class<?> cls2 = t3.getClass();
                    if (cls == Float.class) {
                        if (cls2 == Integer.class) {
                            return (T) Float.valueOf(((Integer) t3).floatValue());
                        }
                        if (cls2 == Double.class) {
                            return (T) Float.valueOf(((Double) t3).floatValue());
                        }
                        if (cls2 == Long.class) {
                            return (T) Float.valueOf(((Long) t3).floatValue());
                        }
                    } else if (cls == Double.class) {
                        if (cls2 == Integer.class) {
                            return (T) Double.valueOf(((Integer) t3).doubleValue());
                        }
                        if (cls2 == Float.class) {
                            return (T) Double.valueOf(((Float) t3).doubleValue());
                        }
                        if (cls2 == Long.class) {
                            return (T) Double.valueOf(((Long) t3).doubleValue());
                        }
                    } else if (cls == Long.class && cls2 == Integer.class) {
                        return (T) Long.valueOf(((Integer) t3).longValue());
                    }
                }
                return t2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.com.con1.ucc", "g", "java/lang/Exception", ProfileManager.VERSION);
                Object[] objArr = new Object[1];
                Object[] objArr2 = new Object[2];
                objArr2[0] = str;
                if (t2 == null) {
                    string = "null";
                } else {
                    string = t2.toString();
                }
                objArr2[1] = string;
                objArr[0] = String.format("Type mismatch when get config %s, DefaultValue %s, check the code!!!", objArr2);
                BdpLogger.e("ConfigCenter", objArr);
            }
        }
        return t2;
    }

    public static void LIZJ(int i, Object obj, String str) {
        Map<String, Integer> map = LIZIZ;
        if (((HashMap) map).containsKey(str)) {
            if (i >= ((Integer) ((HashMap) map).get(str)).intValue()) {
                BdpLogger.i("ConfigCenter", String.format("updateConfig key : %s ,value : %s, priority %d", str, obj, Integer.valueOf(i)));
                ((HashMap) map).put(str, Integer.valueOf(i));
                ((HashMap) LIZ).put(str, obj);
                return;
            }
            BdpLogger.w("ConfigCenter", String.format("ignore updateConfig. key : %s, value : %s, priority %d ", str, obj, Integer.valueOf(i)));
            return;
        }
        BdpLogger.i("ConfigCenter", String.format("new updateConfig. key : %s, value : %s, priority %d ", str, obj, Integer.valueOf(i)));
        ((HashMap) map).put(str, Integer.valueOf(i));
        ((HashMap) LIZ).put(str, obj);
    }
}
