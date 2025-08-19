package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Objects;

/* renamed from: X.0Jkm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505170Jkm {

    @SerializedName("switch_snapshot_cache_size")
    public final long LIZ;

    @SerializedName("max_retry_count")
    public final int LIZIZ;

    @SerializedName("repeat_check_expire_time_interval")
    public final long LIZJ;

    @SerializedName("retry_msg_cache_size")
    public final long LIZLLL;

    @SerializedName("need_judge_local_switch")
    public final boolean LJ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C505170Jkm) {
            return CheckNpe.checkEqual(((C505170Jkm) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SetReadStateConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public final long LJFF() {
        return this.LIZ;
    }

    public C505170Jkm() {
        this(100L, 5, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, 1000L, true);
    }

    public C505170Jkm(long j, int i, long j2, long j3, boolean z) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = z;
    }
}
