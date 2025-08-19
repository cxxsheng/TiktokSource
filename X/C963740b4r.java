package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963740b4r {
    public volatile Boolean LIZ;
    public final AtomicBoolean LIZIZ;
    public volatile Integer LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963740b4r)) {
            return false;
        }
        C963740b4r c963740b4r = (C963740b4r) obj;
        return Intrinsics.areEqual(this.LIZ, c963740b4r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963740b4r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c963740b4r.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = (this.LIZ == null ? 0 : this.LIZ.hashCode()) * 31;
        AtomicBoolean atomicBoolean = this.LIZIZ;
        return ((iHashCode + (atomicBoolean == null ? 0 : atomicBoolean.hashCode())) * 31) + (this.LIZJ != null ? this.LIZJ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MuteState(inMuteMode=");
        sb.append(this.LIZ);
        sb.append(", notPlayingVoice=");
        sb.append(this.LIZIZ);
        sb.append(", muteFrom=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963740b4r(Boolean bool, AtomicBoolean atomicBoolean) {
        this.LIZ = bool;
        this.LIZIZ = atomicBoolean;
    }
}
