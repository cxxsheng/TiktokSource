package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959010axE {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("time_expired")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959010axE) {
            return CheckNpe.checkEqual(((C959010axE) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImResCached:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C959010axE() {
        this(0, 0);
    }

    public C959010axE(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
