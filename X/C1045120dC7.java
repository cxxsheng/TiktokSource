package X;

import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.experiment.CommentGuideConfigExp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentDividerItem;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.log.ReportType;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dC7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045120dC7 implements InterfaceC1045600dCt {
    public final CommentListRecyclerViewModel LIZ;
    public final CommentListVMData LIZIZ;

    public final CommentListModuleState LJ() {
        return this.LIZ.bl1();
    }

    public static boolean LJI(List list) {
        if (list != null && list.size() == 1 && ((ICommentItem) list.get(0)).getViewType() == 221) {
            return true;
        }
        return false;
    }

    public final CommentReplyButtonStruct LIZJ(String str) {
        Object next;
        Iterator<T> it = LJ().LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                ICommentItem iCommentItem = (ICommentItem) next;
                if ((iCommentItem instanceof CommentReplyButtonStruct) && Intrinsics.areEqual(((CommentReplyButtonStruct) iCommentItem).LJI(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof CommentReplyButtonStruct)) {
            return null;
        }
        return (CommentReplyButtonStruct) next;
    }

    public final void LJFF(CommentItemList commentItemList) {
        if (!CommentGuideConfigExp.LIZ()) {
            return;
        }
        C1043750d9u c1043750d9u = this.LIZIZ.LJIILL;
        if (c1043750d9u != null) {
            c1043750d9u.f2843X = commentItemList.LJJLJLI();
        }
        C1043750d9u c1043750d9u2 = this.LIZIZ.LJIILL;
        if (c1043750d9u2 != null) {
            c1043750d9u2.W = Integer.valueOf(commentItemList.LJLJLJ());
        }
    }

    public final void LJIIIZ(List<C1045200dCF> list) {
        Object next;
        if (list != null) {
            for (C1045200dCF commentNode : list) {
                CommentListVMData commentListVMData = this.LIZIZ;
                commentListVMData.getClass();
                Intrinsics.checkNotNullParameter(commentNode, "commentNode");
                commentListVMData.LJIIIZ(commentNode.LIZ);
                Iterator<T> it = commentNode.LIZIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(commentListVMData.LJ, ((Comment) next).getCid())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Comment comment = (Comment) next;
                if (comment != null) {
                    commentListVMData.LJIIIZ(comment);
                }
                LJIIJ(commentNode.LIZ, commentNode.LIZIZ);
                LJII(commentNode.LIZIZ());
            }
        }
    }

    public final void LJII(List<? extends Comment> list) {
        Comment comment;
        CommentListVMData commentListVMData = this.LIZIZ;
        if (commentListVMData.LJFF == 27 && (comment = commentListVMData.LJI) != null && comment.getUser() != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Comment comment2 = (Comment) obj;
                User user = comment2.getUser();
                if (user != null) {
                    String uid = user.getUid();
                    Comment comment3 = this.LIZIZ.LJI;
                    Intrinsics.checkNotNull(comment3);
                    User user2 = comment3.getUser();
                    Intrinsics.checkNotNull(user2);
                    if (Intrinsics.areEqual(uid, user2.getUid())) {
                        Comment comment4 = this.LIZIZ.LJI;
                        Intrinsics.checkNotNull(comment4);
                        if (comment4.getLabelType() == 4 || comment2.getLabelType() == 4) {
                            arrayList.add(obj);
                        }
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Comment comment5 = (Comment) it.next();
                Comment comment6 = this.LIZIZ.LJI;
                Intrinsics.checkNotNull(comment6);
                comment5.setLabelType(comment6.getLabelType());
                Comment comment7 = this.LIZIZ.LJI;
                Intrinsics.checkNotNull(comment7);
                comment5.setLabelText(comment7.getLabelText());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0199  */
    @Override // X.InterfaceC1045600dCt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C08TW r14) {
        /*
            Method dump skipped, instructions count: 1923
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1045120dC7.LIZ(X.08TW):void");
    }

    public C1045120dC7(CommentListRecyclerViewModel commentListViewModel, CommentListVMData commentListVMData) {
        Intrinsics.checkNotNullParameter(commentListViewModel, "commentListViewModel");
        Intrinsics.checkNotNullParameter(commentListVMData, "commentListVMData");
        this.LIZ = commentListViewModel;
        this.LIZIZ = commentListVMData;
    }

    public final void LJIIJ(Comment comment, List<? extends Comment> list) {
        String uid;
        if (this.LIZIZ.LJFF == 21 && list != null && !list.isEmpty() && comment != null && comment.getUser() != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                User user = ((Comment) obj).getUser();
                if (user != null) {
                    String uid2 = user.getUid();
                    User user2 = comment.getUser();
                    if (user2 != null) {
                        uid = user2.getUid();
                    } else {
                        uid = null;
                    }
                    if (Intrinsics.areEqual(uid2, uid) && comment.getLabelType() == 4) {
                        arrayList.add(obj);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Comment comment2 = (Comment) it.next();
                comment2.setLabelType(comment.getLabelType());
                comment2.setLabelText(comment.getLabelText());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        if ((r5 + 1) < r2.size()) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0093, code lost:
    
        if ((r5 + 1) < r4.size()) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0095, code lost:
    
        r1 = r9.LIZ;
        r2 = r5 + 1;
        r1 = r1.subList(r2, r1.size());
        r0 = kotlin.collections.CollectionsKt___CollectionsKt.toMutableList((java.util.Collection) r9.LIZ);
        r0.removeAll(r1);
        r1 = com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState.LIZ(r0);
        r1.LIZIZ(com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState.ActionType.DELETE);
        r1.LIZJ = r2;
        r1.LIZLLL = r9.LIZ.size() - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00be, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState LIZLLL(com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState r9, java.util.List<? extends com.ss.android.ugc.aweme.comment.api.ICommentItem> r10) {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData r0 = r8.LIZIZ
            r0.getClass()
            java.util.List<com.ss.android.ugc.aweme.comment.api.ICommentItem> r0 = r9.LIZ
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1d
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData r2 = r8.LIZIZ
            com.ss.android.ugc.aweme.comment.model.CommentControlInfo r0 = r2.LJIJJ
            r7 = 0
            if (r0 != 0) goto L1d
            X.0d9u r0 = r2.LJIILL
            r1 = 0
            if (r0 == 0) goto L22
            java.lang.Integer r0 = r0.Z
            if (r0 == 0) goto L22
        L1d:
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState r0 = com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState.LIZ(r10)
            return r0
        L22:
            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = r2.LJFF()
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1052020dNF.LIZIZ(r0)
            if (r0 == 0) goto L32
            java.lang.String r1 = r0.getAuthorUid()
        L32:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r6 = 223(0xdf, float:3.12E-43)
            if (r0 == 0) goto L68
            java.util.List<com.ss.android.ugc.aweme.comment.api.ICommentItem> r2 = r9.LIZ
            if (r2 == 0) goto Lbf
            int r1 = r2.size()
            r5 = -1
        L4b:
            if (r7 >= r1) goto L5d
            java.lang.Object r0 = r2.get(r7)
            com.ss.android.ugc.aweme.comment.api.ICommentItem r0 = (com.ss.android.ugc.aweme.comment.api.ICommentItem) r0
            int r0 = r0.getViewType()
            if (r0 != r6) goto L5a
            r5 = r7
        L5a:
            int r7 = r7 + 1
            goto L4b
        L5d:
            if (r5 < 0) goto Lbf
            int r1 = r5 + 1
            int r0 = r2.size()
            if (r1 >= r0) goto Lbf
            goto L95
        L68:
            java.util.List<com.ss.android.ugc.aweme.comment.api.ICommentItem> r4 = r9.LIZ
            if (r4 == 0) goto Lbf
            int r3 = r4.size()
            r5 = -1
        L71:
            if (r7 >= r3) goto L8b
            java.lang.Object r2 = r4.get(r7)
            com.ss.android.ugc.aweme.comment.api.ICommentItem r2 = (com.ss.android.ugc.aweme.comment.api.ICommentItem) r2
            int r1 = r2.getViewType()
            r0 = 221(0xdd, float:3.1E-43)
            if (r1 == r0) goto L87
            int r0 = r2.getViewType()
            if (r0 != r6) goto L88
        L87:
            r5 = r7
        L88:
            int r7 = r7 + 1
            goto L71
        L8b:
            if (r5 < 0) goto Lbf
            int r1 = r5 + 1
            int r0 = r4.size()
            if (r1 >= r0) goto Lbf
        L95:
            java.util.List<com.ss.android.ugc.aweme.comment.api.ICommentItem> r1 = r9.LIZ
            int r2 = r5 + 1
            int r0 = r1.size()
            java.util.List r1 = r1.subList(r2, r0)
            java.util.List<com.ss.android.ugc.aweme.comment.api.ICommentItem> r0 = r9.LIZ
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r0)
            r0.removeAll(r1)
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState r1 = com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState.LIZ(r0)
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState$ActionType r0 = com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState.ActionType.DELETE
            r1.LIZIZ(r0)
            r1.LIZJ = r2
            java.util.List<com.ss.android.ugc.aweme.comment.api.ICommentItem> r0 = r9.LIZ
            int r0 = r0.size()
            int r0 = r0 - r5
            r1.LIZLLL = r0
            return r1
        Lbf:
            java.util.List<com.ss.android.ugc.aweme.comment.api.ICommentItem> r0 = r9.LIZ
            com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState r0 = com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState.LIZ(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1045120dC7.LIZLLL(com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState, java.util.List):com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState");
    }

    public final void LJIIIIZZ(List<? extends Comment> list, List<? extends ICommentItem> list2) {
        Aweme awemeById = null;
        C1046610dEW c1046610dEW = new C1046610dEW("replyCommentDataManager addFetchList data", null);
        ArrayList arrayList = (ArrayList) list;
        c1046610dEW.LIZ.put("originCommentsSize", String.valueOf(arrayList.size()));
        c1046610dEW.LIZ.put("originDataSize", String.valueOf(this.LIZIZ.LJJIIJ.LJIILJJIL() - arrayList.size()));
        Iterator<? extends Comment> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                awemeById = AwemeService.LJIJI().getAwemeById(it.next().getAwemeId());
                if (awemeById != null) {
                    break;
                }
            } else if (awemeById != null) {
                break;
            }
        }
        c1046610dEW.LJ = awemeById.getAid();
        c1046610dEW.LIZ.put("afterDataSize", String.valueOf(this.LIZIZ.LJJIIJ.LJIILJJIL()));
        c1046610dEW.LIZ.put("afterAdapterSize", String.valueOf(((ArrayList) list2).size()));
        C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show_list", c1046610dEW, ReportType.NORMAL);
    }

    public final void LIZIZ(int i, int i2, List<ICommentItem> list) {
        if (C1042320d7b.LIZ() && i < i2 - 1) {
            list.add(new CommentDividerItem());
        }
    }
}
