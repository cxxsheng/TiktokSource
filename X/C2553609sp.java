package X;

import com.bytedance.android.gamecp.business.comment.data.CommentEntranceInfo;
import com.bytedance.android.gamecp.business.comment.data.CommentGradeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2553609sp {

    @SerializedName("comment_entrance")
    public CommentEntranceInfo LIZ;

    @SerializedName("grade_info")
    public CommentGradeInfo LIZIZ;

    @SerializedName("game_info")
    public C2542209qz LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2553609sp)) {
            return false;
        }
        C2553609sp c2553609sp = (C2553609sp) obj;
        return Intrinsics.areEqual(this.LIZ, c2553609sp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2553609sp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2553609sp.LIZJ);
    }

    public final int hashCode() {
        CommentEntranceInfo commentEntranceInfo = this.LIZ;
        int iHashCode = (commentEntranceInfo == null ? 0 : commentEntranceInfo.hashCode()) * 31;
        CommentGradeInfo commentGradeInfo = this.LIZIZ;
        int iHashCode2 = (iHashCode + (commentGradeInfo == null ? 0 : commentGradeInfo.hashCode())) * 31;
        C2542209qz c2542209qz = this.LIZJ;
        return iHashCode2 + (c2542209qz != null ? c2542209qz.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameCommentEntryData(commentEntrance=");
        sb.append(this.LIZ);
        sb.append(", gradeInfo=");
        sb.append(this.LIZIZ);
        sb.append(", gameInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2553609sp() {
        this(null, null, null);
    }

    public C2553609sp(CommentEntranceInfo commentEntranceInfo, CommentGradeInfo commentGradeInfo, C2542209qz c2542209qz) {
        this.LIZ = commentEntranceInfo;
        this.LIZIZ = commentGradeInfo;
        this.LIZJ = c2542209qz;
    }
}
