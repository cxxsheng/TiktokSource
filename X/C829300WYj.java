package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0WYj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829300WYj {

    @SerializedName("version")
    public final long LIZ;

    @SerializedName("start_time")
    public final long LIZIZ;

    @SerializedName("end_time")
    public final long LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C829300WYj) {
            return CheckNpe.checkEqual(((C829300WYj) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DotTipConfig:%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public C829300WYj() {
        this(0L, 0L, 0L);
    }

    public C829300WYj(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }
}
