package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959320axj {

    @SerializedName("width")
    public final int LIZ;

    @SerializedName("height")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959320axj) {
            return CheckNpe.checkEqual(((C959320axj) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Size:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C959320axj() {
        this(228, BalanceExecutionNormalLow.ID);
    }

    public C959320axj(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
