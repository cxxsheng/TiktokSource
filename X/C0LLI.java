package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LLI, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LLI {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LLI) {
            return CheckNpe.checkEqual(((C0LLI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordServiceBaseImpl$SplitConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0LLI(String outputDir, String originVideo, int i, String outAudio, boolean z, String outVideo, String source) {
        Intrinsics.checkNotNullParameter(outputDir, "outputDir");
        Intrinsics.checkNotNullParameter(originVideo, "originVideo");
        Intrinsics.checkNotNullParameter(outAudio, "outAudio");
        Intrinsics.checkNotNullParameter(outVideo, "outVideo");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = i;
        this.LIZIZ = outputDir;
        this.LIZJ = originVideo;
        this.LIZLLL = outAudio;
        this.LJ = outVideo;
        this.LJFF = z;
        this.LJI = source;
    }
}
