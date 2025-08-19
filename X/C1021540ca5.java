package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ca5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021540ca5 {

    @SerializedName("expire")
    public final int LIZ;

    @SerializedName("downgrade")
    public final int LIZIZ;

    @SerializedName("expire_timestamp")
    public final long LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1021540ca5) {
            return CheckNpe.checkEqual(((C1021540ca5) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MsgReachExpireParams:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public C1021540ca5() {
        this(0, 0, 0L);
    }

    public C1021540ca5(int i, int i2, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
    }
}
