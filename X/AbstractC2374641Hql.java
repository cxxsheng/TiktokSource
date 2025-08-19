package X;

/* renamed from: X.1Hql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2374641Hql extends AbstractC2374621Hqj {
    public final int a;

    @Override // X.AbstractC2374621Hqj
    public final boolean LJFF() {
        return true;
    }

    @Override // X.AbstractC2374621Hqj
    public final long LJII() {
        return this.a;
    }

    @Override // X.AbstractC2374621Hqj
    public final int LJI() {
        return this.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public AbstractC2374641Hql(int i) {
        this.a = i;
    }

    @Override // X.AbstractC2372861Hnt
    public final int LIZLLL(AbstractC2372861Hnt abstractC2372861Hnt) {
        int i = ((AbstractC2374641Hql) abstractC2372861Hnt).a;
        int i2 = this.a;
        if (i2 < i) {
            return -1;
        }
        if (i2 > i) {
            return 1;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass() && this.a == ((AbstractC2374641Hql) obj).a) {
            return true;
        }
        return false;
    }
}
