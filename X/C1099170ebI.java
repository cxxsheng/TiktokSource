package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ebI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1099170ebI {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1099170ebI) {
            return CheckNpe.checkEqual(((C1099170ebI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CutSameServerProcessHelper$Result:%s,%s,%s,%s", LIZ());
    }

    public C1099170ebI(boolean z, String errorMsg, String sourcePath, String savePath) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        this.LIZ = z;
        this.LIZIZ = errorMsg;
        this.LIZJ = sourcePath;
        this.LIZLLL = savePath;
    }
}
