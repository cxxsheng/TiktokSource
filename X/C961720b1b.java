package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961720b1b {

    @SerializedName("no_need_open_schema_middle_activity")
    public final boolean LIZ;

    @SerializedName("no_need_bdp_transfer_activity")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961720b1b) {
            return CheckNpe.checkEqual(((C961720b1b) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MicroGamePayOptConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C961720b1b() {
        this(false, false);
    }

    public C961720b1b(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
