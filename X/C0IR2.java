package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IR2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IR2 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("ctr_threshold")
    public double LIZIZ;

    @SerializedName("adjust_target_seconds")
    public int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IR2) {
            return CheckNpe.checkEqual(((C0IR2) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClientCtrAdjustSeconds:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final double LIZLLL() {
        return this.LIZIZ;
    }

    public C0IR2() {
        this(false, 0.0d, 2);
    }

    public C0IR2(boolean z, double d, int i) {
        this.LIZ = z;
        this.LIZIZ = d;
        this.LIZJ = i;
    }
}
