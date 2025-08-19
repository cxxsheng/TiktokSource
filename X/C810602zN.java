package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02zN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C810602zN {

    @SerializedName("allowance_amount")
    public final long LIZ;

    @SerializedName("allowance_shopping_coin_amount")
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C810602zN) {
            return CheckNpe.checkEqual(((C810602zN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AllowanceBalance:%s,%s", LIZ());
    }

    public C810602zN() {
        this(0L, 0L);
    }

    public C810602zN(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
