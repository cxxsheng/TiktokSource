package X;

import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.realtree.defaultprocessor.DefaultCommentRealTreeInsertProcessor;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.realtree.replytree.CommentReplyTreeRealTreeInsertProcessor;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree.CommentVTree;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree.CommentVTreeExtKt;
import com.ss.android.ugc.aweme.comment.experiment.CommentReplyTreeSecondDeleteSetting;
import com.ss.android.ugc.aweme.comment.model.CmtManagerListResp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS126S0101000_24;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045340dCT {
    public static final Map<String, InterfaceC1045530dCm> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        linkedHashMap.put("DEFAULT", new C1045250dCK());
        linkedHashMap.put("COMMENT_MANAGER", new C1045250dCK() { // from class: X.0dCS
            @Override // X.C1045250dCK, X.InterfaceC1045530dCm
            public final DefaultCommentRealTreeInsertProcessor LIZIZ(Class clazz, CommentListRecyclerViewModel recyclerAbility) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                Intrinsics.checkNotNullParameter(recyclerAbility, "recyclerAbility");
                if (Intrinsics.areEqual(clazz, InterfaceC1045630dCw.class)) {
                    return new DefaultCommentRealTreeInsertProcessor(recyclerAbility) { // from class: X.0dBy
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(recyclerAbility);
                            Intrinsics.checkNotNullParameter(recyclerAbility, "commentListViewModel");
                        }

                        @Override // com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.realtree.defaultprocessor.DefaultCommentRealTreeInsertProcessor
                        public final void LJIIIZ(Comment comment) {
                            Object next;
                            CommentReplyButtonStruct commentReplyButtonStruct;
                            int iLIZJ;
                            Intrinsics.checkNotNullParameter(comment, "comment");
                            int commentType = comment.getCommentType();
                            if (commentType != 225) {
                                if (commentType != 229) {
                                    super.LJIIIZ(comment);
                                    return;
                                }
                                if (comment.getReplyCommentType() == 228) {
                                    iLIZJ = LIZLLL(226);
                                } else {
                                    iLIZJ = LIZJ(comment.getReplyToReplyId());
                                }
                                if (iLIZJ >= 0) {
                                    int i = iLIZJ + 1;
                                    this.LIZ.ll1(new ALambdaS126S0101000_24(i, comment, 9));
                                    C1047160dFP.LIZ.setPosition(comment, i);
                                    return;
                                }
                                this.LIZJ.LJIIZILJ(comment);
                                return;
                            }
                            int iLIZJ2 = LIZJ(comment.getReplyToReplyId());
                            if (iLIZJ2 >= 0) {
                                int iLJFF = LJFF(iLIZJ2, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{225, 2}));
                                if (LIZJ(comment.getReplyToReplyId()) >= 0) {
                                    Iterator<T> it = LJ().LIZ.iterator();
                                    while (true) {
                                        next = null;
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        next = it.next();
                                        ICommentItem iCommentItem = (ICommentItem) next;
                                        if ((iCommentItem instanceof CommentReplyButtonStruct) && Intrinsics.areEqual(((CommentReplyButtonStruct) iCommentItem).LJI(), comment.getReplyId())) {
                                            break;
                                        }
                                    }
                                    if ((next instanceof CommentReplyButtonStruct) && (commentReplyButtonStruct = (CommentReplyButtonStruct) next) != null) {
                                        commentReplyButtonStruct.LIZ(1);
                                        commentReplyButtonStruct.LJJ(commentReplyButtonStruct.LJIIIZ() + 1);
                                    }
                                }
                                this.LIZ.ll1(new ALambdaS126S0101000_24(iLJFF, comment, 10));
                                C1047160dFP.LIZ.setPosition(comment, iLJFF);
                                return;
                            }
                            this.LIZJ.LJIIZILJ(comment);
                        }
                    };
                }
                return super.LIZIZ(clazz, recyclerAbility);
            }

            @Override // X.C1045250dCK, X.InterfaceC1045530dCm
            public final InterfaceC1045570dCq LIZ(Class clazz, String sessionId, CommentVTree vTree, InterfaceC1045490dCi eventEmitAdapter) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                Intrinsics.checkNotNullParameter(vTree, "vTree");
                Intrinsics.checkNotNullParameter(eventEmitAdapter, "eventEmitAdapter");
                if (Intrinsics.areEqual(clazz, InterfaceC1045590dCs.class)) {
                    return new C1045140dC9(eventEmitAdapter) { // from class: X.0dCA
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(eventEmitAdapter);
                            Intrinsics.checkNotNullParameter(eventEmitAdapter, "eventEmitterAdapter");
                        }

                        @Override // X.C1045140dC9, X.InterfaceC1045590dCs
                        public final void LIZLLL(C08TW event, CommentVTree vTree2) {
                            Comment comment;
                            Intrinsics.checkNotNullParameter(event, "event");
                            Intrinsics.checkNotNullParameter(vTree2, "vTree");
                            List<C1045200dCF> listLIZLLL = null;
                            numValueOf = null;
                            Integer numValueOf = null;
                            if (event instanceof C1045480dCh) {
                                C1045480dCh c1045480dCh = (C1045480dCh) event;
                                Comment comment2 = c1045480dCh.LIZIZ;
                                Map<String, C1045200dCF> map = vTree2.LIZJ;
                                String replyId = comment2.getReplyId();
                                if (replyId == null) {
                                    replyId = "";
                                }
                                C1045200dCF c1045200dCF = (C1045200dCF) ((LinkedHashMap) map).get(replyId);
                                if (c1045200dCF != null && (comment = c1045200dCF.LIZ) != null) {
                                    numValueOf = Integer.valueOf(comment.getCommentType());
                                }
                                if (comment2.getCommentType() == 229 && numValueOf != null && numValueOf.intValue() == 1) {
                                    Comment commentM814clone = comment2.m814clone();
                                    commentM814clone.setCommentType(2);
                                    c1045480dCh.LIZIZ = commentM814clone;
                                }
                                super.LIZLLL(event, vTree2);
                                return;
                            }
                            if (event instanceof C1045210dCG) {
                                C1045210dCG c1045210dCG = (C1045210dCG) event;
                                List<Comment> list = c1045210dCG.LIZIZ;
                                if (list != null) {
                                    listLIZLLL = vTree2.LIZLLL(list);
                                }
                                InterfaceC1045490dCi<CommentChangeEvent> interfaceC1045490dCi = this.LIZ;
                                List<Comment> list2 = c1045210dCG.LIZIZ;
                                CommentChangeEvent.DataFetchType dataFetchType = c1045210dCG.LIZJ;
                                int i = c1045210dCG.LIZLLL;
                                CmtManagerListResp cmtManagerListResp = c1045210dCG.LJFF;
                                CommentItemList commentItemList = c1045210dCG.LJI;
                                InterfaceC1045700dD3 interfaceC1045700dD3 = c1045210dCG.LJII;
                                Intrinsics.checkNotNullParameter(dataFetchType, "dataFetchType");
                                interfaceC1045490dCi.LIZ(new C1045210dCG(list2, dataFetchType, i, listLIZLLL, cmtManagerListResp, commentItemList, interfaceC1045700dD3));
                                return;
                            }
                            if (event instanceof C1045220dCH) {
                                C1045220dCH c1045220dCH = (C1045220dCH) event;
                                List<Comment> list3 = c1045220dCH.LIZJ;
                                if (list3 != null) {
                                    Iterator<T> it = list3.iterator();
                                    while (it.hasNext()) {
                                        vTree2.LJ((Comment) it.next(), c1045220dCH.LIZIZ);
                                    }
                                }
                                this.LIZ.LIZ(event);
                                return;
                            }
                            if (event instanceof C1045430dCc) {
                                Comment comment3 = ((C1045430dCc) event).LIZIZ;
                                if (comment3 == null) {
                                    return;
                                }
                                vTree2.LIZJ(0, comment3);
                                return;
                            }
                            if (!(event instanceof C1045510dCk)) {
                                return;
                            }
                            C1045510dCk c1045510dCk = (C1045510dCk) event;
                            String strLIZLLL = c1045510dCk.LIZJ.LIZLLL();
                            if (strLIZLLL == null || !StringExtKt.isNotNullOrEmpty(strLIZLLL)) {
                                return;
                            }
                            DuxToast.showText(ActivityStack.getTopActivity(), c1045510dCk.LIZJ.LIZLLL());
                        }
                    };
                }
                return super.LIZ(clazz, sessionId, vTree, eventEmitAdapter);
            }
        });
        linkedHashMap.put("COMMENT_REPLY_TREE", new C1045250dCK() { // from class: X.0dCO
            @Override // X.C1045250dCK, X.InterfaceC1045530dCm
            public final DefaultCommentRealTreeInsertProcessor LIZIZ(Class clazz, CommentListRecyclerViewModel recyclerAbility) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                Intrinsics.checkNotNullParameter(recyclerAbility, "recyclerAbility");
                if (Intrinsics.areEqual(clazz, InterfaceC1045630dCw.class)) {
                    return new CommentReplyTreeRealTreeInsertProcessor(recyclerAbility);
                }
                return super.LIZIZ(clazz, recyclerAbility);
            }

            @Override // X.C1045250dCK, X.InterfaceC1045530dCm
            public final InterfaceC1045570dCq LIZ(Class clazz, String sessionId, CommentVTree vTree, final InterfaceC1045490dCi eventEmitAdapter) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                Intrinsics.checkNotNullParameter(vTree, "vTree");
                Intrinsics.checkNotNullParameter(eventEmitAdapter, "eventEmitAdapter");
                if (Intrinsics.areEqual(clazz, InterfaceC1045590dCs.class)) {
                    return new C1045140dC9(eventEmitAdapter) { // from class: X.0dCE
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(eventEmitAdapter);
                            Intrinsics.checkNotNullParameter(eventEmitAdapter, "eventEmitterAdapter");
                        }

                        @Override // X.C1045140dC9, X.InterfaceC1045590dCs
                        public final void LIZLLL(C08TW event, CommentVTree vTree2) {
                            Intrinsics.checkNotNullParameter(event, "event");
                            Intrinsics.checkNotNullParameter(vTree2, "vTree");
                            if (event instanceof C1045390dCY) {
                                C1045390dCY c1045390dCY = (C1045390dCY) event;
                                Comment comment = c1045390dCY.LIZIZ;
                                if (comment == null) {
                                    return;
                                }
                                vTree2.LIZJ(!c1045390dCY.LIZLLL ? 1 : 0, comment);
                                return;
                            }
                            super.LIZLLL(event, vTree2);
                        }

                        @Override // X.C1045140dC9
                        public final String LJ(CommentVTree vTree2, Comment comment) {
                            Comment comment2;
                            Intrinsics.checkNotNullParameter(comment, "comment");
                            Intrinsics.checkNotNullParameter(vTree2, "vTree");
                            C1045200dCF c1045200dCFLJ = CommentVTreeExtKt.LJ(vTree2, new ALambdaS888S0100000_4(comment, 158));
                            if (c1045200dCFLJ != null && (comment2 = c1045200dCFLJ.LIZ) != null) {
                                return comment2.getCid();
                            }
                            return null;
                        }

                        @Override // X.C1045140dC9
                        public final void LJIIIIZZ(CommentVTree vTree2, Comment comment) {
                            int iIndexOf;
                            List<Comment> list;
                            Intrinsics.checkNotNullParameter(comment, "comment");
                            Intrinsics.checkNotNullParameter(vTree2, "vTree");
                            if (((Boolean) CommentReplyTreeSecondDeleteSetting.LIZ.getValue()).booleanValue()) {
                                String strLJ = LJ(vTree2, comment);
                                C1045200dCF c1045200dCF = (C1045200dCF) ((LinkedHashMap) vTree2.LIZJ).get(strLJ);
                                if (c1045200dCF != null && (list = c1045200dCF.LIZIZ) != null) {
                                    iIndexOf = list.indexOf(comment);
                                } else {
                                    iIndexOf = -1;
                                }
                                C1045200dCF c1045200dCF2 = (C1045200dCF) ((LinkedHashMap) vTree2.LIZJ).get(strLJ);
                                if (c1045200dCF2 == null) {
                                    return;
                                }
                                c1045200dCF2.LIZIZ.remove(comment);
                                this.LIZ.LIZ(new C1045360dCV(comment, c1045200dCF2, iIndexOf));
                                return;
                            }
                            super.LJIIIIZZ(vTree2, comment);
                        }
                    };
                }
                if (Intrinsics.areEqual(clazz, InterfaceC1045580dCr.class)) {
                    return new C1045170dCC(eventEmitAdapter) { // from class: X.0dCR
                        public final InterfaceC1045490dCi<CommentChangeEvent> LIZIZ;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(eventEmitAdapter);
                            Intrinsics.checkNotNullParameter(eventEmitAdapter, "eventEmitAdapter");
                            this.LIZIZ = eventEmitAdapter;
                        }

                        @Override // X.C1045170dCC, X.InterfaceC1045580dCr
                        public final void LIZIZ(C08TW event, CommentVTree vTree2) {
                            List<C1045200dCF> listLIZLLL;
                            Intrinsics.checkNotNullParameter(event, "event");
                            Intrinsics.checkNotNullParameter(vTree2, "vTree");
                            if (event instanceof C1045310dCQ) {
                                C1045310dCQ c1045310dCQ = (C1045310dCQ) event;
                                List<Comment> list = c1045310dCQ.LIZJ;
                                if (list != null) {
                                    listLIZLLL = vTree2.LIZLLL(list);
                                } else {
                                    listLIZLLL = null;
                                }
                                this.LIZIZ.LIZ(new C1045310dCQ(c1045310dCQ.LIZIZ, c1045310dCQ.LIZJ, listLIZLLL, c1045310dCQ.LIZLLL));
                                return;
                            }
                            super.LIZIZ(event, vTree2);
                        }
                    };
                }
                if (Intrinsics.areEqual(clazz, InterfaceC1045790dDC.class)) {
                    return new C1045180dCD(eventEmitAdapter) { // from class: X.0dCX
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(eventEmitAdapter);
                            Intrinsics.checkNotNullParameter(eventEmitAdapter, "eventEmitAdapter");
                        }

                        @Override // X.C1045180dCD
                        public final String LJ(CommentVTree vTree2, Comment comment) {
                            Comment comment2;
                            Intrinsics.checkNotNullParameter(comment, "comment");
                            Intrinsics.checkNotNullParameter(vTree2, "vTree");
                            C1045200dCF c1045200dCFLJ = CommentVTreeExtKt.LJ(vTree2, new ALambdaS888S0100000_4(comment, 159));
                            if (c1045200dCFLJ != null && (comment2 = c1045200dCFLJ.LIZ) != null) {
                                return comment2.getCid();
                            }
                            return null;
                        }
                    };
                }
                return super.LIZ(clazz, sessionId, vTree, eventEmitAdapter);
            }
        });
    }

    public static InterfaceC1045530dCm LIZ(String region) {
        Intrinsics.checkNotNullParameter(region, "region");
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        InterfaceC1045530dCm interfaceC1045530dCm = (InterfaceC1045530dCm) linkedHashMap.get(region);
        if (interfaceC1045530dCm == null) {
            Object obj = linkedHashMap.get("DEFAULT");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.session.ICommentListProcessorProvider");
            return (InterfaceC1045530dCm) obj;
        }
        return interfaceC1045530dCm;
    }
}
