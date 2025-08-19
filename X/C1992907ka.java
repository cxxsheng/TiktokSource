package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1992907ka {

    @SerializedName("condition_type")
    public final int LIZ;

    @SerializedName("has_meet_condition")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1992907ka) {
            return CheckNpe.checkEqual(((C1992907ka) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MiniGameLotteryUserCustomizedCondition:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1992907ka() {
        this(0, false);
    }

    public C1992907ka(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
