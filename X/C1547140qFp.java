package X;

import java.lang.reflect.Type;

/* renamed from: X.0qFp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1547140qFp<T> {
    public final String LIZ;
    public T LIZIZ;
    public final T LIZJ;
    public final Type LIZLLL;

    public final T LIZ() {
        T t2 = (T) C1564490qho.LIZJ(this.LIZLLL, this.LIZJ, this.LIZ);
        this.LIZIZ = t2;
        if (t2 == null) {
            return this.LIZJ;
        }
        return t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1547140qFp(String str, Object obj, int i) {
        Class<?> cls = obj.getClass();
        this.LIZ = str;
        this.LIZJ = obj;
        this.LIZLLL = cls;
    }
}
