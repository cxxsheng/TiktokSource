package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.locallife.aweme.groupon.basic.ui.AppCompatAppBarBehavior;
import com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984720bch implements InterfaceC991760bo3 {
    public final GuessLikeRecyclerView a;
    public final C983450bae b;
    public InterfaceC985200bdT c;
    public AppBarStateChangeListener.State d;
    public int e;
    public int f;
    public InterfaceC985460bdt g;
    public boolean h;

    @Override // X.InterfaceC991760bo3
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC991760bo3
    public final boolean LIZJ(int i, int i2) {
        return false;
    }

    @Override // X.InterfaceC991760bo3
    public final void LIZ(C991630bnq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    @Override // X.InterfaceC991760bo3
    public final boolean dispatchTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return this.a.LJJI(e);
    }

    public C984720bch(GuessLikeRecyclerView recyclerView, C983450bae currTabViewModel) {
        ViewGroup.LayoutParams layoutParams;
        AppCompatAppBarBehavior appCompatAppBarBehavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(currTabViewModel, "currTabViewModel");
        this.a = recyclerView;
        this.b = currTabViewModel;
        this.d = AppBarStateChangeListener.State.EXPANDED;
        AppBarLayout appBarLayout = currTabViewModel.LJIIJ;
        CoordinatorLayout.Behavior behavior = null;
        if (appBarLayout != null) {
            layoutParams = appBarLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        }
        if ((behavior instanceof AppCompatAppBarBehavior) && (appCompatAppBarBehavior = (AppCompatAppBarBehavior) behavior) != null) {
            ((ArrayList) appCompatAppBarBehavior.d).add(new InterfaceC1001020c2z() { // from class: X.0bd6
                @Override // X.InterfaceC1001020c2z
                public final void LIZIZ(CoordinatorLayout coordinatorLayout, AppBarLayout abl, View target) {
                    Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
                    Intrinsics.checkNotNullParameter(abl, "abl");
                    Intrinsics.checkNotNullParameter(target, "target");
                }

                @Override // X.InterfaceC1001020c2z
                public final void LIZJ(float f, int i) {
                }

                @Override // X.InterfaceC1001020c2z
                public final void LIZ(boolean z) {
                    if (z) {
                        InterfaceC985200bdT interfaceC985200bdT = this.LIZ.c;
                        if (interfaceC985200bdT != null) {
                            interfaceC985200bdT.LIZLLL(1);
                            return;
                        }
                        return;
                    }
                    InterfaceC985200bdT interfaceC985200bdT2 = this.LIZ.c;
                    if (interfaceC985200bdT2 == null) {
                        return;
                    }
                    interfaceC985200bdT2.LIZLLL(0);
                }
            });
        }
        AppBarLayout appBarLayout2 = currTabViewModel.LJIIJ;
        if (appBarLayout2 != null) {
            appBarLayout2.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new AppBarStateChangeListener() { // from class: X.0bci
                @Override // com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener, com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout3, int i) {
                    Intrinsics.checkNotNullParameter(appBarLayout3, "appBarLayout");
                    super.onOffsetChanged(appBarLayout3, i);
                    C984720bch c984720bch = this.b;
                    int i2 = c984720bch.e - i;
                    c984720bch.e = i;
                    if (c984720bch.a.isAttachedToWindow() && i2 != 0) {
                        Integer value = this.b.b.LJFF.getValue();
                        int i3 = this.b.b.LIZ;
                        if (value != null && value.intValue() == i3) {
                            InterfaceC985200bdT interfaceC985200bdT = this.b.c;
                            if (interfaceC985200bdT != null) {
                                interfaceC985200bdT.LIZIZ(0, i2);
                            }
                            this.b.f = i;
                        }
                    }
                }

                @Override // com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener
                public final void LIZ(AppBarLayout appBarLayout3, AppBarStateChangeListener.State state, int i) {
                    Intrinsics.checkNotNullParameter(state, "state");
                    C984720bch c984720bch = this.b;
                    c984720bch.d = state;
                    if (c984720bch.h && state == AppBarStateChangeListener.State.COLLAPSED) {
                        InterfaceC985200bdT interfaceC985200bdT = c984720bch.c;
                        if (interfaceC985200bdT != null) {
                            interfaceC985200bdT.LIZJ();
                        }
                        InterfaceC985460bdt interfaceC985460bdt = this.b.g;
                        if (interfaceC985460bdt != null) {
                            interfaceC985460bdt.LIZJ();
                        }
                        this.b.h = false;
                    }
                }
            });
        }
    }
}
