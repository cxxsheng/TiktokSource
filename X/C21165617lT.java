package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17lT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21165617lT {

    @SerializedName("previous_gift_id")
    public final long LIZ;

    @SerializedName("previous_gift_money")
    public final long LIZIZ;

    @SerializedName("previous_pay_money")
    public final long LIZJ;

    @SerializedName("money_diff")
    public final long LIZLLL;

    @SerializedName("previous_gift_type")
    public final String LJ;

    @SerializedName("diamond")
    public final long LJFF;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), this.LJ, Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21165617lT) {
            return CheckNpe.checkEqual(((C21165617lT) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenRechargeWhenSwitchScreenMethod$Params:%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LJFF;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public final long LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final long LJI() {
        return this.LIZJ;
    }

    public C21165617lT() {
        this(0L, 0L, 0L, 0L, "", 0L);
    }

    public C21165617lT(long j, long j2, long j3, long j4, String previousGiftType, long j5) {
        Intrinsics.checkNotNullParameter(previousGiftType, "previousGiftType");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = previousGiftType;
        this.LJFF = j5;
    }
}
