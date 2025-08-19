package X;

import Y.AActionS413S0200000_24;
import Y.AConsumerS111S0100000_24;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.observex.SyncableRegister;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree.CommentVTree;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree.CommentVTreeExtKt;
import com.ss.android.ugc.aweme.comment.experiment.CommentSearchDiggSyncFixSettings;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentDiggResponse;
import com.ss.android.ugc.aweme.comment.param.DiggStage;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.commercialize.model.LinkDiggData;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForDiggBuryChain;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0d9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043670d9m implements InterfaceC1045780dDB {
    public final String LIZ;
    public final InterfaceC1045490dCi<CommentChangeEvent> LIZIZ;
    public final InterfaceC1045520dCl LIZJ;
    public final C1043610d9g LIZLLL;
    public Disposable LJ;

    @Override // X.InterfaceC1045570dCq
    public final void LIZ() {
        Disposable disposable;
        if (CommentFeatureSettingsForDiggBuryChain.LIZ() && (disposable = this.LJ) != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.LJ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.LJ = null;
        }
    }

    @Override // X.InterfaceC1045570dCq
    public final void LIZJ(C08TW event, CommentVTree vTree) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vTree, "vTree");
        LJ(event, vTree);
    }

    public final void LJ(C08TW event, CommentVTree vTree) {
        Comment commentLIZLLL;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vTree, "vTree");
        if (!(event instanceof AbstractC1043660d9l)) {
            return;
        }
        AbstractC1043660d9l abstractC1043660d9l = (AbstractC1043660d9l) event;
        if (abstractC1043660d9l.LIZIZ.getCommentType() == 10) {
            commentLIZLLL = abstractC1043660d9l.LIZIZ;
        } else {
            commentLIZLLL = CommentVTreeExtKt.LIZLLL(vTree, abstractC1043660d9l.LIZIZ.getCid());
            if (commentLIZLLL == null) {
                return;
            }
        }
        if (abstractC1043660d9l instanceof C1043620d9h) {
            AbstractC1043660d9l abstractC1043660d9l2 = (AbstractC1043660d9l) event;
            vTree.getClass();
            C1040250d4G.LJ(commentLIZLLL, null);
            if (commentLIZLLL.isUserDigged() && commentLIZLLL.getUserBuried() && ((Boolean) CommentSearchDiggSyncFixSettings.LIZ.getValue()).booleanValue()) {
                commentLIZLLL.setUserBuried(false);
            }
            this.LIZIZ.LIZIZ(new C1043620d9h(commentLIZLLL, abstractC1043660d9l2.LIZJ));
            return;
        }
        if (abstractC1043660d9l instanceof C1043650d9k) {
            C1043650d9k c1043650d9k = (C1043650d9k) event;
            vTree.getClass();
            C1040250d4G.LJ(commentLIZLLL, c1043650d9k.LIZLLL);
            this.LIZIZ.LIZIZ(new C1043650d9k(c1043650d9k.LIZLLL, commentLIZLLL, c1043650d9k.LIZJ, null));
            return;
        }
        if (abstractC1043660d9l instanceof C1041470d6E) {
            final C1041470d6E c1041470d6E = (C1041470d6E) event;
            final CommentRoot<?> commentRoot = vTree.LIZ;
            InterfaceC1045490dCi<CommentChangeEvent> interfaceC1045490dCi = this.LIZIZ;
            C1041380d65 c1041380d65 = new C1041380d65(DiggStage.Start, c1041470d6E.LIZLLL, this.LIZ, c1041470d6E.LJ);
            C1040250d4G.LIZIZ(c1041470d6E.LIZLLL, c1041470d6E.LJ, false);
            interfaceC1045490dCi.LIZIZ(c1041380d65);
            C1043610d9g c1043610d9g = this.LIZLLL;
            C1050350dKY c1050350dKY = c1041470d6E.LJFF;
            InterfaceC1050370dKa interfaceC1050370dKa = new InterfaceC1050370dKa() { // from class: X.0d9n
                @Override // X.InterfaceC1050370dKa
                public final void yz(CommentDiggResponse commentDiggResponse) {
                    Aweme awemeLIZIZ;
                    LinkDiggData linkDiggData;
                    CommentRoot<?> commentRoot2 = commentRoot;
                    int i = 1;
                    if (commentRoot2 != null && C1052020dNF.LJIILJJIL(commentRoot2) && Intrinsics.areEqual(commentDiggResponse.getCid(), "10")) {
                        CommentRoot<?> commentRoot3 = commentRoot;
                        Long lValueOf = null;
                        if (commentRoot3 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot3)) != null && (linkDiggData = awemeLIZIZ.linkDiggData) != null) {
                            Long diggCount = linkDiggData.getDiggCount();
                            if (diggCount != null) {
                                long jLongValue = diggCount.longValue();
                                if (Intrinsics.areEqual(linkDiggData.getUserDigged(), Boolean.TRUE)) {
                                    i = -1;
                                }
                                lValueOf = Long.valueOf(RangesKt___RangesKt.coerceAtLeast(jLongValue + i, 0L));
                            }
                            linkDiggData.setDiggCount(lValueOf);
                            Boolean userDigged = linkDiggData.getUserDigged();
                            Boolean bool = Boolean.FALSE;
                            linkDiggData.setUserDigged(Boolean.valueOf(Intrinsics.areEqual(userDigged, bool)));
                            linkDiggData.setUserBuried(bool);
                        }
                    }
                    C1043670d9m c1043670d9m = this.a;
                    InterfaceC1045490dCi<CommentChangeEvent> interfaceC1045490dCi2 = c1043670d9m.LIZIZ;
                    DiggStage diggStage = DiggStage.Success;
                    C1041470d6E c1041470d6E2 = c1041470d6E;
                    C1041380d65 c1041380d652 = new C1041380d65(diggStage, c1041470d6E2.LIZLLL, c1043670d9m.LIZ, c1041470d6E2.LJ);
                    c1041380d652.LJI = commentDiggResponse;
                    interfaceC1045490dCi2.LIZIZ(c1041380d652);
                }

                @Override // X.InterfaceC1050370dKa
                public final void p6(Exception exc, String str) {
                    C1043670d9m c1043670d9m = this.a;
                    InterfaceC1045490dCi<CommentChangeEvent> interfaceC1045490dCi2 = c1043670d9m.LIZIZ;
                    DiggStage diggStage = DiggStage.Fail;
                    C1041470d6E c1041470d6E2 = c1041470d6E;
                    C1041380d65 c1041380d652 = new C1041380d65(diggStage, c1041470d6E2.LIZLLL, c1043670d9m.LIZ, c1041470d6E2.LJ);
                    C1041470d6E c1041470d6E3 = c1041470d6E;
                    c1041380d652.LJII = exc;
                    C1040250d4G.LIZIZ(c1041470d6E3.LIZLLL, c1041470d6E3.LJ, true);
                    interfaceC1045490dCi2.LIZIZ(c1041380d652);
                }
            };
            c1043610d9g.getClass();
            if (c1050350dKY == null) {
                return;
            }
            c1043610d9g.LIZ.LJJ(interfaceC1050370dKa);
            c1043610d9g.LIZ.LJIJ(c1050350dKY);
            return;
        }
        if (abstractC1043660d9l instanceof C1041370d64) {
            AbstractC1041390d66 abstractC1041390d66 = (AbstractC1041390d66) event;
            Comment comment = abstractC1041390d66.LIZIZ;
            vTree.getClass();
            C1040310d4M c1040310d4M = abstractC1041390d66.LIZLLL;
            Comment comment2 = c1040310d4M.LIZ;
            String str = c1040310d4M.LIZIZ;
            boolean z = c1040310d4M.LIZJ;
            int i = c1040310d4M.LIZLLL;
            boolean z2 = c1040310d4M.LJ;
            Intrinsics.checkNotNullParameter(comment2, "comment");
            C1040310d4M c1040310d4M2 = new C1040310d4M(comment2, str, z, i, z2);
            Intrinsics.checkNotNullParameter(comment, "<set-?>");
            c1040310d4M2.LIZ = comment;
            List listLIZ = C1040250d4G.LIZ(c1040310d4M2);
            InterfaceC1045490dCi<CommentChangeEvent> interfaceC1045490dCi2 = this.LIZIZ;
            C1041380d65 c1041380d652 = new C1041380d65(DiggStage.Sync, c1040310d4M2, this.LIZ, listLIZ);
            C1040250d4G.LIZIZ(c1040310d4M2, listLIZ, false);
            interfaceC1045490dCi2.LIZIZ(c1041380d652);
            return;
        }
        if (!(abstractC1043660d9l instanceof C1043300d9B)) {
            return;
        }
        AbstractC1043660d9l abstractC1043660d9l3 = (AbstractC1043660d9l) event;
        if (commentLIZLLL.getUserBuried()) {
            commentLIZLLL.setUserBuried(false);
        } else {
            commentLIZLLL.setUserBuried(true);
            if (commentLIZLLL.getUserDigged() == 1) {
                commentLIZLLL.setUserDigged(0);
                commentLIZLLL.setDiggCount(commentLIZLLL.getDiggCount() - 1);
                C1040250d4G.LIZLLL(commentLIZLLL, false);
            }
        }
        this.LIZIZ.LIZIZ(new C1043300d9B(commentLIZLLL, abstractC1043660d9l3.LIZJ, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, X.0dZT, java.lang.Object] */
    public C1043670d9m(String sessionId, InterfaceC1045490dCi eventEmitAdapter, CommentVTree vTree) {
        Class<?> clsLIZ;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(eventEmitAdapter, "eventEmitAdapter");
        Intrinsics.checkNotNullParameter(vTree, "vTree");
        this.LIZ = sessionId;
        this.LIZIZ = eventEmitAdapter;
        this.LIZJ = vTree;
        this.LIZLLL = new C1043610d9g();
        if (CommentFeatureSettingsForDiggBuryChain.LIZ()) {
            Map<Class<?>, SyncableRegister> map = C1043700d9p.LIZ;
            SyncableRegister syncableRegister = (SyncableRegister) ((LinkedHashMap) C1043700d9p.LIZ).get(Comment.class);
            if (syncableRegister != null && (clsLIZ = syncableRegister.LIZ()) != null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Map<Class<?>, InterfaceC1043720d9r<?>> map2 = C1043710d9q.LIZIZ;
                Object obj = ((LinkedHashMap) map2).get(clsLIZ);
                T t2 = obj == null ? C1043730d9s.LIZ : obj;
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.arch.observex.RxObservable<T of com.ss.android.ugc.aweme.arch.observex.ObservableManager.getRxObservable>");
                objectRef.element = t2;
                if (Intrinsics.areEqual(t2, C1043730d9s.LIZ)) {
                    ?? c1059600dZT = new C1059600dZT();
                    map2.put(clsLIZ, c1059600dZT);
                    objectRef.element = c1059600dZT;
                }
                Observable observableDoOnDispose = ((InterfaceC1043720d9r) objectRef.element).LIZ().doOnDispose(new AActionS413S0200000_24(objectRef, clsLIZ, 1));
                Intrinsics.checkNotNullExpressionValue(observableDoOnDispose, "doOnDispose(...)");
                this.LJ = observableDoOnDispose.subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 195), 7), Functions.LIZLLL);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Syncable not found for ");
            sb.append(Comment.class.getClass().getSimpleName());
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }
}
