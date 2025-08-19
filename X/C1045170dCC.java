package X;

import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree.CommentVTree;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1045170dCC implements InterfaceC1045580dCr {
    public final InterfaceC1045490dCi<CommentChangeEvent> LIZ;

    @Override // X.InterfaceC1045570dCq
    public final void LIZ() {
    }

    public C1045170dCC(InterfaceC1045490dCi<CommentChangeEvent> eventEmitterAdapter) {
        Intrinsics.checkNotNullParameter(eventEmitterAdapter, "eventEmitterAdapter");
        this.LIZ = eventEmitterAdapter;
    }

    @Override // X.InterfaceC1045570dCq
    public final void LIZJ(C08TW event, CommentVTree vTree) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vTree, "vTree");
        LIZIZ(event, vTree);
    }

    @Override // X.InterfaceC1045580dCr
    public void LIZIZ(C08TW event, CommentVTree vTree) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vTree, "vTree");
        List listLJFF = null;
        if (event instanceof C1045270dCM) {
            vTree.LJI();
            C1045270dCM c1045270dCM = (C1045270dCM) event;
            List<Comment> list = c1045270dCM.LIZJ;
            if (list != null) {
                listLJFF = vTree.LIZLLL(list);
            }
            InterfaceC1045490dCi<CommentChangeEvent> interfaceC1045490dCi = this.LIZ;
            CommentItemList commentItemList = c1045270dCM.LIZIZ;
            List<Comment> list2 = c1045270dCM.LIZJ;
            boolean z = c1045270dCM.LJ;
            Intrinsics.checkNotNullParameter(commentItemList, "commentItemList");
            interfaceC1045490dCi.LIZ(new C1045270dCM(commentItemList, list2, (List<C1045200dCF>) listLJFF, z));
            return;
        }
        if (event instanceof C471430ITy) {
            if (!((C471430ITy) event).LIZJ) {
                vTree.LJI();
            }
            this.LIZ.LIZ(event);
            return;
        }
        if (event instanceof C1045300dCP) {
            C1045300dCP c1045300dCP = (C1045300dCP) event;
            List<? extends Comment> list3 = c1045300dCP.LIZIZ.items;
            if (list3 != null) {
                listLJFF = vTree.LIZLLL(list3);
            }
            InterfaceC1045490dCi<CommentChangeEvent> interfaceC1045490dCi2 = this.LIZ;
            CommentItemList commentItemList2 = c1045300dCP.LIZIZ;
            Intrinsics.checkNotNullParameter(commentItemList2, "commentItemList");
            interfaceC1045490dCi2.LIZ(new C1045300dCP(commentItemList2, listLJFF));
            return;
        }
        if (event instanceof C471420ITx) {
            this.LIZ.LIZ(event);
            return;
        }
        if (event instanceof C1045230dCI) {
            C1045230dCI c1045230dCI = (C1045230dCI) event;
            String str = c1045230dCI.LIZIZ;
            List<Comment> list4 = c1045230dCI.LIZLLL;
            if (list4 != null) {
                listLJFF = vTree.LJFF(str, list4);
            }
            InterfaceC1045490dCi<CommentChangeEvent> interfaceC1045490dCi3 = this.LIZ;
            C1045200dCF c1045200dCF = (C1045200dCF) ((LinkedHashMap) vTree.LIZJ).get(str);
            String parentCommentCid = c1045230dCI.LIZIZ;
            CommentItemList commentItemList3 = c1045230dCI.LIZJ;
            String str2 = c1045230dCI.LJFF;
            String str3 = c1045230dCI.LJI;
            Intrinsics.checkNotNullParameter(parentCommentCid, "parentCommentCid");
            Intrinsics.checkNotNullParameter(commentItemList3, "commentItemList");
            interfaceC1045490dCi3.LIZ(new C1045230dCI(parentCommentCid, commentItemList3, listLJFF, c1045200dCF, str2, str3));
            return;
        }
        if (!(event instanceof C1045240dCJ)) {
            return;
        }
        C1045240dCJ c1045240dCJ = (C1045240dCJ) event;
        String str4 = c1045240dCJ.LIZIZ;
        List<Comment> list5 = c1045240dCJ.LIZLLL;
        if (list5 != null) {
            listLJFF = vTree.LJFF(str4, list5);
        }
        InterfaceC1045490dCi<CommentChangeEvent> interfaceC1045490dCi4 = this.LIZ;
        C1045200dCF c1045200dCF2 = (C1045200dCF) ((LinkedHashMap) vTree.LIZJ).get(str4);
        String parentCommentCid2 = c1045240dCJ.LIZIZ;
        CommentItemList commentItemList4 = c1045240dCJ.LIZJ;
        String str5 = c1045240dCJ.LJFF;
        String str6 = c1045240dCJ.LJI;
        Intrinsics.checkNotNullParameter(parentCommentCid2, "parentCommentCid");
        Intrinsics.checkNotNullParameter(commentItemList4, "commentItemList");
        interfaceC1045490dCi4.LIZ(new C1045240dCJ(parentCommentCid2, commentItemList4, listLJFF, c1045200dCF2, str5, str6));
    }
}
