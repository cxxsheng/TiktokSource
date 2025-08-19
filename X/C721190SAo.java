package X;

import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721190SAo {
    public final NLETrackType LIZ;
    public final NLETrack LIZIZ;
    public final NLETrackSlot LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C721190SAo)) {
            return false;
        }
        C721190SAo c721190SAo = (C721190SAo) obj;
        return this.LIZ == c721190SAo.LIZ && Intrinsics.areEqual(this.LIZIZ, c721190SAo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c721190SAo.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        NLETrack nLETrack = this.LIZIZ;
        int iHashCode2 = (iHashCode + (nLETrack == null ? 0 : nLETrack.hashCode())) * 31;
        NLETrackSlot nLETrackSlot = this.LIZJ;
        return iHashCode2 + (nLETrackSlot != null ? nLETrackSlot.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteSlotEvent(deleteTrackType=");
        sb.append(this.LIZ);
        sb.append(", deletedSlotTrack=");
        sb.append(this.LIZIZ);
        sb.append(", deleteSlot=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C721190SAo(NLETrackType deleteTrackType, NLETrack nLETrack, NLETrackSlot nLETrackSlot) {
        Intrinsics.checkNotNullParameter(deleteTrackType, "deleteTrackType");
        this.LIZ = deleteTrackType;
        this.LIZIZ = nLETrack;
        this.LIZJ = nLETrackSlot;
    }
}
