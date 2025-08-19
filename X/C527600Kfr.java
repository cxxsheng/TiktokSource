package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Kfr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527600Kfr {

    @SerializedName("lru_count")
    public final int LIZ;

    @SerializedName("acb_reply_batch_count")
    public final int LIZIZ;

    @SerializedName("batch_refresh_interval")
    public final long LIZJ;

    @SerializedName("conv_save_batch_count")
    public final int LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C527600Kfr) {
            return CheckNpe.checkEqual(((C527600Kfr) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMGroupPFPConfigSettings$IMGroupPFPConfig:%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C527600Kfr() {
        this(66, 5, 600L, 10);
    }

    public C527600Kfr(int i, int i2, long j, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = i3;
    }
}
