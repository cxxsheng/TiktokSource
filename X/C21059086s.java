package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.086s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21059086s {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("delay")
    public final long LIZIZ;

    @SerializedName("error_code")
    public final int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21059086s) {
            return CheckNpe.checkEqual(((C21059086s) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RebootMiscDowngradeConfig:%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C21059086s() {
        this(true, 3600000L, -555);
    }

    public C21059086s(boolean z, long j, int i) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
