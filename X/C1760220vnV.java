package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vnV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760220vnV {
    public final Double LIZ;
    public final Double LIZIZ;
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1760220vnV)) {
            return false;
        }
        C1760220vnV c1760220vnV = (C1760220vnV) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c1760220vnV.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1760220vnV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1760220vnV.LIZJ);
    }

    public final int hashCode() {
        Double d = this.LIZ;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public C1760220vnV() {
        this(null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicInfo(voiceVolume:");
        sb.append(this.LIZ);
        sb.append(",musicVolume:");
        sb.append(this.LIZIZ);
        sb.append(",chooseMusicId:");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1760220vnV(Double d, Double d2, Long l) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = l;
    }
}
