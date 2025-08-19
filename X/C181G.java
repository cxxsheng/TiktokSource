package X;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.181G, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C181G<E> extends C181H<E> {
    public int c;
    public Object[] d;
    public boolean e;

    public final E LIZ() {
        int i = this.a & 31;
        Object obj = this.d[this.c - 1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return (E) ((Object[]) obj)[i];
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final E next() {
        int i;
        if (hasNext()) {
            E eLIZ = LIZ();
            int i2 = this.a + 1;
            this.a = i2;
            if (i2 == this.b) {
                this.e = true;
                return eLIZ;
            }
            int i3 = 0;
            while (true) {
                i = this.a;
                if (((i >> i3) & 31) != 0) {
                    break;
                }
                i3 += 5;
            }
            if (i3 > 0) {
                LIZLLL(i, ((this.c - 1) - (i3 / 5)) + 1);
            }
            return eLIZ;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final E previous() {
        int i;
        if (hasPrevious()) {
            this.a--;
            int i2 = 0;
            if (this.e) {
                this.e = false;
                return LIZ();
            }
            while (true) {
                i = this.a;
                if (((i >> i2) & 31) != 31) {
                    break;
                }
                i2 += 5;
            }
            if (i2 > 0) {
                LIZLLL(i, ((this.c - 1) - (i2 / 5)) + 1);
            }
            return LIZ();
        }
        throw new NoSuchElementException();
    }

    public final void LIZLLL(int i, int i2) {
        int i3 = (this.c - i2) * 5;
        while (i2 < this.c) {
            Object[] objArr = this.d;
            Object obj = objArr[i2 - 1];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i2] = ((Object[]) obj)[(i >> i3) & 31];
            i3 -= 5;
            i2++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    public C181G(int i, int i2, int i3, Object[] objArr) {
        ?? r0;
        super(i, i2);
        this.c = i3;
        Object[] objArr2 = new Object[i3];
        this.d = objArr2;
        if (i == i2) {
            r0 = 1;
        } else {
            r0 = 0;
        }
        this.e = r0;
        objArr2[0] = objArr;
        LIZLLL(i - r0, 1);
    }
}
