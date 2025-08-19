package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.ICommentGroupData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dNH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052040dNH implements ICommentGroupData {
    public final Aweme LIZ;
    public final Comment LIZJ;
    public final String LIZIZ = "";
    public final boolean LIZLLL = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1052040dNH)) {
            return false;
        }
        C1052040dNH c1052040dNH = (C1052040dNH) obj;
        return Intrinsics.areEqual(this.LIZ, c1052040dNH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1052040dNH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1052040dNH.LIZJ) && this.LIZLLL == c1052040dNH.LIZLLL;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        Comment comment = this.LIZJ;
        return ((iHashCode + (comment != null ? comment.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotFlowGroupData(originAweme=");
        sb.append(this.LIZ);
        sb.append(", outAid=");
        sb.append(this.LIZIZ);
        sb.append(", comment=");
        sb.append(this.LIZJ);
        sb.append(", canShowVideo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.comment.root.ICommentGroupData
    public final String getGroupId() {
        String awemeId;
        Comment comment = this.LIZJ;
        if (comment == null || (awemeId = comment.getAwemeId()) == null) {
            return "";
        }
        return awemeId;
    }

    public C1052040dNH(Aweme aweme, Comment comment) {
        this.LIZ = aweme;
        this.LIZJ = comment;
    }
}
