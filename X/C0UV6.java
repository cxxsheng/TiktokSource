package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UV6, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UV6 {
    public final int LIZ;
    public final Aweme LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UV6)) {
            return false;
        }
        C0UV6 c0uv6 = (C0UV6) obj;
        return this.LIZ == c0uv6.LIZ && Intrinsics.areEqual(this.LIZIZ, c0uv6.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Aweme aweme = this.LIZIZ;
        return i + (aweme == null ? 0 : aweme.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestInsertAdResult(errorCode=");
        sb.append(this.LIZ);
        sb.append(", adAweme=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UV6(int i, Aweme aweme) {
        this.LIZ = i;
        this.LIZIZ = aweme;
    }
}
