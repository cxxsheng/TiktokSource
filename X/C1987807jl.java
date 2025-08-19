package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07jl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1987807jl {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("data")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1987807jl) {
            return CheckNpe.checkEqual(((C1987807jl) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WatchLaterRecommendAB:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C1987807jl() {
        this(0, 0);
    }

    public C1987807jl(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
