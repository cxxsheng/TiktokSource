package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cqw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031990cqw {
    public final CommentRoot<?> LIZ;
    public final String LIZIZ;
    public final CommonAnchorStruct LIZJ;
    public final String LIZLLL = "click_comment";
    public final Map<String, String> LJ;
    public final Map<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1031990cqw)) {
            return false;
        }
        C1031990cqw c1031990cqw = (C1031990cqw) obj;
        return Intrinsics.areEqual(this.LIZ, c1031990cqw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1031990cqw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1031990cqw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1031990cqw.LIZLLL) && Intrinsics.areEqual(this.LJ, c1031990cqw.LJ) && Intrinsics.areEqual(this.LJFF, c1031990cqw.LJFF);
    }

    public final int hashCode() {
        CommentRoot<?> commentRoot = this.LIZ;
        int iHashCode = (commentRoot == null ? 0 : commentRoot.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CommonAnchorStruct commonAnchorStruct = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (commonAnchorStruct == null ? 0 : commonAnchorStruct.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LJ;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LJFF;
        return iHashCode5 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentAnchorMobParams(commentRoot=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", anchorInfo=");
        sb.append(this.LIZJ);
        sb.append(", enterMethod=");
        sb.append(this.LIZLLL);
        sb.append(", traceInfoExtra=");
        sb.append(this.LJ);
        sb.append(", businessMobExtra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1031990cqw(CommentRoot commentRoot, String str, CommonAnchorStruct commonAnchorStruct, Map map, Map map2) {
        this.LIZ = commentRoot;
        this.LIZIZ = str;
        this.LIZJ = commonAnchorStruct;
        this.LJ = map;
        this.LJFF = map2;
    }
}
