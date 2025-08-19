package X;

import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ysh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878760ysh {
    public static final /* synthetic */ int LJIIJ = 0;
    public final NLESegmentVideo LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final float LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;
    public final long LJIIIIZZ;
    public final boolean LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL, Float.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI), Long.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1878760ysh) {
            return CheckNpe.checkEqual(((C1878760ysh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoSegmentData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1878760ysh(NLESegmentVideo videoSegment, long j, long j2, String videoPath, float f, long j3, long j4, long j5, long j6, boolean z) {
        Intrinsics.checkNotNullParameter(videoSegment, "videoSegment");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        this.LIZ = videoSegment;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = videoPath;
        this.LJ = f;
        this.LJFF = j3;
        this.LJI = j4;
        this.LJII = j5;
        this.LJIIIIZZ = j6;
        this.LJIIIZ = z;
    }
}
