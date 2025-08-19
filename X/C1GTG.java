package X;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GTG, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GTG {
    public final C1GLZ LIZ;
    public final Map<String, List<InterfaceC2400021Iqb>> LIZIZ;

    public final C1GLZ LIZ() {
        return this.LIZ;
    }

    public C1GTG(C1GLZ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = new LinkedHashMap();
    }

    public final List<InterfaceC2400021Iqb> LIZIZ(String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        List<InterfaceC2400021Iqb> list = (List) ((LinkedHashMap) this.LIZIZ).get(serviceName);
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }
}
