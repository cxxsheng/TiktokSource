package X;

import com.bytedance.android.livesdkapi.feed.SOURCE;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0AqL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279300AqL {
    public final SOURCE LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C279300AqL)) {
            return false;
        }
        C279300AqL c279300AqL = (C279300AqL) obj;
        return this.LIZ == c279300AqL.LIZ && this.LIZIZ == c279300AqL.LIZIZ;
    }

    public final int hashCode() {
        SOURCE source = this.LIZ;
        return ((source == null ? 0 : source.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadMoreRetryConfig(source=");
        sb.append(this.LIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C279300AqL() {
        this(null, 0);
    }

    public C279300AqL(SOURCE source, int i) {
        this.LIZ = source;
        this.LIZIZ = i;
    }
}
