package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* renamed from: X.14sk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20446314sk {

    @SerializedName("version")
    public final int LIZ;

    @SerializedName("interval")
    public final long LIZIZ;

    @SerializedName("delay")
    public final long LIZJ;

    @SerializedName("max_repair_count")
    public final int LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20446314sk) {
            return CheckNpe.checkEqual(((C20446314sk) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImDbSchemaCheckAndRepairConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C20446314sk() {
        this(0, TimeUnit.DAYS.toMillis(1L), TimeUnit.SECONDS.toMillis(15L), 5);
    }

    public C20446314sk(int i, long j, long j2, int i2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i2;
    }
}
