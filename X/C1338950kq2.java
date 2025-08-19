package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0kq2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338950kq2<V> implements InterfaceC1338980kq5<V> {
    public final Map<String, V> LIZ;

    public C1338950kq2(Map<String, V> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = map;
    }

    @Override // X.InterfaceC1338980kq5
    public final Object LIZJ(String k, KClass type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(k, "k");
        if (!this.LIZ.containsKey(k)) {
            return null;
        }
        return this.LIZ.get(k);
    }

    @Override // X.InterfaceC1338980kq5
    public final void LIZ(Object obj, String k, KClass type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(k, "k");
        if (obj == null) {
            this.LIZ.remove(k);
        } else {
            this.LIZ.put(k, obj);
        }
    }
}
