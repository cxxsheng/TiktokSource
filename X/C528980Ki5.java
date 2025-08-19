package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ki5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C528980Ki5 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C528980Ki5) {
            return CheckNpe.checkEqual(((C528980Ki5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageCheckInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C528980Ki5(int i, long j, boolean z, String fileSuffix) {
        Intrinsics.checkNotNullParameter(fileSuffix, "fileSuffix");
        this.LIZ = z;
        this.LIZIZ = "LocalImageLegalChecker";
        this.LIZJ = j;
        this.LIZLLL = fileSuffix;
        this.LJ = i;
        this.LJFF = "";
    }
}
