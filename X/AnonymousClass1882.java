package X;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* renamed from: X.1882, reason: invalid class name */
/* loaded from: classes39.dex */
public class AnonymousClass1882<K, V, T> extends AnonymousClass1883<K, V, T> implements KMutableIterator {
    public final C181Z<K, V> d;
    public K e;
    public boolean f;
    public int g;

    @Override // X.AnonymousClass1883, java.util.Iterator
    public final T next() {
        if (this.d.e == this.g) {
            if (this.c) {
                AnonymousClass1886<K, V, T> anonymousClass1886 = this.a[this.b];
                this.e = (K) anonymousClass1886.a[anonymousClass1886.c];
                this.f = true;
                return (T) super.next();
            }
            throw new NoSuchElementException();
        }
        throw new ConcurrentModificationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AnonymousClass1883, java.util.Iterator
    public final void remove() {
        int iHashCode;
        if (this.f) {
            if (this.c) {
                AnonymousClass1886<K, V, T> anonymousClass1886 = this.a[this.b];
                Object obj = anonymousClass1886.a[anonymousClass1886.c];
                C181Z<K, V> c181z = this.d;
                TypeIntrinsics.asMutableMap(c181z).remove(this.e);
                if (obj != null) {
                    iHashCode = obj.hashCode();
                } else {
                    iHashCode = 0;
                }
                LJ(iHashCode, this.d.c, obj, 0);
            } else {
                C181Z<K, V> c181z2 = this.d;
                TypeIntrinsics.asMutableMap(c181z2).remove(this.e);
            }
            this.e = null;
            this.f = false;
            this.g = this.d.e;
            return;
        }
        throw new IllegalStateException();
    }

    public AnonymousClass1882(C181Z<K, V> c181z, AnonymousClass1886<K, V, T>[] anonymousClass1886Arr) {
        super(c181z.c, anonymousClass1886Arr);
        this.d = c181z;
        this.g = c181z.e;
    }

    public final void LJ(int i, C212583181a<?, ?> c212583181a, K k, int i2) {
        int i3 = i2 * 5;
        if (i3 > 30) {
            AnonymousClass1886<K, V, T> anonymousClass1886 = this.a[i2];
            Object[] objArr = c212583181a.LIZLLL;
            anonymousClass1886.LIZ(objArr.length, 0, objArr);
            while (true) {
                AnonymousClass1886<K, V, T> anonymousClass18862 = this.a[i2];
                if (!Intrinsics.areEqual(anonymousClass18862.a[anonymousClass18862.c], k)) {
                    this.a[i2].c += 2;
                } else {
                    this.b = i2;
                    return;
                }
            }
        } else {
            int i4 = 1 << ((i >> i3) & 31);
            if (c212583181a.LJII(i4)) {
                this.a[i2].LIZ(Integer.bitCount(c212583181a.LIZ) * 2, c212583181a.LJFF(i4), c212583181a.LIZLLL);
                this.b = i2;
                return;
            }
            int iLJIJI = c212583181a.LJIJI(i4);
            C212583181a<?, ?> c212583181aLJIJ = c212583181a.LJIJ(iLJIJI);
            this.a[i2].LIZ(Integer.bitCount(c212583181a.LIZ) * 2, iLJIJI, c212583181a.LIZLLL);
            LJ(i, c212583181aLJIJ, k, i2 + 1);
        }
    }
}
