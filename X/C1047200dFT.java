package X;

import Y.ASListenerS8S0200000_24;
import android.text.Editable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.experiment.AdCommentRefreshDisableExp;
import com.ss.android.ugc.aweme.comment.adapter.CommentPreBindWrapper;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListPanelUiModule;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentListState;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListActionListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListBuryListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListDiggListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListLongPressAndShareListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnDeleteListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnImageAndAvatarClickListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnLongPressToTriggerSearchListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnReplyButtonClickListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnReplyCollapseListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnRetryListener;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0dFT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047200dFT extends CommentListPanelUiModule<C1039140d2T> implements InterfaceC1048310dHG {
    public final C1047690dGG k;
    public C1055180dSL l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2849m;
    public CommentNestedLayout n;
    public CommentListActionListener o;
    public CommentPreBindWrapper p;
    public final int q;

    @Override // X.InterfaceC1048310dHG
    public final RecyclerView LJIJI() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListPanelUiModule
    public final void LJJIJIIJIL() {
        EventBusWrapper.unregister(this);
        C1040250d4G.LIZ = null;
    }

    public final InterfaceC1049520dJD LJJIJLIJ() {
        C1043750d9u c1043750d9u = this.k.i;
        if (c1043750d9u != null) {
            return c1043750d9u.G;
        }
        return null;
    }

    public final Comment getReplyComment() {
        C1043750d9u c1043750d9u = this.k.i;
        if (c1043750d9u != null) {
            return c1043750d9u.K;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJIL() {
        InterfaceC1044810dBc interfaceC1044810dBcLJJIJIIJI = LJJIJIIJI();
        if (interfaceC1044810dBcLJJIJIIJI != null) {
            interfaceC1044810dBcLJJIJIIJI.LJJJJJL(true);
        }
        InterfaceC1044830dBe interfaceC1044830dBeLJJIJ = LJJIJ();
        if (interfaceC1044830dBeLJJIJ != null) {
            interfaceC1044830dBeLJJIJ.Id0(this.p);
        }
    }

    @Override // X.InterfaceC1048310dHG
    public final void xA() {
        InterfaceC1047420dFp interfaceC1047420dFp;
        AbstractC1045160dCB abstractC1045160dCBS50;
        InterfaceC1043310d9C interfaceC1043310d9CLJJIIZI = LJJIIZI();
        if (interfaceC1043310d9CLJJIIZI != null && (abstractC1045160dCBS50 = interfaceC1043310d9CLJJIIZI.s50()) != null) {
            C1045760dD9 event = C1045760dD9.LIZIZ;
            Intrinsics.checkNotNullParameter(event, "event");
            abstractC1045160dCBS50.LIZJ(event);
        }
        VideoCommentPageParam videoCommentPageParam = this.k.h;
        if (videoCommentPageParam != null) {
            videoCommentPageParam.forceRefresh(true);
            videoCommentPageParam.setInsertCids("", videoCommentPageParam.showReplyWithInsertCid(), videoCommentPageParam.isForceOpenReply());
            Fragment fragment = this.f;
            if (fragment != null && (interfaceC1047420dFp = (InterfaceC1047420dFp) C1056400dUJ.LIZ(InterfaceC1047420dFp.class, fragment)) != null) {
                interfaceC1047420dFp.pa1(videoCommentPageParam);
            }
        }
    }

    @Override // X.InterfaceC1048310dHG
    public final void v9(Comment comment) {
        InterfaceC1044810dBc interfaceC1044810dBcLJJIJIIJI = LJJIJIIJI();
        if (interfaceC1044810dBcLJJIJIIJI != null) {
            interfaceC1044810dBcLJJIJIIJI.v9(comment);
        }
    }

    @Override // X.InterfaceC1048310dHG
    public final void xf(CommentResponse commentResponse) {
        this.f2849m = true;
        InterfaceC1044810dBc interfaceC1044810dBcLJJIJIIJI = LJJIJIIJI();
        if (interfaceC1044810dBcLJJIJIIJI != null) {
            interfaceC1044810dBcLJJIJIIJI.xf(commentResponse);
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        FpsRecyclerView fpsRecyclerView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.rou);
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        companion.create("comment_list").startRecyclerView(recyclerView);
        this.i = recyclerView;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = null;
        if (recyclerView != null) {
            if ((recyclerView instanceof FpsRecyclerView) && (fpsRecyclerView = (FpsRecyclerView) recyclerView) != null) {
                fpsRecyclerView.setLabel("comment_list");
            }
            recyclerView.setItemAnimator(new C1364110lUc());
            companion.create("comment_list").startRecyclerView(recyclerView);
            WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(this.e);
            recyclerView.setLayoutManager(wrapLinearLayoutManager);
            CommentPreBindWrapper commentPreBindWrapper = new CommentPreBindWrapper(recyclerView);
            this.p = commentPreBindWrapper;
            recyclerView.setViewCacheExtension(new C1047280dFb(commentPreBindWrapper.LIZIZ));
            recyclerView.addOnScrollListener(new ASListenerS8S0200000_24(this, wrapLinearLayoutManager, 1));
        }
        ArrayList arrayList = new ArrayList();
        CommentListActionListener commentListActionListener = new CommentListActionListener(this.e, this.f);
        arrayList.add(commentListActionListener);
        this.o = commentListActionListener;
        arrayList.add(new C1037990d0c(this.e, this.f));
        C1046790dEo c1046790dEo = new C1046790dEo(this.e, this.f);
        arrayList.add(c1046790dEo);
        arrayList.add(new C1047460dFt());
        arrayList.add(new C1047350dFi(this.e, this.f));
        arrayList.add(new CommentListOnReplyButtonClickListener(this.e, this.f));
        arrayList.add(new CommentListOnReplyCollapseListener(this.e, this.f));
        arrayList.add(new CommentListOnRetryListener(this.e, this.f, this.j));
        arrayList.add(new CommentListOnLongPressToTriggerSearchListener(this.e, this.f));
        arrayList.add(new C1043630d9i(this.e, this.f));
        arrayList.add(new C1047400dFn(this.f));
        arrayList.add(new C1043810dA0(this.f));
        arrayList.add(new CommentListLongPressAndShareListener(this.e, this.f, this.j));
        CommentListDiggListener commentListDiggListener = new CommentListDiggListener(this.e, this.f);
        arrayList.add(new CommentListOnImageAndAvatarClickListener(this.e, this.f, commentListDiggListener, c1046790dEo, this.j));
        arrayList.add(new CommentListOnDeleteListener(this.e, this.f));
        arrayList.add(commentListDiggListener);
        arrayList.add(new CommentListBuryListener(this.e, this.f));
        LJJIIJ().H = new C644350P9a(arrayList);
        new C1045000dBv(this.e, this.f);
        CommentListActionListener commentListActionListener2 = this.o;
        if (commentListActionListener2 != null) {
            C1043750d9u c1043750d9u = this.k.i;
            if (c1043750d9u != null) {
                interfaceC2238708j8 = c1043750d9u.I;
            }
            commentListActionListener2.h = interfaceC2238708j8;
        }
        InterfaceC1046730dEi interfaceC1046730dEi = this.j;
        if (interfaceC1046730dEi != null && commentListActionListener2 != null) {
            commentListActionListener2.g = interfaceC1046730dEi;
        }
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0dFg
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) {
                Boolean boolValueOf;
                String str;
                InterfaceC1049520dJD interfaceC1049520dJDLJJIJLIJ;
                Comment replyComment;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1047950dGg) {
                    C1047200dFT c1047200dFT = this.LIZ;
                    C1047950dGg c1047950dGg = (C1047950dGg) event;
                    VideoCommentPageParam videoCommentPageParam = c1047950dGg.LIZ;
                    boolean z = c1047950dGg.LIZIZ;
                    InterfaceC1044810dBc interfaceC1044810dBcLJJIJIIJI = c1047200dFT.LJJIJIIJI();
                    if (interfaceC1044810dBcLJJIJIIJI != null) {
                        interfaceC1044810dBcLJJIJIIJI.LJJJJJL(true);
                    }
                    c1047200dFT.LJJIJIL(videoCommentPageParam, true);
                    if (!z) {
                        RecyclerView recyclerView2 = c1047200dFT.i;
                        if (recyclerView2 != null && recyclerView2.getChildCount() == 0) {
                            return;
                        }
                        String cid = null;
                        if (videoCommentPageParam != null) {
                            boolValueOf = Boolean.valueOf(videoCommentPageParam.isAd());
                        } else {
                            boolValueOf = null;
                        }
                        if (!AdCommentRefreshDisableExp.LIZ(boolValueOf) && c1047200dFT.LJJIIJ().f2841J) {
                            return;
                        }
                        if (C1063530dfo.LIZLLL) {
                            if (c1047200dFT.getReplyComment() != null) {
                                C1047690dGG c1047690dGG = c1047200dFT.k;
                                C1043750d9u c1043750d9u2 = c1047690dGG.i;
                                if (c1043750d9u2 != null) {
                                    c1043750d9u2.K = null;
                                }
                                if (c1047200dFT.l == null) {
                                    c1047200dFT.l = C1047380dFl.LIZ(c1047690dGG.b);
                                }
                                C1055180dSL c1055180dSL = c1047200dFT.l;
                                if (c1055180dSL != null) {
                                    c1055180dSL.c = null;
                                }
                            }
                            C1063530dfo.LIZLLL = false;
                        }
                        if (c1047200dFT.l == null) {
                            c1047200dFT.l = C1047380dFl.LIZ(c1047200dFT.k.b);
                        }
                        C1055180dSL c1055180dSL2 = c1047200dFT.l;
                        if (c1055180dSL2 != null) {
                            CommentRoot<?> commentRoot = c1047200dFT.k.d;
                            if (commentRoot != null) {
                                str = commentRoot.LIZ;
                            } else {
                                str = null;
                            }
                            if (c1047200dFT.getReplyComment() != null && (replyComment = c1047200dFT.getReplyComment()) != null) {
                                cid = replyComment.getCid();
                            }
                            InputContent inputContentZN = c1055180dSL2.ZN(str, cid, true);
                            if (inputContentZN != null) {
                                Editable editable = inputContentZN.LIZ;
                                if (C1047430dFq.LIZ()) {
                                    if (inputContentZN.LIZ != null) {
                                        InterfaceC1049520dJD interfaceC1049520dJDLJJIJLIJ2 = c1047200dFT.LJJIJLIJ();
                                        if (interfaceC1049520dJDLJJIJLIJ2 == null) {
                                            return;
                                        }
                                        Editable editable2 = inputContentZN.LIZ;
                                        Intrinsics.checkNotNull(editable2);
                                        interfaceC1049520dJDLJJIJLIJ2.LJIILIIL(editable2);
                                        return;
                                    }
                                    if (!inputContentZN.LIZIZ() || (interfaceC1049520dJDLJJIJLIJ = c1047200dFT.LJJIJLIJ()) == null) {
                                        return;
                                    }
                                    interfaceC1049520dJDLJJIJLIJ.p5(false);
                                    return;
                                }
                                if (editable != null && !C1047430dFq.LIZ()) {
                                    InterfaceC1049520dJD interfaceC1049520dJDLJJIJLIJ3 = c1047200dFT.LJJIJLIJ();
                                    if (interfaceC1049520dJDLJJIJLIJ3 == null) {
                                        return;
                                    }
                                    Editable editable3 = inputContentZN.LIZ;
                                    Intrinsics.checkNotNull(editable3);
                                    interfaceC1049520dJDLJJIJLIJ3.LJIILIIL(editable3);
                                    return;
                                }
                            }
                        }
                        InterfaceC1049520dJD interfaceC1049520dJDLJJIJLIJ4 = c1047200dFT.LJJIJLIJ();
                        if (interfaceC1049520dJDLJJIJLIJ4 == null) {
                            return;
                        }
                        interfaceC1049520dJDLJJIJLIJ4.LJ();
                        return;
                    }
                    return;
                }
                if (!(event instanceof C1047940dGf)) {
                    return;
                }
                this.LIZ.A1(((C1047940dGf) event).LIZ);
                C1040250d4G.LIZ = this.LIZ.k.d;
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
    }

    @Override // X.InterfaceC1048310dHG
    public final void tf(Comment comment, String str) {
        InterfaceC1044810dBc interfaceC1044810dBcLJJIJIIJI = LJJIJIIJI();
        if (interfaceC1044810dBcLJJIJIIJI != null) {
            interfaceC1044810dBcLJJIJIIJI.tf(comment, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1047200dFT(C1047690dGG cmtContext, C1039140d2T vm) {
        InterfaceC1046730dEi interfaceC1046730dEiFq0;
        super(cmtContext.b, cmtContext.e, vm);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.k = cmtContext;
        this.q = C214100lM.LIZ;
        LJJIJIL(cmtContext.h, false);
        Fragment fragment = this.f;
        if (fragment != null) {
            InterfaceC1038710d1m interfaceC1038710d1m = (InterfaceC1038710d1m) C1056400dUJ.LIZ(InterfaceC1038710d1m.class, fragment);
            if (interfaceC1038710d1m != null) {
                interfaceC1046730dEiFq0 = interfaceC1038710d1m.Fq0();
            } else {
                interfaceC1046730dEiFq0 = null;
            }
            this.j = interfaceC1046730dEiFq0;
        }
        CommentRoot<?> commentRoot = cmtContext.d;
        if (commentRoot != null) {
            A1(commentRoot);
            C1040250d4G.LIZ = commentRoot;
        }
        Fragment fragment2 = cmtContext.e;
        if (fragment2 != null) {
            C1056400dUJ.LIZLLL(InterfaceC1048310dHG.class, this, fragment2);
            C1056400dUJ.LIZLLL(InterfaceC1047500dFx.class, this, this.e);
            InterfaceC1047440dFr interfaceC1047440dFr = (InterfaceC1047440dFr) C1056400dUJ.LIZ(InterfaceC1047440dFr.class, fragment2);
            if (interfaceC1047440dFr != null) {
                interfaceC1047440dFr.pg0(new AbstractC1047660dGD() { // from class: X.0dFZ
                    @Override // X.AbstractC1047660dGD
                    public final void LIZIZ() {
                        this.LIZ.Uc0(false);
                    }

                    @Override // X.AbstractC1047660dGD
                    public final void LIZJ() {
                        this.LIZ.Vi();
                    }

                    @Override // X.AbstractC1047660dGD
                    public final void LIZ() {
                        long jLJFF;
                        final C1047200dFT c1047200dFT = this.LIZ;
                        final FragmentActivity fragmentActivity = c1047200dFT.k.b;
                        CommentNestedLayout commentNestedLayout = c1047200dFT.n;
                        if (commentNestedLayout != null) {
                            jLJFF = commentNestedLayout.LJFF(fragmentActivity, false) - 30;
                        } else {
                            jLJFF = 0;
                        }
                        RecyclerView recyclerView = c1047200dFT.i;
                        if (recyclerView != null) {
                            TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0dPj
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    long jLIZ;
                                    String str;
                                    C1047200dFT c1047200dFT2 = c1047200dFT;
                                    FragmentActivity fragmentActivity2 = fragmentActivity;
                                    CommentRoot<?> commentRoot2 = c1047200dFT2.k.d;
                                    if (commentRoot2 == null) {
                                        jLIZ = C1048150dH0.LIZ(commentRoot2, new C1048100dGv(), 0L, 4);
                                    } else {
                                        jLIZ = C1048150dH0.LIZ(commentRoot2, new C1048100dGv(), 0L, 4);
                                    }
                                    long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(jLIZ, 0L);
                                    CommentListState commentListState = new CommentListState(0);
                                    commentListState.LIZIZ = jCoerceAtLeast;
                                    CommentRoot<?> commentRoot3 = c1047200dFT2.k.d;
                                    if (commentRoot3 != null) {
                                        str = commentRoot3.LIZ;
                                    } else {
                                        str = null;
                                    }
                                    commentListState.LIZJ = str;
                                    commentListState.LIZLLL = str;
                                    fragmentActivity2.hashCode();
                                    C1057130dVU.LIZ(commentListState);
                                    C1056710dUo.LIZ(new C1053850dQC(c1047200dFT2.k, c1047200dFT2.f2849m));
                                    c1047200dFT2.f2849m = false;
                                    C1053900dQH c1053900dQH = ((C1053930dQK) ViewModelProviders.of(fragmentActivity).get(C1053930dQK.class)).a;
                                    int i = c1053900dQH.LIZIZ - 1;
                                    c1053900dQH.LIZIZ = i;
                                    if (i <= 0) {
                                        c1053900dQH.LIZ.setValue(Boolean.FALSE);
                                    }
                                }
                            }, jLJFF);
                        }
                        InterfaceC1049520dJD interfaceC1049520dJDLJJIJLIJ = c1047200dFT.LJJIJLIJ();
                        if (interfaceC1049520dJDLJJIJLIJ != null) {
                            interfaceC1049520dJDLJJIJLIJ.K7(null);
                        }
                    }
                });
            }
            InterfaceC1047300dFd interfaceC1047300dFd = (InterfaceC1047300dFd) C1056400dUJ.LIZ(InterfaceC1047300dFd.class, fragment2);
            if (interfaceC1047300dFd != null) {
                interfaceC1047300dFd.OC(new AbstractC1051160dLr() { // from class: X.0dFc
                    @Override // X.AbstractC1051160dLr
                    public final void LIZIZ() {
                    }

                    @Override // X.AbstractC1051160dLr
                    public final void LIZJ() {
                        InterfaceC1044830dBe interfaceC1044830dBeLJJIJ = this.LIZ.LJJIJ();
                        if (interfaceC1044830dBeLJJIJ != null) {
                            interfaceC1044830dBeLJJIJ.a50(0, this.LIZ.getReplyComment(), true);
                        }
                    }

                    @Override // X.AbstractC1051160dLr
                    public final void LJ(Comment comment) {
                        this.LIZ.dH(comment);
                    }

                    @Override // X.AbstractC1051160dLr
                    public final void LJI(int i, String str) {
                        this.LIZ.LLJJLIIIJLLLLLLLZ(i, str);
                    }

                    @Override // X.AbstractC1051160dLr
                    public final void LIZ(boolean z, CommentMobParameters commentMobParameters) {
                        InterfaceC1044830dBe interfaceC1044830dBeLJJIJ = this.LIZ.LJJIJ();
                        if (interfaceC1044830dBeLJJIJ != null) {
                            interfaceC1044830dBeLJJIJ.a50(0, this.LIZ.getReplyComment(), false);
                        }
                    }

                    @Override // X.AbstractC1051160dLr
                    public final void LIZLLL(Exception exc, int i, Comment comment) {
                        this.LIZ.eu0(exc, i, comment, false);
                    }
                });
            }
        }
        InterfaceC1049030dIQ interfaceC1049030dIQ = (InterfaceC1049030dIQ) C1056400dUJ.LIZ(InterfaceC1049030dIQ.class, cmtContext.b.getSupportFragmentManager().findFragmentByTag("comment_page"));
        this.n = interfaceC1049030dIQ != null ? interfaceC1049030dIQ.gh0() : null;
    }
}
