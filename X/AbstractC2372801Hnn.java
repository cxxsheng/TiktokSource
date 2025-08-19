package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hnn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2372801Hnn extends AbstractC2372851Hns {
    public final C2372771Hnk a;
    public final C2372811Hno b;

    public final int hashCode() {
        return (this.a.hashCode() * 31) ^ this.b.hashCode();
    }

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a.toHuman());
        sb.append('.');
        sb.append(this.b.toHuman());
        return StringBuilderCache.release(sb);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJ());
        sb.append('{');
        sb.append(toHuman());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2372861Hnt
    public int LIZLLL(AbstractC2372861Hnt abstractC2372861Hnt) {
        AbstractC2372801Hnn abstractC2372801Hnn = (AbstractC2372801Hnn) abstractC2372861Hnt;
        int iCompareTo = this.a.compareTo(abstractC2372801Hnn.a);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        return this.b.a.compareTo(abstractC2372801Hnn.b.a);
    }

    public final boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC2372801Hnn abstractC2372801Hnn = (AbstractC2372801Hnn) obj;
        if (!this.a.equals(abstractC2372801Hnn.a) || !this.b.equals(abstractC2372801Hnn.b)) {
            return false;
        }
        return true;
    }

    public AbstractC2372801Hnn(C2372771Hnk c2372771Hnk, C2372811Hno c2372811Hno) {
        if (c2372771Hnk != null) {
            if (c2372811Hno != null) {
                this.a = c2372771Hnk;
                this.b = c2372811Hno;
                return;
            }
            throw new NullPointerException("nat == null");
        }
        throw new NullPointerException("definingClass == null");
    }
}
