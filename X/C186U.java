package X;

import java.util.NoSuchElementException;

/* renamed from: X.186U, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C186U<T> extends AnonymousClass1869<T> {
    public T a;

    public abstract C1GGV LIZ(Object obj);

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

    public C186U(T t2) {
        this.a = t2;
    }
}
