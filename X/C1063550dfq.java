package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dfq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063550dfq {
    public final String LIZ;
    public final CommentRoot<?> LIZIZ;
    public final Comment LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Long LJFF;
    public final Float LJI;
    public final Boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1063550dfq)) {
            return false;
        }
        C1063550dfq c1063550dfq = (C1063550dfq) obj;
        return Intrinsics.areEqual(this.LIZ, c1063550dfq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1063550dfq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1063550dfq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1063550dfq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1063550dfq.LJ) && Intrinsics.areEqual(this.LJFF, c1063550dfq.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c1063550dfq.LJI) && Intrinsics.areEqual(this.LJII, c1063550dfq.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CommentRoot<?> commentRoot = this.LIZIZ;
        int iHashCode2 = (iHashCode + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        Comment comment = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (comment == null ? 0 : comment.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        Float f = this.LJI;
        int iHashCode7 = (iHashCode6 + (f == null ? 0 : f.hashCode())) * 31;
        Boolean bool = this.LJII;
        return iHashCode7 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentAudioMobParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", group=");
        sb.append(this.LIZIZ);
        sb.append(", comment=");
        sb.append(this.LIZJ);
        sb.append(", buttonType=");
        sb.append(this.LIZLLL);
        sb.append(", bubbleType=");
        sb.append(this.LJ);
        sb.append(", audioDuration=");
        sb.append(this.LJFF);
        sb.append(", audioVolume=");
        sb.append(this.LJI);
        sb.append(", isResume=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1063550dfq(String str, CommentRoot<?> commentRoot, Comment comment, String str2, String str3, Long l, Float f, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = commentRoot;
        this.LIZJ = comment;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = l;
        this.LJI = f;
        this.LJII = bool;
    }

    public /* synthetic */ C1063550dfq(String str, CommentRoot commentRoot, Comment comment, String str2, String str3, Long l, Float f, Boolean bool, int i) {
        this(str, commentRoot, comment, str2, str3, l, (i & 64) != 0 ? null : f, (i & 128) == 0 ? bool : null);
    }
}
