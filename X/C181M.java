package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.181M, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C181M<E> implements Iterator<E>, KMappedMarker {
    public Object a;
    public final Map<E, C181O> b;
    public int c;

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c < this.b.size()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final E next() {
        if (hasNext()) {
            E e = (E) this.a;
            this.c++;
            C181O c181o = this.b.get(e);
            if (c181o != null) {
                this.a = c181o.LIZIZ;
                return e;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Hash code of an element (");
            sb.append(e);
            sb.append(") has changed after it was added to the persistent set.");
            throw new ConcurrentModificationException(StringBuilderCache.release(sb));
        }
        throw new NoSuchElementException();
    }

    public C181M(Object obj, C181T c181t) {
        this.a = obj;
        this.b = c181t;
    }
}
