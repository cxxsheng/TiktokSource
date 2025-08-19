package X;

import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.lynx.hybrid.webkit.WebKitInitParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0qf0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562750qf0 {
    public static final Set<PiaMethod<?, ?>> LIZ = new HashSet();
    public static final C1GBA LIZIZ;

    static {
        C1562770qf2 c1562770qf2 = new C1G1G<Set<? extends PiaMethod<?, ?>>>() { // from class: X.0qf2
            @Override // X.C1G1G
            public final Set<? extends PiaMethod<?, ?>> create() {
                HashSet hashSet = (HashSet) C1562750qf0.LIZ;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    PiaMethod piaMethod = (PiaMethod) it.next();
                    Set<PiaMethod<?, ?>> set = C1562750qf0.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Provide method: ");
                    sb.append(piaMethod.LIZ);
                    C1562750qf0.LIZ(StringBuilderCache.release(sb));
                }
                return hashSet;
            }

            @Override // X.C1G1G
            public final Set<? extends PiaMethod<?, ?>> create(Object obj) {
                return create();
            }
        };
        C1G1G<C1G1A> c1g1g = new C1G1G<C1G1A>() { // from class: X.0qfJ
            @Override // X.C1G1G
            public final /* bridge */ /* synthetic */ C1G1A create() {
                return null;
            }

            @Override // X.C1G1G
            public final C1G1A create(Object obj) {
                if (!(obj instanceof C0W9I)) {
                    C1562750qf0.LIZ("Create ResourceLoader error, the context is not valid.");
                    return null;
                }
                C0W9I c0w9i = (C0W9I) obj;
                InterfaceC1563890qgq interfaceC1563890qgqLIZIZ = C1562430qeU.LIZIZ(c0w9i.LIZ, null);
                if (interfaceC1563890qgqLIZIZ == null) {
                    C1562750qf0.LIZ("Create ResourceLoader error, the resource service is null.");
                    return null;
                }
                return new C1562450qeW(interfaceC1563890qgqLIZIZ, c0w9i);
            }
        };
        C1G1G<Map<String, ?>> c1g1g2 = new C1G1G<Map<String, ?>>() { // from class: X.0qfM
            @Override // X.C1G1G
            public final /* bridge */ /* synthetic */ Map<String, ?> create() {
                return null;
            }

            @Override // X.C1G1G
            public final Map<String, ?> create(Object obj) {
                if (!(obj instanceof C0W9I)) {
                    C1562750qf0.LIZ("Create GlobalProps error, the context is not valid.");
                    return null;
                }
                WebKitInitParams webKitInitParams = ((C0W9I) obj).LIZIZ;
                if (webKitInitParams == null) {
                    C1562750qf0.LIZ("Create GlobalProps error, the initParams is null.");
                    return null;
                }
                return webKitInitParams.LJIILL();
            }
        };
        C1GBA c1gba = new C1GBA();
        c1gba.LIZ = "HybridKit";
        c1gba.LJFF = c1562770qf2;
        c1gba.LIZJ = c1g1g;
        c1gba.LJI = c1g1g2;
        LIZIZ = c1gba;
    }

    public static void LIZ(String str) {
        LogLevel logLevel = LogLevel.I;
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        C595820NIj.LIZ(logLevel, str, "PiaCore");
    }
}
