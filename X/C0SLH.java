package X;

import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SLH, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SLH {
    public final boolean LIZ = true;
    public final boolean LIZIZ;
    public final NLETrack LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SLH)) {
            return false;
        }
        C0SLH c0slh = (C0SLH) obj;
        return this.LIZ == c0slh.LIZ && this.LIZIZ == c0slh.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0slh.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        NLETrack nLETrack = this.LIZJ;
        return i + (nLETrack == null ? 0 : nLETrack.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrackSelectChangeEvent(isChange=");
        sb.append(this.LIZ);
        sb.append(", isFromUserClick=");
        sb.append(this.LIZIZ);
        sb.append(", selectedTrack=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SLH(boolean z, NLETrack nLETrack) {
        this.LIZIZ = z;
        this.LIZJ = nLETrack;
    }
}
