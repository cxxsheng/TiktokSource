package X;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder;
import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.181E, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C181E<T> extends C181H<T> implements KMutableListIterator {
    public final PersistentVectorBuilder<T> c;
    public int d;
    public C181G<? extends T> e;
    public int f;

    public final void LIZ() {
        if (this.d == this.c.LJ()) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final T previous() {
        LIZ();
        if (hasPrevious()) {
            int i = this.a;
            int i2 = i - 1;
            this.f = i2;
            C181G<? extends T> c181g = this.e;
            if (c181g == null) {
                Object[] objArr = this.c.g;
                this.a = i2;
                return (T) objArr[i2];
            }
            int i3 = c181g.b;
            if (i > i3) {
                Object[] objArr2 = this.c.g;
                this.a = i2;
                return (T) objArr2[i2 - i3];
            }
            this.a = i2;
            return c181g.previous();
        }
        throw new NoSuchElementException();
    }

    @Override // X.C181H, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        LIZ();
        int i = this.f;
        if (i != -1) {
            this.c.remove(i);
            int i2 = this.f;
            if (i2 < this.a) {
                this.a = i2;
            }
            this.b = this.c.size();
            this.d = this.c.LJ();
            this.f = -1;
            LIZLLL();
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final void LIZLLL() {
        Object[] objArr = this.c.f;
        if (objArr == null) {
            this.e = null;
            return;
        }
        int size = (r0.size() - 1) & (-32);
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(this.a, size);
        int i = (this.c.d / 5) + 1;
        C181G<? extends T> c181g = this.e;
        if (c181g == null) {
            this.e = new C181G<>(iCoerceAtMost, size, i, objArr);
            return;
        }
        Intrinsics.checkNotNull(c181g);
        c181g.a = iCoerceAtMost;
        c181g.b = size;
        c181g.c = i;
        if (c181g.d.length < i) {
            c181g.d = new Object[i];
        }
        ?? r0 = 0;
        c181g.d[0] = objArr;
        if (iCoerceAtMost == size) {
            r0 = 1;
        }
        c181g.e = r0;
        c181g.LIZLLL(iCoerceAtMost - r0, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
        LIZ();
        if (hasNext()) {
            int i = this.a;
            this.f = i;
            C181G<? extends T> c181g = this.e;
            if (c181g == null) {
                Object[] objArr = this.c.g;
                this.a = i + 1;
                return (T) objArr[i];
            }
            if (c181g.hasNext()) {
                this.a++;
                return c181g.next();
            }
            Object[] objArr2 = this.c.g;
            int i2 = this.a;
            this.a = i2 + 1;
            return (T) objArr2[i2 - c181g.b];
        }
        throw new NoSuchElementException();
    }

    @Override // X.C181H, java.util.ListIterator
    public final void set(T t2) {
        LIZ();
        int i = this.f;
        if (i != -1) {
            this.c.set(i, t2);
            this.d = this.c.LJ();
            LIZLLL();
            return;
        }
        throw new IllegalStateException();
    }

    @Override // X.C181H, java.util.ListIterator
    public final void add(T t2) {
        LIZ();
        this.c.add(this.a, t2);
        this.a++;
        this.b = this.c.size();
        this.d = this.c.LJ();
        this.f = -1;
        LIZLLL();
    }

    public C181E(PersistentVectorBuilder<T> persistentVectorBuilder, int i) {
        super(i, persistentVectorBuilder.size());
        this.c = persistentVectorBuilder;
        this.d = persistentVectorBuilder.LJ();
        this.f = -1;
        LIZLLL();
    }
}
