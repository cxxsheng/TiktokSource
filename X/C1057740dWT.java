package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.comment.experiment.CommentAnchorNewArchSetting;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.widgets.header.CommentHeaderWidget;
import com.ss.android.ugc.aweme.comment.widgets.headerrefactor.AbsCommentHeaderViewExt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dWT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057740dWT extends C1038650d1g<C1048420dHR, C1057120dVT> {
    public final C1057070dVO e;
    public WidgetManager f;
    public ViewGroup g;
    public final C1057770dWW h;
    public final CommentHeaderWidget i;
    public final C1057750dWU j;

    public final InterfaceC1057910dWk LJJIIJ(CommentRoot<?> commentRoot) {
        int i = C1052050dNI.LIZ[C1052020dNF.LJIIIIZZ(commentRoot).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return this.i;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return this.h;
            }
            return null;
        }
        return this.j;
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [X.0d1q, X.0dbG] */
    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        C1057770dWW c1057770dWW;
        View view;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.e0a);
        C1058840dYF c1058840dYF = this.e.LIZLLL;
        C1318760kJT c1318760kJTYk1 = C1318760kJT.Yk1(ViewModelProviders.of(c1058840dYF), c1058840dYF);
        WidgetManager widgetManagerOf = WidgetManager.of(c1058840dYF, rootView);
        this.f = widgetManagerOf;
        if (widgetManagerOf != null) {
            widgetManagerOf.setDataCenter(c1318760kJTYk1);
        }
        WidgetManager widgetManager = this.f;
        if (widgetManager != null) {
            widgetManager.load(R.id.e0a, this.i);
        }
        FragmentActivity fragmentActivity = this.e.LIZJ;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0dWc
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    C1057740dWT c1057740dWT = this.a;
                    WidgetManager widgetManager2 = c1057740dWT.f;
                    if (widgetManager2 != null) {
                        widgetManager2.unload(c1057740dWT.i);
                    }
                }
            });
        }
        final C1057770dWW c1057770dWW2 = this.h;
        C1058840dYF c1058840dYF2 = this.e.LIZLLL;
        ViewGroup viewGroup = this.g;
        c1057770dWW2.d = viewGroup;
        Iterator it = ((ArrayList) c1057770dWW2.a).iterator();
        while (true) {
            Context context = null;
            if (!it.hasNext()) {
                break;
            }
            AbsCommentHeaderViewExt absCommentHeaderViewExt = (AbsCommentHeaderViewExt) it.next();
            if (c1058840dYF2 != null) {
                context = c1058840dYF2.getContext();
            }
            InterfaceC1057970dWq interfaceC1057970dWq = new InterfaceC1057970dWq() { // from class: X.0dWe
                @Override // X.InterfaceC1057970dWq
                public final void LIZ() {
                    InterfaceC1057990dWs interfaceC1057990dWs = c1057770dWW2.b;
                    if (interfaceC1057990dWs != null) {
                        interfaceC1057990dWs.hide();
                    }
                }

                @Override // X.InterfaceC1057970dWq
                public final boolean LIZIZ(View view2) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    InterfaceC1058060dWz interfaceC1058060dWz = c1057770dWW2.c;
                    if (interfaceC1058060dWz == null || !interfaceC1058060dWz.LIZ()) {
                        return false;
                    }
                    return true;
                }
            };
            absCommentHeaderViewExt.c = context;
            absCommentHeaderViewExt.d = viewGroup;
            absCommentHeaderViewExt.e = interfaceC1057970dWq;
        }
        InterfaceC1057910dWk interfaceC1057910dWkLJJIIJ = LJJIIJ(this.e.LIZ);
        if ((interfaceC1057910dWkLJJIIJ instanceof C1057770dWW) && (c1057770dWW = (C1057770dWW) interfaceC1057910dWkLJJIIJ) != null && (view = c1057770dWW.d) != null) {
            view.setPadding(0, 0, 0, 0);
        }
        InterfaceC1057990dWs interfaceC1057990dWs = new InterfaceC1057990dWs() { // from class: X.0dWM
            @Override // X.InterfaceC1057990dWs
            public final void hide() {
                C1057270dVi c1057270dVi = InterfaceC1057080dVP.LIZ;
                C1058840dYF c1058840dYF3 = this.a.e.LIZLLL;
                c1057270dVi.getClass();
                InterfaceC1057080dVP interfaceC1057080dVPLIZ = C1057270dVi.LIZ(c1058840dYF3);
                if (interfaceC1057080dVPLIZ != null) {
                    interfaceC1057080dVPLIZ.jz("other_type");
                }
            }
        };
        this.i.k = interfaceC1057990dWs;
        this.h.b = interfaceC1057990dWs;
        if (!this.e.LIZ()) {
            final C1057070dVO c1057070dVO = this.e;
            InterfaceC1058060dWz interfaceC1058060dWz = new InterfaceC1058060dWz() { // from class: X.0dWY
                @Override // X.InterfaceC1058060dWz
                public final boolean LIZ() {
                    int roomType;
                    if (c1057070dVO.LIZIZ.getFeedLiveShareParams() != null) {
                        C14BS c14bs = C14BS.LIZIZ;
                        InterfaceC1668290tPE interfaceC1668290tPELJII = c14bs.LJII();
                        FeedLiveShareParams feedLiveShareParams = c1057070dVO.LIZIZ.getFeedLiveShareParams();
                        if (feedLiveShareParams != null) {
                            roomType = feedLiveShareParams.getRoomType();
                        } else {
                            roomType = 0;
                        }
                        if (interfaceC1668290tPELJII.LLLIIIIL(roomType)) {
                            if (c1057070dVO.LIZJ != null) {
                                c14bs.LJIIJJI().LJ(c1057070dVO.LIZJ);
                                return true;
                            }
                            return true;
                        }
                    }
                    return false;
                }
            };
            this.i.j = interfaceC1058060dWz;
            this.h.c = interfaceC1058060dWz;
        }
        if (((Boolean) CommentAnchorNewArchSetting.LIZ.getValue()).booleanValue()) {
            InterfaceC1060840dbT interfaceC1060840dbT = new InterfaceC1060840dbT() { // from class: X.0dWV
                @Override // X.InterfaceC1060840dbT
                public final void LIZ() {
                    C1057270dVi c1057270dVi = InterfaceC1057080dVP.LIZ;
                    C1058840dYF c1058840dYF3 = this.LIZ.e.LIZLLL;
                    c1057270dVi.getClass();
                    InterfaceC1057080dVP interfaceC1057080dVPLIZ = C1057270dVi.LIZ(c1058840dYF3);
                    if (interfaceC1057080dVPLIZ != null) {
                        interfaceC1057080dVPLIZ.jz("other_type");
                    }
                }

                @Override // X.InterfaceC1060840dbT
                public final boolean LIZIZ(View view2) {
                    int roomType;
                    Intrinsics.checkNotNullParameter(view2, "view");
                    if (NoDoubleClickUtils.isDoubleClick(view2)) {
                        return true;
                    }
                    if (this.LIZ.e.LIZIZ.getFeedLiveShareParams() != null) {
                        C14BS c14bs = C14BS.LIZIZ;
                        InterfaceC1668290tPE interfaceC1668290tPELJII = c14bs.LJII();
                        FeedLiveShareParams feedLiveShareParams = this.LIZ.e.LIZIZ.getFeedLiveShareParams();
                        if (feedLiveShareParams != null) {
                            roomType = feedLiveShareParams.getRoomType();
                        } else {
                            roomType = 0;
                        }
                        if (interfaceC1668290tPELJII.LLLIIIIL(roomType)) {
                            if (this.LIZ.e.LIZJ != null) {
                                c14bs.LJIIJJI().LJ(this.LIZ.e.LIZJ);
                            }
                            return true;
                        }
                    }
                    return false;
                }
            };
            C1057750dWU c1057750dWU = this.j;
            c1057750dWU.getClass();
            c1057750dWU.b = interfaceC1060840dbT;
            C1057750dWU c1057750dWU2 = this.j;
            C1057070dVO c1057070dVO2 = this.e;
            final C1059250dYu c1059250dYu = new C1059250dYu(c1057070dVO2.LIZLLL, c1057070dVO2.LIZJ);
            ViewGroup viewGroup2 = this.g;
            c1057750dWU2.getClass();
            ?? r0 = new AbstractC1038750d1q<C1060720dbH, C1060730dbI>(c1059250dYu) { // from class: X.0dbG
                public final C1059250dYu LJ;

                @Override // X.AbstractC1038750d1q
                public final LifecycleOwner LJII() {
                    C1059250dYu c1059250dYu2 = this.LJ;
                    Fragment fragment = c1059250dYu2.LIZIZ;
                    if (fragment == null) {
                        return c1059250dYu2.LIZ;
                    }
                    return fragment;
                }

                @Override // X.AbstractC1038750d1q
                public final StateViewModel LJ() {
                    return new C1060730dbI(this.LJ, new C1060720dbH(null, false, false, null, null, null, null, null));
                }

                {
                    Intrinsics.checkNotNullParameter(c1059250dYu, "context");
                    this.LJ = c1059250dYu;
                }

                @Override // X.AbstractC1038750d1q
                public final UIModule LIZLLL(StateViewModel stateViewModel) {
                    C1060730dbI viewModel = (C1060730dbI) stateViewModel;
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    return new C1060690dbE(this.LJ, viewModel);
                }
            };
            c1057750dWU2.a = r0;
            if (viewGroup2 != null) {
                r0.LJIIIIZZ(viewGroup2);
                c1057750dWU2.c = viewGroup2;
            }
            C1060710dbG c1060710dbG = c1057750dWU2.a;
            if (c1060710dbG != null) {
                c1060710dbG.LJFF(new C1060780dbN(c1057750dWU2.b));
            }
        }
        C1057070dVO c1057070dVO3 = this.e;
        LJJIIZI(c1057070dVO3.LIZIZ, c1057070dVO3.LIZ, true);
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0dWL
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1047950dGg) {
                    C1057740dWT c1057740dWT = this.LIZ;
                    C1047950dGg c1047950dGg = (C1047950dGg) event;
                    boolean z = c1047950dGg.LIZIZ;
                    c1057740dWT.LJJIIZI(c1047950dGg.LIZ, c1057740dWT.e.LIZ, z);
                    return;
                }
                if (!(event instanceof C1057160dVX)) {
                    return;
                }
                C1057740dWT c1057740dWT2 = this.LIZ;
                C1057160dVX c1057160dVX = (C1057160dVX) event;
                Boolean boolValueOf = Boolean.valueOf(c1057160dVX.LIZ);
                c1057740dWT2.getClass();
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    ViewGroup viewGroup3 = c1057740dWT2.g;
                    if (viewGroup3 != null) {
                        viewGroup3.setAlpha(1.0f);
                    }
                    ViewGroup viewGroup4 = c1057740dWT2.g;
                    if (viewGroup4 != null) {
                        C1044620dBJ.LJJJLL(viewGroup4, -2);
                    }
                }
                C1057750dWU c1057750dWU3 = this.LIZ.j;
                boolean z2 = c1057160dVX.LIZ;
                C1060710dbG c1060710dbG2 = c1057750dWU3.a;
                if (c1060710dbG2 == null) {
                    return;
                }
                c1060710dbG2.LJFF(new C1057160dVX(z2));
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1057740dWT(C1057070dVO cmtContext, C1057120dVT viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
        this.h = new C1057770dWW();
        this.i = new CommentHeaderWidget();
        this.j = new C1057750dWU();
        C1056400dUJ.LIZLLL(InterfaceC1057350dVq.class, new InterfaceC1057350dVq() { // from class: X.0dWb
            @Override // X.InterfaceC1057350dVq
            public final int ku(C1032050cr2 headerParam) {
                Intrinsics.checkNotNullParameter(headerParam, "headerParam");
                C1057740dWT c1057740dWT = this.a;
                c1057740dWT.getClass();
                InterfaceC1057910dWk interfaceC1057910dWkLJJIIJ = c1057740dWT.LJJIIJ(headerParam.LIZ);
                if (interfaceC1057910dWkLJJIIJ != null) {
                    return interfaceC1057910dWkLJJIIJ.LJIILIIL(c1057740dWT.e.LIZJ, headerParam);
                }
                return 0;
            }
        }, cmtContext.LIZLLL);
    }

    public final void LJJIIJZLJL(C1032050cr2 c1032050cr2, boolean z) {
        InterfaceC1057910dWk interfaceC1057910dWkLJJIIJ = LJJIIJ(c1032050cr2.LIZ);
        if (interfaceC1057910dWkLJJIIJ instanceof C1057750dWU) {
            C1060710dbG c1060710dbG = this.j.a;
            if (c1060710dbG != null) {
                c1060710dbG.LJFF(C1060830dbS.LIZ);
            }
        } else if (interfaceC1057910dWkLJJIIJ instanceof C1057770dWW) {
            this.i.LJJIIZI();
        } else if (interfaceC1057910dWkLJJIIJ instanceof CommentHeaderWidget) {
            this.h.LIZIZ();
        }
        if (interfaceC1057910dWkLJJIIJ != null) {
            interfaceC1057910dWkLJJIIJ.LJI(c1032050cr2, z);
        }
    }

    public final void LJJIIZI(VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot, boolean z) {
        CommonAnchorStruct commonAnchorStruct;
        int i = 0;
        if (z && videoCommentPageParam != null && videoCommentPageParam.isFromPreload()) {
            C1053000dOp.LJI("PageFragment#updateData: return");
            return;
        }
        if (((Boolean) CommentAnchorNewArchSetting.LIZ.getValue()).booleanValue() && (z || !C1053860dQD.LIZ(videoCommentPageParam, commentRoot))) {
            this.i.LJJIIZI();
            this.h.LIZIZ();
            C1060710dbG c1060710dbG = this.j.a;
            if (c1060710dbG != null) {
                c1060710dbG.LJFF(C1060830dbS.LIZ);
            }
        }
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        Aweme awemeLIZIZ2 = null;
        if (awemeLIZIZ != null) {
            commonAnchorStruct = awemeLIZIZ.commonAnchor;
        } else {
            commonAnchorStruct = null;
        }
        C1060760dbL.LIZ(commonAnchorStruct, true, 4);
        InterfaceC1057910dWk interfaceC1057910dWkLJJIIJ = LJJIIJ(commentRoot);
        if (!(interfaceC1057910dWkLJJIIJ instanceof C1057750dWU) && !(interfaceC1057910dWkLJJIIJ instanceof C1057770dWW)) {
            if (interfaceC1057910dWkLJJIIJ instanceof CommentHeaderWidget) {
                if (z) {
                    LJJIIJZLJL(new C1032050cr2(videoCommentPageParam, commentRoot), true);
                    ViewGroup viewGroup = this.g;
                    if (viewGroup != null) {
                        CommentDependService.Companion.getClass();
                        CommentDependService commentDependServiceCreateCommentDependServicebyMonsterPlugin = CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false);
                        if (commentRoot != null) {
                            awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot);
                        }
                        if (commentDependServiceCreateCommentDependServicebyMonsterPlugin.isShowBarrage(videoCommentPageParam, awemeLIZIZ2) || !C1053860dQD.LIZ(videoCommentPageParam, commentRoot)) {
                            i = 8;
                        }
                        viewGroup.setVisibility(i);
                        return;
                    }
                    return;
                }
                if (C1053860dQD.LIZ(videoCommentPageParam, commentRoot)) {
                    LJJIIJZLJL(new C1032050cr2(videoCommentPageParam, commentRoot), false);
                    return;
                }
                ViewGroup viewGroup2 = this.g;
                if (viewGroup2 == null) {
                    return;
                }
                viewGroup2.setVisibility(8);
                return;
            }
            if (!z) {
                return;
            }
            this.i.LJJIIZI();
            this.h.LIZIZ();
            C1060710dbG c1060710dbG2 = this.j.a;
            if (c1060710dbG2 == null) {
                return;
            }
            c1060710dbG2.LJFF(C1060830dbS.LIZ);
            return;
        }
        LJJIIJZLJL(new C1032050cr2(videoCommentPageParam, commentRoot), z);
    }
}
