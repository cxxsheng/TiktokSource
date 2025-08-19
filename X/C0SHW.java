package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHW, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SHW {
    public final NLETrackSlot LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SHW) {
            return CheckNpe.checkEqual(((C0SHW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdjustClipRangeEvent:%s,%s,%s,%s", LIZ());
    }

    public C0SHW(NLETrackSlot slot, long j, long j2) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        this.LIZ = slot;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = true;
    }
}
