package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07tR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2047807tR {

    @SerializedName("day_pap_after_create_success")
    public final double LIZ;

    @SerializedName("day_pap_after_dismiss")
    public final double LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2047807tR) {
            return CheckNpe.checkEqual(((C2047807tR) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FavoriteFansLikeSnackbarConfig:%s,%s", LIZJ());
    }

    public final double LIZ() {
        return this.LIZIZ;
    }

    public final double LIZIZ() {
        return this.LIZ;
    }

    public C2047807tR() {
        this(1.0d, 1.0d);
    }

    public C2047807tR(double d, double d2) {
        this.LIZ = d;
        this.LIZIZ = d2;
    }
}
