package X;

import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree.CommentVTree;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree.CommentVTreeExtKt;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dC9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1045140dC9 implements InterfaceC1045590dCs {
    public final InterfaceC1045490dCi<CommentChangeEvent> LIZ;

    @Override // X.InterfaceC1045570dCq
    public final void LIZ() {
    }

    public C1045140dC9(InterfaceC1045490dCi<CommentChangeEvent> eventEmitterAdapter) {
        Intrinsics.checkNotNullParameter(eventEmitterAdapter, "eventEmitterAdapter");
        this.LIZ = eventEmitterAdapter;
    }

    public String LJ(CommentVTree vTree, Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(vTree, "vTree");
        return C1047880dGZ.LJ(comment);
    }

    public final void LJFF(C08TW event, CommentVTree vTree) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vTree, "vTree");
        if (!(event instanceof C1045760dD9)) {
            return;
        }
        vTree.LJI();
        this.LIZ.LIZ(event);
    }

    @Override // X.InterfaceC1045570dCq
    public final void LIZJ(C08TW event, CommentVTree vTree) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vTree, "vTree");
        if (event instanceof AbstractC1045550dCo) {
            LIZLLL(event, vTree);
        } else if (event instanceof AbstractC1045070dC2) {
            LJII(event, vTree);
        } else {
            if (!(event instanceof AbstractC1045750dD8)) {
                return;
            }
            LJFF(event, vTree);
        }
    }

    public final void LJI(CommentVTree commentVTree, Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        int iLIZ = C03BX.LIZ(comment);
        if (iLIZ != 1) {
            if (iLIZ == 2) {
                LJIIIIZZ(commentVTree, comment);
            }
        } else {
            C1045200dCF c1045200dCFLJFF = CommentVTreeExtKt.LJFF(commentVTree, comment);
            commentVTree.LJIIIIZZ(comment);
            this.LIZ.LIZ(new C1045370dCW(comment, c1045200dCFLJFF));
        }
    }

    public void LJIIIIZZ(CommentVTree vTree, Comment comment) {
        int iIndexOf;
        List<Comment> list;
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(vTree, "vTree");
        C1045200dCF c1045200dCF = (C1045200dCF) ((LinkedHashMap) vTree.LIZJ).get(LJ(vTree, comment));
        if (c1045200dCF != null && (list = c1045200dCF.LIZIZ) != null) {
            iIndexOf = list.indexOf(comment);
        } else {
            iIndexOf = -1;
        }
        vTree.LJIIIZ(comment);
        this.LIZ.LIZ(new C1045360dCV(comment, (C1045200dCF) ((LinkedHashMap) vTree.LIZJ).get(LJ(vTree, comment)), iIndexOf));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    @Override // X.InterfaceC1045590dCs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZLLL(X.C08TW r5, com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree.CommentVTree r6) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "vTree"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r5 instanceof X.C1045480dCh
            if (r0 == 0) goto L6a
            r2 = r5
            X.0dCh r2 = (X.C1045480dCh) r2
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r1 = r2.LIZJ
            if (r1 == 0) goto L1e
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r6.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L1e
            return
        L1e:
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r2.LIZIZ
            com.ss.android.ugc.aweme.comment.model.Comment r0 = com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree.CommentVTreeExtKt.LIZ(r6, r0)
            if (r0 == 0) goto L27
            return
        L27:
            com.ss.android.ugc.aweme.comment.model.Comment r3 = r2.LIZIZ
            java.util.List<X.0dCF> r0 = r6.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r1 = r0.isEmpty()
            java.lang.String r2 = "comment"
            r0 = 1
            if (r1 != 0) goto L62
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            int r1 = X.C03BX.LIZ(r3)
            if (r1 == r0) goto L62
            r0 = 2
            if (r1 != r0) goto L51
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge.LIZ()
            if (r0 == 0) goto L57
            java.lang.String r0 = X.C1047880dGZ.LJ(r3)
            if (r0 != 0) goto L5e
        L51:
            X.0dCi<com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent> r0 = r4.LIZ
            r0.LIZ(r5)
            return
        L57:
            java.lang.String r0 = r4.LJ(r6, r3)
            if (r0 != 0) goto L5e
            goto L51
        L5e:
            r6.LJ(r3, r0)
            goto L51
        L62:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            r0 = 0
            r6.LIZJ(r0, r3)
            goto L51
        L6a:
            boolean r0 = r5 instanceof X.C1045510dCk
            if (r0 == 0) goto L91
            r2 = r5
            X.0dCk r2 = (X.C1045510dCk) r2
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r1 = r2.LIZIZ
            if (r1 == 0) goto L7e
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r6.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L7e
            return
        L7e:
            com.ss.android.ugc.aweme.comment.model.CommentPublishTipsItem r0 = r2.LIZJ
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.LIZ()
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.comment.model.Comment r0 = com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree.CommentVTreeExtKt.LIZ(r6, r0)
            if (r0 == 0) goto L91
            X.0dCi<com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent> r0 = r4.LIZ
            r0.LIZ(r5)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1045140dC9.LIZLLL(X.08TW, com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree.CommentVTree):void");
    }

    public final void LJII(C08TW event, CommentVTree vTree) {
        C1045200dCF next;
        Comment commentLIZJ;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vTree, "vTree");
        if (event instanceof C1045090dC4) {
            C1045090dC4 c1045090dC4 = (C1045090dC4) event;
            if (c1045090dC4.LIZLLL != null) {
                Comment commentLIZLLL = CommentVTreeExtKt.LIZLLL(vTree, c1045090dC4.LIZIZ);
                if (commentLIZLLL != null) {
                    this.LIZ.LIZ(new C1045110dC6(commentLIZLLL, c1045090dC4.LIZLLL));
                } else {
                    return;
                }
            }
            String str = c1045090dC4.LIZIZ;
            if (str != null) {
                Comment commentLIZLLL2 = CommentVTreeExtKt.LIZLLL(vTree, str);
                if (commentLIZLLL2 != null) {
                    LJI(vTree, commentLIZLLL2);
                } else {
                    return;
                }
            }
            String str2 = c1045090dC4.LIZJ;
            if (str2 != null && (commentLIZJ = CommentVTreeExtKt.LIZJ(vTree, str2)) != null) {
                LJI(vTree, commentLIZJ);
                return;
            }
            return;
        }
        if (event instanceof C1045060dC1) {
            int i = ((C1045060dC1) event).LIZIZ;
            Iterator<C1045200dCF> it = vTree.LIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.LIZ.getCommentType() == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1045200dCF c1045200dCF = next;
            if (c1045200dCF == null) {
                return;
            }
            vTree.LJIILJJIL(c1045200dCF);
            return;
        }
        if (event instanceof C1045400dCZ) {
            List<String> foldCommentCidList = ((C1045400dCZ) event).LIZIZ;
            Intrinsics.checkNotNullParameter(foldCommentCidList, "foldCommentCidList");
            List<C1045200dCF> list = vTree.LIZIZ;
            ArrayList arrayList = new ArrayList();
            for (C1045200dCF c1045200dCF2 : list) {
                C1045200dCF c1045200dCF3 = c1045200dCF2;
                if (Intrinsics.areEqual(c1045200dCF3.LIZ.isFoldComment(), Boolean.TRUE)) {
                    Comment comment = c1045200dCF3.LIZ;
                    for (Object id : foldCommentCidList) {
                        int i2 = C1042140d7J.LIZIZ;
                        Intrinsics.checkNotNullParameter(comment, "<this>");
                        Intrinsics.checkNotNullParameter(id, "id");
                        if ((comment.getCid() != null && Intrinsics.areEqual(comment.getCid(), id)) || Intrinsics.areEqual(comment.getFakeId(), id)) {
                            arrayList.add(c1045200dCF2);
                            break;
                        }
                    }
                }
            }
            vTree.LJIILIIL(arrayList);
            return;
        }
        if (!(event instanceof C1045050dC0)) {
            return;
        }
        C1045050dC0 c1045050dC0 = (C1045050dC0) event;
        CommentRoot<?> commentRoot = c1045050dC0.LIZIZ;
        if ((commentRoot != null && !Intrinsics.areEqual(commentRoot, vTree.LIZ)) || CommentVTreeExtKt.LIZ(vTree, c1045050dC0.LIZJ) == null) {
            return;
        }
        this.LIZ.LIZ(c1045050dC0);
    }
}
