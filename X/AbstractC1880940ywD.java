package X;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: X.0ywD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1880940ywD<T> implements Iterator<T> {
    public T a;

    public abstract C1GH7 LIZ(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            try {
                T t2 = this.a;
                this.a = (T) LIZ(t2);
                return t2;
            } catch (Throwable th) {
                this.a = (T) LIZ(this.a);
                throw th;
            }
        }
        throw new NoSuchElementException();
    }

    public AbstractC1880940ywD(T t2) {
        this.a = t2;
    }
}
