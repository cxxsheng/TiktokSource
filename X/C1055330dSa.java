package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.WatermarkVersion;
import com.ss.android.ugc.aweme.comment.ui.page.CommentPageModule;
import com.ss.android.ugc.aweme.comment.ui.page.CommentPageViewModel;
import com.ss.android.ugc.aweme.comment.ui.page.manager.CommentManagerEntranceModule;
import com.ss.android.ugc.aweme.comment.ui.page.manager.CommentManagerEntranceViewModel;
import com.ss.android.ugc.aweme.comment.ui.page.pad.CommentPadModule;
import com.ss.android.ugc.aweme.comment.ui.page.preload.CommentPreloadViewModel;
import com.ss.android.ugc.aweme.comment.ui.page.tab.CommentPageTabModule;
import com.ss.android.ugc.aweme.comment.ui.page.watermark.CommentWatermarkHelper;
import com.ss.android.ugc.aweme.comment.util.CmtPlayController;
import com.ss.android.ugc.aweme.experiment.CommentEvaluatePageBuildExp;
import com.ss.android.ugc.aweme.experiment.CommentSettingsForWatermark;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFixedMagnifierExperiment;
import com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.service.SearchEntranceServiceImpl;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055330dSa extends AbstractC1037250czQ {
    public final C1057070dVO LJ;

    @Override // X.AbstractC1038750d1q
    public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
        final C1057070dVO c1057070dVO = this.LJ;
        List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new AbstractC1038750d1q<C961850b1o, CommentPageViewModel>(c1057070dVO) { // from class: X.0dVN
            public final C1057070dVO LJ;

            /* JADX WARN: Type inference failed for: r1v0, types: [X.0b1o] */
            @Override // X.AbstractC1038750d1q
            public final StateViewModel LJ() {
                C1057070dVO c1057070dVO2 = this.LJ;
                return new CommentPageViewModel(c1057070dVO2, new InterfaceC374110Ees(c1057070dVO2.LIZIZ) { // from class: X.0b1o
                    public final VideoCommentPageParam LIZ;
                    public final AbstractC1056970dVE LIZIZ;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C961850b1o)) {
                            return false;
                        }
                        C961850b1o c961850b1o = (C961850b1o) obj;
                        return Intrinsics.areEqual(this.LIZ, c961850b1o.LIZ) && Intrinsics.areEqual(this.LIZIZ, c961850b1o.LIZIZ);
                    }

                    public final int hashCode() {
                        int iHashCode = this.LIZ.hashCode() * 31;
                        AbstractC1056970dVE abstractC1056970dVE = this.LIZIZ;
                        return iHashCode + (abstractC1056970dVE == null ? 0 : abstractC1056970dVE.hashCode());
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CommentPageState(pageParam=");
                        sb.append(this.LIZ);
                        sb.append(", pageEvent=");
                        sb.append(this.LIZIZ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        Intrinsics.checkNotNullParameter(pageParam, "pageParam");
                        this.LIZ = pageParam;
                        this.LIZIZ = null;
                    }
                });
            }

            @Override // X.AbstractC1038750d1q
            public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                ISearchEntranceService iSearchEntranceServiceLIZ;
                AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> commentPageSearchComponent;
                ArrayList arrayList = new ArrayList();
                final C1057070dVO c1057070dVO2 = this.LJ;
                arrayList.add(new AbstractC1037250czQ(c1057070dVO2) { // from class: X.0dVp
                    public final C1057070dVO LJ;

                    @Override // X.AbstractC1037250czQ, X.AbstractC1038750d1q
                    public final /* bridge */ /* synthetic */ StateViewModel LJ() {
                        return LJ();
                    }

                    @Override // X.AbstractC1037250czQ
                    /* renamed from: LJIIJJI */
                    public final C1038850d20 LJ() {
                        return new CommentPreloadViewModel(this.LJ);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1057070dVO2, "cmtContext");
                        this.LJ = c1057070dVO2;
                    }
                });
                final C1057070dVO c1057070dVO3 = this.LJ;
                arrayList.add(new AbstractC1037250czQ(c1057070dVO3) { // from class: X.0dVn
                    public final C1057070dVO LJ;

                    @Override // X.AbstractC1037250czQ, X.AbstractC1038750d1q
                    public final /* bridge */ /* synthetic */ StateViewModel LJ() {
                        return LJ();
                    }

                    @Override // X.AbstractC1037250czQ
                    /* renamed from: LJIIJJI */
                    public final C1038850d20 LJ() {
                        final C1057070dVO c1057070dVO4 = this.LJ;
                        return new C1038850d20(c1057070dVO4) { // from class: X.0dVo
                            public final C1057070dVO g;
                            public CmtPlayController h;

                            {
                                Fragment fragmentCd;
                                Intrinsics.checkNotNullParameter(c1057070dVO4, "cmtContext");
                                this.g = c1057070dVO4;
                                if (c1057070dVO4.LIZJ != null) {
                                    C1048390dHO c1048390dHO = InterfaceC1048380dHN.j2;
                                    C1058840dYF c1058840dYF = c1057070dVO4.LIZLLL;
                                    c1048390dHO.getClass();
                                    InterfaceC1048380dHN interfaceC1048380dHNLIZ = C1048390dHO.LIZ(c1058840dYF);
                                    if (interfaceC1048380dHNLIZ != null) {
                                        fragmentCd = interfaceC1048380dHNLIZ.Cd(1);
                                    } else {
                                        fragmentCd = null;
                                    }
                                    CmtPlayController cmtPlayController = new CmtPlayController(fragmentCd, c1057070dVO4.LIZ, c1057070dVO4.LIZIZ);
                                    cmtPlayController.LIZ();
                                    this.h = cmtPlayController;
                                }
                            }

                            @Override // X.C1038850d20, X.C1038350d1C, com.ss.android.ugc.aweme.arch.logic.StateViewModel
                            public final void cl1(C08TW event) {
                                CmtPlayController cmtPlayController;
                                Intrinsics.checkNotNullParameter(event, "event");
                                if (event instanceof C1056900dV7) {
                                    FragmentActivity fragmentActivity = this.g.LIZJ;
                                    if (fragmentActivity != null) {
                                        CommentService.LIZ.getClass();
                                        CommentServiceImpl.LLLL().LLJJIJIL(fragmentActivity, new AudioCommentPlayStateModel(1, null, null));
                                        return;
                                    }
                                    return;
                                }
                                if (!(event instanceof C1056850dV2) || (cmtPlayController = this.h) == null) {
                                    return;
                                }
                                Log.i("cmtPlayController", " unSubscribe run");
                                Disposable disposable = cmtPlayController.LIZLLL;
                                if (disposable == null) {
                                    return;
                                }
                                disposable.dispose();
                            }
                        };
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1057070dVO3, "cmtContext");
                        this.LJ = c1057070dVO3;
                    }
                });
                final C1057070dVO c1057070dVO4 = this.LJ;
                arrayList.add(new AbstractC1038750d1q<C1048420dHR, C1057120dVT>(c1057070dVO4) { // from class: X.0dVS
                    public final C1057070dVO LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        final C1057070dVO c1057070dVO5 = this.LJ;
                        final C1048420dHR c1048420dHR = new C1048420dHR(c1057070dVO5.LIZIZ);
                        return new C1038350d1C<C1048420dHR>(c1057070dVO5, c1048420dHR) { // from class: X.0dVT
                            @Override // X.C1038350d1C, com.ss.android.ugc.aweme.arch.logic.StateViewModel
                            public final void cl1(C08TW event) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                if (event instanceof C1047950dGg) {
                                    kl1(event);
                                } else if (event instanceof C1056960dVD) {
                                    kl1(event);
                                } else {
                                    if (!(event instanceof C1057160dVX)) {
                                        return;
                                    }
                                    kl1(event);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(c1048420dHR);
                                Intrinsics.checkNotNullParameter(c1057070dVO5, "cmtContext");
                                Intrinsics.checkNotNullParameter(c1048420dHR, "initialState");
                            }
                        };
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1057070dVO4, "context");
                        this.LJ = c1057070dVO4;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1057120dVT viewModel = (C1057120dVT) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1057740dWT(this.LJ, viewModel);
                    }
                });
                arrayList.add(new AbstractC1038750d1q<C1048400dHP, C1056980dVF>(this.LJ) { // from class: X.0dVG
                    public final C1057070dVO LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        C1057070dVO c1057070dVO5 = this.LJ;
                        return new C1038350d1C<C1048400dHP>(c1057070dVO5, new C1048400dHP(c1057070dVO5.LIZ)) { // from class: X.0dVF
                            @Override // X.C1038350d1C, com.ss.android.ugc.aweme.arch.logic.StateViewModel
                            public final void cl1(C08TW event) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                if (event instanceof C1047940dGf) {
                                    kl1(event);
                                    return;
                                }
                                if (event instanceof C1056940dVB) {
                                    kl1(event);
                                    return;
                                }
                                if (event instanceof C1057160dVX) {
                                    kl1(event);
                                    return;
                                }
                                if (event instanceof C1056850dV2) {
                                    kl1(event);
                                } else if (event instanceof C1056820dUz) {
                                    kl1(event);
                                } else {
                                    if (!(event instanceof C1056960dVD)) {
                                        return;
                                    }
                                    kl1(event);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(initialState);
                                Intrinsics.checkNotNullParameter(c1057070dVO5, "cmtContext");
                                Intrinsics.checkNotNullParameter(initialState, "initialState");
                            }
                        };
                    }

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.LJ = context;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1056980dVF viewModel = (C1056980dVF) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new CommentPageTabModule(this.LJ, viewModel);
                    }
                });
                final C1057070dVO c1057070dVO5 = this.LJ;
                arrayList.add(new AbstractC1037250czQ(c1057070dVO5) { // from class: X.0dVR
                    public final C1057070dVO LJ;

                    @Override // X.AbstractC1038750d1q
                    public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                        final C1057070dVO c1057070dVO6 = this.LJ;
                        final C1057070dVO c1057070dVO7 = this.LJ;
                        return CollectionsKt__CollectionsKt.mutableListOf(new AbstractC1038750d1q<C1057510dW6, C1057400dVv>(c1057070dVO6) { // from class: X.0dVw
                            public final C1057070dVO LJ;

                            /* JADX WARN: Type inference failed for: r0v0, types: [X.0dW6] */
                            @Override // X.AbstractC1038750d1q
                            public final StateViewModel LJ() {
                                return new C1038350d1C<C1057510dW6>(new InterfaceC374110Ees() { // from class: X.0dW6
                                }) { // from class: X.0dVv
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(s);
                                        Intrinsics.checkNotNullParameter(s, "s");
                                    }

                                    @Override // X.C1038350d1C, com.ss.android.ugc.aweme.arch.logic.StateViewModel
                                    public final void cl1(C08TW event) {
                                        Intrinsics.checkNotNullParameter(event, "event");
                                        if (event instanceof C1047950dGg) {
                                            kl1(event);
                                        } else if (event instanceof C1056960dVD) {
                                            kl1(event);
                                        } else {
                                            if (!(event instanceof C1057160dVX)) {
                                                return;
                                            }
                                            kl1(event);
                                        }
                                    }
                                };
                            }

                            {
                                Intrinsics.checkNotNullParameter(c1057070dVO6, "cmtContext");
                                this.LJ = c1057070dVO6;
                            }

                            @Override // X.AbstractC1038750d1q
                            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                                C1057400dVv viewModel = (C1057400dVv) stateViewModel;
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                return new C1057560dWB(viewModel, this.LJ);
                            }
                        }, new AbstractC1038750d1q<C1057500dW5, C1057380dVt>(c1057070dVO7) { // from class: X.0dVu
                            public final C1057070dVO LJ;

                            /* JADX WARN: Type inference failed for: r0v0, types: [X.0dW5] */
                            @Override // X.AbstractC1038750d1q
                            public final StateViewModel LJ() {
                                return new C1038350d1C<C1057500dW5>(new InterfaceC374110Ees() { // from class: X.0dW5
                                }) { // from class: X.0dVt
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(s);
                                        Intrinsics.checkNotNullParameter(s, "s");
                                    }

                                    @Override // X.C1038350d1C, com.ss.android.ugc.aweme.arch.logic.StateViewModel
                                    public final void cl1(C08TW event) {
                                        Intrinsics.checkNotNullParameter(event, "event");
                                        if (event instanceof C1047950dGg) {
                                            kl1(event);
                                        } else if (event instanceof C1056910dV8) {
                                            kl1(event);
                                        } else {
                                            if (!(event instanceof C1056960dVD)) {
                                                return;
                                            }
                                            kl1(event);
                                        }
                                    }
                                };
                            }

                            {
                                Intrinsics.checkNotNullParameter(c1057070dVO7, "cmtContext");
                                this.LJ = c1057070dVO7;
                            }

                            @Override // X.AbstractC1038750d1q
                            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                                C1057380dVt viewModel = (C1057380dVt) stateViewModel;
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                return new C1057570dWC(viewModel, this.LJ);
                            }
                        });
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1057070dVO5, "cmtContext");
                        this.LJ = c1057070dVO5;
                    }
                });
                Lazy lazy = SearchFixedMagnifierExperiment.LIZ;
                if (((Number) lazy.getValue()).intValue() == 2 || ((Number) lazy.getValue()).intValue() == 3) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchEntranceService.class, false);
                    if (serviceFromMap != null) {
                        iSearchEntranceServiceLIZ = (ISearchEntranceService) serviceFromMap;
                    } else {
                        iSearchEntranceServiceLIZ = SearchEntranceServiceImpl.LIZ();
                    }
                    if (iSearchEntranceServiceLIZ != null && (commentPageSearchComponent = iSearchEntranceServiceLIZ.getCommentPageSearchComponent()) != null) {
                        arrayList.add(commentPageSearchComponent);
                    }
                }
                final C1057070dVO c1057070dVO6 = this.LJ;
                arrayList.add(new AbstractC1038750d1q<C961840b1n, C1057200dVb>(c1057070dVO6) { // from class: X.0dVc
                    public final C1057070dVO LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038350d1C<C961840b1n>(this.LJ, new C961840b1n(0)) { // from class: X.0dVb
                            @Override // X.C1038350d1C, com.ss.android.ugc.aweme.arch.logic.StateViewModel
                            public final void cl1(C08TW event) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                if (event instanceof C1057440dVz) {
                                    kl1(event);
                                    return;
                                }
                                if (event instanceof C1057430dVy) {
                                    kl1(event);
                                    return;
                                }
                                if (event instanceof C1056910dV8) {
                                    kl1(event);
                                    return;
                                }
                                if (event instanceof C1056880dV5) {
                                    kl1(event);
                                } else if (event instanceof C1056830dV0) {
                                    kl1(event);
                                } else {
                                    if (!(event instanceof C1056900dV7)) {
                                        return;
                                    }
                                    kl1(event);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(initialState);
                                Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
                                Intrinsics.checkNotNullParameter(initialState, "initialState");
                            }
                        };
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1057070dVO6, "context");
                        this.LJ = c1057070dVO6;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1057200dVb viewModel = (C1057200dVb) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1057180dVZ(this.LJ, viewModel);
                    }
                });
                final C1057070dVO c1057070dVO7 = this.LJ;
                arrayList.add(new AbstractC1038750d1q<C961820b1l, C1057190dVa>(c1057070dVO7) { // from class: X.0dVe
                    public final C1057070dVO LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038350d1C<C961820b1l>(this.LJ, new C961820b1l(0)) { // from class: X.0dVa
                            public final C1057070dVO g;

                            @Override // X.C1038350d1C, com.ss.android.ugc.aweme.arch.logic.StateViewModel
                            public final void cl1(C08TW event) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                if (event instanceof C1056910dV8) {
                                    ml1((AbstractC1056970dVE) event);
                                    return;
                                }
                                if (event instanceof C1056850dV2) {
                                    ml1((AbstractC1056970dVE) event);
                                } else if (event instanceof C1056900dV7) {
                                    ml1((AbstractC1056970dVE) event);
                                } else {
                                    if (!(event instanceof C1056890dV6)) {
                                        return;
                                    }
                                    kl1(event);
                                }
                            }

                            public final void ml1(AbstractC1056970dVE abstractC1056970dVE) {
                                FragmentActivity fragmentActivity;
                                if (Intrinsics.areEqual(abstractC1056970dVE, C1056910dV8.LIZ)) {
                                    C1057070dVO c1057070dVO8 = this.g;
                                    if (!c1057070dVO8.LJ) {
                                        C1057610dWG.LIZ(c1057070dVO8.LIZJ, true, c1057070dVO8.LJI);
                                        return;
                                    }
                                    return;
                                }
                                if (abstractC1056970dVE instanceof C1056850dV2) {
                                    C1057070dVO c1057070dVO9 = this.g;
                                    if (c1057070dVO9.LJ) {
                                        return;
                                    }
                                    C1057610dWG.LIZ(c1057070dVO9.LIZJ, false, c1057070dVO9.LJI);
                                    return;
                                }
                                if (!(abstractC1056970dVE instanceof C1056900dV7)) {
                                    return;
                                }
                                C1057070dVO c1057070dVO10 = this.g;
                                if (c1057070dVO10.LJ && (fragmentActivity = c1057070dVO10.LIZJ) != null) {
                                    IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                                    if (Intrinsics.areEqual(iPadMultiScreenDelegate.LJJIIZI(fragmentActivity), "compilation_comment_split_container")) {
                                        iPadMultiScreenDelegate.LIZJ(fragmentActivity, true, null, null);
                                    }
                                }
                                if (!this.g.LIZIZ.getForceOpenBottomComment()) {
                                    return;
                                }
                                C1068910doU.LIZIZ.LJIIIIZZ(false);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(initialState);
                                Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
                                Intrinsics.checkNotNullParameter(initialState, "initialState");
                                this.g = cmtContext;
                            }
                        };
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1057070dVO7, "context");
                        this.LJ = c1057070dVO7;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1057190dVa viewModel = (C1057190dVa) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new CommentPadModule(this.LJ, viewModel);
                    }
                });
                arrayList.add(new AbstractC1038750d1q<C1048330dHI, CommentManagerEntranceViewModel>(this.LJ) { // from class: X.0dHH
                    public final C1057070dVO LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        C1057070dVO c1057070dVO8 = this.LJ;
                        return new CommentManagerEntranceViewModel(c1057070dVO8, new C1048330dHI(c1057070dVO8.LIZIZ));
                    }

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.LJ = context;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        CommentManagerEntranceViewModel viewModel = (CommentManagerEntranceViewModel) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new CommentManagerEntranceModule(this.LJ, viewModel);
                    }
                });
                if (CommentSettingsForWatermark.LIZ() && !this.LJ.LIZ()) {
                    final C1057070dVO c1057070dVO8 = this.LJ;
                    arrayList.add(new AbstractC1038750d1q<C961830b1m, C1057240dVf>(c1057070dVO8) { // from class: X.0dVg
                        public final C1057070dVO LJ;

                        @Override // X.AbstractC1038750d1q
                        public final StateViewModel LJ() {
                            return new StateViewModel<C961830b1m>(this.LJ, new C961830b1m(false)) { // from class: X.0dVf
                                @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
                                public final void cl1(C08TW event) {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    if (Intrinsics.areEqual(event, C1056910dV8.LIZ)) {
                                        ll1(AFLambdaS381S0000000_23.get$arr$(192));
                                    } else {
                                        if (!Intrinsics.areEqual(event, C1056900dV7.LIZ)) {
                                            return;
                                        }
                                        ll1(AFLambdaS381S0000000_23.get$arr$(191));
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(initialState);
                                    Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
                                    Intrinsics.checkNotNullParameter(initialState, "initialState");
                                }
                            };
                        }

                        {
                            Intrinsics.checkNotNullParameter(c1057070dVO8, "context");
                            this.LJ = c1057070dVO8;
                        }

                        @Override // X.AbstractC1038750d1q
                        public final UIModule LIZLLL(StateViewModel stateViewModel) {
                            final C1057240dVf viewModel = (C1057240dVf) stateViewModel;
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            final C1057070dVO c1057070dVO9 = this.LJ;
                            return new UIModule<C961830b1m, C1057240dVf>(c1057070dVO9, viewModel) { // from class: X.0dVh
                                public final C1057070dVO e;
                                public View f;

                                @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
                                public final void LJJII(View rootView) {
                                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                                    super.LJJII(rootView);
                                    this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ee1);
                                }

                                @Override // X.InterfaceC1038770d1s
                                public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
                                    C961830b1m s = (C961830b1m) interfaceC374110Ees;
                                    Intrinsics.checkNotNullParameter(s, "s");
                                    if (s.LIZ) {
                                        View view = this.f;
                                        if (view != null) {
                                            ViewExtensionsKt.LJIIIIZZ(view);
                                        }
                                        View view2 = this.f;
                                        if (view2 != null && view2.getBackground() == null) {
                                            CommentWatermarkHelper.LIZJ(WatermarkVersion.smooth_watermark, this.e.LIZLLL, view2);
                                            return;
                                        }
                                        return;
                                    }
                                    View view3 = this.f;
                                    if (view3 == null) {
                                        return;
                                    }
                                    ViewExtensionsKt.makeGone(view3);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(viewModel);
                                    Intrinsics.checkNotNullParameter(c1057070dVO9, "cmtContext");
                                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                    this.e = c1057070dVO9;
                                }
                            };
                        }
                    });
                }
                return arrayList;
            }

            {
                Intrinsics.checkNotNullParameter(c1057070dVO, "cmtContext");
                this.LJ = c1057070dVO;
            }

            @Override // X.AbstractC1038750d1q
            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                CommentPageViewModel viewModel = (CommentPageViewModel) stateViewModel;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                return new CommentPageModule(this.LJ, viewModel);
            }
        });
        if (!this.LJ.LIZIZ.getShowInDialog() || !CommentEvaluatePageBuildExp.LIZ()) {
            final C1057070dVO c1057070dVO2 = this.LJ;
            listMutableListOf.add(new AbstractC1037250czQ(c1057070dVO2) { // from class: X.0dSD
                public final C1057070dVO LJ;

                @Override // X.AbstractC1037250czQ, X.AbstractC1038750d1q
                public final /* bridge */ /* synthetic */ StateViewModel LJ() {
                    return LJ();
                }

                @Override // X.AbstractC1037250czQ
                /* renamed from: LJIIJJI */
                public final C1038850d20 LJ() {
                    return new C1055070dSA(this.LJ);
                }

                {
                    Intrinsics.checkNotNullParameter(c1057070dVO2, "cmtContext");
                    this.LJ = c1057070dVO2;
                }
            });
        }
        return listMutableListOf;
    }

    public C1055330dSa(C1057070dVO cmtContext) {
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        this.LJ = cmtContext;
    }
}
