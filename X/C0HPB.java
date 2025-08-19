package X;

import java.lang.reflect.Method;

/* renamed from: X.0HPB, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPB {
    public final int LIZ;
    public final Method LIZIZ;

    public final int hashCode() {
        return (this.LIZ * 31) + this.LIZIZ.getName().hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0HPB)) {
            return false;
        }
        C0HPB c0hpb = (C0HPB) obj;
        if (this.LIZ == c0hpb.LIZ && this.LIZIZ.getName().equals(c0hpb.LIZIZ.getName())) {
            return true;
        }
        return false;
    }

    public C0HPB(Method method, int i) throws SecurityException {
        this.LIZ = i;
        this.LIZIZ = method;
        method.setAccessible(true);
    }
}
