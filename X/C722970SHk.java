package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722970SHk {
    public final NLETrackSlot LIZ;
    public final NLETrackSlot LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C722970SHk)) {
            return false;
        }
        C722970SHk c722970SHk = (C722970SHk) obj;
        return Intrinsics.areEqual(this.LIZ, c722970SHk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c722970SHk.LIZIZ);
    }

    public final int hashCode() {
        NLETrackSlot nLETrackSlot = this.LIZ;
        int iHashCode = (nLETrackSlot == null ? 0 : nLETrackSlot.hashCode()) * 31;
        NLETrackSlot nLETrackSlot2 = this.LIZIZ;
        return iHashCode + (nLETrackSlot2 != null ? nLETrackSlot2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransitionTrackSlotClickEvent(nleTrackSlot=");
        sb.append(this.LIZ);
        sb.append(", nextSegment=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C722970SHk(NLETrackSlot nLETrackSlot, NLETrackSlot nLETrackSlot2) {
        this.LIZ = nLETrackSlot;
        this.LIZIZ = nLETrackSlot2;
    }
}
