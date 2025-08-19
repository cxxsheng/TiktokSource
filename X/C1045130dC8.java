package X;

import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.NormalCommentItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dC8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045130dC8 implements InterfaceC1045600dCt {
    public final CommentListRecyclerViewModel LIZ;
    public final CommentListVMData LIZIZ;

    @Override // X.InterfaceC1045600dCt
    public final void LIZ(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1045210dCG) {
            C1045210dCG c1045210dCG = (C1045210dCG) event;
            List<C1045200dCF> list = c1045210dCG.LJ;
            if (list != null) {
                this.LIZIZ.LJI = null;
                this.LIZ.ll1(new ALambdaS247S0300000_24(this, (C1045130dC8) list, (List<C1045200dCF>) c1045210dCG, (C1045210dCG) 11));
                return;
            }
            return;
        }
        if (event instanceof C1045220dCH) {
            C1045220dCH c1045220dCH = (C1045220dCH) event;
            List<Comment> list2 = c1045220dCH.LIZJ;
            if (list2 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            this.LIZIZ.LJI = null;
            for (Comment comment : list2) {
                CommentItemViewState commentItemViewState = new CommentItemViewState(comment);
                arrayList.add(commentItemViewState);
                LIZIZ(commentItemViewState, comment, c1045220dCH.LJ, true);
            }
            this.LIZ.ll1(new ALambdaS497S0200000_24((List) arrayList, (List<ICommentItem>) c1045220dCH, (C1045220dCH) 34));
            return;
        }
        if (event instanceof C1045430dCc) {
            C1045430dCc c1045430dCc = (C1045430dCc) event;
            List<ICommentItem> list3 = this.LIZ.bl1().LIZ;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator<T> it = list3.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(C1043910dAA.LIZ((ICommentItem) it.next()), c1045430dCc.LIZIZ.getCid())) {
                        return;
                    }
                }
            }
            CommentItemViewState commentItemViewState2 = new CommentItemViewState(c1045430dCc.LIZIZ);
            commentItemViewState2.LJJJJIZL(228);
            this.LIZ.ll1(new ALambdaS908S0100000_24(commentItemViewState2, BuildConfig.VERSION_CODE));
            AbstractC1045160dCB abstractC1045160dCB = this.LIZ.h;
            C1045430dCc c1045430dCc2 = new C1045430dCc(c1045430dCc.LIZIZ);
            abstractC1045160dCB.getClass();
            abstractC1045160dCB.LIZJ(c1045430dCc2);
            return;
        }
        if (!(event instanceof C1045720dD5)) {
            return;
        }
        NormalCommentItem normalCommentItem = new NormalCommentItem();
        C1043910dAA.LIZLLL(normalCommentItem, "226");
        normalCommentItem.LIZ(226);
        List<ICommentItem> list4 = this.LIZ.bl1().LIZ;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            Iterator<T> it2 = list4.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(C1043910dAA.LIZ((ICommentItem) it2.next()), C1043910dAA.LIZ(normalCommentItem))) {
                    return;
                }
            }
        }
        this.LIZ.ll1(new ALambdaS908S0100000_24(normalCommentItem, 191));
    }

    public C1045130dC8(CommentListRecyclerViewModel commentListViewModel, CommentListVMData commentListVMData) {
        Intrinsics.checkNotNullParameter(commentListViewModel, "commentListViewModel");
        Intrinsics.checkNotNullParameter(commentListVMData, "commentListVMData");
        this.LIZ = commentListViewModel;
        this.LIZIZ = commentListVMData;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.comment.model.CommentItemViewState r6, com.ss.android.ugc.aweme.comment.model.Comment r7, int r8, boolean r9) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.comment.model.Comment r1 = r6.getComment()
            java.lang.String r3 = ""
            if (r1 == 0) goto L14
            if (r7 == 0) goto L10
            java.lang.String r0 = X.C1042140d7J.LJIILL(r7)
            if (r0 != 0) goto L11
        L10:
            r0 = r3
        L11:
            r1.setTimeFormat(r0)
        L14:
            r2 = 0
            if (r7 == 0) goto L51
            com.ss.android.ugc.aweme.profile.model.User r1 = r7.getUser()
            if (r1 == 0) goto L24
            java.lang.String r0 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZIZ(r1, r3)
            r1.setUserDisplayName(r0)
        L24:
            if (r7 == 0) goto L51
            java.lang.String r0 = r7.getText()
        L2a:
            com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper.LJIIL(r2, r0, r2)
            r6.LJJJJIZL(r8)
            com.ss.android.ugc.aweme.comment.model.Comment r4 = r6.getComment()
            r2 = 0
            if (r4 == 0) goto L41
            if (r7 == 0) goto L4e
            long r0 = r7.getReplyCommentTotal()
        L3e:
            r4.setOriginReplyCmtCount(r0)
        L41:
            if (r9 == 0) goto L48
            if (r7 == 0) goto L48
            r7.setReplyCommentTotal(r2)
        L48:
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData r0 = r5.LIZIZ
            r0.LJIIIZ(r7)
            return
        L4e:
            r0 = 0
            goto L3e
        L51:
            r0 = r2
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1045130dC8.LIZIZ(com.ss.android.ugc.aweme.comment.model.CommentItemViewState, com.ss.android.ugc.aweme.comment.model.Comment, int, boolean):void");
    }
}
