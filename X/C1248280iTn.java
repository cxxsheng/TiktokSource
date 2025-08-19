package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iTn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248280iTn {
    public static final ConcurrentHashMap<String, InterfaceC1248320iTr> LIZ;

    static {
        ConcurrentHashMap<String, InterfaceC1248320iTr> concurrentHashMap = new ConcurrentHashMap<>();
        LIZ = concurrentHashMap;
        concurrentHashMap.put("period", new InterfaceC1248320iTr() { // from class: X.0iTo
            @Override // X.InterfaceC1248320iTr
            public final InterfaceC1247010iRk LIZ(Map<String, String> map) {
                String strValueOf = map.get("period");
                if (strValueOf == null) {
                    strValueOf = String.valueOf(60000L);
                }
                for (int i = 0; i < strValueOf.length(); i++) {
                    if (!Character.isDigit(strValueOf.charAt(i))) {
                        return new C1248340iTt(60000L);
                    }
                }
                return new C1248340iTt(Long.parseLong(strValueOf));
            }
        });
        concurrentHashMap.put("persist", new InterfaceC1248320iTr() { // from class: X.0iTp
            @Override // X.InterfaceC1248320iTr
            public final InterfaceC1247010iRk LIZ(Map<String, String> map) {
                return new C1248350iTu();
            }
        });
    }

    public static InterfaceC1247010iRk LIZ(String str, Map map) {
        ConcurrentHashMap<String, InterfaceC1248320iTr> concurrentHashMap = LIZ;
        if (concurrentHashMap.get(str) != null) {
            InterfaceC1248320iTr interfaceC1248320iTr = concurrentHashMap.get(str);
            if (interfaceC1248320iTr == null) {
                Intrinsics.throwNpe();
            }
            return interfaceC1248320iTr.LIZ(map);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStrategy ");
        sb.append(str);
        sb.append(" error");
        C1243720iMR.LIZJ("CacheEnv", StringBuilderCache.release(sb));
        return null;
    }
}
