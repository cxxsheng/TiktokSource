package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IS2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IS2 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("used_day")
    public final int LIZIZ;

    @SerializedName("delay_time")
    public final long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IS2) {
            return CheckNpe.checkEqual(((C0IS2) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MiniAppCloudPreloadAB$Config:%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C0IS2() {
        this(false, 7, 0L);
    }

    public C0IS2(boolean z, int i, long j) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = j;
    }
}
