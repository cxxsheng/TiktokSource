package X;

import com.bytedance.android.shopping.anchorv3.detail.widget.VideoHolder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319420CXh {
    public final String LIZ;
    public final VideoHolder LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319420CXh)) {
            return false;
        }
        C319420CXh c319420CXh = (C319420CXh) obj;
        return Intrinsics.areEqual(this.LIZ, c319420CXh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319420CXh.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        VideoHolder videoHolder = this.LIZIZ;
        return iHashCode + (videoHolder != null ? videoHolder.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaMeta(identifier=");
        sb.append(this.LIZ);
        sb.append(", holder=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319420CXh() {
        this(null, null);
    }

    public C319420CXh(String str, VideoHolder videoHolder) {
        this.LIZ = str;
        this.LIZIZ = videoHolder;
    }
}
