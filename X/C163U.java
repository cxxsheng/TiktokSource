package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.163U, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C163U {

    @SerializedName("personal_count")
    public final int LIZ;

    @SerializedName("nearby_count")
    public final int LIZIZ;

    @SerializedName("default_count")
    public final int LIZJ;

    @SerializedName("preload_count")
    public final int LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C163U) {
            return CheckNpe.checkEqual(((C163U) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PaginationInfo:%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public C163U() {
        this(8, 8, 8, 4);
    }

    public C163U(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
