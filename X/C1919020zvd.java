package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919020zvd {
    public final Long LIZ;
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919020zvd)) {
            return false;
        }
        C1919020zvd c1919020zvd = (C1919020zvd) obj;
        return Intrinsics.areEqual(this.LIZ, c1919020zvd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919020zvd.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogDownloadCollectMusicParams(collectMusicNum=");
        sb.append(this.LIZ);
        sb.append(", lunaMusicNum=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1919020zvd() {
        this(null, null);
    }

    public C1919020zvd(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
