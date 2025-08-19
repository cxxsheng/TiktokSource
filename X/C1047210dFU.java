package X;

import android.app.Activity;
import android.text.Editable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.experiment.AdCommentRefreshDisableExp;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.adapter.CommentAdapterMobs;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentListState;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListActionListener;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

@Deprecated(message = "后续会废弃，有修改请同步CommentListNewUiModule")
/* renamed from: X.0dFU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047210dFU extends C1038650d1g<C1037380czd, C1039130d2S> implements InterfaceC1048310dHG {
    public final C1047690dGG e;
    public RecyclerView f;
    public C1047180dFR g;
    public final C1043750d9u h;
    public C1055180dSL i;
    public boolean j;
    public final C1047470dFu k;
    public CommentNestedLayout l;

    @Override // X.InterfaceC1048310dHG
    public final RecyclerView LJIJI() {
        return this.f;
    }

    public final InterfaceC1049520dJD LJJIIJ() {
        C1043750d9u c1043750d9u = this.e.i;
        if (c1043750d9u != null) {
            return c1043750d9u.G;
        }
        return null;
    }

    public final Comment getReplyComment() {
        C1043750d9u c1043750d9u = this.e.i;
        if (c1043750d9u != null) {
            return c1043750d9u.K;
        }
        return null;
    }

    @Override // X.InterfaceC1048310dHG
    public final void xA() {
        C1047230dFW c1047230dFW;
        Fragment fragment;
        InterfaceC1047420dFp interfaceC1047420dFp;
        AbstractC1045160dCB abstractC1045160dCB;
        C1047180dFR c1047180dFR = this.g;
        if (c1047180dFR != null && (c1047230dFW = c1047180dFR.LJI) != null) {
            CommentListRecyclerViewModel commentListRecyclerViewModel = c1047180dFR.LJIIJ;
            if (commentListRecyclerViewModel != null && (abstractC1045160dCB = commentListRecyclerViewModel.h) != null) {
                C1045760dD9 event = C1045760dD9.LIZIZ;
                Intrinsics.checkNotNullParameter(event, "event");
                abstractC1045160dCB.LIZJ(event);
            }
            CommentViewDelegate commentViewDelegate = c1047180dFR.LJIIIZ;
            if (commentViewDelegate != null) {
                commentViewDelegate.showLoadEmpty();
            }
            c1047180dFR.LIZLLL.forceRefresh(true);
            VideoCommentPageParam videoCommentPageParam = c1047180dFR.LIZLLL;
            videoCommentPageParam.setInsertCids("", videoCommentPageParam.showReplyWithInsertCid(), c1047180dFR.LIZLLL.isForceOpenReply());
            if (c1047180dFR.LIZLLL != null && (fragment = c1047230dFW.g) != null && (interfaceC1047420dFp = (InterfaceC1047420dFp) C1056400dUJ.LIZ(InterfaceC1047420dFp.class, fragment)) != null) {
                interfaceC1047420dFp.pa1(c1047230dFW.e);
            }
        }
    }

    @Override // X.InterfaceC1048310dHG
    public final void v9(Comment comment) {
        CommentViewDelegate commentViewDelegate;
        C1047180dFR c1047180dFR = this.g;
        if (c1047180dFR != null && (commentViewDelegate = c1047180dFR.LJIIIZ) != null) {
            commentViewDelegate.LJIIIZ(comment);
        }
    }

    @Override // X.InterfaceC1048310dHG
    public final void xf(CommentResponse commentResponse) {
        this.j = true;
        C1047180dFR c1047180dFR = this.g;
        if (c1047180dFR != null) {
            c1047180dFR.LJFF(commentResponse);
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        C1047230dFW c1047230dFW;
        CommentViewDelegate commentViewDelegate;
        C1044760dBX c1044760dBX;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.rou);
        FpsMonitorFactory.Companion.create("comment_list").startRecyclerView(this.f);
        C1047180dFR c1047180dFR = this.g;
        if (c1047180dFR != null) {
            RecyclerView recyclerView = this.f;
            CommentListModuleState commentListModuleState = new CommentListModuleState(CollectionsKt__CollectionsKt.emptyList());
            commentListModuleState.LJIIIZ = "DEFAULT";
            CommentListRecyclerViewModel commentListRecyclerViewModel = new CommentListRecyclerViewModel(commentListModuleState);
            commentListRecyclerViewModel.ol1(this.e);
            c1047180dFR.LIZ(recyclerView, commentListRecyclerViewModel);
        }
        C1047180dFR c1047180dFR2 = this.g;
        if (c1047180dFR2 != null && (c1047230dFW = c1047180dFR2.LJI) != null && (commentViewDelegate = c1047230dFW.k) != null && (c1044760dBX = commentViewDelegate.k) != null && (baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ()) != null) {
            baseCommentAdapterLJJIIJ.setShowFooter(true);
        }
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0dFf
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) {
                C1047180dFR c1047180dFR3;
                Boolean boolValueOf;
                String str;
                InterfaceC1049520dJD interfaceC1049520dJDLJJIIJ;
                Comment replyComment;
                C1047230dFW c1047230dFW2;
                CommentViewDelegate commentViewDelegate2;
                C1044760dBX c1044760dBX2;
                BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ2;
                Intrinsics.checkNotNullParameter(event, "event");
                String cid = null;
                if (event instanceof C1047950dGg) {
                    C1047210dFU c1047210dFU = this.LIZ;
                    C1047950dGg c1047950dGg = (C1047950dGg) event;
                    VideoCommentPageParam videoCommentPageParam = c1047950dGg.LIZ;
                    boolean z = c1047950dGg.LIZIZ;
                    C1047180dFR c1047180dFR4 = c1047210dFU.g;
                    if (c1047180dFR4 != null && (c1047230dFW2 = c1047180dFR4.LJI) != null && (commentViewDelegate2 = c1047230dFW2.k) != null && (c1044760dBX2 = commentViewDelegate2.k) != null && (baseCommentAdapterLJJIIJ2 = c1044760dBX2.LJJIIJ()) != null) {
                        baseCommentAdapterLJJIIJ2.setShowFooter(true);
                    }
                    C1047180dFR c1047180dFR5 = c1047210dFU.g;
                    if (c1047180dFR5 != null) {
                        c1047180dFR5.LJIIJ(videoCommentPageParam, true);
                    }
                    if (!z) {
                        RecyclerView recyclerView2 = c1047210dFU.f;
                        if (recyclerView2 != null && recyclerView2.getChildCount() == 0) {
                            return;
                        }
                        if (videoCommentPageParam != null) {
                            boolValueOf = Boolean.valueOf(videoCommentPageParam.isAd());
                        } else {
                            boolValueOf = null;
                        }
                        if (!AdCommentRefreshDisableExp.LIZ(boolValueOf) && c1047210dFU.h.f2841J) {
                            return;
                        }
                        if (C1063530dfo.LIZLLL) {
                            if (c1047210dFU.getReplyComment() != null) {
                                C1047690dGG c1047690dGG = c1047210dFU.e;
                                C1043750d9u c1043750d9u = c1047690dGG.i;
                                if (c1043750d9u != null) {
                                    c1043750d9u.K = null;
                                }
                                if (c1047210dFU.i == null) {
                                    c1047210dFU.i = C1047380dFl.LIZ(c1047690dGG.b);
                                }
                                C1055180dSL c1055180dSL = c1047210dFU.i;
                                if (c1055180dSL != null) {
                                    c1055180dSL.c = null;
                                }
                            }
                            C1063530dfo.LIZLLL = false;
                        }
                        if (c1047210dFU.i == null) {
                            c1047210dFU.i = C1047380dFl.LIZ(c1047210dFU.e.b);
                        }
                        C1055180dSL c1055180dSL2 = c1047210dFU.i;
                        if (c1055180dSL2 != null) {
                            CommentRoot<?> commentRoot = c1047210dFU.e.d;
                            if (commentRoot != null) {
                                str = commentRoot.LIZ;
                            } else {
                                str = null;
                            }
                            if (c1047210dFU.getReplyComment() != null && (replyComment = c1047210dFU.getReplyComment()) != null) {
                                cid = replyComment.getCid();
                            }
                            InputContent inputContentZN = c1055180dSL2.ZN(str, cid, true);
                            if (inputContentZN != null) {
                                Editable editable = inputContentZN.LIZ;
                                if (C1047430dFq.LIZ()) {
                                    if (inputContentZN.LIZ != null) {
                                        InterfaceC1049520dJD interfaceC1049520dJDLJJIIJ2 = c1047210dFU.LJJIIJ();
                                        if (interfaceC1049520dJDLJJIIJ2 == null) {
                                            return;
                                        }
                                        Editable editable2 = inputContentZN.LIZ;
                                        Intrinsics.checkNotNull(editable2);
                                        interfaceC1049520dJDLJJIIJ2.LJIILIIL(editable2);
                                        return;
                                    }
                                    if (!inputContentZN.LIZIZ() || (interfaceC1049520dJDLJJIIJ = c1047210dFU.LJJIIJ()) == null) {
                                        return;
                                    }
                                    interfaceC1049520dJDLJJIIJ.p5(false);
                                    return;
                                }
                                if (editable != null && !C1047430dFq.LIZ()) {
                                    InterfaceC1049520dJD interfaceC1049520dJDLJJIIJ3 = c1047210dFU.LJJIIJ();
                                    if (interfaceC1049520dJDLJJIIJ3 == null) {
                                        return;
                                    }
                                    Editable editable3 = inputContentZN.LIZ;
                                    Intrinsics.checkNotNull(editable3);
                                    interfaceC1049520dJDLJJIIJ3.LJIILIIL(editable3);
                                    return;
                                }
                            }
                        }
                        InterfaceC1049520dJD interfaceC1049520dJDLJJIIJ4 = c1047210dFU.LJJIIJ();
                        if (interfaceC1049520dJDLJJIIJ4 == null) {
                            return;
                        }
                        interfaceC1049520dJDLJJIIJ4.LJ();
                        return;
                    }
                    return;
                }
                if (event instanceof C1047940dGf) {
                    C1047210dFU c1047210dFU2 = this.LIZ;
                    CommentRoot<?> commentRoot2 = ((C1047940dGf) event).LIZ;
                    C1047180dFR c1047180dFR6 = c1047210dFU2.g;
                    if (c1047180dFR6 == null) {
                        return;
                    }
                    c1047180dFR6.LJIIIZ(commentRoot2);
                    return;
                }
                if (!(event instanceof C1057430dVy) || (c1047180dFR3 = this.LIZ.g) == null) {
                    return;
                }
                EventBusWrapper.unregister(c1047180dFR3);
                if (c1047180dFR3.LJI == null) {
                    return;
                }
                C1040250d4G.LIZ = null;
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
    }

    @Override // X.InterfaceC1048310dHG
    public final void tf(Comment comment, String enterMethod) {
        CommentViewDelegate commentViewDelegate;
        C1044760dBX c1044760dBX;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        CommentAdapterMobs commentAdapterMobsLLLLZLLLI;
        C1047180dFR c1047180dFR = this.g;
        if (c1047180dFR != null && (commentViewDelegate = c1047180dFR.LJIIIZ) != null && (c1044760dBX = commentViewDelegate.k) != null && (baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ()) != null && (commentAdapterMobsLLLLZLLLI = baseCommentAdapterLJJIIJ.LLLLZLLLI()) != null) {
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            commentAdapterMobsLLLLZLLLI.LJIIIIZZ(comment, enterMethod, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0dFu] */
    public C1047210dFU(C1047690dGG cmtContext, C1039130d2S viewModel) {
        C1047180dFR c1047180dFR;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
        InterfaceC1046730dEi interfaceC1046730dEiFq0;
        InterfaceC1038710d1m interfaceC1038710d1m;
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
        Fragment fragment = cmtContext.e;
        Intrinsics.checkNotNull(fragment);
        this.h = C1037980d0b.LIZ(fragment);
        this.k = new InterfaceC1047500dFx() { // from class: X.0dFu
        };
        C1047180dFR c1047180dFR2 = new C1047180dFR(0, cmtContext.e, cmtContext.b);
        this.g = c1047180dFR2;
        c1047180dFR2.LJIIJ(cmtContext.h, false);
        C1047180dFR c1047180dFR3 = this.g;
        if (c1047180dFR3 != null) {
            C1043750d9u c1043750d9u = cmtContext.i;
            if (c1043750d9u != null) {
                interfaceC2238708j8 = c1043750d9u.I;
            } else {
                interfaceC2238708j8 = null;
            }
            C1047230dFW c1047230dFW = c1047180dFR3.LJI;
            if (c1047230dFW != null) {
                c1047230dFW.i = interfaceC2238708j8;
                CommentListActionListener commentListActionListener = c1047230dFW.j;
                if (commentListActionListener != null) {
                    commentListActionListener.h = interfaceC2238708j8;
                }
            }
            Fragment fragment2 = cmtContext.e;
            if (fragment2 != null && (interfaceC1038710d1m = (InterfaceC1038710d1m) C1056400dUJ.LIZ(InterfaceC1038710d1m.class, fragment2)) != null) {
                interfaceC1046730dEiFq0 = interfaceC1038710d1m.Fq0();
            } else {
                interfaceC1046730dEiFq0 = null;
            }
            c1047180dFR3.LJIIIIZZ(interfaceC1046730dEiFq0);
        }
        CommentRoot<?> commentRoot = cmtContext.d;
        if (commentRoot != null && (c1047180dFR = this.g) != null) {
            c1047180dFR.LJIIIZ(commentRoot);
        }
        Fragment fragment3 = cmtContext.e;
        if (fragment3 != null) {
            C1056400dUJ.LIZLLL(InterfaceC1048310dHG.class, this, fragment3);
            FragmentActivity activity = fragment3.getActivity();
            if (activity != null) {
                C1056400dUJ.LIZLLL(InterfaceC1047500dFx.class, this.k, activity);
            }
            InterfaceC1047440dFr interfaceC1047440dFr = (InterfaceC1047440dFr) C1056400dUJ.LIZ(InterfaceC1047440dFr.class, fragment3);
            if (interfaceC1047440dFr != null) {
                interfaceC1047440dFr.pg0(new AbstractC1047660dGD() { // from class: X.0dFY
                    @Override // X.AbstractC1047660dGD
                    public final void LIZIZ() {
                        C1047180dFR c1047180dFR4 = this.LIZ.g;
                        if (c1047180dFR4 != null) {
                            c1047180dFR4.LJI(false);
                        }
                    }

                    @Override // X.AbstractC1047660dGD
                    public final void LIZJ() {
                        C1047180dFR c1047180dFR4 = this.LIZ.g;
                        if (c1047180dFR4 != null) {
                            c1047180dFR4.LJI(true);
                            int i = C1289590jYQ.LIZIZ;
                            FpsMonitorFactory.LIZ("transition_comment").LJII(1000L);
                        }
                    }

                    @Override // X.AbstractC1047660dGD
                    public final void LIZ() {
                        long jLJFF;
                        final C1047210dFU c1047210dFU = this.LIZ;
                        final FragmentActivity fragmentActivity = c1047210dFU.e.b;
                        CommentNestedLayout commentNestedLayout = c1047210dFU.l;
                        if (commentNestedLayout != null) {
                            jLJFF = commentNestedLayout.LJFF(fragmentActivity, false) - 30;
                        } else {
                            jLJFF = 0;
                        }
                        RecyclerView recyclerView = c1047210dFU.f;
                        if (recyclerView != null) {
                            TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0dPh
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    long jLIZ;
                                    FragmentActivity fragmentActivity2;
                                    C1047210dFU c1047210dFU2 = c1047210dFU;
                                    Activity activity2 = fragmentActivity;
                                    CommentRoot<?> commentRoot2 = c1047210dFU2.e.d;
                                    if (commentRoot2 == null) {
                                        jLIZ = C1048150dH0.LIZ(commentRoot2, new C1048100dGv(), 0L, 4);
                                    } else {
                                        jLIZ = C1048150dH0.LIZ(commentRoot2, new C1048100dGv(), 0L, 4);
                                    }
                                    long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(jLIZ, 0L);
                                    CommentListState commentListState = new CommentListState(0);
                                    commentListState.LIZIZ = jCoerceAtLeast;
                                    CommentRoot<?> commentRoot3 = c1047210dFU2.e.d;
                                    String str = null;
                                    if (commentRoot3 != null) {
                                        str = commentRoot3.LIZ;
                                    }
                                    commentListState.LIZJ = str;
                                    commentListState.LIZLLL = str;
                                    activity2.hashCode();
                                    C1057130dVU.LIZ(commentListState);
                                    C1056710dUo.LIZ(new C1053850dQC(c1047210dFU2.e, c1047210dFU2.j));
                                    c1047210dFU2.j = false;
                                    Activity activity3 = fragmentActivity;
                                    if ((activity3 instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) activity3) != null) {
                                        C1053900dQH c1053900dQH = ((C1053930dQK) ViewModelProviders.of(fragmentActivity2).get(C1053930dQK.class)).a;
                                        int i = c1053900dQH.LIZIZ - 1;
                                        c1053900dQH.LIZIZ = i;
                                        if (i <= 0) {
                                            c1053900dQH.LIZ.setValue(Boolean.FALSE);
                                        }
                                    }
                                }
                            }, jLJFF);
                        }
                        InterfaceC1049520dJD interfaceC1049520dJDLJJIIJ = c1047210dFU.LJJIIJ();
                        if (interfaceC1049520dJDLJJIIJ != null) {
                            interfaceC1049520dJDLJJIIJ.K7(null);
                        }
                    }
                });
            }
            InterfaceC1047300dFd interfaceC1047300dFd = (InterfaceC1047300dFd) C1056400dUJ.LIZ(InterfaceC1047300dFd.class, fragment3);
            if (interfaceC1047300dFd != null) {
                interfaceC1047300dFd.OC(new AbstractC1051160dLr() { // from class: X.0dFe
                    @Override // X.AbstractC1051160dLr
                    public final void LIZIZ() {
                    }

                    @Override // X.AbstractC1051160dLr
                    public final void LIZJ() {
                        C1047210dFU c1047210dFU = this.LIZ;
                        C1047180dFR c1047180dFR4 = c1047210dFU.g;
                        if (c1047180dFR4 != null) {
                            c1047180dFR4.LJII(0, c1047210dFU.getReplyComment(), true);
                        }
                    }

                    @Override // X.AbstractC1051160dLr
                    public final void LJ(Comment comment) {
                        C1047180dFR c1047180dFR4 = this.LIZ.g;
                        if (c1047180dFR4 != null) {
                            c1047180dFR4.LIZLLL(comment);
                        }
                    }

                    @Override // X.AbstractC1051160dLr
                    public final void LIZ(boolean z, CommentMobParameters commentMobParameters) {
                        C1047210dFU c1047210dFU = this.LIZ;
                        C1047180dFR c1047180dFR4 = c1047210dFU.g;
                        if (c1047180dFR4 != null) {
                            c1047180dFR4.LJII(0, c1047210dFU.getReplyComment(), false);
                        }
                    }

                    @Override // X.AbstractC1051160dLr
                    public final void LJI(int i, String str) {
                        C1047180dFR c1047180dFR4 = this.LIZ.g;
                        if (c1047180dFR4 != null) {
                            c1047180dFR4.LJ(i, str);
                        }
                    }

                    @Override // X.AbstractC1051160dLr
                    public final void LIZLLL(Exception exc, int i, Comment comment) {
                        C1047180dFR c1047180dFR4 = this.LIZ.g;
                        if (c1047180dFR4 != null) {
                            c1047180dFR4.LIZJ(exc, i, comment, false);
                        }
                    }
                });
            }
        }
        InterfaceC1049030dIQ interfaceC1049030dIQ = (InterfaceC1049030dIQ) C1056400dUJ.LIZ(InterfaceC1049030dIQ.class, cmtContext.b.getSupportFragmentManager().findFragmentByTag("comment_page"));
        this.l = interfaceC1049030dIQ != null ? interfaceC1049030dIQ.gh0() : null;
    }
}
