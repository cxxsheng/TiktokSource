package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hno, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372811Hno extends AbstractC2372861Hnt {
    public final C2372681Hnb a;
    public final C2372681Hnb b;

    @Override // X.AbstractC2372861Hnt
    public final String LJ() {
        return "nat";
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) ^ this.b.hashCode();
    }

    static {
        new C2372811Hno(new C2372681Hnb("TYPE"), new C2372681Hnb("Ljava/lang/Class;"));
    }

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a.toHuman());
        sb.append(':');
        sb.append(this.b.toHuman());
        return StringBuilderCache.release(sb);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nat{");
        sb.append(toHuman());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2372861Hnt
    public final int LIZLLL(AbstractC2372861Hnt abstractC2372861Hnt) {
        C2372811Hno c2372811Hno = (C2372811Hno) abstractC2372861Hnt;
        int iCompareTo = this.a.compareTo(c2372811Hno.a);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        return this.b.compareTo(c2372811Hno.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2372811Hno)) {
            return false;
        }
        C2372811Hno c2372811Hno = (C2372811Hno) obj;
        if (!this.a.equals(c2372811Hno.a) || !this.b.equals(c2372811Hno.b)) {
            return false;
        }
        return true;
    }

    public C2372811Hno(C2372681Hnb c2372681Hnb, C2372681Hnb c2372681Hnb2) {
        this.a = c2372681Hnb;
        this.b = c2372681Hnb2;
    }
}
