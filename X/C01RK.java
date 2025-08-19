package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01RK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01RK {

    @SerializedName("show_day_interval")
    public final long LIZ;

    @SerializedName("check_delay")
    public final long LIZIZ;

    @SerializedName("check_interval")
    public final long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01RK) {
            return CheckNpe.checkEqual(((C01RK) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RestartConfigData:%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public C01RK() {
        this(-1L, -1L, -1L);
    }

    public C01RK(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }
}
