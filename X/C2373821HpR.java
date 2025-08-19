package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HpR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373821HpR extends AbstractC2374601Hqh implements Comparable<C2373821HpR> {
    public final C2372821Hnp b;

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        return this.b.toHuman();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append(C2373821HpR.class.getName());
        sb.append('{');
        sb.append(C2374501HqX.LIZJ(this.a));
        sb.append(' ');
        sb.append(this.b);
        sb.append('}');
        return sb.toString();
    }

    @Override // java.lang.Comparable
    public final int compareTo(C2373821HpR c2373821HpR) {
        return this.b.compareTo(c2373821HpR.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2373821HpR) || this.b.compareTo(((C2373821HpR) obj).b) != 0) {
            return false;
        }
        return true;
    }

    public C2373821HpR(C2372821Hnp c2372821Hnp, int i) {
        super(i);
        if (c2372821Hnp != null) {
            this.b = c2372821Hnp;
            return;
        }
        throw new NullPointerException("field == null");
    }

    @Override // X.AbstractC2374601Hqh
    public final int LIZJ(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok, int i, int i2) {
        int iLJIIJJI = c2373841HpT.LJIIIIZZ.LJIIJJI(this.b);
        int i3 = iLJIIJJI - i;
        int i4 = this.a;
        if (c2373391Hok.LIZLLL()) {
            c2373391Hok.LIZIZ(0, String.format("  [%x] %s", Integer.valueOf(i2), this.b.toHuman()));
            int iLIZ = C2373461Hor.LIZ(i3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("    field_idx:    ");
            sb.append(C2374501HqX.LJ(iLJIIJJI));
            c2373391Hok.LIZIZ(iLIZ, StringBuilderCache.release(sb));
            int iLIZ2 = C2373461Hor.LIZ(i4);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("    access_flags: ");
            sb2.append(C2374581Hqf.LIZ(i4, 20703, 2));
            c2373391Hok.LIZIZ(iLIZ2, StringBuilderCache.release(sb2));
        }
        c2373391Hok.LJIILIIL(i3);
        c2373391Hok.LJIILIIL(i4);
        return iLJIIJJI;
    }
}
