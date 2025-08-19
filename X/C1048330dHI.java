package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dHI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048330dHI implements InterfaceC374110Ees {
    public final boolean LIZ;
    public final VideoCommentPageParam LIZIZ;
    public final C1063160dfD<Integer> LIZJ;
    public final C1063160dfD<C1056820dUz> LIZLLL;
    public final AbstractC1058070dX0 LJ;

    public C1048330dHI() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1048330dHI)) {
            return false;
        }
        C1048330dHI c1048330dHI = (C1048330dHI) obj;
        return this.LIZ == c1048330dHI.LIZ && Intrinsics.areEqual(this.LIZIZ, c1048330dHI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1048330dHI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1048330dHI.LIZLLL) && Intrinsics.areEqual(this.LJ, c1048330dHI.LJ);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        C1063160dfD<Integer> c1063160dfD = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1063160dfD == null ? 0 : c1063160dfD.hashCode())) * 31;
        C1063160dfD<C1056820dUz> c1063160dfD2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c1063160dfD2 == null ? 0 : c1063160dfD2.hashCode())) * 31;
        AbstractC1058070dX0 abstractC1058070dX0 = this.LJ;
        return iHashCode3 + (abstractC1058070dX0 != null ? abstractC1058070dX0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentManagerEntranceState(isDifferentAweme=");
        sb.append(this.LIZ);
        sb.append(", pageParam=");
        sb.append(this.LIZIZ);
        sb.append(", hideAnimateState=");
        sb.append(this.LIZJ);
        sb.append(", displayTitleChange=");
        sb.append(this.LIZLLL);
        sb.append(", lifeCycleEvent=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1048330dHI(VideoCommentPageParam pageParam) {
        Intrinsics.checkNotNullParameter(pageParam, "pageParam");
        this.LIZ = true;
        this.LIZIZ = pageParam;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }
}
