package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ec.host.api.player.IPlayAbility;
import com.bytedance.android.shopping.legacy.DragRelativeLayout;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cpj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329880Cpj implements InterfaceC329730CpU {
    public final C329710CpS LIZ;
    public DragRelativeLayout LIZIZ;
    public C329940Cpp LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public boolean LJFF;
    public boolean LJI;
    public final C329890Cpk LJII;
    public final C329870Cpi LJIIIIZZ;
    public final C329920Cpn LJIIIZ;

    @Override // X.InterfaceC329730CpU
    public final C329870Cpi LJFF() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC329730CpU
    public final ViewGroup getView() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC329730CpU
    public final void onPageDestroy() {
        this.LJII.LIZIZ(false, true, false, false);
    }

    @Override // X.InterfaceC329730CpU
    public final void pause() {
        IPlayAbility iPlayAbilityLIZLLL = this.LJII.LIZLLL();
        if (iPlayAbilityLIZLLL != null) {
            iPlayAbilityLIZLLL.pause();
        }
        this.LJI = true;
    }

    @Override // X.InterfaceC329730CpU
    public final void resume() {
        IPlayAbility iPlayAbilityLIZLLL = this.LJII.LIZLLL();
        if (iPlayAbilityLIZLLL != null) {
            iPlayAbilityLIZLLL.resume();
        }
    }

    @Override // X.InterfaceC329730CpU
    public final void LJII() {
        C329890Cpk c329890Cpk = this.LJII;
        AbstractC329930Cpo abstractC329930Cpo = c329890Cpk.LIZLLL.LIZ.LIZLLL.LJI;
        if (abstractC329930Cpo != null) {
            C330000Cpv c330000Cpv = c329890Cpk.LIZJ;
            boolean z = AbstractC329930Cpo.LJFF;
            abstractC329930Cpo.LJFF(c330000Cpv, null);
        }
    }

    @Override // X.InterfaceC329730CpU
    public final void LIZ() {
        InterfaceC329490Cp6 interfaceC329490Cp6;
        InterfaceC328280Cn9 interfaceC328280Cn9 = this.LIZ.LIZ.L1;
        if (interfaceC328280Cn9 == null || !interfaceC328280Cn9.LIZJ() || !this.LIZ.LIZ()) {
            if (LIZIZ()) {
                this.LJFF = true;
                C329940Cpp c329940Cpp = this.LIZJ;
                if (c329940Cpp != null && (interfaceC329490Cp6 = c329940Cpp.LIZIZ) != null) {
                    interfaceC329490Cp6.LJ(c329940Cpp);
                }
            }
            pause();
        }
    }

    public final boolean LIZIZ() {
        if (!this.LIZ.LIZ() && this.LIZ.LIZLLL.LJFF && !this.LJI) {
            return true;
        }
        IPlayAbility iPlayAbilityLIZLLL = this.LJII.LIZLLL();
        if (iPlayAbilityLIZLLL != null && iPlayAbilityLIZLLL.isPlaying()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0Cov, X.0Cpp] */
    @Override // X.InterfaceC329730CpU
    public final void show() {
        boolean zLIZJ;
        InterfaceC329490Cp6 interfaceC329490Cp6;
        String str;
        IPlayAbility iPlayAbilityLIZLLL;
        final DragRelativeLayout dragRelativeLayout = new DragRelativeLayout(this.LIZ.LIZIZ);
        dragRelativeLayout.setDockMode(2);
        dragRelativeLayout.b = 0;
        dragRelativeLayout.d = 0;
        dragRelativeLayout.c = 0;
        dragRelativeLayout.e = 0;
        dragRelativeLayout.setOnViewPositionChanged(new ALambdaS838S0100000_7(this, 414));
        dragRelativeLayout.setEnableKeepLayout(true);
        C329870Cpi c329870Cpi = this.LJIIIIZZ;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        C329850Cpg c329850Cpg = this.LIZ.LJ;
        layoutParams.topMargin = c329850Cpg.LIZ;
        if (c329850Cpg.LIZIZ) {
            layoutParams.addRule(11, -1);
        }
        dragRelativeLayout.addView(c329870Cpi, layoutParams);
        if (dragRelativeLayout.getChildCount() > 0) {
            dragRelativeLayout.g = dragRelativeLayout.getChildAt(0);
        }
        this.LIZ.LIZJ.addView(dragRelativeLayout);
        this.LIZIZ = dragRelativeLayout;
        if (this.LIZ.LJ.LJFF) {
            this.LJIIIIZZ.setVisibility(4);
            C329870Cpi c329870Cpi2 = this.LJIIIIZZ;
            if (ViewCompat.isLaidOut(c329870Cpi2) && !c329870Cpi2.isLayoutRequested()) {
                c329870Cpi2.setVisibility(0);
                if (this.LIZ.LJ.LIZIZ) {
                    c329870Cpi2.setTranslationX(dragRelativeLayout.getWidth() - c329870Cpi2.getLeft());
                } else {
                    c329870Cpi2.setTranslationX(-c329870Cpi2.getRight());
                }
                c329870Cpi2.animate().translationX(0.0f).setDuration(300L).start();
            } else {
                c329870Cpi2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Cph
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        view.removeOnLayoutChangeListener(this);
                        view.setVisibility(0);
                        if (this.a.LIZ.LJ.LIZIZ) {
                            view.setTranslationX(dragRelativeLayout.getWidth() - view.getLeft());
                        } else {
                            view.setTranslationX(-view.getRight());
                        }
                        view.animate().translationX(0.0f).setDuration(300L).start();
                    }
                });
            }
        }
        if (!this.LIZ.LIZLLL.LJFF) {
            this.LJIIIIZZ.LIZIZ();
        }
        if (this.LIZJ == null) {
            C329840Cpf c329840Cpf = this.LIZ.LIZLLL;
            final InterfaceC329490Cp6 interfaceC329490Cp62 = c329840Cpf.LIZ;
            final Boolean bool = c329840Cpf.LIZIZ;
            ?? r2 = new AbstractC329380Cov(interfaceC329490Cp62, bool) { // from class: X.0Cpp
                @Override // X.InterfaceC329310Coo
                public final boolean LIZIZ() {
                    return this.LJII.LJII.LIZIZ;
                }

                @Override // X.InterfaceC329310Coo
                public final boolean isPlaying() {
                    return this.LJII.LIZIZ();
                }

                @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                public final boolean LJIIIZ() {
                    if (isPlaying()) {
                        this.LJII.pause();
                        return true;
                    }
                    return true;
                }

                @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                public final boolean LJ() {
                    IPlayAbility iPlayAbilityLIZLLL2;
                    if (!isPlaying() && (iPlayAbilityLIZLLL2 = this.LJII.LJII.LIZLLL()) != null) {
                        iPlayAbilityLIZLLL2.play();
                        return true;
                    }
                    return true;
                }

                @Override // X.InterfaceC329310Coo
                public final Object getPlayer() {
                    IPlayAbility iPlayAbilityLIZLLL2 = this.LJII.LJII.LIZLLL();
                    if (iPlayAbilityLIZLLL2 != null) {
                        return iPlayAbilityLIZLLL2.getPlayer();
                    }
                    return null;
                }

                @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                public final boolean LJFF(boolean z) {
                    C329890Cpk c329890Cpk = this.LJII.LJII;
                    if (c329890Cpk.LIZIZ != z) {
                        c329890Cpk.LIZ(false);
                        return true;
                    }
                    return true;
                }

                @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                public final Boolean LJII(Boolean bool2, boolean z) {
                    C329880Cpj c329880Cpj = this.LJII;
                    if (c329880Cpj.LIZ.LIZLLL.LIZJ == null || this.LJI) {
                        return null;
                    }
                    return Boolean.valueOf(c329880Cpj.LJII.LIZIZ);
                }
            };
            C329710CpS c329710CpS = this.LIZ;
            C326560CkN c326560CkN = c329710CpS.LJII;
            if (c326560CkN == null || c326560CkN.LJFF) {
                c329710CpS.LIZLLL.LIZ.LIZIZ(r2);
            }
            this.LIZJ = r2;
        }
        Boolean bool2 = this.LIZ.LIZLLL.LIZJ;
        if (bool2 != null) {
            this.LJII.LIZIZ = bool2.booleanValue();
        } else {
            C329890Cpk c329890Cpk = this.LJII;
            C329940Cpp c329940Cpp = this.LIZJ;
            if (c329940Cpp != null && (interfaceC329490Cp6 = c329940Cpp.LIZIZ) != null) {
                zLIZJ = interfaceC329490Cp6.LIZJ(c329940Cpp);
            } else {
                zLIZJ = c329890Cpk.LIZIZ;
            }
            c329890Cpk.LIZIZ = zLIZJ;
        }
        IPlayAbility iPlayAbilityLIZLLL2 = this.LJII.LIZLLL();
        if (iPlayAbilityLIZLLL2 != null) {
            iPlayAbilityLIZLLL2.toggleAudio(this.LJII.LIZIZ);
        }
        this.LJIIIIZZ.LIZ();
        C329920Cpn c329920Cpn = this.LJIIIZ;
        boolean z = this.LJII.LIZIZ;
        c329920Cpn.getClass();
        if (!z) {
            str = "open";
        } else {
            str = "close";
        }
        c329920Cpn.LIZIZ("pd_sound_icon_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("icon_status", str)));
        if (this.LIZ.LIZLLL.LJFF) {
            C329890Cpk c329890Cpk2 = this.LJII;
            if (c329890Cpk2.LIZLLL.LIZ.LIZLLL.LJI != null) {
                if (!LIZIZ() && (iPlayAbilityLIZLLL = this.LJII.LIZLLL()) != null) {
                    iPlayAbilityLIZLLL.play();
                }
            } else {
                IPlayAbility iPlayAbilityLIZLLL3 = c329890Cpk2.LIZLLL();
                if (iPlayAbilityLIZLLL3 != null) {
                    iPlayAbilityLIZLLL3.play();
                }
            }
            if (LIZIZ()) {
                Float f = this.LIZ.LIZLLL.LJII;
                if (f != null) {
                    float fFloatValue = f.floatValue();
                    IPlayAbility iPlayAbilityLIZLLL4 = this.LJII.LIZLLL();
                    if (iPlayAbilityLIZLLL4 != null) {
                        iPlayAbilityLIZLLL4.seek(fFloatValue);
                    }
                }
                this.LIZLLL = true;
            }
        }
        InterfaceC329750CpW interfaceC329750CpW = this.LIZ.LJFF;
        if (interfaceC329750CpW != null) {
            interfaceC329750CpW.onShow();
        }
    }

    @Override // X.InterfaceC329730CpU
    public final void close(boolean z) {
        this.LJII.LIZIZ(false, false, false, z);
    }

    @Override // X.InterfaceC329730CpU
    public final void LJI(float f) {
        IPlayAbility iPlayAbilityLIZLLL = this.LJII.LIZLLL();
        if (iPlayAbilityLIZLLL != null) {
            iPlayAbilityLIZLLL.seek(f);
        }
        IPlayAbility iPlayAbilityLIZLLL2 = this.LJII.LIZLLL();
        if (iPlayAbilityLIZLLL2 != null) {
            iPlayAbilityLIZLLL2.resume();
        }
    }

    public C329880Cpj(C329710CpS params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        this.LJ = -1L;
        C329890Cpk c329890Cpk = new C329890Cpk(this);
        this.LJII = c329890Cpk;
        this.LJIIIIZZ = new C329870Cpi(params.LIZIZ, c329890Cpk);
        this.LJIIIZ = new C329920Cpn(this);
    }

    @Override // X.InterfaceC329730CpU
    public final void LJIIIIZZ(AbstractC329930Cpo sharePlayer) {
        Intrinsics.checkNotNullParameter(sharePlayer, "sharePlayer");
        C329890Cpk c329890Cpk = this.LJII;
        c329890Cpk.getClass();
        AbstractC329930Cpo abstractC329930Cpo = c329890Cpk.LIZLLL.LIZ.LIZLLL.LJI;
        if (abstractC329930Cpo != null) {
            C330000Cpv c330000Cpv = c329890Cpk.LIZJ;
            boolean z = AbstractC329930Cpo.LJFF;
            abstractC329930Cpo.LJFF(c330000Cpv, null);
        }
        if (!Intrinsics.areEqual(sharePlayer, abstractC329930Cpo)) {
            c329890Cpk.LIZLLL.LIZ.LIZLLL.LJI = sharePlayer;
        }
        c329890Cpk.LJ();
    }
}
