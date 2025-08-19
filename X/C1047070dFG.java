package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dFG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047070dFG {
    public final String LIZ;
    public final CommentRoot<?> LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final Boolean LJFF;
    public final Integer LJI;
    public final Boolean LJII;
    public final Boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1047070dFG)) {
            return false;
        }
        C1047070dFG c1047070dFG = (C1047070dFG) obj;
        return Intrinsics.areEqual(this.LIZ, c1047070dFG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1047070dFG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1047070dFG.LIZJ) && this.LIZLLL == c1047070dFG.LIZLLL && this.LJ == c1047070dFG.LJ && Intrinsics.areEqual(this.LJFF, c1047070dFG.LJFF) && Intrinsics.areEqual(this.LJI, c1047070dFG.LJI) && Intrinsics.areEqual(this.LJII, c1047070dFG.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1047070dFG.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        CommentRoot<?> commentRoot = this.LIZIZ;
        int iHashCode2 = (iHashCode + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j = this.LIZLLL;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Boolean bool = this.LJFF;
        int iHashCode4 = (i2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.LJII;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJIIIIZZ;
        return iHashCode6 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentCountMobParam(type=");
        sb.append(this.LIZ);
        sb.append(", commentRoot=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", countExpect=");
        sb.append(this.LIZLLL);
        sb.append(", countReal=");
        sb.append(this.LJ);
        sb.append(", isFixTotal=");
        sb.append(this.LJFF);
        sb.append(", firstLevelCommentCount=");
        sb.append(this.LJI);
        sb.append(", hasFoldComment=");
        sb.append(this.LJII);
        sb.append(", isFullpage=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1047070dFG(String str, CommentRoot commentRoot, String str2, long j, long j2, Boolean bool) {
        this(str, commentRoot, str2, j, j2, bool, null, null, null);
    }

    public C1047070dFG(String type, CommentRoot<?> commentRoot, String str, long j, long j2, Boolean bool, Integer num, Boolean bool2, Boolean bool3) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = commentRoot;
        this.LIZJ = str;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = bool;
        this.LJI = num;
        this.LJII = bool2;
        this.LJIIIIZZ = bool3;
    }
}
