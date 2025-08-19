package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243260iLh {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("max_zdp_init_count")
    public final int LIZIZ;

    @SerializedName("downgrade_number")
    public final int LIZJ;

    @SerializedName("sample_rate")
    public final long LIZLLL;

    @SerializedName("zdp_init_strategy")
    public final int LJ;

    @SerializedName("zdp_init_delay")
    public final long LJFF;

    @SerializedName("alog_sample_rate")
    public final int LJI;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Long.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1243260iLh) {
            return CheckNpe.checkEqual(((C1243260iLh) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DownLinkEncryptionConfig:%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LJI;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public final long LJI() {
        return this.LJFF;
    }

    public final int LJII() {
        return this.LJ;
    }

    public C1243260iLh() {
        this(false, 5, -1, ImSdkSlowDbOpCostLimitSettings.DEFAULT, 1, 5000L, 0);
    }

    public C1243260iLh(boolean z, int i, int i2, long j, int i3, long j2, int i4) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
        this.LJ = i3;
        this.LJFF = j2;
        this.LJI = i4;
    }
}
