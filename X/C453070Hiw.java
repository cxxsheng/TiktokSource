package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Hiw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453070Hiw {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("db_max_cnt")
    public final long LIZIZ;

    @SerializedName("failed_rate_threshold")
    public final float LIZJ;

    @SerializedName("delete_batch_size")
    public final int LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C453070Hiw) {
            return CheckNpe.checkEqual(((C453070Hiw) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AutoDeleteExpiredHwSearchDataModel:%s,%s,%s,%s", LJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final float LIZLLL() {
        return this.LIZJ;
    }

    public C453070Hiw() {
        this(true, -1L, 0.0f, 100);
    }

    public C453070Hiw(boolean z, long j, float f, int i) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = f;
        this.LIZLLL = i;
    }
}
