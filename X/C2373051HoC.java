package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HoC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373051HoC<D, R> {
    public final C2372751Hni<D> LIZ;
    public final C2372751Hni<R> LIZIZ;
    public final String LIZJ;
    public final C2373041HoB LIZLLL;
    public final C2373061HoD LJ;

    public final int hashCode() {
        return ((((((527 + this.LIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(".");
        sb.append(this.LIZJ);
        sb.append("(");
        sb.append(this.LIZLLL);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final String LIZ(boolean z) {
        StringBuilder sb = new StringBuilder("(");
        if (z) {
            sb.append(this.LIZ.LIZ);
        }
        for (C2372751Hni<?> c2372751Hni : this.LIZLLL.LIZ) {
            sb.append(c2372751Hni.LIZ);
        }
        sb.append(")");
        sb.append(this.LIZIZ.LIZ);
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2373051HoC) {
            C2373051HoC c2373051HoC = (C2373051HoC) obj;
            if (c2373051HoC.LIZ.equals(this.LIZ) && c2373051HoC.LIZJ.equals(this.LIZJ) && c2373051HoC.LIZLLL.equals(this.LIZLLL) && c2373051HoC.LIZIZ.equals(this.LIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.1HoD] */
    public C2373051HoC(C2372751Hni<D> c2372751Hni, C2372751Hni<R> c2372751Hni2, String str, C2373041HoB c2373041HoB) {
        if (c2372751Hni != null && c2372751Hni2 != null && str != null) {
            this.LIZ = c2372751Hni;
            this.LIZIZ = c2372751Hni2;
            this.LIZJ = str;
            this.LIZLLL = c2373041HoB;
            final C2372811Hno c2372811Hno = new C2372811Hno(new C2372681Hnb(str), new C2372681Hnb(LIZ(false)));
            final C2372771Hnk c2372771Hnk = c2372751Hni.LIZJ;
            this.LJ = new AbstractC2372791Hnm(c2372771Hnk, c2372811Hno) { // from class: X.1HoD
                @Override // X.AbstractC2372861Hnt
                public final String LJ() {
                    return "method";
                }
            };
            return;
        }
        throw null;
    }
}
