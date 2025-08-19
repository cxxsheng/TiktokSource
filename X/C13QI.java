package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13QI, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13QI {
    public static final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C13QK> LIZIZ = new ConcurrentHashMap<>();

    public static String LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        return LIZ.get(str);
    }

    public static Integer LIZ(String str) {
        String str2;
        C13QK c13qk;
        C785990Ule c785990Ule;
        if (str == null || (str2 = LIZ.get(str)) == null || (c13qk = LIZIZ.get(str2)) == null || (c785990Ule = c13qk.LIZ.get(str)) == null) {
            return null;
        }
        return Integer.valueOf(c785990Ule.LIZIZ);
    }

    public static void LIZJ(String str, String str2, int i, long j, C13RA type) {
        C13QK c13qkPutIfAbsent;
        Intrinsics.checkNotNullParameter(type, "type");
        if (str != null && str2 != null) {
            LIZ.put(str, str2);
            ConcurrentHashMap<String, C13QK> concurrentHashMap = LIZIZ;
            C13QK c13qk = concurrentHashMap.get(str2);
            if (c13qk == null && (c13qkPutIfAbsent = concurrentHashMap.putIfAbsent(str2, (c13qk = new C13QK(str2)))) != null) {
                c13qk = c13qkPutIfAbsent;
            }
            c13qk.LIZ.put(str, new C785990Ule(str, i, j, type));
        }
    }
}
