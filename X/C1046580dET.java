package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dET, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046580dET {
    public final CommentRoot<?> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final Integer LJI;
    public final long LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1046580dET)) {
            return false;
        }
        C1046580dET c1046580dET = (C1046580dET) obj;
        return Intrinsics.areEqual(this.LIZ, c1046580dET.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1046580dET.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1046580dET.LIZJ) && this.LIZLLL == c1046580dET.LIZLLL && this.LJ == c1046580dET.LJ && Intrinsics.areEqual(this.LJFF, c1046580dET.LJFF) && Intrinsics.areEqual(this.LJI, c1046580dET.LJI) && this.LJII == c1046580dET.LJII;
    }

    public final int hashCode() {
        CommentRoot<?> commentRoot = this.LIZ;
        int iHashCode = (commentRoot == null ? 0 : commentRoot.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int iHashCode3 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJFF.hashCode()) * 31;
        Integer num = this.LJI;
        int iHashCode4 = num != null ? num.hashCode() : 0;
        long j3 = this.LJII;
        return ((iHashCode3 + iHashCode4) * 31) + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestCommentListMobParams(group=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", requestType=");
        sb.append(this.LIZJ);
        sb.append(", totalCount=");
        sb.append(this.LIZLLL);
        sb.append(", requestCount=");
        sb.append(this.LJ);
        sb.append(", result=");
        sb.append(this.LJFF);
        sb.append(", errorCode=");
        sb.append(this.LJI);
        sb.append(", duration=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1046580dET(CommentRoot<?> commentRoot, String str, String requestType, long j, long j2, String result, Integer num, long j3) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = commentRoot;
        this.LIZIZ = str;
        this.LIZJ = requestType;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = result;
        this.LJI = num;
        this.LJII = j3;
    }
}
