package X;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0sbU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637450sbU {
    public final Method LIZ;
    public final List<?> LIZIZ;

    public final String toString() {
        return String.format("%s.%s() %s", this.LIZ.getDeclaringClass().getName(), this.LIZ.getName(), this.LIZIZ);
    }

    public C1637450sbU(Method method, List<?> list) {
        this.LIZ = method;
        this.LIZIZ = Collections.unmodifiableList(list);
    }
}
