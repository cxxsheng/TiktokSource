package X;

import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zRp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900540zRp {
    public final String LIZ;
    public final String LIZIZ;
    public final List<VideoSegment> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1900540zRp) {
            return CheckNpe.checkEqual(((C1900540zRp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickPointVideoCompiler$SynthesisResult:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1900540zRp(String path, String musicId, List<? extends VideoSegment> cutVideoSegmentList) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(cutVideoSegmentList, "cutVideoSegmentList");
        this.LIZ = path;
        this.LIZIZ = musicId;
        this.LIZJ = cutVideoSegmentList;
    }
}
