package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919590zwY {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("min_disk_size")
    public long LIZIZ;

    @SerializedName("show_interval")
    public long LIZJ;

    @SerializedName("dismiss_interval")
    public long LIZLLL;

    @SerializedName("dismiss_limit")
    public int LJ;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919590zwY) {
            return CheckNpe.checkEqual(((C1919590zwY) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImDiskCleanDiaogConfigs:%s,%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJFF() {
        return this.LIZJ;
    }

    public C1919590zwY() {
        this(true, 3758096384L, 86400000L, 25200000L, 3);
    }

    public C1919590zwY(boolean z, long j, long j2, long j3, int i) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = i;
    }
}
