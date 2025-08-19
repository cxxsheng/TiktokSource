package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062870dek {
    public final CommentRoot<?> LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Integer LJII;
    public final long LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1062870dek)) {
            return false;
        }
        C1062870dek c1062870dek = (C1062870dek) obj;
        return Intrinsics.areEqual(this.LIZ, c1062870dek.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1062870dek.LIZIZ) && this.LIZJ == c1062870dek.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1062870dek.LIZLLL) && Intrinsics.areEqual(this.LJ, c1062870dek.LJ) && Intrinsics.areEqual(this.LJFF, c1062870dek.LJFF) && Intrinsics.areEqual(this.LJI, c1062870dek.LJI) && Intrinsics.areEqual(this.LJII, c1062870dek.LJII) && this.LJIIIIZZ == c1062870dek.LJIIIIZZ;
    }

    public final int hashCode() {
        CommentRoot<?> commentRoot = this.LIZ;
        int iHashCode = (commentRoot == null ? 0 : commentRoot.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        Integer num = this.LJII;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        long j = this.LJIIIIZZ;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtListMonitorMobParams(group=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", isLoadMore=");
        sb.append(this.LIZJ);
        sb.append(", publishScene=");
        sb.append(this.LIZLLL);
        sb.append(", strategy=");
        sb.append(this.LJ);
        sb.append(", action=");
        sb.append(this.LJFF);
        sb.append(", result=");
        sb.append(this.LJI);
        sb.append(", errorStatus=");
        sb.append(this.LJII);
        sb.append(", duration=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1062870dek(CommentRoot<?> commentRoot, String str, boolean z, String publishScene, String strategy, String action, String result, Integer num, long j) {
        Intrinsics.checkNotNullParameter(publishScene, "publishScene");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = commentRoot;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = publishScene;
        this.LJ = strategy;
        this.LJFF = action;
        this.LJI = result;
        this.LJII = num;
        this.LJIIIIZZ = j;
    }
}
