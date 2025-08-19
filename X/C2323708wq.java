package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.08wq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2323708wq {

    @SerializedName("init_sync_time_waiting")
    public final long LIZ;

    @SerializedName("jsb_permission_init_mode")
    public final int LIZIZ;

    @SerializedName("jsb_permission_init_await_time")
    public final long LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2323708wq) {
            return CheckNpe.checkEqual(((C2323708wq) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ArgusInitSetting:%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C2323708wq() {
        this(1500L, 0, 1500L);
    }

    public C2323708wq(long j, int i, long j2) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = j2;
    }
}
