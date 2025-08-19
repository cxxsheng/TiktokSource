package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0gig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180630gig {

    @SerializedName("no_click_show_days")
    public int LIZ;

    @SerializedName("show_days")
    public int LIZIZ;

    @SerializedName("no_click_show_days_with_back_days")
    public int LIZJ;

    @SerializedName("no_click_back_days")
    public int LIZLLL;

    @SerializedName("show_days_with_back_days")
    public int LJ;

    @SerializedName("back_days")
    public int LJFF;

    public final Object[] LJFF() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1180630gig) {
            return CheckNpe.checkEqual(((C1180630gig) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabImageExitInfo:%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public final int LJII() {
        return this.LJ;
    }

    public C1180630gig() {
        this(0, 0, 0, 0, 0, 0);
    }

    public final C1180630gig LIZ() {
        C1180630gig c1180630gig = new C1180630gig(0, 0, 0, 0, 0, 0);
        c1180630gig.LIZ = this.LIZ;
        c1180630gig.LIZIZ = this.LIZIZ;
        c1180630gig.LIZJ = this.LIZJ;
        c1180630gig.LIZLLL = this.LIZLLL;
        c1180630gig.LJ = this.LJ;
        c1180630gig.LJFF = this.LJFF;
        return c1180630gig;
    }

    public C1180630gig(int i, int i2, int i3, int i4, int i5, int i6) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
    }
}
