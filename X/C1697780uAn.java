package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uAn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697780uAn {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1697780uAn) {
            return CheckNpe.checkEqual(((C1697780uAn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InsertAdPredictResult:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1697780uAn(int i, int i2, boolean z) {
        this(i, i2, "commerce", z, false);
    }

    public C1697780uAn(int i, int i2, String source, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z2;
    }
}
