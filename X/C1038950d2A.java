package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.experiment.AdCommentRefreshDisableExp;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.commentlist.inputbarheader.commentad.CommentMannorAdContainerModule;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListDataFetchHelper;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.scrolltofirst.ScrollToFirstViewModel;
import com.ss.android.ugc.aweme.comment.experiment.CommentDetectorExp;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.HeaderConfig;
import com.ss.android.ugc.aweme.comment.ui.list.component.login.CommentListLoginGuideViewModel;
import com.ss.android.ugc.aweme.comment.widgets.header.CommentHeaderWidget;
import com.ss.android.ugc.aweme.dsp.social.MusicAndSearchTopBarPriority;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForListFragmentAbilityCoupling;
import com.ss.android.ugc.aweme.experiment.CommentOptSettingsForTitleHeight;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0d2A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038950d2A extends AbstractC1038750d1q<C1038870d22, C1042780d8L> {
    public final C1047690dGG LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        final C1047690dGG c1047690dGG = this.LJ;
        return new C1038350d1C<C1038870d22>(c1047690dGG) { // from class: X.0d8L
            public final C1047690dGG g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C1038870d22.LIZ);
                Intrinsics.checkNotNullParameter(c1047690dGG, "cmtListContext");
                this.g = c1047690dGG;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
            @Override // X.C1038350d1C, com.ss.android.ugc.aweme.arch.logic.StateViewModel
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void cl1(X.C08TW r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "event"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    boolean r0 = com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()
                    if (r0 != 0) goto Lc
                    return
                Lc:
                    boolean r0 = r7 instanceof X.C1057280dVj
                    if (r0 == 0) goto L63
                    X.0dGG r0 = r6.g
                    androidx.fragment.app.FragmentActivity r0 = r0.b
                    com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel r3 = X.C1041280d5v.LIZIZ(r0)
                    r4 = 0
                    r2 = 0
                    if (r3 == 0) goto L2e
                    X.0dGG r0 = r6.g
                    com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.h
                    r1 = 1
                    if (r0 == 0) goto L64
                    boolean r0 = r0.isSlidesDetail()
                    if (r0 != r1) goto L64
                L29:
                    com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = com.ss.android.ugc.aweme.comment.constants.CommentColorMode.MODE_LIGHT_OR_DARK
                    r3.cl1(r0)
                L2e:
                    X.0dGG r0 = r6.g
                    com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r5 = r0.h
                    if (r5 == 0) goto L59
                    java.util.Map r0 = r5.getExtra()
                    java.lang.String r3 = "im_group_share_to_comment"
                    java.lang.Object r1 = r0.get(r3)
                    boolean r0 = r1 instanceof java.lang.String
                    if (r0 == 0) goto L45
                    r4 = r1
                    java.lang.String r4 = (java.lang.String) r4
                L45:
                    X.0dGG r0 = r6.g
                    X.0d9u r0 = r0.i
                    if (r0 == 0) goto L52
                    X.0dJD r0 = r0.G
                    if (r0 == 0) goto L52
                    r0.Ld(r4)
                L52:
                    java.util.Map r0 = r5.getExtra()
                    r0.remove(r3)
                L59:
                    X.0dGG r0 = r6.g
                    androidx.fragment.app.FragmentActivity r0 = r0.b
                    X.0d9u r0 = X.C1037980d0b.LIZIZ(r0)
                    r0.E = r2
                L63:
                    return
                L64:
                    X.0dGG r0 = r6.g
                    com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.h
                    if (r0 == 0) goto L71
                    boolean r0 = r0.isSearchAiOriginal()
                    if (r0 != r1) goto L71
                    goto L29
                L71:
                    X.0dGG r0 = r6.g
                    com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.h
                    if (r0 == 0) goto L80
                    com.ss.android.ugc.aweme.comment.param.CommentListScene r1 = r0.getCommentListScene()
                L7b:
                    com.ss.android.ugc.aweme.comment.param.CommentListScene r0 = com.ss.android.ugc.aweme.comment.param.CommentListScene.LONG_ARTICLE
                    if (r1 != r0) goto L2e
                    goto L29
                L80:
                    r1 = r4
                    goto L7b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1042780d8L.cl1(X.08TW):void");
            }
        };
    }

    @Override // X.AbstractC1038750d1q
    public final void LJIIJ() {
        Fragment fragment = this.LJ.e;
        if (fragment != null) {
            if (C1038630d1e.LIZ) {
                InterfaceC1038990d2E interfaceC1038990d2E = (InterfaceC1038990d2E) C1056400dUJ.LIZ(InterfaceC1039000d2F.class, fragment);
                if (interfaceC1038990d2E != null) {
                    interfaceC1038990d2E.v6(new C1039010d2G());
                    return;
                }
                return;
            }
            InterfaceC1038990d2E interfaceC1038990d2E2 = (InterfaceC1038990d2E) C1056400dUJ.LIZ(InterfaceC1039000d2F.class, fragment);
            if (interfaceC1038990d2E2 == null) {
                return;
            }
            interfaceC1038990d2E2.tY0(new C1039010d2G());
        }
    }

    @Override // X.AbstractC1038750d1q
    public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1039070d2M(this.LJ));
        if (CommentListQualityOptExp.LIZJ()) {
            final C1047690dGG c1047690dGG = this.LJ;
            arrayList.add(new AbstractC1038750d1q<C1038870d22, C1038920d27<C1038870d22>>(c1047690dGG) { // from class: X.0d29
                public final C1047690dGG LJ;

                @Override // X.AbstractC1038750d1q
                public final StateViewModel LJ() {
                    return new C1038920d27(C1038870d22.LIZ);
                }

                @Override // X.AbstractC1038750d1q
                public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                    ArrayList arrayList2 = new ArrayList();
                    boolean z = C1044770dBY.LIZ;
                    if (C1044770dBY.LIZ) {
                        final C1047690dGG c1047690dGG2 = this.LJ;
                        arrayList2.add(new AbstractC1038750d1q<C1037380czd, C1039140d2T>(c1047690dGG2) { // from class: X.0d2W
                            public final C1047690dGG LJ;

                            @Override // X.AbstractC1038750d1q
                            public final StateViewModel LJ() {
                                C1047690dGG c1047690dGG3 = this.LJ;
                                return new C1039140d2T(c1047690dGG3, new C1037380czd(c1047690dGG3.d, c1047690dGG3.h));
                            }

                            @Override // X.AbstractC1038750d1q
                            public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                                ArrayList arrayList3 = new ArrayList();
                                C1047690dGG c1047690dGG3 = this.LJ;
                                arrayList3.add(new C1044940dBp(c1047690dGG3.e, c1047690dGG3.b, "DEFAULT", c1047690dGG3));
                                C1047690dGG c1047690dGG4 = this.LJ;
                                arrayList3.add(new C1039250d2e(0, c1047690dGG4.e, c1047690dGG4.b));
                                C1047690dGG c1047690dGG5 = this.LJ;
                                arrayList3.add(new C1039200d2Z(c1047690dGG5.b, c1047690dGG5.e));
                                return arrayList3;
                            }

                            {
                                Intrinsics.checkNotNullParameter(c1047690dGG2, "context");
                                this.LJ = c1047690dGG2;
                            }

                            @Override // X.AbstractC1038750d1q
                            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                                C1039140d2T viewModel = (C1039140d2T) stateViewModel;
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                C1047200dFT c1047200dFT = new C1047200dFT(this.LJ, viewModel);
                                viewModel.getClass();
                                viewModel.i = c1047200dFT;
                                return c1047200dFT;
                            }
                        });
                    } else {
                        final C1047690dGG c1047690dGG3 = this.LJ;
                        arrayList2.add(new AbstractC1038750d1q<C1037380czd, C1039130d2S>(c1047690dGG3) { // from class: X.0d2R
                            public final C1047690dGG LJ;

                            @Override // X.AbstractC1038750d1q
                            public final StateViewModel LJ() {
                                final C1047690dGG c1047690dGG4 = this.LJ;
                                final C1037380czd c1037380czd = new C1037380czd(c1047690dGG4.d, c1047690dGG4.h);
                                return new C1038620d1d<C1037380czd>(c1047690dGG4, c1037380czd) { // from class: X.0d2S
                                    public final C1047690dGG g;
                                    public final CommentListDataFetchHelper h;

                                    @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
                                    public final void cl1(C08TW event) {
                                        Intrinsics.checkNotNullParameter(event, "event");
                                        if (event instanceof C1047950dGg) {
                                            kl1(event);
                                            return;
                                        }
                                        if (event instanceof C1047940dGf) {
                                            kl1(event);
                                            return;
                                        }
                                        if (!(event instanceof C1057430dVy)) {
                                            return;
                                        }
                                        kl1(event);
                                        CommentListDataFetchHelper commentListDataFetchHelper = this.h;
                                        if (commentListDataFetchHelper == null) {
                                            return;
                                        }
                                        EventBusWrapper.unregister(commentListDataFetchHelper);
                                        commentListDataFetchHelper.LJJII();
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        InterfaceC1046730dEi interfaceC1046730dEiFq0;
                                        InterfaceC1038710d1m interfaceC1038710d1m;
                                        super(c1037380czd);
                                        Intrinsics.checkNotNullParameter(c1047690dGG4, "cmtContext");
                                        Intrinsics.checkNotNullParameter(c1037380czd, "initialState");
                                        this.g = c1047690dGG4;
                                        CommentListDataFetchHelper commentListDataFetchHelper = new CommentListDataFetchHelper(c1047690dGG4.b, c1047690dGG4.e, this.g);
                                        this.h = commentListDataFetchHelper;
                                        Fragment fragment = c1047690dGG4.e;
                                        if (fragment != null && (interfaceC1038710d1m = (InterfaceC1038710d1m) C1056400dUJ.LIZ(InterfaceC1038710d1m.class, fragment)) != null) {
                                            interfaceC1046730dEiFq0 = interfaceC1038710d1m.Fq0();
                                        } else {
                                            interfaceC1046730dEiFq0 = null;
                                        }
                                        commentListDataFetchHelper.r = interfaceC1046730dEiFq0;
                                    }
                                };
                            }

                            {
                                Intrinsics.checkNotNullParameter(c1047690dGG3, "context");
                                this.LJ = c1047690dGG3;
                            }

                            @Override // X.AbstractC1038750d1q
                            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                                C1039130d2S viewModel = (C1039130d2S) stateViewModel;
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                return new C1047210dFU(this.LJ, viewModel);
                            }
                        });
                    }
                    arrayList2.add(new AbstractC1038750d1q<C1037920d0V, ScrollToFirstViewModel>(this.LJ) { // from class: X.0d0W
                        public final C1047690dGG LJ;

                        @Override // X.AbstractC1038750d1q
                        public final StateViewModel LJ() {
                            return new ScrollToFirstViewModel(this.LJ, new C1037920d0V(null));
                        }

                        {
                            Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
                            this.LJ = cmtContext;
                        }

                        @Override // X.AbstractC1038750d1q
                        public final UIModule LIZLLL(StateViewModel stateViewModel) {
                            ScrollToFirstViewModel viewModel = (ScrollToFirstViewModel) stateViewModel;
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            return new C1037910d0U(this.LJ, viewModel);
                        }
                    });
                    arrayList2.add(new AbstractC1038750d1q<C1037750d0E, C1037850d0O>(this.LJ) { // from class: X.0d0F
                        public final C1047690dGG LJ;

                        @Override // X.AbstractC1038750d1q
                        public final StateViewModel LJ() {
                            final C1047690dGG c1047690dGG4 = this.LJ;
                            final C1037750d0E c1037750d0E = new C1037750d0E(null);
                            return new C1038620d1d<C1037750d0E>(c1047690dGG4, c1037750d0E) { // from class: X.0d0O
                                public final C1047690dGG g;

                                @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
                                public final void cl1(C08TW event) {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    if (event instanceof C1047950dGg) {
                                        if (!C1037450czk.LIZ) {
                                            kl1(event);
                                            return;
                                        }
                                        C1047950dGg c1047950dGg = (C1047950dGg) event;
                                        VideoCommentPageParam videoCommentPageParam = c1047950dGg.LIZ;
                                        boolean z2 = c1047950dGg.LIZIZ;
                                        Fragment fragment = this.g.e;
                                        if (fragment == null) {
                                            return;
                                        }
                                        C1043750d9u c1043750d9uLIZ = C1037980d0b.LIZ(fragment);
                                        if (!z2 && !videoCommentPageParam.isForceRefresh() && (AdCommentRefreshDisableExp.LIZ(Boolean.valueOf(videoCommentPageParam.isAd())) || !c1043750d9uLIZ.f2841J)) {
                                            return;
                                        }
                                        ll1(AFLambdaS382S0000000_24.get$arr$(32));
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(c1037750d0E);
                                    Intrinsics.checkNotNullParameter(c1047690dGG4, "cmtContext");
                                    Intrinsics.checkNotNullParameter(c1037750d0E, "initialState");
                                    this.g = c1047690dGG4;
                                }
                            };
                        }

                        {
                            Intrinsics.checkNotNullParameter(context, "context");
                            this.LJ = context;
                        }

                        @Override // X.AbstractC1038750d1q
                        public final UIModule LIZLLL(StateViewModel stateViewModel) {
                            C1037850d0O viewModel = (C1037850d0O) stateViewModel;
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            return new C1037870d0Q(this.LJ, viewModel);
                        }
                    });
                    return arrayList2;
                }

                {
                    Intrinsics.checkNotNullParameter(c1047690dGG, "context");
                    this.LJ = c1047690dGG;
                }

                @Override // X.AbstractC1038750d1q
                public final UIModule LIZLLL(StateViewModel stateViewModel) {
                    C1038920d27 viewModel = (C1038920d27) stateViewModel;
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    return new C1039020d2H(this.LJ, viewModel);
                }
            });
        }
        if (CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            final C1047690dGG c1047690dGG2 = this.LJ;
            arrayList.add(new AbstractC1037250czQ(c1047690dGG2) { // from class: X.0d2B
                public final C1047690dGG LJ;

                @Override // X.AbstractC1037250czQ, X.AbstractC1038750d1q
                public final /* bridge */ /* synthetic */ StateViewModel LJ() {
                    return LJ();
                }

                @Override // X.AbstractC1037250czQ
                /* renamed from: LJIIJJI */
                public final C1038850d20 LJ() {
                    return new C1048550dHe(this.LJ);
                }

                {
                    Intrinsics.checkNotNullParameter(c1047690dGG2, "cmtListContext");
                    this.LJ = c1047690dGG2;
                }
            });
            final C1047690dGG c1047690dGG3 = this.LJ;
            arrayList.add(new AbstractC1037250czQ(c1047690dGG3) { // from class: X.0d2D
                public final C1047690dGG LJ;

                @Override // X.AbstractC1037250czQ, X.AbstractC1038750d1q
                public final StateViewModel LJ() {
                    return new CommentListLoginGuideViewModel(this.LJ);
                }

                @Override // X.AbstractC1037250czQ
                /* renamed from: LJIIJJI */
                public final C1038850d20 LJ() {
                    return new CommentListLoginGuideViewModel(this.LJ);
                }

                {
                    Intrinsics.checkNotNullParameter(c1047690dGG3, "cmtContext");
                    this.LJ = c1047690dGG3;
                }
            });
            final C1047690dGG c1047690dGG4 = this.LJ;
            arrayList.add(new AbstractC1037250czQ(c1047690dGG4) { // from class: X.0d2C
                public final C1047690dGG LJ;

                @Override // X.AbstractC1037250czQ, X.AbstractC1038750d1q
                public final /* bridge */ /* synthetic */ StateViewModel LJ() {
                    return LJ();
                }

                @Override // X.AbstractC1037250czQ
                /* renamed from: LJIIJJI */
                public final C1038850d20 LJ() {
                    return new C1043500d9V(this.LJ);
                }

                {
                    Intrinsics.checkNotNullParameter(c1047690dGG4, "cmtListContext");
                    this.LJ = c1047690dGG4;
                }
            });
        }
        boolean z = C1038630d1e.LIZ;
        if (!z) {
            final C1047690dGG c1047690dGG5 = this.LJ;
            arrayList.add(new AbstractC1038750d1q<C1048200dH5, C1048170dH2>(c1047690dGG5) { // from class: X.0dH3
                public final C1047690dGG LJ;

                @Override // X.AbstractC1038750d1q
                public final LifecycleOwner LJII() {
                    C1047690dGG c1047690dGG6 = this.LJ;
                    Fragment fragment = c1047690dGG6.e;
                    if (fragment == null) {
                        return c1047690dGG6.b;
                    }
                    return fragment;
                }

                @Override // X.AbstractC1038750d1q
                public final StateViewModel LJ() {
                    return new C1048170dH2(this.LJ, new C1048200dH5("", 8, new C1048250dHA(0, 0)));
                }

                {
                    Intrinsics.checkNotNullParameter(c1047690dGG5, "cmtContext");
                    this.LJ = c1047690dGG5;
                }

                @Override // X.AbstractC1038750d1q
                public final UIModule LIZLLL(StateViewModel stateViewModel) {
                    final C1048170dH2 viewModel = (C1048170dH2) stateViewModel;
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    return new UIModule<C1048200dH5, C1048170dH2>(viewModel) { // from class: X.0dHB
                        public static final int f = UnitUtils.dp2px(40);
                        public TextView e;

                        static {
                            UnitUtils.dp2px(28);
                            UnitUtils.dp2px(14);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewModel);
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        }

                        @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
                        public final void LJJII(View rootView) {
                            ViewGroup.LayoutParams layoutParams;
                            int i;
                            Intrinsics.checkNotNullParameter(rootView, "rootView");
                            super.LJJII(rootView);
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.title);
                            this.e = textView;
                            if (textView != null) {
                                Context contextLJJ = LJJ();
                                int i2 = C846380X2b.LIZ[((C1048170dH2) this.a).g.g.ordinal()];
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        i = R.color.TextReverse;
                                    } else {
                                        i = R.color.ConstTextInverse;
                                    }
                                } else {
                                    i = R.color.TextPrimary;
                                }
                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLJJ, i));
                            }
                            if (CommentOptSettingsForTitleHeight.LIZJ()) {
                                TextView textView2 = this.e;
                                if (textView2 != null) {
                                    layoutParams = textView2.getLayoutParams();
                                } else {
                                    layoutParams = null;
                                }
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, 0, 0);
                            }
                            v6(C1039060d2L.LIZ);
                        }

                        @Override // X.InterfaceC1038770d1s
                        public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
                            ViewGroup.LayoutParams layoutParams;
                            int i;
                            ViewGroup.MarginLayoutParams marginLayoutParams;
                            ViewGroup.MarginLayoutParams marginLayoutParams2;
                            ViewGroup.LayoutParams layoutParams2;
                            C1048200dH5 s = (C1048200dH5) interfaceC374110Ees;
                            Intrinsics.checkNotNullParameter(s, "s");
                            TextView textView = this.e;
                            if (textView != null) {
                                textView.setText(s.LIZ);
                            }
                            TextView textView2 = this.e;
                            if (textView2 != null) {
                                textView2.setVisibility(s.LIZIZ);
                            }
                            int i2 = 0;
                            Integer numValueOf = null;
                            Aweme awemeLIZIZ = null;
                            if (CommentOptSettingsForTitleHeight.LIZJ()) {
                                TextView textView3 = this.e;
                                if (textView3 != null) {
                                    layoutParams2 = textView3.getLayoutParams();
                                } else {
                                    layoutParams2 = null;
                                }
                                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                                if (layoutParams3 != null) {
                                    C1047690dGG c1047690dGG6 = ((C1048170dH2) this.a).g;
                                    CommentRoot<?> commentRoot = c1047690dGG6.d;
                                    VideoCommentPageParam videoCommentPageParam = c1047690dGG6.h;
                                    if (C1052020dNF.LJIIIIZZ(commentRoot) != HeaderConfig.NO_HEADER) {
                                        Lazy<C19L0> lazy = CommentHeaderWidget.q;
                                        if (commentRoot != null) {
                                            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                                        }
                                        if (C21565019Kz.LIZIZ(videoCommentPageParam, commentRoot) > 0 || C21565019Kz.LJ(awemeLIZIZ, MusicAndSearchTopBarPriority.MusicHigh) || C21565019Kz.LJ(awemeLIZIZ, MusicAndSearchTopBarPriority.SearchHigh)) {
                                            TextView textView4 = this.e;
                                            if (textView4 != null) {
                                                textView4.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CommentOptSettingsForTitleHeight.LIZ().LIZLLL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                            }
                                            TextView textView5 = this.e;
                                            if (textView5 != null) {
                                                C1072340du1.LIZ(textView5, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CommentOptSettingsForTitleHeight.LIZ().LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    TextView textView6 = this.e;
                                    if (textView6 != null) {
                                        textView6.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CommentOptSettingsForTitleHeight.LIZ().LJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    }
                                    TextView textView7 = this.e;
                                    if (textView7 != null) {
                                        C1072340du1.LIZ(textView7, 0);
                                    }
                                    layoutParams3.gravity = 17;
                                    return;
                                }
                                return;
                            }
                            TextView textView8 = this.e;
                            if (textView8 != null) {
                                layoutParams = textView8.getLayoutParams();
                            } else {
                                layoutParams = null;
                            }
                            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams;
                            if (marginLayoutParams3 == null) {
                                return;
                            }
                            C1048250dHA c1048250dHA = s.LIZJ;
                            marginLayoutParams3.setMargins(c1048250dHA.LIZ, c1048250dHA.LIZIZ, c1048250dHA.LIZJ, c1048250dHA.LIZLLL);
                            TextView textView9 = this.e;
                            if (textView9 == null) {
                                return;
                            }
                            int i3 = f;
                            ViewGroup.LayoutParams layoutParams4 = textView9.getLayoutParams();
                            if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                                i = marginLayoutParams2.topMargin;
                            } else {
                                i = 0;
                            }
                            int iLJI = i3 - C0G0D.LJI(Integer.valueOf(i));
                            TextView textView10 = this.e;
                            if (textView10 != null) {
                                ViewGroup.LayoutParams layoutParams5 = textView10.getLayoutParams();
                                if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                                    i2 = marginLayoutParams.bottomMargin;
                                }
                                numValueOf = Integer.valueOf(i2);
                            }
                            textView9.setMinHeight(iLJI - C0G0D.LJI(numValueOf));
                        }
                    };
                }
            });
        }
        arrayList.add(new C1037690d08(this.LJ));
        if (!CommentListQualityOptExp.LIZJ()) {
            final C1047690dGG c1047690dGG6 = this.LJ;
            arrayList.add(new AbstractC1038750d1q<C1038870d22, C1038920d27<C1038870d22>>(c1047690dGG6) { // from class: X.0d29
                public final C1047690dGG LJ;

                @Override // X.AbstractC1038750d1q
                public final StateViewModel LJ() {
                    return new C1038920d27(C1038870d22.LIZ);
                }

                @Override // X.AbstractC1038750d1q
                public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                    ArrayList arrayList2 = new ArrayList();
                    boolean z2 = C1044770dBY.LIZ;
                    if (C1044770dBY.LIZ) {
                        final C1047690dGG c1047690dGG22 = this.LJ;
                        arrayList2.add(new AbstractC1038750d1q<C1037380czd, C1039140d2T>(c1047690dGG22) { // from class: X.0d2W
                            public final C1047690dGG LJ;

                            @Override // X.AbstractC1038750d1q
                            public final StateViewModel LJ() {
                                C1047690dGG c1047690dGG32 = this.LJ;
                                return new C1039140d2T(c1047690dGG32, new C1037380czd(c1047690dGG32.d, c1047690dGG32.h));
                            }

                            @Override // X.AbstractC1038750d1q
                            public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                                ArrayList arrayList3 = new ArrayList();
                                C1047690dGG c1047690dGG32 = this.LJ;
                                arrayList3.add(new C1044940dBp(c1047690dGG32.e, c1047690dGG32.b, "DEFAULT", c1047690dGG32));
                                C1047690dGG c1047690dGG42 = this.LJ;
                                arrayList3.add(new C1039250d2e(0, c1047690dGG42.e, c1047690dGG42.b));
                                C1047690dGG c1047690dGG52 = this.LJ;
                                arrayList3.add(new C1039200d2Z(c1047690dGG52.b, c1047690dGG52.e));
                                return arrayList3;
                            }

                            {
                                Intrinsics.checkNotNullParameter(c1047690dGG22, "context");
                                this.LJ = c1047690dGG22;
                            }

                            @Override // X.AbstractC1038750d1q
                            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                                C1039140d2T viewModel = (C1039140d2T) stateViewModel;
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                C1047200dFT c1047200dFT = new C1047200dFT(this.LJ, viewModel);
                                viewModel.getClass();
                                viewModel.i = c1047200dFT;
                                return c1047200dFT;
                            }
                        });
                    } else {
                        final C1047690dGG c1047690dGG32 = this.LJ;
                        arrayList2.add(new AbstractC1038750d1q<C1037380czd, C1039130d2S>(c1047690dGG32) { // from class: X.0d2R
                            public final C1047690dGG LJ;

                            @Override // X.AbstractC1038750d1q
                            public final StateViewModel LJ() {
                                final C1047690dGG c1047690dGG42 = this.LJ;
                                final C1037380czd c1037380czd = new C1037380czd(c1047690dGG42.d, c1047690dGG42.h);
                                return new C1038620d1d<C1037380czd>(c1047690dGG42, c1037380czd) { // from class: X.0d2S
                                    public final C1047690dGG g;
                                    public final CommentListDataFetchHelper h;

                                    @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
                                    public final void cl1(C08TW event) {
                                        Intrinsics.checkNotNullParameter(event, "event");
                                        if (event instanceof C1047950dGg) {
                                            kl1(event);
                                            return;
                                        }
                                        if (event instanceof C1047940dGf) {
                                            kl1(event);
                                            return;
                                        }
                                        if (!(event instanceof C1057430dVy)) {
                                            return;
                                        }
                                        kl1(event);
                                        CommentListDataFetchHelper commentListDataFetchHelper = this.h;
                                        if (commentListDataFetchHelper == null) {
                                            return;
                                        }
                                        EventBusWrapper.unregister(commentListDataFetchHelper);
                                        commentListDataFetchHelper.LJJII();
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        InterfaceC1046730dEi interfaceC1046730dEiFq0;
                                        InterfaceC1038710d1m interfaceC1038710d1m;
                                        super(c1037380czd);
                                        Intrinsics.checkNotNullParameter(c1047690dGG42, "cmtContext");
                                        Intrinsics.checkNotNullParameter(c1037380czd, "initialState");
                                        this.g = c1047690dGG42;
                                        CommentListDataFetchHelper commentListDataFetchHelper = new CommentListDataFetchHelper(c1047690dGG42.b, c1047690dGG42.e, this.g);
                                        this.h = commentListDataFetchHelper;
                                        Fragment fragment = c1047690dGG42.e;
                                        if (fragment != null && (interfaceC1038710d1m = (InterfaceC1038710d1m) C1056400dUJ.LIZ(InterfaceC1038710d1m.class, fragment)) != null) {
                                            interfaceC1046730dEiFq0 = interfaceC1038710d1m.Fq0();
                                        } else {
                                            interfaceC1046730dEiFq0 = null;
                                        }
                                        commentListDataFetchHelper.r = interfaceC1046730dEiFq0;
                                    }
                                };
                            }

                            {
                                Intrinsics.checkNotNullParameter(c1047690dGG32, "context");
                                this.LJ = c1047690dGG32;
                            }

                            @Override // X.AbstractC1038750d1q
                            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                                C1039130d2S viewModel = (C1039130d2S) stateViewModel;
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                return new C1047210dFU(this.LJ, viewModel);
                            }
                        });
                    }
                    arrayList2.add(new AbstractC1038750d1q<C1037920d0V, ScrollToFirstViewModel>(this.LJ) { // from class: X.0d0W
                        public final C1047690dGG LJ;

                        @Override // X.AbstractC1038750d1q
                        public final StateViewModel LJ() {
                            return new ScrollToFirstViewModel(this.LJ, new C1037920d0V(null));
                        }

                        {
                            Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
                            this.LJ = cmtContext;
                        }

                        @Override // X.AbstractC1038750d1q
                        public final UIModule LIZLLL(StateViewModel stateViewModel) {
                            ScrollToFirstViewModel viewModel = (ScrollToFirstViewModel) stateViewModel;
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            return new C1037910d0U(this.LJ, viewModel);
                        }
                    });
                    arrayList2.add(new AbstractC1038750d1q<C1037750d0E, C1037850d0O>(this.LJ) { // from class: X.0d0F
                        public final C1047690dGG LJ;

                        @Override // X.AbstractC1038750d1q
                        public final StateViewModel LJ() {
                            final C1047690dGG c1047690dGG42 = this.LJ;
                            final C1037750d0E c1037750d0E = new C1037750d0E(null);
                            return new C1038620d1d<C1037750d0E>(c1047690dGG42, c1037750d0E) { // from class: X.0d0O
                                public final C1047690dGG g;

                                @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
                                public final void cl1(C08TW event) {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    if (event instanceof C1047950dGg) {
                                        if (!C1037450czk.LIZ) {
                                            kl1(event);
                                            return;
                                        }
                                        C1047950dGg c1047950dGg = (C1047950dGg) event;
                                        VideoCommentPageParam videoCommentPageParam = c1047950dGg.LIZ;
                                        boolean z22 = c1047950dGg.LIZIZ;
                                        Fragment fragment = this.g.e;
                                        if (fragment == null) {
                                            return;
                                        }
                                        C1043750d9u c1043750d9uLIZ = C1037980d0b.LIZ(fragment);
                                        if (!z22 && !videoCommentPageParam.isForceRefresh() && (AdCommentRefreshDisableExp.LIZ(Boolean.valueOf(videoCommentPageParam.isAd())) || !c1043750d9uLIZ.f2841J)) {
                                            return;
                                        }
                                        ll1(AFLambdaS382S0000000_24.get$arr$(32));
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(c1037750d0E);
                                    Intrinsics.checkNotNullParameter(c1047690dGG42, "cmtContext");
                                    Intrinsics.checkNotNullParameter(c1037750d0E, "initialState");
                                    this.g = c1047690dGG42;
                                }
                            };
                        }

                        {
                            Intrinsics.checkNotNullParameter(context, "context");
                            this.LJ = context;
                        }

                        @Override // X.AbstractC1038750d1q
                        public final UIModule LIZLLL(StateViewModel stateViewModel) {
                            C1037850d0O viewModel = (C1037850d0O) stateViewModel;
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            return new C1037870d0Q(this.LJ, viewModel);
                        }
                    });
                    return arrayList2;
                }

                {
                    Intrinsics.checkNotNullParameter(c1047690dGG6, "context");
                    this.LJ = c1047690dGG6;
                }

                @Override // X.AbstractC1038750d1q
                public final UIModule LIZLLL(StateViewModel stateViewModel) {
                    C1038920d27 viewModel = (C1038920d27) stateViewModel;
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    return new C1039020d2H(this.LJ, viewModel);
                }
            });
        }
        final C1047690dGG c1047690dGG7 = this.LJ;
        arrayList.add(new AbstractC1038750d1q<C1038870d22, C1038840d1z>(c1047690dGG7) { // from class: X.0d1y
            public final C1047690dGG LJ;

            @Override // X.AbstractC1038750d1q
            public final StateViewModel LJ() {
                final C1047690dGG c1047690dGG8 = this.LJ;
                final C1038870d22 c1038870d22 = C1038870d22.LIZ;
                return new C1038620d1d<C1038870d22>(c1047690dGG8, c1038870d22) { // from class: X.0d1z
                    @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
                    public final void cl1(C08TW event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event instanceof C1047950dGg) {
                            kl1(event);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c1038870d22);
                        Intrinsics.checkNotNullParameter(c1047690dGG8, "cmtContext");
                        Intrinsics.checkNotNullParameter(c1038870d22, "initialState");
                    }
                };
            }

            {
                Intrinsics.checkNotNullParameter(c1047690dGG7, "context");
                this.LJ = c1047690dGG7;
            }

            @Override // X.AbstractC1038750d1q
            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                C1038840d1z viewModel = (C1038840d1z) stateViewModel;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                return new C1038800d1v(this.LJ, viewModel);
            }
        });
        final C1047690dGG c1047690dGG8 = this.LJ;
        arrayList.add(new AbstractC1038750d1q<C1037390cze, C1037710d0A>(c1047690dGG8) { // from class: X.0d0B
            public final C1047690dGG LJ;

            @Override // X.AbstractC1038750d1q
            public final StateViewModel LJ() {
                C1047690dGG c1047690dGG9 = this.LJ;
                return new C1038620d1d<C1037390cze>(c1047690dGG9, new C1037390cze(new C1063160dfD(c1047690dGG9.h))) { // from class: X.0d0A
                    @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
                    public final void cl1(C08TW event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event instanceof C1047950dGg) {
                            kl1(event);
                        } else {
                            if (!(event instanceof AbstractC1058070dX0)) {
                                return;
                            }
                            kl1(event);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(initialState);
                        Intrinsics.checkNotNullParameter(c1047690dGG9, "cmtContext");
                        Intrinsics.checkNotNullParameter(initialState, "initialState");
                    }
                };
            }

            {
                Intrinsics.checkNotNullParameter(c1047690dGG8, "context");
                this.LJ = c1047690dGG8;
            }

            @Override // X.AbstractC1038750d1q
            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                C1037710d0A viewModel = (C1037710d0A) stateViewModel;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                return new C1044580dBF(this.LJ, viewModel);
            }
        });
        final C1047690dGG c1047690dGG9 = this.LJ;
        arrayList.add(new AbstractC1038750d1q<C1037400czf, C1037730d0C>(c1047690dGG9) { // from class: X.0d0D
            public final C1047690dGG LJ;

            @Override // X.AbstractC1038750d1q
            public final StateViewModel LJ() {
                C1047690dGG c1047690dGG10 = this.LJ;
                return new C1038620d1d<C1037400czf>(c1047690dGG10, new C1037400czf(new C1063160dfD(c1047690dGG10.h))) { // from class: X.0d0C
                    @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
                    public final void cl1(C08TW event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event instanceof C1047950dGg) {
                            kl1(event);
                        } else {
                            if (!(event instanceof AbstractC1058070dX0)) {
                                return;
                            }
                            kl1(event);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(initialState);
                        Intrinsics.checkNotNullParameter(c1047690dGG10, "cmtContext");
                        Intrinsics.checkNotNullParameter(initialState, "initialState");
                    }
                };
            }

            {
                Intrinsics.checkNotNullParameter(c1047690dGG9, "context");
                this.LJ = c1047690dGG9;
            }

            @Override // X.AbstractC1038750d1q
            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                C1037730d0C viewModel = (C1037730d0C) stateViewModel;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                return new CommentMannorAdContainerModule(this.LJ, viewModel);
            }
        });
        arrayList.add(new C1037790d0I(this.LJ));
        CommentDetectorExp.LIZ();
        if (z) {
            final C1047690dGG c1047690dGG10 = this.LJ;
            arrayList.add(new AbstractC1038750d1q<C1048200dH5, C1048170dH2>(c1047690dGG10) { // from class: X.0dH3
                public final C1047690dGG LJ;

                @Override // X.AbstractC1038750d1q
                public final LifecycleOwner LJII() {
                    C1047690dGG c1047690dGG62 = this.LJ;
                    Fragment fragment = c1047690dGG62.e;
                    if (fragment == null) {
                        return c1047690dGG62.b;
                    }
                    return fragment;
                }

                @Override // X.AbstractC1038750d1q
                public final StateViewModel LJ() {
                    return new C1048170dH2(this.LJ, new C1048200dH5("", 8, new C1048250dHA(0, 0)));
                }

                {
                    Intrinsics.checkNotNullParameter(c1047690dGG10, "cmtContext");
                    this.LJ = c1047690dGG10;
                }

                @Override // X.AbstractC1038750d1q
                public final UIModule LIZLLL(StateViewModel stateViewModel) {
                    final C1048170dH2 viewModel = (C1048170dH2) stateViewModel;
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    return new UIModule<C1048200dH5, C1048170dH2>(viewModel) { // from class: X.0dHB
                        public static final int f = UnitUtils.dp2px(40);
                        public TextView e;

                        static {
                            UnitUtils.dp2px(28);
                            UnitUtils.dp2px(14);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewModel);
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        }

                        @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
                        public final void LJJII(View rootView) {
                            ViewGroup.LayoutParams layoutParams;
                            int i;
                            Intrinsics.checkNotNullParameter(rootView, "rootView");
                            super.LJJII(rootView);
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.title);
                            this.e = textView;
                            if (textView != null) {
                                Context contextLJJ = LJJ();
                                int i2 = C846380X2b.LIZ[((C1048170dH2) this.a).g.g.ordinal()];
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        i = R.color.TextReverse;
                                    } else {
                                        i = R.color.ConstTextInverse;
                                    }
                                } else {
                                    i = R.color.TextPrimary;
                                }
                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLJJ, i));
                            }
                            if (CommentOptSettingsForTitleHeight.LIZJ()) {
                                TextView textView2 = this.e;
                                if (textView2 != null) {
                                    layoutParams = textView2.getLayoutParams();
                                } else {
                                    layoutParams = null;
                                }
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, 0, 0);
                            }
                            v6(C1039060d2L.LIZ);
                        }

                        @Override // X.InterfaceC1038770d1s
                        public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
                            ViewGroup.LayoutParams layoutParams;
                            int i;
                            ViewGroup.MarginLayoutParams marginLayoutParams;
                            ViewGroup.MarginLayoutParams marginLayoutParams2;
                            ViewGroup.LayoutParams layoutParams2;
                            C1048200dH5 s = (C1048200dH5) interfaceC374110Ees;
                            Intrinsics.checkNotNullParameter(s, "s");
                            TextView textView = this.e;
                            if (textView != null) {
                                textView.setText(s.LIZ);
                            }
                            TextView textView2 = this.e;
                            if (textView2 != null) {
                                textView2.setVisibility(s.LIZIZ);
                            }
                            int i2 = 0;
                            Integer numValueOf = null;
                            Aweme awemeLIZIZ = null;
                            if (CommentOptSettingsForTitleHeight.LIZJ()) {
                                TextView textView3 = this.e;
                                if (textView3 != null) {
                                    layoutParams2 = textView3.getLayoutParams();
                                } else {
                                    layoutParams2 = null;
                                }
                                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                                if (layoutParams3 != null) {
                                    C1047690dGG c1047690dGG62 = ((C1048170dH2) this.a).g;
                                    CommentRoot<?> commentRoot = c1047690dGG62.d;
                                    VideoCommentPageParam videoCommentPageParam = c1047690dGG62.h;
                                    if (C1052020dNF.LJIIIIZZ(commentRoot) != HeaderConfig.NO_HEADER) {
                                        Lazy<C19L0> lazy = CommentHeaderWidget.q;
                                        if (commentRoot != null) {
                                            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                                        }
                                        if (C21565019Kz.LIZIZ(videoCommentPageParam, commentRoot) > 0 || C21565019Kz.LJ(awemeLIZIZ, MusicAndSearchTopBarPriority.MusicHigh) || C21565019Kz.LJ(awemeLIZIZ, MusicAndSearchTopBarPriority.SearchHigh)) {
                                            TextView textView4 = this.e;
                                            if (textView4 != null) {
                                                textView4.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CommentOptSettingsForTitleHeight.LIZ().LIZLLL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                            }
                                            TextView textView5 = this.e;
                                            if (textView5 != null) {
                                                C1072340du1.LIZ(textView5, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CommentOptSettingsForTitleHeight.LIZ().LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    TextView textView6 = this.e;
                                    if (textView6 != null) {
                                        textView6.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CommentOptSettingsForTitleHeight.LIZ().LJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    }
                                    TextView textView7 = this.e;
                                    if (textView7 != null) {
                                        C1072340du1.LIZ(textView7, 0);
                                    }
                                    layoutParams3.gravity = 17;
                                    return;
                                }
                                return;
                            }
                            TextView textView8 = this.e;
                            if (textView8 != null) {
                                layoutParams = textView8.getLayoutParams();
                            } else {
                                layoutParams = null;
                            }
                            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams;
                            if (marginLayoutParams3 == null) {
                                return;
                            }
                            C1048250dHA c1048250dHA = s.LIZJ;
                            marginLayoutParams3.setMargins(c1048250dHA.LIZ, c1048250dHA.LIZIZ, c1048250dHA.LIZJ, c1048250dHA.LIZLLL);
                            TextView textView9 = this.e;
                            if (textView9 == null) {
                                return;
                            }
                            int i3 = f;
                            ViewGroup.LayoutParams layoutParams4 = textView9.getLayoutParams();
                            if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                                i = marginLayoutParams2.topMargin;
                            } else {
                                i = 0;
                            }
                            int iLJI = i3 - C0G0D.LJI(Integer.valueOf(i));
                            TextView textView10 = this.e;
                            if (textView10 != null) {
                                ViewGroup.LayoutParams layoutParams5 = textView10.getLayoutParams();
                                if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                                    i2 = marginLayoutParams.bottomMargin;
                                }
                                numValueOf = Integer.valueOf(i2);
                            }
                            textView9.setMinHeight(iLJI - C0G0D.LJI(numValueOf));
                        }
                    };
                }
            });
        }
        return arrayList;
    }

    public C1038950d2A(C1047690dGG cmtContext) {
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        this.LJ = cmtContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        final C1042780d8L viewModel = (C1042780d8L) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        final C1047690dGG c1047690dGG = this.LJ;
        return new C1038650d1g<C1038870d22, C1042780d8L>(c1047690dGG, viewModel) { // from class: X.0d8J
            public final C1047690dGG e;
            public View f;

            /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
            @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJII(android.view.View r8) {
                /*
                    Method dump skipped, instructions count: 300
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1042760d8J.LJJII(android.view.View):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel);
                Intrinsics.checkNotNullParameter(c1047690dGG, "cmtContext");
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                this.e = c1047690dGG;
            }
        };
    }
}
