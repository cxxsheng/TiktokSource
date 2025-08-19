package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0azm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960590azm {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("fold_day")
    public final int LIZIZ;

    @SerializedName("fold_online_data")
    public final int LIZJ;

    @SerializedName("coldstart_expand")
    public final boolean LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960590azm) {
            return CheckNpe.checkEqual(((C960590azm) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMSkylightFoldExtConfig:%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C960590azm() {
        this(false, 3, 1, false);
    }

    public C960590azm(boolean z, int i, int i2, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z2;
    }
}
