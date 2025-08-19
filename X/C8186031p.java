package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.031p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8186031p {
    public Aweme LIZ;

    public C8186031p() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8186031p) && Intrinsics.areEqual(this.LIZ, ((C8186031p) obj).LIZ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        if (aweme == null) {
            return 0;
        }
        return aweme.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiOriginalDoubleTapLikeModuleConfig(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C8186031p(int i) {
        this.LIZ = null;
    }
}
