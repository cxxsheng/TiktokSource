package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1296900jkD {
    public static final Map<String, C1699230uD8> LIZ = new LinkedHashMap();
    public static final Map<String, C1296910jkE> LIZIZ = new LinkedHashMap();
    public static final C1699230uD8 LIZJ = new C1699230uD8();
    public static final C1296910jkE LIZLLL = new C1296910jkE();

    public static C1699230uD8 LIZ(String str, String str2) {
        if (str == null) {
            return LIZJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        Map<String, C1699230uD8> map = LIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(strRelease) != null) {
            C1699230uD8 c1699230uD8 = (C1699230uD8) linkedHashMap.get(strRelease);
            if (c1699230uD8 == null) {
                return LIZJ;
            }
            return c1699230uD8;
        }
        C1699230uD8 c1699230uD82 = new C1699230uD8();
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c1699230uD82.LIZJ = str2;
        map.put(strRelease, c1699230uD82);
        return c1699230uD82;
    }

    public static C1296910jkE LIZIZ(String str, String str2) {
        if (str == null) {
            return LIZLLL;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        Map<String, C1296910jkE> map = LIZIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(strRelease) != null) {
            C1296910jkE c1296910jkE = (C1296910jkE) linkedHashMap.get(strRelease);
            if (c1296910jkE == null) {
                return LIZLLL;
            }
            return c1296910jkE;
        }
        C1296910jkE c1296910jkE2 = new C1296910jkE();
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c1296910jkE2.LIZJ = str2;
        map.put(strRelease, c1296910jkE2);
        return c1296910jkE2;
    }

    public static C1699230uD8 LIZJ(String str, String str2) {
        if (str == null) {
            return LIZJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        C1699230uD8 c1699230uD8 = (C1699230uD8) ((LinkedHashMap) LIZ).get(StringBuilderCache.release(sb));
        if (c1699230uD8 == null) {
            return LIZJ;
        }
        return c1699230uD8;
    }
}
