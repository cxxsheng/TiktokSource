package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.util.Objects;

/* renamed from: X.1BqJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221481BqJ {
    public static final /* synthetic */ int LJ = 0;
    public final C2221461BqH LIZ;
    public final File LIZIZ;
    public final C2221421BqD LIZJ;
    public final C2221391BqA LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2221481BqJ) {
            return CheckNpe.checkEqual(((C2221481BqJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GkFSOutputInfo:%s,%s,%s,%s", LIZ());
    }

    public C2221481BqJ(C2221461BqH c2221461BqH, File file, C2221421BqD c2221421BqD, C2221391BqA c2221391BqA) {
        this.LIZ = c2221461BqH;
        this.LIZIZ = file;
        this.LIZJ = c2221421BqD;
        this.LIZLLL = c2221391BqA;
    }
}
