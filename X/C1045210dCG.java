package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.model.CmtManagerListResp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045210dCG extends AbstractC1045550dCo {
    public final List<Comment> LIZIZ;
    public final CommentChangeEvent.DataFetchType LIZJ;
    public final int LIZLLL;
    public final List<C1045200dCF> LJ;
    public final CmtManagerListResp LJFF;
    public final CommentItemList LJI;
    public final InterfaceC1045700dD3 LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045210dCG)) {
            return false;
        }
        C1045210dCG c1045210dCG = (C1045210dCG) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1045210dCG.LIZIZ) && this.LIZJ == c1045210dCG.LIZJ && this.LIZLLL == c1045210dCG.LIZLLL && Intrinsics.areEqual(this.LJ, c1045210dCG.LJ) && Intrinsics.areEqual(this.LJFF, c1045210dCG.LJFF) && Intrinsics.areEqual(this.LJI, c1045210dCG.LJI) && Intrinsics.areEqual(this.LJII, c1045210dCG.LJII);
    }

    public final int hashCode() {
        List<Comment> list = this.LIZIZ;
        int iHashCode = (((((list == null ? 0 : list.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        List<C1045200dCF> list2 = this.LJ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        CmtManagerListResp cmtManagerListResp = this.LJFF;
        int iHashCode3 = (iHashCode2 + (cmtManagerListResp == null ? 0 : cmtManagerListResp.hashCode())) * 31;
        CommentItemList commentItemList = this.LJI;
        int iHashCode4 = (iHashCode3 + (commentItemList == null ? 0 : commentItemList.hashCode())) * 31;
        InterfaceC1045700dD3 interfaceC1045700dD3 = this.LJII;
        return iHashCode4 + (interfaceC1045700dD3 != null ? interfaceC1045700dD3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddFetchCmtManagerData(commentList=");
        sb.append(this.LIZIZ);
        sb.append(", dataFetchType=");
        sb.append(this.LIZJ);
        sb.append(", commentType=");
        sb.append(this.LIZLLL);
        sb.append(", commentTreeNodes=");
        sb.append(this.LJ);
        sb.append(", cmtManagerListResp=");
        sb.append(this.LJFF);
        sb.append(", commentItemList=");
        sb.append(this.LJI);
        sb.append(", cmtFetchData=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1045210dCG(List list, CommentChangeEvent.DataFetchType dataFetchType, int i, CmtManagerListResp cmtManagerListResp, InterfaceC1045700dD3 interfaceC1045700dD3, int i2) {
        this(list, (i2 & 2) != 0 ? CommentChangeEvent.DataFetchType.REFRESH : dataFetchType, (i2 & 4) != 0 ? -1 : i, null, (i2 & 16) != 0 ? null : cmtManagerListResp, null, (i2 & 64) != 0 ? null : interfaceC1045700dD3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1045210dCG(List<? extends Comment> list, CommentChangeEvent.DataFetchType dataFetchType, int i, List<C1045200dCF> list2, CmtManagerListResp cmtManagerListResp, CommentItemList commentItemList, InterfaceC1045700dD3 interfaceC1045700dD3) {
        Intrinsics.checkNotNullParameter(dataFetchType, "dataFetchType");
        this.LIZIZ = list;
        this.LIZJ = dataFetchType;
        this.LIZLLL = i;
        this.LJ = list2;
        this.LJFF = cmtManagerListResp;
        this.LJI = commentItemList;
        this.LJII = interfaceC1045700dD3;
    }
}
