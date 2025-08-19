package X;

import com.bytedance.android.gamecp.business.comment.data.CommentDetail;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2125908Ek {

    @SerializedName("total")
    public final Long LIZ;

    @SerializedName("evaluation_entrance")
    public final Boolean LIZIZ;

    @SerializedName("evaluation_info")
    public final List<CommentDetail> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2125908Ek)) {
            return false;
        }
        C2125908Ek c2125908Ek = (C2125908Ek) obj;
        return Intrinsics.areEqual(this.LIZ, c2125908Ek.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2125908Ek.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2125908Ek.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<CommentDetail> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameCommentData(totalNum=");
        sb.append(this.LIZ);
        sb.append(", evaluationEntrance=");
        sb.append(this.LIZIZ);
        sb.append(", commentDetail=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<CommentDetail> LIZ() {
        return this.LIZJ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public C2125908Ek() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2125908Ek(Long l, Boolean bool, List<? extends CommentDetail> list) {
        this.LIZ = l;
        this.LIZIZ = bool;
        this.LIZJ = list;
    }
}
