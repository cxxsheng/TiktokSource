package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lWb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365340lWb {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final long LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1365340lWb) {
            return CheckNpe.checkEqual(((C1365340lWb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatBallInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1365340lWb(String iconUrl, String mainTitle, long j, String subTitle, String tip, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(mainTitle, "mainTitle");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(tip, "tip");
        this.LIZ = iconUrl;
        this.LIZIZ = mainTitle;
        this.LIZJ = subTitle;
        this.LIZLLL = tip;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = j;
    }
}
