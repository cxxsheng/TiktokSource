package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039010d2G extends AbstractC1039040d2J {
    public final VideoCommentPageParam LIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1039010d2G) && Intrinsics.areEqual(this.LIZ, ((C1039010d2G) obj).LIZ);
    }

    public final int hashCode() {
        VideoCommentPageParam videoCommentPageParam = this.LIZ;
        if (videoCommentPageParam == null) {
            return 0;
        }
        return videoCommentPageParam.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowKeyBoardByCmtCount(params=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
