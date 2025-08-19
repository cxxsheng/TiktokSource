package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.util.Objects;

/* renamed from: X.1BqN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221521BqN {
    public final File LIZ;
    public final C2221461BqH LIZIZ;
    public final C2221391BqA LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2221521BqN) {
            return CheckNpe.checkEqual(((C2221521BqN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GkFSInputInfo:%s,%s,%s", LIZ());
    }

    public C2221521BqN(File file, C2221461BqH c2221461BqH, C2221391BqA c2221391BqA) {
        this.LIZ = file;
        this.LIZIZ = c2221461BqH;
        this.LIZJ = c2221391BqA;
    }
}
