package X;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606080Nj9 {
    public final ConcurrentHashMap<String, Object> LIZ = new ConcurrentHashMap<>();
    public final Set<C605410Ni4<?>> LIZIZ = new LinkedHashSet();

    public final <T> T LIZ(C605410Ni4<T> dataKey) {
        Intrinsics.checkNotNullParameter(dataKey, "dataKey");
        T t2 = (T) this.LIZ.get(dataKey.LIZ);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public final <T> T LIZJ(C605410Ni4<T> dataKey) {
        Intrinsics.checkNotNullParameter(dataKey, "dataKey");
        this.LIZIZ.remove(dataKey);
        T t2 = (T) this.LIZ.remove(dataKey.LIZ);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public final <T> void LIZLLL(C605410Ni4<T> dataKey, T value) {
        Intrinsics.checkNotNullParameter(dataKey, "dataKey");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZIZ(dataKey, value);
    }

    public final <T> T LIZIZ(C605410Ni4<T> dataKey, T value) {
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
