package X;

import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.widget.css.SlcCssParser;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0DZ4, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DZ4 {
    public static final boolean LIZ(Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE) || Intrinsics.areEqual(obj, "true") || Intrinsics.areEqual(obj, (Object) 1)) {
            return true;
        }
        return false;
    }

    public static final Integer LJI(String str) {
        try {
            return SlcCssParser.LJI(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.uti.ExtensionsKt", "asIntColorNullable", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Map<String, Object> LJIILIIL(Object obj) {
        if (obj == null) {
            return null;
        }
        if (TypeIntrinsics.isMutableMap(obj)) {
            return TypeIntrinsics.asMutableMap(obj);
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        return new HashMap((Map) obj);
    }

    public static final float LJIIZILJ(List<Float> list) {
        if (list != null && !list.isEmpty()) {
            return list.get(0).floatValue();
        }
        return 0.0f;
    }

    public static final Float LJ(Object obj) {
        float fFloatValue;
        if (obj != null) {
            try {
                if (obj instanceof Number) {
                    fFloatValue = ((Number) obj).floatValue();
                } else if (obj instanceof String) {
                    fFloatValue = Float.parseFloat((String) obj);
                } else {
                    throw new IllegalArgumentException("无法转换为Float：非法的参数类型");
                }
                return Float.valueOf(fFloatValue);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.uti.ExtensionsKt", "asFloatNullable", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static final Integer LJII(Object obj) {
        int iIntValue;
        if (obj != null) {
            try {
                if (obj instanceof Number) {
                    iIntValue = ((Number) obj).intValue();
                } else if (obj instanceof String) {
                    iIntValue = Integer.parseInt((String) obj);
                } else {
                    throw new IllegalArgumentException("无法转换为Int：非法的参数类型");
                }
                return Integer.valueOf(iIntValue);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.uti.ExtensionsKt", "asIntNullable", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static final float LJIIIZ(List<Float> list) {
        int size;
        if (list == null || (size = list.size()) == 0) {
            return 0.0f;
        }
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    return list.get(3).floatValue();
                }
                return list.get(1).floatValue();
            }
            return list.get(1).floatValue();
        }
        return list.get(0).floatValue();
    }

    public static final Long LJIIL(Object obj) {
        long jLongValue;
        try {
            if (obj instanceof Number) {
                jLongValue = ((Number) obj).longValue();
            } else if (obj instanceof String) {
                jLongValue = Long.parseLong((String) obj);
            } else {
                throw new IllegalArgumentException("无法转换为Long：非法的参数类型");
            }
            return Long.valueOf(jLongValue);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.uti.ExtensionsKt", "asLongNullable", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static final float LJIILJJIL(List<Float> list) {
        if (list != null && !list.isEmpty()) {
            if (list.size() != 1) {
                return list.get(1).floatValue();
            }
            return list.get(0).floatValue();
        }
        return 0.0f;
    }

    public static final List<String> LJIILLIIL(Object obj) {
        if (!(obj instanceof List)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            String strLJIILL = LJIILL(it.next());
            if (strLJIILL != null) {
                arrayList.add(strLJIILL);
            }
        }
        return arrayList;
    }

    public static final float LIZIZ(List<Float> list) {
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            if (size != 1) {
                if (size != 2) {
                    if (size != 3) {
                        return list.get(2).floatValue();
                    }
                    return list.get(2).floatValue();
                }
                return list.get(0).floatValue();
            }
            return list.get(0).floatValue();
        }
        return 0.0f;
    }

    public static final List<Float> LIZLLL(Object obj) {
        if (obj == null || !(obj instanceof List)) {
            return null;
        }
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = ((Collection) obj).size();
        for (int i = 0; i < size; i++) {
            Object obj2 = list.get(i);
            if (obj2 instanceof Number) {
                arrayList.add(Float.valueOf(((Number) obj2).floatValue()));
            } else {
                if (!(obj2 instanceof String)) {
                    return null;
                }
                arrayList.add(Float.valueOf(LIZJ(0.0f, obj2)));
            }
        }
        return arrayList;
    }

    public static final String LJIILL(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Double) {
            Number number = (Number) obj;
            long jDoubleValue = (long) number.doubleValue();
            if (number.doubleValue() == jDoubleValue) {
                return String.valueOf(jDoubleValue);
            }
            return obj.toString();
        }
        if (obj instanceof Float) {
            Number number2 = (Number) obj;
            long jFloatValue = (long) number2.floatValue();
            if (number2.floatValue() == jFloatValue) {
                return String.valueOf(jFloatValue);
            }
            return obj.toString();
        }
        if (obj instanceof Long) {
            return obj.toString();
        }
        if (obj instanceof Integer) {
            return obj.toString();
        }
        if (obj instanceof Short) {
            return obj.toString();
        }
        if (obj instanceof Byte) {
            return obj.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Character)) {
            return null;
        }
        return obj.toString();
    }

    public static final float LIZJ(float f, Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof Number) {
                    return ((Number) obj).floatValue();
                }
                if (obj instanceof String) {
                    return Float.parseFloat((String) obj);
                }
                throw new IllegalArgumentException("无法转换为Float：非法的参数类型");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.uti.ExtensionsKt", "asFloat", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return f;
    }

    public static final int LJFF(Object obj, int i) {
        if (obj != null) {
            try {
                if (obj instanceof Number) {
                    return ((Number) obj).intValue();
                }
                if (obj instanceof String) {
                    return Integer.parseInt((String) obj);
                }
                throw new IllegalArgumentException("无法转换为Int：非法的参数类型");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.uti.ExtensionsKt", "asint3", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return i;
    }

    public static final long LJIIJ(long j, Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof Number) {
                    return ((Number) obj).longValue();
                }
                if (obj instanceof String) {
                    return Long.parseLong((String) obj);
                }
                throw new IllegalArgumentException("无法转换为Long：非法的参数类型");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.uti.ExtensionsKt", "asLong", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return j;
    }

    public static final <VType> Map<String, VType> LJIJJ(Map<String, ? extends VType> map, Map<String, ? extends VType> map2) {
        int size;
        int size2 = 0;
        if (map != null) {
            size = map.size();
        } else {
            size = 0;
        }
        if (map2 != null) {
            size2 = map2.size();
        }
        HashMap map3 = new HashMap((int) (((size + size2) / 0.75f) + 1.0f));
        if (map != null && (!map.isEmpty())) {
            map3.putAll(map);
        }
        if (map2 != null && (!map2.isEmpty())) {
            map3.putAll(map2);
        }
        return map3;
    }

    public static final int LJIIIIZZ(Object obj, SlcDisplayMetrics slcDisplayMetrics) {
        if (Intrinsics.areEqual(obj, "auto")) {
            return -2;
        }
        if (!Intrinsics.areEqual(obj, "stretch")) {
            if (obj instanceof C0DZ5) {
                C0DZ5 c0dz5 = (C0DZ5) obj;
                int i = c0dz5.LIZIZ;
                if (i == 0) {
                    return -2;
                }
                if (i != 1) {
                    if (i != 2 || c0dz5.LIZ != 100.0f) {
                        return -2;
                    }
                } else {
                    return (int) c0dz5.LIZ;
                }
            } else {
                if (obj instanceof Number) {
                    float fFloatValue = ((Number) obj).floatValue();
                    if (fFloatValue < 0) {
                        return -2;
                    }
                    return SlcDimensExtensionsKt.slcDp(Float.valueOf(fFloatValue), slcDisplayMetrics);
                }
                if (!(obj instanceof String)) {
                    return -2;
                }
                if (!Intrinsics.areEqual(obj, "100%")) {
                    Float fLJ = LJ(obj);
                    if (fLJ == null) {
                        return -2;
                    }
                    return SlcDimensExtensionsKt.slcDp(fLJ, slcDisplayMetrics);
                }
            }
        }
        return -1;
    }

    public static final String LJIJI(Map<String, ? extends Object> map, String str, String str2) {
        Object obj;
        String strLJIILL;
        if (map != null && (obj = map.get(str)) != null && (strLJIILL = LJIILL(obj)) != null) {
            return strLJIILL;
        }
        return str2;
    }

    public static final float LJIJ(String str, Map map, float f) {
        Object obj;
        if (map != null) {
            obj = map.get(str);
        } else {
            obj = null;
        }
        Float fLJ = LJ(obj);
        if (fLJ != null) {
            return fLJ.floatValue();
        }
        return f;
    }
}
