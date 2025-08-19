package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0czf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037400czf implements InterfaceC374110Ees {
    public final C1063160dfD<VideoCommentPageParam> LIZ;
    public final AbstractC1058070dX0 LIZIZ;

    public C1037400czf() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1037400czf)) {
            return false;
        }
        C1037400czf c1037400czf = (C1037400czf) obj;
        return Intrinsics.areEqual(this.LIZ, c1037400czf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1037400czf.LIZIZ);
    }

    public final int hashCode() {
        C1063160dfD<VideoCommentPageParam> c1063160dfD = this.LIZ;
        int iHashCode = (c1063160dfD == null ? 0 : c1063160dfD.hashCode()) * 31;
        AbstractC1058070dX0 abstractC1058070dX0 = this.LIZIZ;
        return iHashCode + (abstractC1058070dX0 != null ? abstractC1058070dX0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentMannorAdContainerState(pageParam=");
        sb.append(this.LIZ);
        sb.append(", lifeCycleEvent=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1037400czf(C1063160dfD c1063160dfD) {
        this.LIZ = c1063160dfD;
        this.LIZIZ = null;
    }
}
