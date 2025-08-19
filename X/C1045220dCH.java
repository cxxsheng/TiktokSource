package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.model.CmtManagerListResp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045220dCH extends AbstractC1045550dCo {
    public final String LIZIZ;
    public final List<Comment> LIZJ;
    public final CommentChangeEvent.DataFetchType LIZLLL;
    public final int LJ;
    public final List<C1045200dCF> LJFF;
    public final CmtManagerListResp LJI;
    public final CommentItemList LJII;
    public final InterfaceC1045700dD3 LJIIIIZZ;

    public C1045220dCH() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045220dCH)) {
            return false;
        }
        C1045220dCH c1045220dCH = (C1045220dCH) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1045220dCH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1045220dCH.LIZJ) && this.LIZLLL == c1045220dCH.LIZLLL && this.LJ == c1045220dCH.LJ && Intrinsics.areEqual(this.LJFF, c1045220dCH.LJFF) && Intrinsics.areEqual(this.LJI, c1045220dCH.LJI) && Intrinsics.areEqual(this.LJII, c1045220dCH.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1045220dCH.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZIZ.hashCode() * 31;
        List<Comment> list = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31;
        List<C1045200dCF> list2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        CmtManagerListResp cmtManagerListResp = this.LJI;
        int iHashCode4 = (iHashCode3 + (cmtManagerListResp == null ? 0 : cmtManagerListResp.hashCode())) * 31;
        CommentItemList commentItemList = this.LJII;
        int iHashCode5 = (iHashCode4 + (commentItemList == null ? 0 : commentItemList.hashCode())) * 31;
        InterfaceC1045700dD3 interfaceC1045700dD3 = this.LJIIIIZZ;
        return iHashCode5 + (interfaceC1045700dD3 != null ? interfaceC1045700dD3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddFetchCmtManagerDataReply(firstLevelCid=");
        sb.append(this.LIZIZ);
        sb.append(", commentList=");
        sb.append(this.LIZJ);
        sb.append(", dataFetchType=");
        sb.append(this.LIZLLL);
        sb.append(", commentType=");
        sb.append(this.LJ);
        sb.append(", commentTreeNodes=");
        sb.append(this.LJFF);
        sb.append(", cmtManagerListResp=");
        sb.append(this.LJI);
        sb.append(", commentItemList=");
        sb.append(this.LJII);
        sb.append(", cmtFetchData=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1045220dCH(String firstLevelCid, List list, CommentChangeEvent.DataFetchType dataFetchType, CommentItemList commentItemList) {
        Intrinsics.checkNotNullParameter(firstLevelCid, "firstLevelCid");
        Intrinsics.checkNotNullParameter(dataFetchType, "dataFetchType");
        this.LIZIZ = firstLevelCid;
        this.LIZJ = list;
        this.LIZLLL = dataFetchType;
        this.LJ = 229;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = commentItemList;
        this.LJIIIIZZ = null;
    }
}
