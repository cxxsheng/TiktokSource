package X;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FLp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392820FLp<T> implements RandomAccess {
    public T[] a;
    public C392830FLq b;
    public int c = 0;

    public final boolean LJIIIZ() {
        if (this.c == 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJ() {
        if (this.c != 0) {
            return true;
        }
        return false;
    }

    public final List<T> LJ() {
        C392830FLq c392830FLq = this.b;
        if (c392830FLq == null) {
            C392830FLq c392830FLq2 = new C392830FLq(this);
            this.b = c392830FLq2;
            return c392830FLq2;
        }
        return c392830FLq;
    }

    public final void LJFF() {
        T[] tArr = this.a;
        for (int i = this.c - 1; -1 < i; i--) {
            tArr[i] = null;
        }
        this.c = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C392820FLp(Object[] objArr) {
        this.a = objArr;
    }

    public final boolean LJIIJJI(T t2) {
        int iLJIIIIZZ = LJIIIIZZ(t2);
        if (iLJIIIIZZ >= 0) {
            LJIIL(iLJIIIIZZ);
            return true;
        }
        return false;
    }

    public final void LIZIZ(Object obj) {
        LJII(this.c + 1);
        Object[] objArr = (T[]) this.a;
        int i = this.c;
        objArr[i] = obj;
        this.c = i + 1;
    }

    public final boolean LJI(T t2) {
        int i = this.c - 1;
        if (i >= 0) {
            for (int i2 = 0; !Intrinsics.areEqual(this.a[i2], t2); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    public final void LJII(int i) {
        T[] tArr = this.a;
        if (tArr.length < i) {
            T[] tArr2 = (T[]) Arrays.copyOf(tArr, Math.max(i, tArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(tArr2, "copyOf(this, newSize)");
            this.a = tArr2;
        }
    }

    public final int LJIIIIZZ(T t2) {
        int i = this.c;
        if (i > 0) {
            T[] tArr = this.a;
            int i2 = 0;
            while (!Intrinsics.areEqual(t2, tArr[i2])) {
                i2++;
                if (i2 >= i) {
                    return -1;
                }
            }
            return i2;
        }
        return -1;
    }

    public final T LJIIL(int i) {
        T[] tArr = this.a;
        T t2 = tArr[i];
        int i2 = this.c;
        if (i != i2 - 1) {
            ArraysKt.copyInto(tArr, tArr, i, i + 1, i2);
        }
        int i3 = this.c - 1;
        this.c = i3;
        tArr[i3] = null;
        return t2;
    }

    public final T LJIILJJIL(int i, T t2) {
        T[] tArr = this.a;
        T t3 = tArr[i];
        tArr[i] = t2;
        return t3;
    }

    public final void LIZ(int i, T t2) {
        LJII(this.c + 1);
        T[] tArr = this.a;
        int i2 = this.c;
        if (i != i2) {
            ArraysKt.copyInto(tArr, tArr, i + 1, i, i2);
        }
        tArr[i] = t2;
        this.c++;
    }

    public final void LIZJ(int i, C392820FLp c392820FLp) {
        if (c392820FLp.LJIIIZ()) {
            return;
        }
        LJII(this.c + c392820FLp.c);
        T[] tArr = this.a;
        int i2 = this.c;
        if (i != i2) {
            ArraysKt.copyInto(tArr, tArr, c392820FLp.c + i, i, i2);
        }
        ArraysKt.copyInto(c392820FLp.a, tArr, i, 0, c392820FLp.c);
        this.c += c392820FLp.c;
    }

    public final void LJIILIIL(int i, int i2) {
        if (i2 > i) {
            int i3 = this.c;
            if (i2 < i3) {
                T[] tArr = this.a;
                ArraysKt.copyInto(tArr, tArr, i, i2, i3);
            }
            int i4 = this.c;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.a[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.c = i5;
        }
    }

    public final boolean LIZLLL(int i, Collection<? extends T> collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        LJII(this.c + collection.size());
        T[] tArr = this.a;
        if (i != this.c) {
            ArraysKt.copyInto(tArr, tArr, collection.size() + i, i, this.c);
        }
        for (T t2 : collection) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            tArr[i2 + i] = t2;
            i2 = i3;
        }
        this.c += collection.size();
        return true;
    }
}
