package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990950bmk {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C990950bmk) {
            return CheckNpe.checkEqual(((C990950bmk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CouponInfoUIConfig:%s,%s,%s,%s", LIZ());
    }

    public C990950bmk(String amount, int i, String tittle, String couponDesc) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(tittle, "tittle");
        Intrinsics.checkNotNullParameter(couponDesc, "couponDesc");
        this.LIZ = amount;
        this.LIZIZ = i;
        this.LIZJ = tittle;
        this.LIZLLL = couponDesc;
    }
}
