package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.CommentZeroPanelInfo;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d96, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043250d96 {
    public final String LIZ;
    public final String LIZIZ;
    public final CommentZeroPanelInfo LIZJ;
    public final Integer LIZLLL;
    public final int LJ;
    public final CommentRoot<?> LJFF;
    public final String LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1043250d96)) {
            return false;
        }
        C1043250d96 c1043250d96 = (C1043250d96) obj;
        return Intrinsics.areEqual(this.LIZ, c1043250d96.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1043250d96.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1043250d96.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1043250d96.LIZLLL) && this.LJ == c1043250d96.LJ && Intrinsics.areEqual(this.LJFF, c1043250d96.LJFF) && Intrinsics.areEqual(this.LJI, c1043250d96.LJI) && Intrinsics.areEqual(this.LJII, c1043250d96.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        CommentZeroPanelInfo commentZeroPanelInfo = this.LIZJ;
        int iHashCode2 = (iHashCode + (commentZeroPanelInfo == null ? 0 : commentZeroPanelInfo.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.LJ) * 31;
        CommentRoot<?> commentRoot = this.LJFF;
        int iHashCode4 = (iHashCode3 + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        String str = this.LJI;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJII;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentGuideMobParam(actionType=");
        sb.append(this.LIZ);
        sb.append(", buttonType=");
        sb.append(this.LIZIZ);
        sb.append(", zeroPanelInfo=");
        sb.append(this.LIZJ);
        sb.append(", firstCommentCount=");
        sb.append(this.LIZLLL);
        sb.append(", guideType=");
        sb.append(this.LJ);
        sb.append(", commentRoot=");
        sb.append(this.LJFF);
        sb.append(", enterFrom=");
        sb.append(this.LJI);
        sb.append(", prompt=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1043250d96(String actionType, String buttonType, CommentZeroPanelInfo commentZeroPanelInfo, Integer num, int i, CommentRoot<?> commentRoot, String str, String str2) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.LIZ = actionType;
        this.LIZIZ = buttonType;
        this.LIZJ = commentZeroPanelInfo;
        this.LIZLLL = num;
        this.LJ = i;
        this.LJFF = commentRoot;
        this.LJI = str;
        this.LJII = str2;
    }
}
