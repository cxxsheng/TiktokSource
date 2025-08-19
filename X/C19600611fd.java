package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11fd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19600611fd {

    @SerializedName("delay_time")
    public final int LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    @SerializedName("single_instance_enable")
    public final boolean LIZJ;

    @SerializedName("reuse_enable")
    public final boolean LIZLLL;

    @SerializedName("force_update_gecko")
    public final boolean LJ;

    @SerializedName("load_strategy")
    public final int LJFF;

    @SerializedName("exit_opt")
    public final boolean LJI;

    public final Object[] LJFF() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19600611fd) {
            return CheckNpe.checkEqual(((C19600611fd) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GamePromotePreLoadLynxConfig:%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LJI;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final boolean LJI() {
        return this.LIZLLL;
    }

    public final boolean LJII() {
        return this.LIZJ;
    }

    public C19600611fd() {
        this(3, true, false, true, true, 0, false);
    }

    public C19600611fd(int i, boolean z, boolean z2, boolean z3, boolean z4, int i2, boolean z5) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = i2;
        this.LJI = z5;
    }
}
