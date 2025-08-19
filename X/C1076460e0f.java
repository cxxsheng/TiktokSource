package X;

import com.ss.android.ugc.aweme.commercialize.coupon.model.WalletCouponInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076460e0f extends AbstractC1033500ctN {
    public final WalletCouponInfo LIZ;
    public boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final int LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1076460e0f) {
            return CheckNpe.checkEqual(((C1076460e0f) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CouponInfoVo:%s,%s,%s,%s", LIZIZ());
    }

    @Override // X.AbstractC1033500ctN
    public final int LIZ() {
        return this.LJ;
    }

    public /* synthetic */ C1076460e0f(WalletCouponInfo walletCouponInfo, boolean z, boolean z2, int i) {
        this(walletCouponInfo, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, false);
    }

    public C1076460e0f(WalletCouponInfo couponInfo, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        this.LIZ = couponInfo;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = 1;
    }
}
