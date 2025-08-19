package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.util.List;
import java.util.Objects;

/* renamed from: X.1BqI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221471BqI {
    public final File LIZ;
    public final List<C2221261Bpx> LIZIZ;
    public final C2221321Bq3 LIZJ;
    public final C2221421BqD LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2221471BqI) {
            return CheckNpe.checkEqual(((C2221471BqI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Chunker$GkFSCDCInfo:%s,%s,%s,%s", LIZ());
    }

    public C2221471BqI(File file, List<C2221261Bpx> list, C2221321Bq3 c2221321Bq3, C2221421BqD c2221421BqD) {
        this.LIZ = file;
        this.LIZIZ = list;
        this.LIZJ = c2221321Bq3;
        this.LIZLLL = c2221421BqD;
    }
}
