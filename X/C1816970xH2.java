package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0xH2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816970xH2 {

    @SerializedName("is_support")
    public final int LIZ;

    @SerializedName("interval")
    public final long LIZIZ;

    @SerializedName("end_stage")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1816970xH2) {
            return CheckNpe.checkEqual(((C1816970xH2) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IntervalPullBeforeOnCallConfig:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C1816970xH2() {
        this(0, 2000L, 0);
    }

    public C1816970xH2(int i, long j, int i2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
    }
}
