package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.util.CommentUserCallbackType;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047890dGa {
    public final String LIZ;
    public final FollowStatus LIZIZ;
    public final C19312810aJ LIZJ;
    public final C1050920dLT LIZLLL;
    public final C10W7 LJ;
    public UrlModel LJFF;
    public CommentUserCallbackType LJI;
    public String LJII;

    public C1047890dGa() {
        this(null, null, null, null, null, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1047890dGa)) {
            return false;
        }
        C1047890dGa c1047890dGa = (C1047890dGa) obj;
        return Intrinsics.areEqual(this.LIZ, c1047890dGa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1047890dGa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1047890dGa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1047890dGa.LIZLLL) && Intrinsics.areEqual(this.LJ, c1047890dGa.LJ) && Intrinsics.areEqual(this.LJFF, c1047890dGa.LJFF) && this.LJI == c1047890dGa.LJI && Intrinsics.areEqual(this.LJII, c1047890dGa.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        FollowStatus followStatus = this.LIZIZ;
        int iHashCode2 = (iHashCode + (followStatus == null ? 0 : followStatus.hashCode())) * 31;
        C19312810aJ c19312810aJ = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c19312810aJ == null ? 0 : c19312810aJ.hashCode())) * 31;
        C1050920dLT c1050920dLT = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1050920dLT == null ? 0 : c1050920dLT.hashCode())) * 31;
        C10W7 c10w7 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c10w7 == null ? 0 : c10w7.hashCode())) * 31;
        UrlModel urlModel = this.LJFF;
        int iHashCode6 = (iHashCode5 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        CommentUserCallbackType commentUserCallbackType = this.LJI;
        int iHashCode7 = (iHashCode6 + (commentUserCallbackType == null ? 0 : commentUserCallbackType.hashCode())) * 31;
        String str2 = this.LJII;
        return iHashCode7 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserChangeInfo(uid=");
        sb.append(this.LIZ);
        sb.append(", followStatus=");
        sb.append(this.LIZIZ);
        sb.append(", followerStatusModel=");
        sb.append(this.LIZJ);
        sb.append(", blockModel=");
        sb.append(this.LIZLLL);
        sb.append(", remarkNameModel=");
        sb.append(this.LJ);
        sb.append(", avatarModel=");
        sb.append(this.LJFF);
        sb.append(", changType=");
        sb.append(this.LJI);
        sb.append(", nickName=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1047890dGa(String str, FollowStatus followStatus, C19312810aJ c19312810aJ, C1050920dLT c1050920dLT, C10W7 c10w7, CommentUserCallbackType commentUserCallbackType, int i) {
        str = (i & 1) != 0 ? null : str;
        followStatus = (i & 2) != 0 ? null : followStatus;
        c19312810aJ = (i & 4) != 0 ? null : c19312810aJ;
        c1050920dLT = (i & 8) != 0 ? null : c1050920dLT;
        c10w7 = (i & 16) != 0 ? null : c10w7;
        commentUserCallbackType = (i & 64) != 0 ? null : commentUserCallbackType;
        this.LIZ = str;
        this.LIZIZ = followStatus;
        this.LIZJ = c19312810aJ;
        this.LIZLLL = c1050920dLT;
        this.LJ = c10w7;
        this.LJFF = null;
        this.LJI = commentUserCallbackType;
        this.LJII = null;
    }
}
