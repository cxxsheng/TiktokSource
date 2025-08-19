package X;

import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SLF, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SLF {
    public final NLETrack LIZ;
    public final NLETrackSlot LIZIZ;
    public final NLETrackSlot LIZJ;
    public final boolean LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SLF)) {
            return false;
        }
        C0SLF c0slf = (C0SLF) obj;
        return Intrinsics.areEqual(this.LIZ, c0slf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0slf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0slf.LIZJ) && this.LIZLLL == c0slf.LIZLLL && this.LJ == c0slf.LJ;
    }

    public final int hashCode() {
        NLETrack nLETrack = this.LIZ;
        int iHashCode = (nLETrack == null ? 0 : nLETrack.hashCode()) * 31;
        NLETrackSlot nLETrackSlot = this.LIZIZ;
        int iHashCode2 = (iHashCode + (nLETrackSlot == null ? 0 : nLETrackSlot.hashCode())) * 31;
        NLETrackSlot nLETrackSlot2 = this.LIZJ;
        return ((((iHashCode2 + (nLETrackSlot2 != null ? nLETrackSlot2.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectedTrackSlotEvent(nleTrack=");
        sb.append(this.LIZ);
        sb.append(", nleTrackSlot=");
        sb.append(this.LIZIZ);
        sb.append(", lastSelectTrackSlot=");
        sb.append(this.LIZJ);
        sb.append(", isFromUserClick=");
        sb.append(this.LIZLLL);
        sb.append(", style=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0SLF(NLETrack nLETrack, NLETrackSlot nLETrackSlot, NLETrackSlot nLETrackSlot2) {
        this(nLETrack, nLETrackSlot, nLETrackSlot2, true, 0);
    }

    public C0SLF(NLETrack nLETrack, NLETrackSlot nLETrackSlot, NLETrackSlot nLETrackSlot2, boolean z, int i) {
        this.LIZ = nLETrack;
        this.LIZIZ = nLETrackSlot;
        this.LIZJ = nLETrackSlot2;
        this.LIZLLL = z;
        this.LJ = i;
    }
}
