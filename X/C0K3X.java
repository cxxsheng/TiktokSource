package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K3X, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K3X {
    public final boolean LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0K3X) {
            return CheckNpe.checkEqual(((C0K3X) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ICreativeAlbumService$VideoCheckResultInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C0K3X(int i, String checkerType, String errorMsg, long j, boolean z) {
        Intrinsics.checkNotNullParameter(checkerType, "checkerType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ = z;
        this.LIZIZ = checkerType;
        this.LIZJ = j;
        this.LIZLLL = i;
        this.LJ = errorMsg;
    }
}
