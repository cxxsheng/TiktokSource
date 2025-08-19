package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.MediumVideoBannerStruct;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203431B5m implements InterfaceC534800KrT {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final MediumVideoBannerStruct LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2203431B5m) {
            return CheckNpe.checkEqual(((C2203431B5m) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BannerSelectEvent:%s,%s,%s,%s,%s", LIZ());
    }

    public C2203431B5m(int i, int i2, boolean z, boolean z2, MediumVideoBannerStruct banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = banner;
    }
}
