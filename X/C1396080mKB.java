package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.os.Handler;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.PopupWindow;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.property.EnableBrushPopwindowOpt;
import com.ss.android.ugc.aweme.tools.infini.brush.ui.BrushZoomView;
import com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushSceneV2;
import com.ss.android.ugc.aweme.tools.infini.brush.view.BrushBottomItemView;
import com.ss.android.ugc.aweme.tools.infini.brush.view.BrushColorBottomItemView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mKB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396080mKB implements InterfaceC1396350mKc {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final /* synthetic */ InfiniBrushSceneV2 LIZLLL;

    @Override // X.InterfaceC1396350mKc
    public final void LIZIZ() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        InterfaceC1386040m3z interfaceC1386040m3z = this.LIZLLL.q;
        Boolean boolValueOf3 = null;
        if (interfaceC1386040m3z != null) {
            boolValueOf = Boolean.valueOf(interfaceC1386040m3z.isShowing());
        } else {
            boolValueOf = null;
        }
        this.LIZ = C759160TjT.LIZLLL(boolValueOf);
        InterfaceC1386040m3z interfaceC1386040m3z2 = this.LIZLLL.s;
        if (interfaceC1386040m3z2 != null) {
            boolValueOf2 = Boolean.valueOf(interfaceC1386040m3z2.isShowing());
        } else {
            boolValueOf2 = null;
        }
        this.LIZIZ = C759160TjT.LIZLLL(boolValueOf2);
        InterfaceC1386040m3z interfaceC1386040m3z3 = this.LIZLLL.r;
        if (interfaceC1386040m3z3 != null) {
            boolValueOf3 = Boolean.valueOf(interfaceC1386040m3z3.isShowing());
        }
        this.LIZJ = C759160TjT.LIZLLL(boolValueOf3);
        Handler handler = (Handler) this.LIZLLL.F.getValue();
        final InfiniBrushSceneV2 infiniBrushSceneV2 = this.LIZLLL;
        handler.postDelayed(new Runnable() { // from class: X.0mKA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Boolean boolValueOf4;
                Boolean boolValueOf5;
                Boolean boolValueOf6;
                View contentView;
                PopupWindow popupWindowLJIIIZ;
                View contentView2;
                PopupWindow popupWindowLJIIIZ2;
                View contentView3;
                PopupWindow popupWindowLJIIIZ3;
                PopupWindow popupWindowLJIIIZ4;
                View contentView4;
                View contentView5;
                PopupWindow popupWindowLJIIIZ5;
                View contentView6;
                PopupWindow popupWindowLJIIIZ6;
                View contentView7;
                PopupWindow popupWindowLJIIIZ7;
                PopupWindow popupWindowLJIIIZ8;
                View contentView8;
                View contentView9;
                PopupWindow popupWindowLJIIIZ9;
                View contentView10;
                PopupWindow popupWindowLJIIIZ10;
                View contentView11;
                PopupWindow popupWindowLJIIIZ11;
                PopupWindow popupWindowLJIIIZ12;
                this.a.getClass();
                infiniBrushSceneV2.LLJJJIL(false);
                if (!EnableBrushPopwindowOpt.LIZ()) {
                    return;
                }
                InterfaceC1386040m3z interfaceC1386040m3z4 = infiniBrushSceneV2.q;
                View contentView12 = null;
                if (interfaceC1386040m3z4 != null) {
                    boolValueOf4 = Boolean.valueOf(interfaceC1386040m3z4.isShowing());
                } else {
                    boolValueOf4 = null;
                }
                if (C759160TjT.LIZLLL(boolValueOf4)) {
                    C1396080mKB c1396080mKB = this.a;
                    InterfaceC1386040m3z interfaceC1386040m3z5 = infiniBrushSceneV2.q;
                    if (interfaceC1386040m3z5 != null && (popupWindowLJIIIZ12 = interfaceC1386040m3z5.LJIIIZ()) != null) {
                        contentView8 = popupWindowLJIIIZ12.getContentView();
                    } else {
                        contentView8 = null;
                    }
                    c1396080mKB.getClass();
                    Animator animatorLIZLLL = C1396080mKB.LIZLLL(contentView8);
                    C1396080mKB c1396080mKB2 = this.a;
                    InterfaceC1386040m3z interfaceC1386040m3z6 = infiniBrushSceneV2.q;
                    if (interfaceC1386040m3z6 != null && (popupWindowLJIIIZ11 = interfaceC1386040m3z6.LJIIIZ()) != null) {
                        contentView9 = popupWindowLJIIIZ11.getContentView();
                    } else {
                        contentView9 = null;
                    }
                    c1396080mKB2.getClass();
                    Animator animatorLJ = C1396080mKB.LJ(contentView9);
                    InterfaceC1386040m3z interfaceC1386040m3z7 = infiniBrushSceneV2.q;
                    if (interfaceC1386040m3z7 != null && (popupWindowLJIIIZ10 = interfaceC1386040m3z7.LJIIIZ()) != null && (contentView11 = popupWindowLJIIIZ10.getContentView()) != null) {
                        contentView11.setScaleX(1.0f);
                    }
                    InterfaceC1386040m3z interfaceC1386040m3z8 = infiniBrushSceneV2.q;
                    if (interfaceC1386040m3z8 != null && (popupWindowLJIIIZ9 = interfaceC1386040m3z8.LJIIIZ()) != null && (contentView10 = popupWindowLJIIIZ9.getContentView()) != null) {
                        contentView10.setScaleY(1.0f);
                    }
                    InterfaceC1386040m3z interfaceC1386040m3z9 = infiniBrushSceneV2.q;
                    if (interfaceC1386040m3z9 != null) {
                        interfaceC1386040m3z9.LJIIJJI(animatorLIZLLL, animatorLJ);
                    }
                    InterfaceC1386040m3z interfaceC1386040m3z10 = infiniBrushSceneV2.q;
                    if (interfaceC1386040m3z10 != null) {
                        interfaceC1386040m3z10.dismiss();
                    }
                }
                InterfaceC1386040m3z interfaceC1386040m3z11 = infiniBrushSceneV2.s;
                if (interfaceC1386040m3z11 != null) {
                    boolValueOf5 = Boolean.valueOf(interfaceC1386040m3z11.isShowing());
                } else {
                    boolValueOf5 = null;
                }
                if (C759160TjT.LIZLLL(boolValueOf5)) {
                    C1396080mKB c1396080mKB3 = this.a;
                    InterfaceC1386040m3z interfaceC1386040m3z12 = infiniBrushSceneV2.s;
                    if (interfaceC1386040m3z12 != null && (popupWindowLJIIIZ8 = interfaceC1386040m3z12.LJIIIZ()) != null) {
                        contentView4 = popupWindowLJIIIZ8.getContentView();
                    } else {
                        contentView4 = null;
                    }
                    c1396080mKB3.getClass();
                    Animator animatorLIZLLL2 = C1396080mKB.LIZLLL(contentView4);
                    C1396080mKB c1396080mKB4 = this.a;
                    InterfaceC1386040m3z interfaceC1386040m3z13 = infiniBrushSceneV2.s;
                    if (interfaceC1386040m3z13 != null && (popupWindowLJIIIZ7 = interfaceC1386040m3z13.LJIIIZ()) != null) {
                        contentView5 = popupWindowLJIIIZ7.getContentView();
                    } else {
                        contentView5 = null;
                    }
                    c1396080mKB4.getClass();
                    Animator animatorLJ2 = C1396080mKB.LJ(contentView5);
                    InterfaceC1386040m3z interfaceC1386040m3z14 = infiniBrushSceneV2.s;
                    if (interfaceC1386040m3z14 != null && (popupWindowLJIIIZ6 = interfaceC1386040m3z14.LJIIIZ()) != null && (contentView7 = popupWindowLJIIIZ6.getContentView()) != null) {
                        contentView7.setScaleX(1.0f);
                    }
                    InterfaceC1386040m3z interfaceC1386040m3z15 = infiniBrushSceneV2.s;
                    if (interfaceC1386040m3z15 != null && (popupWindowLJIIIZ5 = interfaceC1386040m3z15.LJIIIZ()) != null && (contentView6 = popupWindowLJIIIZ5.getContentView()) != null) {
                        contentView6.setScaleY(1.0f);
                    }
                    InterfaceC1386040m3z interfaceC1386040m3z16 = infiniBrushSceneV2.s;
                    if (interfaceC1386040m3z16 != null) {
                        interfaceC1386040m3z16.LJIIJJI(animatorLIZLLL2, animatorLJ2);
                    }
                    InterfaceC1386040m3z interfaceC1386040m3z17 = infiniBrushSceneV2.s;
                    if (interfaceC1386040m3z17 != null) {
                        interfaceC1386040m3z17.dismiss();
                    }
                }
                InterfaceC1386040m3z interfaceC1386040m3z18 = infiniBrushSceneV2.r;
                if (interfaceC1386040m3z18 != null) {
                    boolValueOf6 = Boolean.valueOf(interfaceC1386040m3z18.isShowing());
                } else {
                    boolValueOf6 = null;
                }
                if (C759160TjT.LIZLLL(boolValueOf6)) {
                    C1396080mKB c1396080mKB5 = this.a;
                    InterfaceC1386040m3z interfaceC1386040m3z19 = infiniBrushSceneV2.r;
                    if (interfaceC1386040m3z19 != null && (popupWindowLJIIIZ4 = interfaceC1386040m3z19.LJIIIZ()) != null) {
                        contentView = popupWindowLJIIIZ4.getContentView();
                    } else {
                        contentView = null;
                    }
                    c1396080mKB5.getClass();
                    Animator animatorLIZLLL3 = C1396080mKB.LIZLLL(contentView);
                    C1396080mKB c1396080mKB6 = this.a;
                    InterfaceC1386040m3z interfaceC1386040m3z20 = infiniBrushSceneV2.r;
                    if (interfaceC1386040m3z20 != null && (popupWindowLJIIIZ3 = interfaceC1386040m3z20.LJIIIZ()) != null) {
                        contentView12 = popupWindowLJIIIZ3.getContentView();
                    }
                    c1396080mKB6.getClass();
                    Animator animatorLJ3 = C1396080mKB.LJ(contentView12);
                    InterfaceC1386040m3z interfaceC1386040m3z21 = infiniBrushSceneV2.r;
                    if (interfaceC1386040m3z21 != null && (popupWindowLJIIIZ2 = interfaceC1386040m3z21.LJIIIZ()) != null && (contentView3 = popupWindowLJIIIZ2.getContentView()) != null) {
                        contentView3.setScaleX(1.0f);
                    }
                    InterfaceC1386040m3z interfaceC1386040m3z22 = infiniBrushSceneV2.r;
                    if (interfaceC1386040m3z22 != null && (popupWindowLJIIIZ = interfaceC1386040m3z22.LJIIIZ()) != null && (contentView2 = popupWindowLJIIIZ.getContentView()) != null) {
                        contentView2.setScaleY(1.0f);
                    }
                    InterfaceC1386040m3z interfaceC1386040m3z23 = infiniBrushSceneV2.r;
                    if (interfaceC1386040m3z23 != null) {
                        interfaceC1386040m3z23.LJIIJJI(animatorLIZLLL3, animatorLJ3);
                    }
                    InterfaceC1386040m3z interfaceC1386040m3z24 = infiniBrushSceneV2.r;
                    if (interfaceC1386040m3z24 != null) {
                        interfaceC1386040m3z24.dismiss();
                    }
                }
            }
        }, 100L);
    }

    @Override // X.InterfaceC1396350mKc
    public final void LIZJ() {
        View contentView;
        PopupWindow popupWindowLJIIIZ;
        View contentView2;
        PopupWindow popupWindowLJIIIZ2;
        View contentView3;
        PopupWindow popupWindowLJIIIZ3;
        PopupWindow popupWindowLJIIIZ4;
        View contentView4;
        View contentView5;
        PopupWindow popupWindowLJIIIZ5;
        View contentView6;
        PopupWindow popupWindowLJIIIZ6;
        View contentView7;
        PopupWindow popupWindowLJIIIZ7;
        PopupWindow popupWindowLJIIIZ8;
        View contentView8;
        View contentView9;
        PopupWindow popupWindowLJIIIZ9;
        View contentView10;
        PopupWindow popupWindowLJIIIZ10;
        View contentView11;
        PopupWindow popupWindowLJIIIZ11;
        PopupWindow popupWindowLJIIIZ12;
        View contentView12 = null;
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZLLL.F.getValue(), null);
        this.LIZLLL.LLJJJIL(true);
        if (!EnableBrushPopwindowOpt.LIZ()) {
            return;
        }
        if (this.LIZ) {
            InterfaceC1386040m3z interfaceC1386040m3z = this.LIZLLL.q;
            if (interfaceC1386040m3z != null && (popupWindowLJIIIZ12 = interfaceC1386040m3z.LJIIIZ()) != null) {
                contentView8 = popupWindowLJIIIZ12.getContentView();
            } else {
                contentView8 = null;
            }
            Animator animatorLIZLLL = LIZLLL(contentView8);
            InterfaceC1386040m3z interfaceC1386040m3z2 = this.LIZLLL.q;
            if (interfaceC1386040m3z2 != null && (popupWindowLJIIIZ11 = interfaceC1386040m3z2.LJIIIZ()) != null) {
                contentView9 = popupWindowLJIIIZ11.getContentView();
            } else {
                contentView9 = null;
            }
            Animator animatorLJ = LJ(contentView9);
            InterfaceC1386040m3z interfaceC1386040m3z3 = this.LIZLLL.q;
            if (interfaceC1386040m3z3 != null && (popupWindowLJIIIZ10 = interfaceC1386040m3z3.LJIIIZ()) != null && (contentView11 = popupWindowLJIIIZ10.getContentView()) != null) {
                contentView11.setScaleX(1.0f);
            }
            InterfaceC1386040m3z interfaceC1386040m3z4 = this.LIZLLL.q;
            if (interfaceC1386040m3z4 != null && (popupWindowLJIIIZ9 = interfaceC1386040m3z4.LJIIIZ()) != null && (contentView10 = popupWindowLJIIIZ9.getContentView()) != null) {
                contentView10.setScaleY(1.0f);
            }
            InterfaceC1386040m3z interfaceC1386040m3z5 = this.LIZLLL.q;
            if (interfaceC1386040m3z5 != null) {
                interfaceC1386040m3z5.LJIIJJI(animatorLIZLLL, animatorLJ);
            }
            InfiniBrushSceneV2 infiniBrushSceneV2 = this.LIZLLL;
            InterfaceC1386040m3z interfaceC1386040m3z6 = infiniBrushSceneV2.q;
            if (interfaceC1386040m3z6 != null) {
                BrushBottomItemView brushBottomItemView = infiniBrushSceneV2.e;
                Intrinsics.checkNotNull(brushBottomItemView);
                interfaceC1386040m3z6.LJIIJ(brushBottomItemView, false, 0.0f, 0, C0SOF.LIZ(-12), false);
            }
        }
        if (this.LIZIZ) {
            InterfaceC1386040m3z interfaceC1386040m3z7 = this.LIZLLL.s;
            if (interfaceC1386040m3z7 != null && (popupWindowLJIIIZ8 = interfaceC1386040m3z7.LJIIIZ()) != null) {
                contentView4 = popupWindowLJIIIZ8.getContentView();
            } else {
                contentView4 = null;
            }
            Animator animatorLIZLLL2 = LIZLLL(contentView4);
            InterfaceC1386040m3z interfaceC1386040m3z8 = this.LIZLLL.s;
            if (interfaceC1386040m3z8 != null && (popupWindowLJIIIZ7 = interfaceC1386040m3z8.LJIIIZ()) != null) {
                contentView5 = popupWindowLJIIIZ7.getContentView();
            } else {
                contentView5 = null;
            }
            Animator animatorLJ2 = LJ(contentView5);
            InterfaceC1386040m3z interfaceC1386040m3z9 = this.LIZLLL.s;
            if (interfaceC1386040m3z9 != null && (popupWindowLJIIIZ6 = interfaceC1386040m3z9.LJIIIZ()) != null && (contentView7 = popupWindowLJIIIZ6.getContentView()) != null) {
                contentView7.setScaleX(1.0f);
            }
            InterfaceC1386040m3z interfaceC1386040m3z10 = this.LIZLLL.s;
            if (interfaceC1386040m3z10 != null && (popupWindowLJIIIZ5 = interfaceC1386040m3z10.LJIIIZ()) != null && (contentView6 = popupWindowLJIIIZ5.getContentView()) != null) {
                contentView6.setScaleY(1.0f);
            }
            InterfaceC1386040m3z interfaceC1386040m3z11 = this.LIZLLL.s;
            if (interfaceC1386040m3z11 != null) {
                interfaceC1386040m3z11.LJIIJJI(animatorLIZLLL2, animatorLJ2);
            }
            InfiniBrushSceneV2 infiniBrushSceneV22 = this.LIZLLL;
            InterfaceC1386040m3z interfaceC1386040m3z12 = infiniBrushSceneV22.s;
            if (interfaceC1386040m3z12 != null) {
                BrushBottomItemView brushBottomItemView2 = infiniBrushSceneV22.f;
                Intrinsics.checkNotNull(brushBottomItemView2);
                interfaceC1386040m3z12.LJIIJ(brushBottomItemView2, false, 0.0f, C0SOF.LIZ(0), C0SOF.LIZ(-15), false);
            }
        }
        if (this.LIZJ) {
            InterfaceC1386040m3z interfaceC1386040m3z13 = this.LIZLLL.r;
            if (interfaceC1386040m3z13 != null && (popupWindowLJIIIZ4 = interfaceC1386040m3z13.LJIIIZ()) != null) {
                contentView = popupWindowLJIIIZ4.getContentView();
            } else {
                contentView = null;
            }
            Animator animatorLIZLLL3 = LIZLLL(contentView);
            InterfaceC1386040m3z interfaceC1386040m3z14 = this.LIZLLL.r;
            if (interfaceC1386040m3z14 != null && (popupWindowLJIIIZ3 = interfaceC1386040m3z14.LJIIIZ()) != null) {
                contentView12 = popupWindowLJIIIZ3.getContentView();
            }
            Animator animatorLJ3 = LJ(contentView12);
            InterfaceC1386040m3z interfaceC1386040m3z15 = this.LIZLLL.r;
            if (interfaceC1386040m3z15 != null && (popupWindowLJIIIZ2 = interfaceC1386040m3z15.LJIIIZ()) != null && (contentView3 = popupWindowLJIIIZ2.getContentView()) != null) {
                contentView3.setScaleX(1.0f);
            }
            InterfaceC1386040m3z interfaceC1386040m3z16 = this.LIZLLL.r;
            if (interfaceC1386040m3z16 != null && (popupWindowLJIIIZ = interfaceC1386040m3z16.LJIIIZ()) != null && (contentView2 = popupWindowLJIIIZ.getContentView()) != null) {
                contentView2.setScaleY(1.0f);
            }
            InterfaceC1386040m3z interfaceC1386040m3z17 = this.LIZLLL.r;
            if (interfaceC1386040m3z17 != null) {
                interfaceC1386040m3z17.LJIIJJI(animatorLIZLLL3, animatorLJ3);
            }
            InfiniBrushSceneV2 infiniBrushSceneV23 = this.LIZLLL;
            InterfaceC1386040m3z interfaceC1386040m3z18 = infiniBrushSceneV23.r;
            if (interfaceC1386040m3z18 != null) {
                BrushColorBottomItemView brushColorBottomItemView = infiniBrushSceneV23.g;
                Intrinsics.checkNotNull(brushColorBottomItemView);
                interfaceC1386040m3z18.LJIIJ(brushColorBottomItemView, false, 0.0f, 0, C0SOF.LIZ(-15), false);
            }
        }
    }

    public C1396080mKB(InfiniBrushSceneV2 infiniBrushSceneV2) {
        this.LIZLLL = infiniBrushSceneV2;
    }

    @Override // X.InterfaceC1396350mKc
    public final void onScaleEnd(float f) {
        InfiniBrushSceneV2 infiniBrushSceneV2 = this.LIZLLL;
        infiniBrushSceneV2.E = f;
        infiniBrushSceneV2.getUiActions().LJIL.invoke(Float.valueOf(f));
    }

    public static Animator LIZLLL(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(90L);
        return objectAnimatorOfFloat;
    }

    public static Animator LJ(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(90L);
        return objectAnimatorOfFloat;
    }

    @Override // X.InterfaceC1396350mKc
    public final void LIZ(float f, float f2, boolean z) {
        InfiniBrushSceneV2 infiniBrushSceneV2 = this.LIZLLL;
        BrushZoomView brushZoomView = infiniBrushSceneV2.l;
        Intrinsics.checkNotNull(brushZoomView);
        if (f > brushZoomView.getX()) {
            BrushZoomView brushZoomView2 = infiniBrushSceneV2.l;
            Intrinsics.checkNotNull(brushZoomView2);
            float x = brushZoomView2.getX();
            Intrinsics.checkNotNull(infiniBrushSceneV2.l);
            if (f < x + r0.getWidth()) {
                BrushZoomView brushZoomView3 = infiniBrushSceneV2.l;
                Intrinsics.checkNotNull(brushZoomView3);
                if (f2 > brushZoomView3.getY()) {
                    BrushZoomView brushZoomView4 = infiniBrushSceneV2.l;
                    Intrinsics.checkNotNull(brushZoomView4);
                    float y = brushZoomView4.getY();
                    Intrinsics.checkNotNull(infiniBrushSceneV2.l);
                    if (f2 < y + r0.getHeight()) {
                        infiniBrushSceneV2.getUiActions().LJJII.invoke();
                        BrushZoomView brushZoomView5 = infiniBrushSceneV2.l;
                        Intrinsics.checkNotNull(brushZoomView5);
                        if (brushZoomView5.getTranslationX() == 0.0f) {
                            BrushZoomView brushZoomView6 = infiniBrushSceneV2.l;
                            Intrinsics.checkNotNull(brushZoomView6);
                            brushZoomView6.setTranslationX(C706770RhA.LJIIIZ(infiniBrushSceneV2.requireActivity()) - C556170Lkq.LIZIZ(140));
                            return;
                        } else {
                            BrushZoomView brushZoomView7 = infiniBrushSceneV2.l;
                            Intrinsics.checkNotNull(brushZoomView7);
                            brushZoomView7.setTranslationX(0.0f);
                            return;
                        }
                    }
                }
            }
        }
        if (!z) {
            return;
        }
        BrushZoomView brushZoomView8 = infiniBrushSceneV2.l;
        Intrinsics.checkNotNull(brushZoomView8);
        brushZoomView8.setTranslationX(0.0f);
    }
}
