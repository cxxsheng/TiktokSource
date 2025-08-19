package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02u4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C777702u4 {
    public final Aweme LIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C777702u4) && Intrinsics.areEqual(this.LIZ, ((C777702u4) obj).LIZ);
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
        sb.append("SearchAiOriginalCommentCardModel(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
