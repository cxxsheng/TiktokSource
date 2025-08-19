package X;

import com.android.dx.util.MutabilityException;

/* renamed from: X.1Ho8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2373011Ho8 extends AbstractC2372861Hnt {
    public final C2373021Ho9 a;

    @Override // X.AbstractC2372861Hnt
    public final String LJ() {
        return "array";
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // X.InterfaceC2372911Hny
    public String toHuman() {
        return this.a.LJFF("{", "}", true);
    }

    public String toString() {
        return this.a.LJFF("array{", "}", false);
    }

    @Override // X.AbstractC2372861Hnt
    public final int LIZLLL(AbstractC2372861Hnt abstractC2372861Hnt) {
        return this.a.compareTo(((C2373011Ho8) abstractC2372861Hnt).a);
    }

    public C2373011Ho8(C2373021Ho9 c2373021Ho9) {
        if (!c2373021Ho9.a) {
            this.a = c2373021Ho9;
            return;
        }
        throw new MutabilityException("mutable instance");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2373011Ho8)) {
            return false;
        }
        return this.a.equals(((C2373011Ho8) obj).a);
    }
}
