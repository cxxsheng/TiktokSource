package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kG8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316690kG8 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1316690kG8) {
            return CheckNpe.checkEqual(((C1316690kG8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TitleConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C1316690kG8(String routeTitle, String mainTitle, String subTitle, String mainButtonTitle, String subButtonTitle) {
        Intrinsics.checkNotNullParameter(routeTitle, "routeTitle");
        Intrinsics.checkNotNullParameter(mainTitle, "mainTitle");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(mainButtonTitle, "mainButtonTitle");
        Intrinsics.checkNotNullParameter(subButtonTitle, "subButtonTitle");
        this.LIZ = routeTitle;
        this.LIZIZ = mainTitle;
        this.LIZJ = subTitle;
        this.LIZLLL = mainButtonTitle;
        this.LJ = subButtonTitle;
    }
}
