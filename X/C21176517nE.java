package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.17nE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21176517nE extends AbstractC21156117jw {
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final long LJ;
    public final String LJFF = "";
    public final String LJI = "";

    @Override // X.AbstractC21156117jw
    public final long LIZIZ() {
        return 0L;
    }

    @Override // X.AbstractC21156117jw
    public final int LJII() {
        return 0;
    }

    public final Object[] LJIIIZ() {
        return new Object[]{Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21176517nE) {
            return CheckNpe.checkEqual(((C21176517nE) obj).LJIIIZ(), LJIIIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExchangeCustomDeal:%s,%s,%s", LJIIIZ());
    }

    @Override // X.AbstractC21156117jw
    public final String LIZLLL() {
        return this.LJFF;
    }

    @Override // X.AbstractC21156117jw
    public final int LJ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC21156117jw
    public final String LJFF() {
        return this.LJI;
    }

    @Override // X.AbstractC21156117jw
    public final long LJI() {
        return this.LJ;
    }

    public C21176517nE(int i, int i2, int i3) {
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i * 10;
    }
}
