package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979940bUz {
    public final boolean LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final NearbyPageType LIZLLL;
    public final C979930bUy LJ;
    public final C979950bV0 LJFF;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C979940bUz) {
            return CheckNpe.checkEqual(((C979940bUz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2DiamondReqParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C979940bUz(boolean z, int i, boolean z2, NearbyPageType pageType, C979930bUy cityParams) {
        C979950bV0 transParams = C983380baX.LIZIZ(pageType, z);
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(cityParams, "cityParams");
        Intrinsics.checkNotNullParameter(transParams, "transParams");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = pageType;
        this.LJ = cityParams;
        this.LJFF = transParams;
    }
}
