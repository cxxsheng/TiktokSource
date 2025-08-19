package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTR, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTR {
    public final int LIZ = 0;
    public final Aweme LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTR)) {
            return false;
        }
        C0UTR c0utr = (C0UTR) obj;
        return this.LIZ == c0utr.LIZ && Intrinsics.areEqual(this.LIZIZ, c0utr.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Aweme aweme = this.LIZIZ;
        return i + (aweme == null ? 0 : aweme.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageChangeToCallIconAnimation(eventType=");
        sb.append(this.LIZ);
        sb.append(", mAweme=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UTR(Aweme aweme) {
        this.LIZIZ = aweme;
    }
}
