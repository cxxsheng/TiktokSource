package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09AU, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09AU {
    public final int LIZ;
    public final float LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL, Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C09AU) {
            return CheckNpe.checkEqual(((C09AU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SpecTitleVO:%s,%s,%s,%s,%s", LIZ());
    }

    public C09AU(String specTitle, int i, float f, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(specTitle, "specTitle");
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = z;
        this.LIZLLL = specTitle;
        this.LJ = z2;
    }
}
