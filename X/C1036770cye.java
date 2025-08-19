package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036770cye {
    public final String LIZ = "comment_board";
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final boolean LJFF;
    public final CommentListScene LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1036770cye)) {
            return false;
        }
        C1036770cye c1036770cye = (C1036770cye) obj;
        return Intrinsics.areEqual(this.LIZ, c1036770cye.LIZ) && this.LIZIZ == c1036770cye.LIZIZ && this.LIZJ == c1036770cye.LIZJ && this.LIZLLL == c1036770cye.LIZLLL && this.LJ == c1036770cye.LJ && this.LJFF == c1036770cye.LJFF && this.LJI == c1036770cye.LJI;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJ;
        int i4 = (((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        CommentListScene commentListScene = this.LJI;
        return i4 + (commentListScene == null ? 0 : commentListScene.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentFeedPageReportParam(scene=");
        sb.append(this.LIZ);
        sb.append(", pageLoad=");
        sb.append(this.LIZIZ);
        sb.append(", finishShow=");
        sb.append(this.LIZJ);
        sb.append(", firstRenderCost=");
        sb.append(this.LIZLLL);
        sb.append(", firstRender=");
        sb.append(this.LJ);
        sb.append(", isLivePhoto=");
        sb.append(this.LJFF);
        sb.append(", commentBravoScene=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1036770cye(long j, long j2, long j3, long j4, boolean z, CommentListScene commentListScene) {
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = j4;
        this.LJFF = z;
        this.LJI = commentListScene;
    }
}
