package X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Do3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271041Do3 {
    public final List<InterfaceC2271051Do4> LIZ;
    public final int LIZIZ;
    public final Map<String, Object> LIZJ;

    public final Map<String, Object> LIZ(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (this.LIZIZ >= this.LIZ.size()) {
            return map;
        }
        return this.LIZ.get(this.LIZIZ).LIZ(new C2271041Do3(this.LIZIZ + 1, this.LIZ, map));
    }

    public C2271041Do3(int i, List injectors, Map properties) {
        Intrinsics.checkNotNullParameter(injectors, "injectors");
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.LIZ = injectors;
        this.LIZIZ = i;
        this.LIZJ = properties;
    }
}
