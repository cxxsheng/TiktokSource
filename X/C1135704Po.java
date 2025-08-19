package X;

import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1135704Po {
    public final int LIZ;
    public final FeedExtra LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1135704Po)) {
            return false;
        }
        C1135704Po c1135704Po = (C1135704Po) obj;
        return this.LIZ == c1135704Po.LIZ && Intrinsics.areEqual(this.LIZIZ, c1135704Po.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        FeedExtra feedExtra = this.LIZIZ;
        return i + (feedExtra == null ? 0 : feedExtra.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendLoadRetryEvent(curIndex=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1135704Po() {
        this(0, null);
    }

    public C1135704Po(int i, FeedExtra feedExtra) {
        this.LIZ = i;
        this.LIZIZ = feedExtra;
    }
}
