package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.ShowType;
import com.bytedance.android.gamecp.business.gamedetail.strategy.scene.GameDetailScene;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.11pN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19661011pN implements InterfaceC19661511pS {
    public static final /* synthetic */ int LIZJ = 0;
    public final /* synthetic */ AbstractC19664811pz LIZIZ;

    @Override // X.InterfaceC19661511pS
    public final void LIZ(DialogFragment dialog, String statusBarMode) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(statusBarMode, "statusBarMode");
        this.LIZIZ.LIZ(dialog, statusBarMode);
    }

    @Override // X.InterfaceC19661511pS
    public final void LIZIZ(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.LIZIZ.LIZIZ(dialog);
    }

    @Override // X.InterfaceC19661511pS
    public final C19662611pd LIZJ(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        return this.LIZIZ.LIZJ(frameLayout);
    }

    @Override // X.InterfaceC19661511pS
    public final C19664911q0 LIZLLL(Context ctx, Window window, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LIZLLL(ctx, window, z, z2);
    }

    @Override // X.InterfaceC19661511pS
    public final void LJ(Dialog dialog) {
        this.LIZIZ.LJ(dialog);
    }

    @Override // X.InterfaceC19661511pS
    public final void onViewCreated(View view) {
        this.LIZIZ.onViewCreated(view);
    }

    public AbstractC19661011pN(GameDetailScene scene, final ShowType showType) {
        AbstractC19664811pz abstractC19664811pz;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(showType, "showType");
        InterfaceC19661511pS.LIZ.getClass();
        int i = C19623311jI.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    abstractC19664811pz = new AbstractC19664811pz(showType) { // from class: X.11py
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(showType);
                            Intrinsics.checkNotNullParameter(showType, "showType");
                            C826900WPd.LIZJ(R.color.__res_0x7f0603d9);
                        }

                        @Override // X.InterfaceC19661511pS
                        public final void onViewCreated(View view) {
                            View rootView;
                            if (view != null && (rootView = view.getRootView()) != null) {
                                AbstractC19664811pz.LJFF(rootView);
                            }
                        }

                        @Override // X.AbstractC19664811pz, X.InterfaceC19661511pS
                        public final void LIZIZ(Dialog dialog) {
                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                            super.LIZIZ(dialog);
                            Window window = dialog.getWindow();
                            if (window != null) {
                                window.getStatusBarColor();
                            }
                            C846970X4i.LIZJ(dialog.getWindow());
                        }

                        @Override // X.InterfaceC19661511pS
                        public final C19662611pd LIZJ(FrameLayout frameLayout) {
                            Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
                            if (this.LIZIZ == ShowType.FLOAT) {
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                                layoutParams.gravity = 80;
                                return new C19662611pd(LJI().LIZJ, false, layoutParams, 8);
                            }
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                            layoutParams2.gravity = 80;
                            return new C19662611pd((int) C19545111Sc.LIZ(), false, layoutParams2, 12);
                        }

                        @Override // X.InterfaceC19661511pS
                        public final void LIZ(DialogFragment dialog, String statusBarMode) {
                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                            Intrinsics.checkNotNullParameter(statusBarMode, "statusBarMode");
                            if (this.LIZIZ == ShowType.FLOAT) {
                                dialog.setStyle(1, R.style.__res_0x7f120810);
                            } else {
                                dialog.setStyle(0, R.style.__res_0x7f120811);
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:15:0x0077  */
                        /* JADX WARN: Removed duplicated region for block: B:18:0x00ce  */
                        @Override // X.InterfaceC19661511pS
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final X.C19664911q0 LIZLLL(android.content.Context r37, android.view.Window r38, boolean r39, boolean r40) {
                            /*
                                Method dump skipped, instructions count: 219
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C19664711py.LIZLLL(android.content.Context, android.view.Window, boolean, boolean):X.11q0");
                        }
                    };
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                abstractC19664811pz = new AbstractC19664811pz(showType) { // from class: X.11pw
                    public int LIZLLL;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(showType);
                        Intrinsics.checkNotNullParameter(showType, "showType");
                        this.LIZLLL = C826900WPd.LIZJ(R.color.__res_0x7f0603d9);
                    }

                    @Override // X.AbstractC19664811pz, X.InterfaceC19661511pS
                    public final void LJ(Dialog dialog) {
                        Window window;
                        if (dialog != null) {
                            window = dialog.getWindow();
                        } else {
                            window = null;
                        }
                        int i2 = this.LIZLLL;
                        if (window != null && window.getStatusBarColor() != i2) {
                            window.setStatusBarColor(i2);
                        }
                    }

                    @Override // X.InterfaceC19661511pS
                    public final void onViewCreated(View view) {
                        View rootView;
                        if ((C835770Wjk.LIZ() || this.LIZIZ == ShowType.SPLIT_SCREEN) && view != null && (rootView = view.getRootView()) != null) {
                            AbstractC19664811pz.LJFF(rootView);
                        }
                    }

                    @Override // X.AbstractC19664811pz, X.InterfaceC19661511pS
                    public final void LIZIZ(Dialog dialog) {
                        int statusBarColor;
                        Intrinsics.checkNotNullParameter(dialog, "dialog");
                        super.LIZIZ(dialog);
                        Window window = dialog.getWindow();
                        if (window != null) {
                            statusBarColor = window.getStatusBarColor();
                        } else {
                            statusBarColor = -1;
                        }
                        this.LIZLLL = statusBarColor;
                        if (!C835770Wjk.LIZ() && this.LIZIZ != ShowType.SPLIT_SCREEN) {
                            Window window2 = dialog.getWindow();
                            if (window2 != null) {
                                window2.setType(1000);
                                return;
                            }
                            return;
                        }
                        C846970X4i.LIZJ(dialog.getWindow());
                    }

                    @Override // X.InterfaceC19661511pS
                    public final C19662611pd LIZJ(FrameLayout frameLayout) {
                        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
                        ShowType showType2 = this.LIZIZ;
                        if (showType2 == ShowType.FLOAT) {
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                            layoutParams.gravity = 80;
                            return new C19662611pd(LJI().LIZJ, false, layoutParams, 8);
                        }
                        if (showType2 == ShowType.SPLIT_SCREEN) {
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                            layoutParams2.gravity = 85;
                            return new C19662611pd(C826900WPd.LJII(), true, layoutParams2, 8);
                        }
                        if (C835770Wjk.LIZ()) {
                            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
                            layoutParams3.gravity = 80;
                            return new C19662611pd((int) C19545111Sc.LIZ(), false, layoutParams3, 12);
                        }
                        ViewGroup.LayoutParams layoutParams4 = frameLayout.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                        CoordinatorLayout.LayoutParams layoutParams5 = (CoordinatorLayout.LayoutParams) layoutParams4;
                        ((ViewGroup.MarginLayoutParams) layoutParams5).width = C826900WPd.LIZIZ(375.0f);
                        layoutParams5.gravity = 8388613;
                        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(C826900WPd.LIZIZ(375.0f), -2);
                        layoutParams6.gravity = 85;
                        return new C19662611pd(C826900WPd.LJII(), 8388613, C835770Wjk.LIZ(), layoutParams5, layoutParams6);
                    }

                    @Override // X.InterfaceC19661511pS
                    public final void LIZ(DialogFragment dialog, String statusBarMode) {
                        Intrinsics.checkNotNullParameter(dialog, "dialog");
                        Intrinsics.checkNotNullParameter(statusBarMode, "statusBarMode");
                        ShowType showType2 = this.LIZIZ;
                        if (showType2 == ShowType.SPLIT_SCREEN) {
                            dialog.setStyle(1, R.style.__res_0x7f120812);
                            return;
                        }
                        if (showType2 == ShowType.FLOAT) {
                            dialog.setStyle(1, R.style.__res_0x7f120810);
                        } else if (C835770Wjk.LIZ()) {
                            dialog.setStyle(0, R.style.__res_0x7f120811);
                        } else {
                            dialog.setStyle(0, R.style.__res_0x7f120819);
                        }
                    }

                    @Override // X.InterfaceC19661511pS
                    public final C19664911q0 LIZLLL(Context ctx, Window window, boolean z, boolean z2) {
                        Intrinsics.checkNotNullParameter(ctx, "ctx");
                        InterfaceC19661511pS.LIZ.getClass();
                        int i2 = C19665111q2.LIZIZ;
                        int i3 = C19665111q2.LJ;
                        int i4 = C19665111q2.LIZLLL;
                        return new C19664911q0(new C19649911na(0, false, new AudienceReverseBtnConfig.BtnUIStyle(null, null, null, null, null, null, null, null, null, null, null, 2047, null), new C19602811fz(R.drawable.__res_0x7f082284, R.drawable.__res_0x7f082286, R.drawable.__res_0x7f0821f9, R.color.white, 48), true, window), new C197290120v(null), new C19685411tJ(i4, true, false, i3), new C19665211q3(true, true, C19665111q2.LJFF, 16), new C19656711og(true), new C1759040vlb(i2, 1, 0), new C19685511tK(i4, true, true, i3 + i2), new C19623911jO(new C19602711fy(R.drawable.__res_0x7f082285, R.drawable.__res_0x7f082286, R.drawable.__res_0x7f0821fa, R.color.white, 40), new C19602811fz(R.drawable.__res_0x7f082284, R.drawable.__res_0x7f082286, R.drawable.__res_0x7f0821f9, R.color.white, 48)), new C962170b2K(R.color.__res_0x7f060cd9), null, LJI(), 512);
                    }
                };
            }
        } else {
            abstractC19664811pz = new AbstractC19664811pz(showType) { // from class: X.11px
                public int LIZLLL;
                public final boolean LJ;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(showType);
                    Intrinsics.checkNotNullParameter(showType, "showType");
                    this.LIZLLL = C826900WPd.LIZJ(R.color.__res_0x7f0603d9);
                    this.LJ = true;
                }

                @Override // X.AbstractC19664811pz, X.InterfaceC19661511pS
                public final void LJ(Dialog dialog) {
                    Window window;
                    if (dialog != null) {
                        window = dialog.getWindow();
                    } else {
                        window = null;
                    }
                    int i2 = this.LIZLLL;
                    if (window != null && window.getStatusBarColor() != i2) {
                        window.setStatusBarColor(i2);
                    }
                }

                @Override // X.InterfaceC19661511pS
                public final void onViewCreated(View view) {
                    View rootView;
                    if ((C835770Wjk.LIZ() || this.LIZIZ == ShowType.FLOAT) && view != null && (rootView = view.getRootView()) != null) {
                        AbstractC19664811pz.LJFF(rootView);
                    }
                }

                @Override // X.AbstractC19664811pz, X.InterfaceC19661511pS
                public final void LIZIZ(Dialog dialog) {
                    int statusBarColor;
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    super.LIZIZ(dialog);
                    Window window = dialog.getWindow();
                    if (window != null) {
                        statusBarColor = window.getStatusBarColor();
                    } else {
                        statusBarColor = -1;
                    }
                    this.LIZLLL = statusBarColor;
                    if (C835770Wjk.LIZ()) {
                        C846970X4i.LIZJ(dialog.getWindow());
                        return;
                    }
                    Window window2 = dialog.getWindow();
                    if (window2 == null) {
                        return;
                    }
                    window2.setType(1000);
                }

                @Override // X.InterfaceC19661511pS
                public final C19662611pd LIZJ(FrameLayout frameLayout) {
                    int iLIZIZ;
                    Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
                    if (this.LIZIZ == ShowType.FLOAT) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                        layoutParams.gravity = 80;
                        return new C19662611pd(LJI().LIZJ, false, layoutParams, 8);
                    }
                    if (C835770Wjk.LIZ()) {
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                        layoutParams2.gravity = 80;
                        float fLIZ = C19545111Sc.LIZ();
                        if (this.LJ) {
                            iLIZIZ = 0;
                        } else {
                            iLIZIZ = C826900WPd.LIZIZ(44.0f);
                        }
                        return new C19662611pd(MathKt__MathJVMKt.roundToInt(fLIZ + iLIZIZ), false, layoutParams2, 12);
                    }
                    ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                    CoordinatorLayout.LayoutParams layoutParams4 = (CoordinatorLayout.LayoutParams) layoutParams3;
                    ((ViewGroup.MarginLayoutParams) layoutParams4).width = C826900WPd.LIZIZ(375.0f);
                    layoutParams4.gravity = 8388613;
                    FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(C826900WPd.LIZIZ(375.0f), -2);
                    layoutParams5.gravity = 85;
                    return new C19662611pd(C826900WPd.LJII(), 8388613, C835770Wjk.LIZ(), layoutParams4, layoutParams5);
                }

                @Override // X.InterfaceC19661511pS
                public final void LIZ(DialogFragment dialog, String statusBarMode) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    Intrinsics.checkNotNullParameter(statusBarMode, "statusBarMode");
                    if (this.LIZIZ == ShowType.FLOAT) {
                        dialog.setStyle(1, R.style.__res_0x7f120810);
                    } else if (C835770Wjk.LIZ()) {
                        dialog.setStyle(0, R.style.__res_0x7f120811);
                    } else {
                        dialog.setStyle(0, R.style.__res_0x7f120819);
                    }
                }

                @Override // X.InterfaceC19661511pS
                public final C19664911q0 LIZLLL(Context ctx, Window window, boolean z, boolean z2) {
                    boolean z3;
                    boolean z4;
                    int i2;
                    int i3;
                    int iLJII;
                    Intrinsics.checkNotNullParameter(ctx, "ctx");
                    InterfaceC19661511pS.LIZ.getClass();
                    int i4 = C19665111q2.LIZIZ;
                    int i5 = C19665111q2.LJ + i4;
                    C19649911na c19649911na = new C19649911na(0, C835770Wjk.LIZ(), new AudienceReverseBtnConfig.BtnUIStyle(null, null, null, null, null, null, null, null, null, null, null, 2047, null), new C19602811fz(R.drawable.__res_0x7f082284, R.drawable.__res_0x7f082286, R.drawable.__res_0x7f0821f9, R.color.white, 48), true, window);
                    C197290120v c197290120v = new C197290120v(null);
                    C19685411tJ c19685411tJ = new C19685411tJ(0, true, C835770Wjk.LIZ(), i5);
                    if ((!z || z2) && !this.LJ) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z && z2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (C835770Wjk.LIZ()) {
                        i2 = C19665111q2.LJI;
                    } else {
                        i2 = C19665111q2.LJFF;
                    }
                    if (C835770Wjk.LIZ() && z3) {
                        i3 = i4;
                    } else {
                        i3 = 0;
                    }
                    C19665211q3 c19665211q3 = new C19665211q3(false, false, i2, i3, z4);
                    C19656711og c19656711og = new C19656711og(false);
                    if (C835770Wjk.LIZ()) {
                        iLJII = 0;
                    } else {
                        iLJII = C826900WPd.LJII() - i4;
                    }
                    return new C19664911q0(c19649911na, c197290120v, c19685411tJ, c19665211q3, c19656711og, new C1759040vlb(iLJII, i4), new C19685511tK(0, true, C835770Wjk.LIZ(), i5), new C19623911jO(new C19602711fy(R.drawable.__res_0x7f082285, R.drawable.__res_0x7f082286, R.drawable.__res_0x7f0821fa, R.color.white, 40), new C19602811fz(R.drawable.__res_0x7f082284, R.drawable.__res_0x7f082286, R.drawable.__res_0x7f0821f9, R.color.white, 48)), new C962170b2K(R.color.__res_0x7f060cd9), null, LJI(), 512);
                }
            };
        }
        this.LIZIZ = abstractC19664811pz;
    }
}
