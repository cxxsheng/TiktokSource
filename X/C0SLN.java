package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SLN, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SLN {
    public final NLETrackSlot LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final boolean LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SLN) {
            return CheckNpe.checkEqual(((C0SLN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrackSlotMoveEvent:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0SLN(int i, int i2, long j, long j2, long j3, NLETrackSlot nleTrackSlot, boolean z) {
        Intrinsics.checkNotNullParameter(nleTrackSlot, "nleTrackSlot");
        this.LIZ = nleTrackSlot;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = j3;
        this.LJI = z;
    }
}
