package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1925, reason: invalid class name */
/* loaded from: classes40.dex */
public final class AnonymousClass1925 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("channel_type")
    public final int LIZIZ;

    @SerializedName("channel_cancel_opt")
    public final boolean LIZJ;

    @SerializedName("channel_check_opt")
    public final boolean LIZLLL;

    @SerializedName("unbind_opt")
    public final boolean LJ;

    @SerializedName("unbind_ext")
    public final boolean LJFF;

    @SerializedName("unbind_safely")
    public final boolean LJI;

    @SerializedName("min_position")
    public final int LJII;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Integer.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass1925) {
            return CheckNpe.checkEqual(((AnonymousClass1925) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoroutineComponentOptConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJII;
    }

    public final boolean LJI() {
        return this.LJFF;
    }

    public final boolean LJII() {
        return this.LJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJI;
    }

    public AnonymousClass1925() {
        this(false, 0, false, false, false, false, false, 2);
    }

    public AnonymousClass1925(boolean z, int i, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = z6;
        this.LJII = i2;
    }
}
