package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bla, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990230bla {

    @SerializedName("latitude")
    public final double LIZ;

    @SerializedName("longitude")
    public final double LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C990230bla) {
            return CheckNpe.checkEqual(((C990230bla) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocationInfo:%s,%s", LIZJ());
    }

    public final double LIZ() {
        return this.LIZ;
    }

    public final double LIZIZ() {
        return this.LIZIZ;
    }

    public C990230bla() {
        this(0.0d, 0.0d);
    }

    public C990230bla(double d, double d2) {
        this.LIZ = d;
        this.LIZIZ = d2;
    }
}
