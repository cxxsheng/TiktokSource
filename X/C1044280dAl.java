package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044280dAl {
    public final C1043750d9u LIZ;
    public final Fragment LIZIZ;
    public final VideoCommentPageParam LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1044280dAl)) {
            return false;
        }
        C1044280dAl c1044280dAl = (C1044280dAl) obj;
        return Intrinsics.areEqual(this.LIZ, c1044280dAl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1044280dAl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1044280dAl.LIZJ);
    }

    public final int hashCode() {
        C1043750d9u c1043750d9u = this.LIZ;
        int iHashCode = (c1043750d9u == null ? 0 : c1043750d9u.hashCode()) * 31;
        Fragment fragment = this.LIZIZ;
        int iHashCode2 = (iHashCode + (fragment == null ? 0 : fragment.hashCode())) * 31;
        VideoCommentPageParam videoCommentPageParam = this.LIZJ;
        return iHashCode2 + (videoCommentPageParam != null ? videoCommentPageParam.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishTipsViewHolderParams(commentListVM=");
        sb.append(this.LIZ);
        sb.append(", fragment=");
        sb.append(this.LIZIZ);
        sb.append(", pageParam=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1044280dAl(C1043750d9u c1043750d9u, Fragment fragment, VideoCommentPageParam videoCommentPageParam) {
        this.LIZ = c1043750d9u;
        this.LIZIZ = fragment;
        this.LIZJ = videoCommentPageParam;
    }
}
