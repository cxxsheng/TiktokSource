package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dHR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048420dHR implements InterfaceC374110Ees {
    public final boolean LIZ;
    public final VideoCommentPageParam LIZIZ;
    public final C1063160dfD<Boolean> LIZJ;
    public final C1063160dfD<Boolean> LIZLLL;

    public C1048420dHR() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1048420dHR)) {
            return false;
        }
        C1048420dHR c1048420dHR = (C1048420dHR) obj;
        return this.LIZ == c1048420dHR.LIZ && Intrinsics.areEqual(this.LIZIZ, c1048420dHR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1048420dHR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1048420dHR.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        C1063160dfD<Boolean> c1063160dfD = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1063160dfD == null ? 0 : c1063160dfD.hashCode())) * 31;
        C1063160dfD<Boolean> c1063160dfD2 = this.LIZLLL;
        return iHashCode2 + (c1063160dfD2 != null ? c1063160dfD2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPageHeaderState(isDifferentAweme=");
        sb.append(this.LIZ);
        sb.append(", pageParam=");
        sb.append(this.LIZIZ);
        sb.append(", enterFullScreen=");
        sb.append(this.LIZJ);
        sb.append(", exitPanelFullScreen=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1048420dHR(VideoCommentPageParam pageParam) {
        Intrinsics.checkNotNullParameter(pageParam, "pageParam");
        this.LIZ = true;
        this.LIZIZ = pageParam;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
