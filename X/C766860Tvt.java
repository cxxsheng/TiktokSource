package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tvt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766860Tvt {
    public final Bitmap LIZ;
    public final Pair<Integer, Integer> LIZIZ;
    public final long LIZJ;

    public C766860Tvt() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C766860Tvt)) {
            return false;
        }
        C766860Tvt c766860Tvt = (C766860Tvt) obj;
        return Intrinsics.areEqual(this.LIZ, c766860Tvt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c766860Tvt.LIZIZ) && this.LIZJ == c766860Tvt.LIZJ;
    }

    public final int hashCode() {
        Bitmap bitmap = this.LIZ;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Pair<Integer, Integer> pair = this.LIZIZ;
        int iHashCode2 = (iHashCode + (pair != null ? pair.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewCacheInfo(nlePreviewBitmap=");
        sb.append(this.LIZ);
        sb.append(", cacheSize=");
        sb.append(this.LIZIZ);
        sb.append(", ptsMS=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C766860Tvt(int i) {
        this(null, null, 0L);
    }

    public C766860Tvt(Bitmap bitmap, Pair<Integer, Integer> pair, long j) {
        this.LIZ = bitmap;
        this.LIZIZ = pair;
        this.LIZJ = j;
    }
}
