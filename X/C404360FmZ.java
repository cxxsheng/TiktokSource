package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FmZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404360FmZ {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public final long LIZJ;

    public C404360FmZ() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404360FmZ)) {
            return false;
        }
        C404360FmZ c404360FmZ = (C404360FmZ) obj;
        return Intrinsics.areEqual(this.LIZ, c404360FmZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404360FmZ.LIZIZ) && this.LIZJ == c404360FmZ.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode2 = map == null ? 0 : map.hashCode();
        long j = this.LIZJ;
        return ((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardFmpInfo(tag=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(", loadStartTimestamps=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C404360FmZ(String tag, Map map, long j, int i) {
        map = (i & 2) != 0 ? null : map;
        j = (i & 4) != 0 ? System.currentTimeMillis() : j;
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        this.LIZIZ = map;
        this.LIZJ = j;
    }
}
