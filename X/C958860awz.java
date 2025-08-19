package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0awz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958860awz {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("group_multi_recall_enable")
    public final boolean LIZIZ;

    @SerializedName("group_multi_recall_count")
    public final int LIZJ;

    @SerializedName("space_search")
    public final boolean LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958860awz) {
            return CheckNpe.checkEqual(((C958860awz) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMSearchSpaceOptConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public C958860awz() {
        this(false, false, 3, false);
    }

    public C958860awz(boolean z, boolean z2, int i, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = z3;
    }
}
