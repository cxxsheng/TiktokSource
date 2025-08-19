package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZzI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921850ZzI {
    public final long LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final String LJFF;

    public C921850ZzI() {
        this(null, null, null, 0L, false, false, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C921850ZzI) {
            return CheckNpe.checkEqual(((C921850ZzI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedAdCardEnterRoomEvent:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C921850ZzI(String couponId, String cardClickPosition, String cardStyleType, long j, boolean z, boolean z2, int i) {
        j = (i & 1) != 0 ? 0L : j;
        couponId = (i & 2) != 0 ? "" : couponId;
        z = (i & 4) != 0 ? false : z;
        z2 = (i & 8) != 0 ? false : z2;
        cardClickPosition = (i & 16) != 0 ? "" : cardClickPosition;
        cardStyleType = (i & 32) != 0 ? "" : cardStyleType;
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        Intrinsics.checkNotNullParameter(cardClickPosition, "cardClickPosition");
        Intrinsics.checkNotNullParameter(cardStyleType, "cardStyleType");
        this.LIZ = j;
        this.LIZIZ = couponId;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = cardClickPosition;
        this.LJFF = cardStyleType;
    }
}
