package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07tI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2046907tI {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("min_fans_level")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2046907tI) {
            return CheckNpe.checkEqual(((C2046907tI) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MiniGameLotteryCondition:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C2046907tI() {
        this(0, 0);
    }

    public C2046907tI(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
