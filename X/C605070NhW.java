package X;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NhW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605070NhW {
    public final ConcurrentHashMap<String, Object> LIZ = new ConcurrentHashMap<>();
    public final Set<C605400Ni3<?>> LIZIZ = new LinkedHashSet();

    public final <T> T LIZ(C605400Ni3<T> dataKey, T value) {
        Intrinsics.checkNotNullParameter(dataKey, "dataKey");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ.add(dataKey);
        T t2 = (T) this.LIZ.put(dataKey.LIZ, value);
        if (t2 == null) {
            return null;
        }
        return t2;
    }
}
