package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS639S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d67, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041400d67 implements InterfaceC1045600dCt, InterfaceC1041450d6C {
    public final InterfaceC1043310d9C LIZ;
    public final List<AbstractC1041430d6A> LIZIZ;
    public boolean LIZJ;

    @Override // X.InterfaceC1041450d6C
    public final List<AbstractC1041430d6A> getActions() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1041450d6C
    public final CommentRoot<?> LJIIJJI() {
        return this.LIZ.Fx().LJFF();
    }

    @Override // X.InterfaceC1041450d6C
    public final C1043750d9u LJIIL() {
        return this.LIZ.Fx().LJIILL;
    }

    @Override // X.InterfaceC1041450d6C
    public final LifecycleOwner LJIILIIL() {
        return this.LIZ.Fx().LJIILLIIL;
    }

    @Override // X.InterfaceC1041450d6C
    public final VideoCommentPageParam LJIILJJIL() {
        return this.LIZ.Fx().LJII();
    }

    public C1041400d67(InterfaceC1043310d9C recyclerAbility) {
        Intrinsics.checkNotNullParameter(recyclerAbility, "recyclerAbility");
        this.LIZ = recyclerAbility;
        this.LIZIZ = new ArrayList();
    }

    @Override // X.InterfaceC1045600dCt
    public final void LIZ(C08TW event) {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLIZIZ;
        List<ICommentItem> data;
        Comment comment;
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = null;
        if (event instanceof C1041470d6E) {
            if (this.LIZJ) {
                return;
            }
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((AbstractC1041430d6A) next).LJIILIIL().contains(Integer.valueOf(((AbstractC1041390d66) event).LIZLLL.LIZLLL))) {
                    obj = next;
                    break;
                }
            }
            AbstractC1041430d6A abstractC1041430d6A = (AbstractC1041430d6A) obj;
            if (abstractC1041430d6A != null) {
                abstractC1041430d6A.LJIILJJIL((C1041470d6E) event, true);
                return;
            }
            return;
        }
        if (event instanceof C1041380d65) {
            C1041380d65 c1041380d65 = (C1041380d65) event;
            int i = C1041410d68.LIZ[c1041380d65.LJFF.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            this.LIZJ = false;
                            C1043750d9u c1043750d9uLJIIL = LJIIL();
                            if (c1043750d9uLJIIL != null) {
                                Comment comment2 = c1041380d65.LIZIZ;
                                LifecycleOwner lifecycleOwnerLJIILIIL = LJIILIIL();
                                Intrinsics.checkNotNullParameter(comment2, "comment");
                                if (C1044770dBY.LIZ) {
                                    InterfaceC1044810dBc.J2.getClass();
                                    InterfaceC1044810dBc interfaceC1044810dBc = (InterfaceC1044810dBc) C1056400dUJ.LIZ(InterfaceC1044810dBc.class, lifecycleOwnerLJIILIIL);
                                    if (interfaceC1044810dBc != null) {
                                        interfaceC1044810dBc.bx0(comment2);
                                    }
                                } else {
                                    CommentViewDelegate commentViewDelegate = c1043750d9uLJIIL.F;
                                    if (commentViewDelegate != null && (baseCommentAdapterLIZIZ = commentViewDelegate.LIZIZ()) != null && (data = baseCommentAdapterLIZIZ.getData()) != null) {
                                        for (ICommentItem iCommentItem : data) {
                                            if ((iCommentItem instanceof CommentItemViewState) && Intrinsics.areEqual(C1043910dAA.LIZ(iCommentItem), comment2.getCid())) {
                                                CommentItemViewState commentItemViewState = (CommentItemViewState) iCommentItem;
                                                if (commentItemViewState != null && (comment = commentItemViewState.getComment()) != null) {
                                                    comment.setDiggCount(comment2.getDiggCount());
                                                    comment.setUserDigged(comment2.getUserDigged());
                                                    comment.setUserBuried(comment2.getUserBuried());
                                                }
                                                ((CommentItemViewState) iCommentItem).LJJIJIL(comment2.getUserBuried());
                                            }
                                        }
                                    }
                                }
                            }
                            C1043750d9u c1043750d9uLJIIL2 = LJIIL();
                            if (c1043750d9uLJIIL2 != null) {
                                c1043750d9uLJIIL2.Zk1(c1041380d65.LIZLLL.LIZ.getCid(), new ALambdaS639S0200000_24(this, c1041380d65, 3), LJIILIIL());
                                return;
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    this.LIZJ = false;
                    C1043750d9u c1043750d9uLJIIL3 = LJIIL();
                    if (c1043750d9uLJIIL3 == null) {
                        return;
                    }
                    c1043750d9uLJIIL3.Zk1(c1041380d65.LIZLLL.LIZ.getCid(), new ALambdaS639S0200000_24(this, c1041380d65, 1), LJIILIIL());
                    return;
                }
                this.LIZJ = false;
                Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
                while (it2.hasNext()) {
                    AbstractC1041430d6A abstractC1041430d6A2 = (AbstractC1041430d6A) it2.next();
                    Integer numLIZJ = abstractC1041430d6A2.LIZJ(c1041380d65);
                    if (numLIZJ != null) {
                        numLIZJ.intValue();
                        abstractC1041430d6A2.LJIIJJI(c1041380d65);
                    }
                }
                return;
            }
            this.LIZJ = true;
            C1043750d9u c1043750d9uLJIIL4 = LJIIL();
            if (c1043750d9uLJIIL4 == null) {
                return;
            }
            c1043750d9uLJIIL4.Zk1(c1041380d65.LIZLLL.LIZ.getCid(), new ALambdaS639S0200000_24(this, c1041380d65, 2), LJIILIIL());
        }
    }
}
