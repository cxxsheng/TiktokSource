package X;

import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.comment.experiment.CommentComponentCommunicateNewSettings;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.social.at.BaseAtModule2;
import com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchLayout;
import com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchLoadingView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0deV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062720deV extends AbstractC1038750d1q<C1062730deW, C1062710deU> {
    public final C1055690dTA LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new StateViewModel<C1062730deW>(this.LJ, new C1062730deW(null)) { // from class: X.0deU
            @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
            public final void cl1(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1049730dJY) {
                    kl1(event);
                } else if (event instanceof C1049760dJb) {
                    kl1(event);
                } else {
                    if (!(event instanceof C1049750dJa)) {
                        return;
                    }
                    kl1(event);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(initialState);
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                Intrinsics.checkNotNullParameter(initialState, "initialState");
            }
        };
    }

    public C1062720deV(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        final C1062710deU viewModel = (C1062710deU) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (this.LJ.f) {
            return new C1062750deY(this.LJ, viewModel);
        }
        final C1055690dTA c1055690dTA = this.LJ;
        return new BaseAtModule2(c1055690dTA, viewModel) { // from class: X.0deX
            public boolean N;

            /* renamed from: O, reason: collision with root package name */
            public RecyclerView f2876O;
            public DmtTextView P;
            public CommentAtSearchLoadingView Q;
            public CommentAtSearchLayout R;
            public final List<RecyclerView> S;
            public final List<DmtTextView> T;
            public final List<CommentAtSearchLayout> U;
            public final float V;
            public int W;

            /* renamed from: X, reason: collision with root package name */
            public View f2877X;

            /* renamed from: Y, reason: collision with root package name */
            public final boolean f2878Y;
            public boolean Z;

            @Override // X.InterfaceC1062950des
            public final List<DmtTextView> LJIILIIL() {
                LJJLIIIJ();
                return this.T;
            }

            @Override // X.InterfaceC1062950des
            public final List<RecyclerView> LJIJJLI() {
                LJJLIIIJ();
                return this.S;
            }

            @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2
            public final CommentAtSearchLayout LJJIJL() {
                LJJLIIIJ();
                if (this.e.f2865t) {
                    return this.R;
                }
                return this.q;
            }

            @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2
            public final CommentAtSearchLoadingView LJJIJLIJ() {
                LJJLIIIJ();
                if (this.e.f2865t) {
                    return this.Q;
                }
                return this.o;
            }

            @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2
            public final DmtTextView LJJIL() {
                LJJLIIIJ();
                if (this.e.f2865t) {
                    return this.P;
                }
                return this.n;
            }

            @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2
            public final RecyclerView LJJJIL() {
                LJJLIIIJ();
                if (this.e.f2865t) {
                    return this.f2876O;
                }
                return this.f12700m;
            }

            @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2
            public final void LJJLI() {
                super.LJJLI();
                InterfaceC1062900den interfaceC1062900den = this.L;
                if (interfaceC1062900den != null) {
                    interfaceC1062900den.LIZLLL();
                }
            }

            @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2, X.InterfaceC1058400dXX
            public final void ue0() {
                super.ue0();
                View view = this.f2877X;
                if (view != null) {
                    ViewExtensionsKt.makeGone(view);
                }
            }

            @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2
            public final void LJJIJIIJIL() {
                if (this.L == null) {
                    super.LJJIJIIJIL();
                    A91(KeyboardUtils.getKeyBoardHeightInPx());
                } else {
                    LJJJJZI();
                }
            }

            @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2
            public final void dismiss() {
                View view = this.f2877X;
                if (view != null) {
                    ViewExtensionsKt.makeGone(view);
                }
                CommentAtSearchLayout commentAtSearchLayoutLJJIJL = LJJIJL();
                if (commentAtSearchLayoutLJJIJL != null) {
                    commentAtSearchLayoutLJJIJL.LIZ();
                }
                this.e.f2854m = false;
                Qa0(0, false);
            }

            @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2
            public final void LJJIJ() {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                this.B = new C1062840deh(this.e.d, 0);
                View view = this.d;
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jn6)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS57S0100000_20(this, 183));
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                this.f2877X = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                C1062840deh c1062840deh = this.B;
                if (c1062840deh != null) {
                    String str = this.u;
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    c1062840deh.F = str;
                }
            }

            public final int LJJLIIIIJ() {
                int keyBoardHeightInPx;
                int height;
                int screenHeight;
                ViewGroup viewGroupSB0;
                View operationLayout;
                int i = this.W;
                C1058500dXh c1058500dXh = InterfaceC1058480dXf.g0;
                C1055690dTA c1055690dTA2 = this.e;
                c1058500dXh.getClass();
                InterfaceC1058480dXf interfaceC1058480dXfLIZ = C1058500dXh.LIZ(c1055690dTA2);
                int height2 = 0;
                if (interfaceC1058480dXfLIZ != null) {
                    keyBoardHeightInPx = interfaceC1058480dXfLIZ.kn0();
                } else {
                    keyBoardHeightInPx = 0;
                }
                C1036370cy0 c1036370cy0 = InterfaceC1049550dJG.LLZLLIL;
                C1055690dTA c1055690dTA3 = this.e;
                c1036370cy0.getClass();
                InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(c1055690dTA3);
                if (interfaceC1049550dJGLIZ != null && (operationLayout = interfaceC1049550dJGLIZ.getOperationLayout()) != null) {
                    height = operationLayout.getHeight();
                } else {
                    height = 0;
                }
                C1048760dHz c1048760dHz = InterfaceC1049390dJ0.LLZLL;
                C1055690dTA c1055690dTA4 = this.e;
                c1048760dHz.getClass();
                InterfaceC1049390dJ0 interfaceC1049390dJ0LIZ = C1048760dHz.LIZ(c1055690dTA4);
                if (interfaceC1049390dJ0LIZ != null && (viewGroupSB0 = interfaceC1049390dJ0LIZ.sB0()) != null) {
                    height2 = viewGroupSB0.getHeight();
                }
                if (this.f2878Y) {
                    screenHeight = ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext());
                } else {
                    screenHeight = UIUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext());
                }
                if (this.e.LJIIIZ()) {
                    keyBoardHeightInPx = KeyboardUtils.getKeyBoardHeightInPx();
                } else {
                    screenHeight -= KeyboardUtils.getKeyBoardHeightInPx();
                }
                return RangesKt___RangesKt.coerceAtMost(i, (((screenHeight - keyBoardHeightInPx) - height) - height2) - 130);
            }

            public final void LJJLIIIJ() {
                View viewInflate;
                View viewInflate2;
                CommentAtSearchLayout commentAtSearchLayout;
                CommentAtSearchLoadingView commentAtSearchLoadingView;
                RecyclerView recyclerView;
                DmtTextView dmtTextView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                RecyclerView recyclerView2;
                DmtTextView dmtTextView2;
                CommentAtSearchLayout commentAtSearchLayout2;
                Drawable background;
                Drawable background2;
                ViewStub viewStub;
                ViewStub viewStub2;
                if (this.N) {
                    return;
                }
                this.N = true;
                View view = this.d;
                CommentAtSearchLoadingView commentAtSearchLoadingView2 = null;
                if (view != null && (viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4q__res_0x7f0ac75f)) != null) {
                    viewInflate = viewStub2.inflate();
                } else {
                    viewInflate = null;
                }
                View view2 = this.d;
                if (view2 != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4q__res_0x7f0ac75e)) != null) {
                    viewInflate2 = viewStub.inflate();
                } else {
                    viewInflate2 = null;
                }
                if (viewInflate2 != null) {
                    commentAtSearchLayout = (CommentAtSearchLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.c0m);
                } else {
                    commentAtSearchLayout = null;
                }
                this.q = commentAtSearchLayout;
                if (viewInflate2 != null) {
                    commentAtSearchLoadingView = (CommentAtSearchLoadingView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.loading_view);
                } else {
                    commentAtSearchLoadingView = null;
                }
                this.o = commentAtSearchLoadingView;
                if (viewInflate2 != null) {
                    recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.wpy);
                } else {
                    recyclerView = null;
                }
                this.f12700m = recyclerView;
                if (viewInflate2 != null) {
                    dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id._197_res_0x7f0ab76e);
                } else {
                    dmtTextView = null;
                }
                this.n = dmtTextView;
                View view3 = this.d;
                if (view3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ztx);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (viewInflate != null) {
                    recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wpy);
                } else {
                    recyclerView2 = null;
                }
                this.f2876O = recyclerView2;
                if (viewInflate != null) {
                    dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._197_res_0x7f0ab76e);
                } else {
                    dmtTextView2 = null;
                }
                this.P = dmtTextView2;
                if (viewInflate != null) {
                    commentAtSearchLayout2 = (CommentAtSearchLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c0m);
                } else {
                    commentAtSearchLayout2 = null;
                }
                this.R = commentAtSearchLayout2;
                if (viewInflate != null) {
                    commentAtSearchLoadingView2 = (CommentAtSearchLoadingView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.loading_view);
                }
                this.Q = commentAtSearchLoadingView2;
                ((ArrayList) this.S).add(this.f12700m);
                ((ArrayList) this.S).add(this.f2876O);
                ((ArrayList) this.T).add(this.n);
                ((ArrayList) this.T).add(this.P);
                ((ArrayList) this.U).add(this.q);
                ((ArrayList) this.U).add(this.R);
                CommentAtSearchLayout commentAtSearchLayout3 = this.q;
                if (commentAtSearchLayout3 != null && (background2 = commentAtSearchLayout3.getBackground()) != null) {
                    C1055690dTA c1055690dTA2 = this.e;
                    background2.setTint(CommentColorUtil.LIZ(c1055690dTA2.b, R.color.__res_0x7f060004, c1055690dTA2.g));
                }
                CommentAtSearchLayout commentAtSearchLayout4 = this.R;
                if (commentAtSearchLayout4 != null && (background = commentAtSearchLayout4.getBackground()) != null) {
                    C1055690dTA c1055690dTA3 = this.e;
                    background.setTint(CommentColorUtil.LIZ(c1055690dTA3.b, R.color.__res_0x7f060004, c1055690dTA3.g));
                }
                CommentAtSearchLoadingView commentAtSearchLoadingView3 = this.o;
                if (commentAtSearchLoadingView3 != null) {
                    C1055690dTA c1055690dTA4 = this.e;
                    commentAtSearchLoadingView3.setTextColor(CommentColorUtil.LIZ(c1055690dTA4.b, R.color.__res_0x7f060198, c1055690dTA4.g));
                }
                CommentAtSearchLoadingView commentAtSearchLoadingView4 = this.Q;
                if (commentAtSearchLoadingView4 != null) {
                    C1055690dTA c1055690dTA5 = this.e;
                    commentAtSearchLoadingView4.setTextColor(CommentColorUtil.LIZ(c1055690dTA5.b, R.color.__res_0x7f060198, c1055690dTA5.g));
                }
                DmtTextView dmtTextView3 = this.P;
                if (dmtTextView3 != null) {
                    C1055690dTA c1055690dTA6 = this.e;
                    dmtTextView3.setTextColor(CommentColorUtil.LIZ(c1055690dTA6.b, R.color.__res_0x7f060198, c1055690dTA6.g));
                }
                DmtTextView dmtTextView4 = this.n;
                if (dmtTextView4 != null) {
                    C1055690dTA c1055690dTA7 = this.e;
                    dmtTextView4.setTextColor(CommentColorUtil.LIZ(c1055690dTA7.b, R.color.__res_0x7f060198, c1055690dTA7.g));
                }
                FadeImageView fadeImageView = this.y;
                if (fadeImageView != null) {
                    Context context = fadeImageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Drawable drawable = fadeImageView.getDrawable();
                    Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                    CommentColorUtil.LIZLLL(context, drawable, R.color.TextSecondary, this.e.g);
                }
            }

            @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2
            public final void LJJJJZ(String method) {
                Intrinsics.checkNotNullParameter(method, "method");
                if (this.e.LJIIIZ()) {
                    C1055690dTA c1055690dTA2 = this.e;
                    if (!c1055690dTA2.h && !c1055690dTA2.i && !c1055690dTA2.k) {
                        InterfaceC1049550dJG.LLZLLIL.getClass();
                        InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(c1055690dTA2);
                        if (interfaceC1049550dJGLIZ != null) {
                            interfaceC1049550dJGLIZ.openKeyboard(true, 0L, true);
                        }
                    }
                }
                super.LJJJJZ(method);
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x00a0  */
            @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2, X.InterfaceC1058400dXX
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void A91(int r5) {
                /*
                    r4 = this;
                    com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchLayout r0 = r4.LJJIJL()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.content.Context r1 = r4.LJJ()
                    float r0 = r4.V
                    float r3 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                    com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchLayout r0 = r4.LJJIJL()
                    r1 = 0
                    if (r0 == 0) goto La2
                    int r0 = r0.getAdjustMargin()
                L1c:
                    float r0 = (float) r0
                    float r3 = r3 + r0
                    X.0dTA r0 = r4.e
                    X.0dTB r0 = r0.E
                    if (r0 == 0) goto La0
                    int r0 = r0.LIZ()
                    if (r0 <= 0) goto La0
                    X.0dTA r0 = r4.e
                    X.0dTB r0 = r0.E
                    if (r0 == 0) goto L34
                    int r1 = r0.LIZ()
                L34:
                    int r1 = r1 - r5
                    float r2 = (float) r1
                    android.content.Context r1 = r4.LJJ()
                    float r0 = r4.s
                    float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                    float r2 = r2 - r0
                    int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                    if (r0 > 0) goto La0
                    android.content.Context r0 = r4.LJJ()
                    int r0 = com.bytedance.common.utility.UIUtils.getScreenWidth(r0)
                    float r2 = (float) r0
                    android.content.Context r1 = r4.LJJ()
                    float r0 = r4.s
                    float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                    float r2 = r2 - r0
                    int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                    if (r0 >= 0) goto La0
                    android.content.Context r0 = r4.LJJ()
                    int r0 = com.bytedance.common.utility.UIUtils.getScreenWidth(r0)
                    int r0 = r0 - r5
                    float r2 = (float) r0
                    android.content.Context r1 = r4.LJJ()
                    float r0 = r4.s
                    float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                    float r2 = r2 - r0
                    int r0 = (int) r2
                L73:
                    r4.W = r0
                    r4.LJJLIIIJ()
                    java.util.List<com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchLayout> r0 = r4.U
                    if (r0 == 0) goto La5
                    java.util.Iterator r3 = r0.iterator()
                L80:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto La5
                    java.lang.Object r2 = r3.next()
                    com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchLayout r2 = (com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchLayout) r2
                    if (r2 == 0) goto L80
                    android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
                    if (r1 == 0) goto L9a
                    int r0 = r4.LJJLIIIIJ()
                    r1.height = r0
                L9a:
                    int r0 = r4.W
                    r2.setInitValue(r0)
                    goto L80
                La0:
                    int r0 = (int) r3
                    goto L73
                La2:
                    r0 = 0
                    goto L1c
                La5:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1062740deX.A91(int):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:54:0x00dd  */
            @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJJLL(boolean r10) {
                /*
                    Method dump skipped, instructions count: 305
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1062740deX.LJJJLL(boolean):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                boolean z;
                super(c1055690dTA, viewModel);
                Intrinsics.checkNotNullParameter(c1055690dTA, "inputContext");
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                this.S = new ArrayList();
                this.T = new ArrayList();
                this.U = new ArrayList();
                this.V = 121.0f;
                if (DeviceUtils.isOppo() && StringsKt__StringsJVMKt.equals("OP4E75L1", Build.DEVICE, true)) {
                    z = true;
                } else {
                    z = false;
                }
                this.f2878Y = z;
                this.Z = true;
            }

            private final void Qa0(int i, boolean z) {
                Fragment fragment;
                if (!CommentComponentCommunicateNewSettings.LIZ()) {
                    C1062780deb c1062780deb = InterfaceC1062770dea.f0;
                    C1055690dTA c1055690dTA2 = this.e;
                    c1062780deb.getClass();
                    if (c1055690dTA2 != null && (fragment = c1055690dTA2.e) != null) {
                        Intrinsics.checkNotNull(fragment);
                        InterfaceC1062770dea interfaceC1062770dea = (InterfaceC1062770dea) C1056400dUJ.LIZ(InterfaceC1062770dea.class, fragment);
                        if (interfaceC1062770dea != null) {
                            interfaceC1062770dea.Qa0(i, z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                InterfaceC1062770dea interfaceC1062770dea2 = (InterfaceC1062770dea) this.a.al1(InterfaceC1062770dea.class);
                if (interfaceC1062770dea2 == null) {
                    return;
                }
                interfaceC1062770dea2.Qa0(i, z);
            }

            @Override // com.ss.android.ugc.aweme.social.at.BaseAtModule2, X.InterfaceC1058400dXX
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                super.beforeTextChanged(charSequence, i, i2, i3);
                this.Z = true;
            }
        };
    }
}
