package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979930bUy {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C979930bUy) {
            return CheckNpe.checkEqual(((C979930bUy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2DiamondReqParams$CityParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C979930bUy(String cityCode, int i, String roamCityName, String roamCityCode, int i2) {
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        Intrinsics.checkNotNullParameter(roamCityName, "roamCityName");
        Intrinsics.checkNotNullParameter(roamCityCode, "roamCityCode");
        this.LIZ = cityCode;
        this.LIZIZ = i;
        this.LIZJ = roamCityName;
        this.LIZLLL = roamCityCode;
        this.LJ = i2;
    }
}
