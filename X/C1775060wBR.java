package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wBR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775060wBR implements Comparable<C1775060wBR> {
    public final int a;
    public final int b;

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append("x");
        sb.append(this.b);
        return StringBuilderCache.release(sb);
    }

    public final C1775060wBR LIZIZ(C1775060wBR c1775060wBR) {
        int i = this.a;
        int i2 = c1775060wBR.b;
        int i3 = i * i2;
        int i4 = c1775060wBR.a;
        int i5 = this.b;
        if (i3 <= i4 * i5) {
            return new C1775060wBR(i4, (i5 * i4) / i);
        }
        return new C1775060wBR((i * i2) / i5, i2);
    }

    public final C1775060wBR LIZJ(C1775060wBR c1775060wBR) {
        int i = this.a;
        int i2 = c1775060wBR.b;
        int i3 = i * i2;
        int i4 = c1775060wBR.a;
        int i5 = this.b;
        if (i3 >= i4 * i5) {
            return new C1775060wBR(i4, (i5 * i4) / i);
        }
        return new C1775060wBR((i * i2) / i5, i2);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C1775060wBR c1775060wBR) {
        C1775060wBR c1775060wBR2 = c1775060wBR;
        int i = this.b * this.a;
        int i2 = c1775060wBR2.b * c1775060wBR2.a;
        if (i2 < i) {
            return 1;
        }
        if (i2 > i) {
            return -1;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1775060wBR.class != obj.getClass()) {
            return false;
        }
        C1775060wBR c1775060wBR = (C1775060wBR) obj;
        if (this.a == c1775060wBR.a && this.b == c1775060wBR.b) {
            return true;
        }
        return false;
    }

    public C1775060wBR(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
