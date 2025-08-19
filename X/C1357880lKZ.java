package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lKZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357880lKZ {
    public final Integer LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public C1357880lKZ() {
        this(0L, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1357880lKZ)) {
            return false;
        }
        C1357880lKZ c1357880lKZ = (C1357880lKZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1357880lKZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1357880lKZ.LIZIZ) && this.LIZJ == c1357880lKZ.LIZJ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerDownloadInfo(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(", totalSize=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1357880lKZ(long j, int i) {
        this((i & 4) != 0 ? 0L : j, null, null);
    }

    public C1357880lKZ(long j, Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = j;
    }
}
