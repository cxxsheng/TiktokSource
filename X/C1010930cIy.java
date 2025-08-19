package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1010930cIy {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI, this.LJII, this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1010930cIy) {
            return CheckNpe.checkEqual(((C1010930cIy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedShopTheme:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1010930cIy(int i, int i2, int i3, int i4, String mainPoiBg, String locationIc, int i5, int i6) {
        Intrinsics.checkNotNullParameter(mainPoiBg, "mainPoiBg");
        Intrinsics.checkNotNullParameter(locationIc, "locationIc");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = "poi_shop_card";
        this.LJII = mainPoiBg;
        this.LJIIIIZZ = locationIc;
    }
}
