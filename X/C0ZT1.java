package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZT1, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZT1 implements C0ZT2 {
    public final Map<C1936407bT<?>, Object> LIZ = new LinkedHashMap();

    @Override // X.C0ZT2
    public final <T> T LIZ(C1936407bT<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) ((LinkedHashMap) this.LIZ).get(key);
        if (t2 == null) {
            return null;
        }
        return t2;
    }
}
