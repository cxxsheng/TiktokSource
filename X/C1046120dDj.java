package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dDj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046120dDj {
    public final CommentItemList LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1046120dDj)) {
            return false;
        }
        C1046120dDj c1046120dDj = (C1046120dDj) obj;
        return Intrinsics.areEqual(this.LIZ, c1046120dDj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1046120dDj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1046120dDj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1046120dDj.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentReplyPreloadParams(data=");
        sb.append(this.LIZ);
        sb.append(", parentCid=");
        sb.append(this.LIZIZ);
        sb.append(", parentSortTag=");
        sb.append(this.LIZJ);
        sb.append(", parentCommentText=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1046120dDj(CommentItemList data, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
