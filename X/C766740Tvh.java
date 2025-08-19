package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Tvh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766740Tvh {
    public final boolean LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;

    public C766740Tvh() {
        this(7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C766740Tvh) {
            return CheckNpe.checkEqual(((C766740Tvh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelectFrameTrackerStates:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C766740Tvh(int i) {
        this(false, 0L, false);
    }

    public C766740Tvh(boolean z, long j, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = z2;
    }
}
