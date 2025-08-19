package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SNC, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SNC {
    public final int LIZ;
    public final NLETrackSlot LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SNC)) {
            return false;
        }
        C0SNC c0snc = (C0SNC) obj;
        return this.LIZ == c0snc.LIZ && Intrinsics.areEqual(this.LIZIZ, c0snc.LIZIZ) && this.LIZJ == c0snc.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        NLETrackSlot nLETrackSlot = this.LIZIZ;
        int iHashCode = nLETrackSlot == null ? 0 : nLETrackSlot.hashCode();
        long j = this.LIZJ;
        return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CurrentSlotInfo(index=");
        sb.append(this.LIZ);
        sb.append(", slot=");
        sb.append(this.LIZIZ);
        sb.append(", playTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SNC(long j, NLETrackSlot nLETrackSlot, int i) {
        this.LIZ = i;
        this.LIZIZ = nLETrackSlot;
        this.LIZJ = j;
    }
}
