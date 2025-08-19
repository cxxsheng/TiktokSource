package X;

/* renamed from: X.1Hqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2374651Hqm extends AbstractC2374621Hqj {
    public final long a;

    @Override // X.AbstractC2374621Hqj
    public final int LJI() {
        return (int) this.a;
    }

    @Override // X.AbstractC2374621Hqj
    public final long LJII() {
        return this.a;
    }

    @Override // X.AbstractC2374621Hqj
    public final boolean LJFF() {
        if (((int) r3) == this.a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return ((int) (j >> 32)) ^ ((int) j);
    }

    public AbstractC2374651Hqm(long j) {
        this.a = j;
    }

    @Override // X.AbstractC2372861Hnt
    public final int LIZLLL(AbstractC2372861Hnt abstractC2372861Hnt) {
        long j = ((AbstractC2374651Hqm) abstractC2372861Hnt).a;
        long j2 = this.a;
        if (j2 < j) {
            return -1;
        }
        if (j2 > j) {
            return 1;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass() && this.a == ((AbstractC2374651Hqm) obj).a) {
            return true;
        }
        return false;
    }
}
