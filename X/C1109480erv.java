package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0erv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109480erv {

    @SerializedName("do_not_disturb_time")
    public final long LIZ;

    @SerializedName("do_not_disturb_close_count")
    public final int LIZIZ;

    @SerializedName("global_limit_interval")
    public final long LIZJ;

    @SerializedName("global_limit")
    public final int LIZLLL;

    @SerializedName("show_interval")
    public final long LJ;

    public final Object[] LJ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1109480erv) {
            return CheckNpe.checkEqual(((C1109480erv) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrequencyLimit:%s,%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LJ;
    }

    public C1109480erv() {
        this(0L, UserPublishActiveness.INVALID_VALUE, Long.MAX_VALUE, UserPublishActiveness.INVALID_VALUE, 0L);
    }

    public C1109480erv(long j, int i, long j2, int i2, long j3) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = j2;
        this.LIZLLL = i2;
        this.LJ = j3;
    }
}
