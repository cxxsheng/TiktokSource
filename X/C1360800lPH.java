package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lPH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1360800lPH {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1360800lPH) {
            return CheckNpe.checkEqual(((C1360800lPH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EpCategoryNewCursorData:%s,%s,%s,%s,%s", LIZ());
    }

    public C1360800lPH(int i, int i2, String version, boolean z, String category) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(category, "category");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = version;
        this.LIZLLL = z;
        this.LJ = category;
    }
}
