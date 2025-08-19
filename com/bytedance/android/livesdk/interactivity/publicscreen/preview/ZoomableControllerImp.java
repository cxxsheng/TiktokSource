package com.bytedance.android.livesdk.interactivity.publicscreen.preview;

import X.AbstractC2359461HHp;
import X.C2359451HHo;
import X.C2359481HHr;
import X.InterfaceC2359521HHv;
import Y.ARunnableS387S0100000_51;
import Y.AUListenerS233S0100000_51;
import Y.AUListenerS236S0200000_51;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class ZoomableControllerImp extends AbstractC2359461HHp {
    public final float[] LJIIJ;
    public final float[] LJIIJJI;
    public final float[] LJIIL;
    public final Matrix LJIILIIL;
    public final Matrix LJIILJJIL;
    public final Matrix LJIILL;
    public final ValueAnimator LJIILLIIL;
    public final long LJIIZILJ;
    public final ARunnableS387S0100000_51 LJIJ;
    public final Scroller LJIJI;
    public final RectF LJIJJ;
    public boolean LJIJJLI;

    @Override // X.AbstractC2359461HHp
    /* renamed from: LIZ */
    public void onGestureEnd(C2359451HHo c2359451HHo) {
    }

    public final void LJIIJ() {
        if (this.LJIILLIIL.isRunning()) {
            this.LJIILLIIL.cancel();
            this.LJIILLIIL.removeAllUpdateListeners();
            this.LJIILLIIL.removeAllListeners();
        }
    }

    @Override // X.AbstractC2359461HHp, X.InterfaceC2359521HHv
    public /* bridge */ /* synthetic */ void onGestureEnd(C2359451HHo c2359451HHo) {
        onGestureEnd(c2359451HHo);
    }

    @Override // X.InterfaceC2359521HHv
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public void onGestureBegin(C2359451HHo c2359451HHo) {
        if (this.LJIJJLI) {
            return;
        }
        LJIIJ();
        if (this.LJIJI.computeScrollOffset()) {
            this.LJIJI.forceFinished(true);
        }
    }

    public final boolean LJFF(Matrix matrix) {
        RectF rectF = this.LJIJJ;
        RectF rectF2 = this.LJFF;
        RectF rectF3 = this.LJ;
        rectF.set(rectF2);
        matrix.mapRect(rectF);
        float fLJ = LJ(rectF.left, rectF.right, rectF3.left, rectF3.right, rectF2.centerX());
        float fLJ2 = LJ(rectF.top, rectF.bottom, rectF3.top, rectF3.bottom, rectF2.centerY());
        if (fLJ == 0.0f && fLJ2 == 0.0f) {
            return false;
        }
        matrix.postTranslate(fLJ, fLJ2);
        return true;
    }

    @Override // X.InterfaceC2359521HHv
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public void onGestureUpdate(C2359451HHo c2359451HHo) {
        if (this.LJIJJLI || c2359451HHo == null) {
            return;
        }
        boolean z = false;
        if (!this.LJIILLIIL.isRunning() && !this.LJIJI.computeScrollOffset()) {
            C2359481HHr c2359481HHr = c2359451HHo.LIZIZ;
            int i = c2359481HHr.LIZ;
            if (i != c2359481HHr.LIZIZ && i == 1) {
                this.LJIILIIL.set(this.LJII);
                RectF rectF = this.LJ;
                Matrix matrix = this.LJIILIIL;
                float fCenterX = rectF.centerX();
                float fCenterY = rectF.centerY();
                matrix.getValues(this.LJIIIZ);
                float f = this.LJIIIZ[0];
                float fMin = Math.min(Math.max(1.0f, f), this.LIZLLL);
                if (fMin != f) {
                    float f2 = fMin / f;
                    matrix.postScale(f2, f2, fCenterX, fCenterY);
                    z = true;
                }
                if (LJFF(this.LJIILIIL) | z) {
                    this.LJIJJLI = true;
                    LJIIIZ(this.LJIILIIL, this.LJIIZILJ, this.LJIJ, null);
                    return;
                }
                return;
            }
            Matrix matrix2 = this.LJII;
            C2359451HHo c2359451HHo2 = this.LIZ;
            matrix2.set(matrix2);
            matrix2.postTranslate(c2359451HHo2.LJIIIIZZ, c2359451HHo2.LJIIIZ);
            if (c2359451HHo2.LIZIZ.LIZ > 1) {
                float f3 = c2359451HHo2.LJIIJ;
                matrix2.postScale(f3, f3, c2359451HHo2.LJI, c2359451HHo2.LJII);
            }
            if (c2359451HHo2.LIZIZ.LIZ == 1) {
                LJFF(matrix2);
            }
            LIZIZ();
        }
    }

    public final boolean LJIIIIZZ(MotionEvent motionEvent) {
        int i = 0;
        if (motionEvent == null || !this.LIZJ) {
            return false;
        }
        C2359451HHo c2359451HHo = this.LIZ;
        c2359451HHo.getClass();
        C2359481HHr c2359481HHr = c2359451HHo.LIZIZ;
        c2359481HHr.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                c2359481HHr.LIZIZ(motionEvent);
                                if (c2359481HHr.LIZ == 0) {
                                    c2359481HHr.LIZ();
                                } else {
                                    InterfaceC2359521HHv<C2359481HHr> interfaceC2359521HHv = c2359481HHr.LJIIIZ;
                                    if (interfaceC2359521HHv != null) {
                                        interfaceC2359521HHv.onGestureUpdate(c2359481HHr);
                                    }
                                }
                            }
                        } else {
                            c2359481HHr.LIZIZ(motionEvent);
                            InterfaceC2359521HHv<C2359481HHr> interfaceC2359521HHv2 = c2359481HHr.LJIIIZ;
                            if (interfaceC2359521HHv2 != null) {
                                interfaceC2359521HHv2.onGestureUpdate(c2359481HHr);
                            }
                        }
                    } else {
                        c2359481HHr.LIZ();
                    }
                } else {
                    c2359481HHr.LIZIZ = c2359481HHr.LIZ;
                    do {
                        int iFindPointerIndex = motionEvent.findPointerIndex(c2359481HHr.LIZJ[i]);
                        if (iFindPointerIndex != -1) {
                            float[] fArr = c2359481HHr.LJII;
                            float[] fArr2 = c2359481HHr.LJFF;
                            fArr[i] = fArr2[i];
                            c2359481HHr.LJIIIIZZ[i] = c2359481HHr.LJI[i];
                            fArr2[i] = motionEvent.getX(iFindPointerIndex);
                            c2359481HHr.LJI[i] = motionEvent.getY(iFindPointerIndex);
                        }
                        i++;
                    } while (i < 2);
                    InterfaceC2359521HHv<C2359481HHr> interfaceC2359521HHv3 = c2359481HHr.LJIIIZ;
                    if (interfaceC2359521HHv3 != null) {
                        interfaceC2359521HHv3.onGestureUpdate(c2359481HHr);
                    }
                }
            } else {
                c2359481HHr.LIZIZ(motionEvent);
                if (c2359481HHr.LIZ == 0) {
                    c2359481HHr.LIZ();
                } else {
                    InterfaceC2359521HHv<C2359481HHr> interfaceC2359521HHv4 = c2359481HHr.LJIIIZ;
                    if (interfaceC2359521HHv4 != null) {
                        interfaceC2359521HHv4.onGestureUpdate(c2359481HHr);
                    }
                }
            }
        } else {
            InterfaceC2359521HHv<C2359481HHr> interfaceC2359521HHv5 = c2359481HHr.LJIIIZ;
            if (interfaceC2359521HHv5 != null) {
                interfaceC2359521HHv5.onGestureBegin(c2359481HHr);
            }
            c2359481HHr.LIZIZ(motionEvent);
        }
        return true;
    }

    public ZoomableControllerImp(Context context, C2359451HHo c2359451HHo) {
        super(c2359451HHo);
        this.LJIIJ = new float[9];
        this.LJIIJJI = new float[9];
        this.LJIIL = new float[9];
        this.LJIILIIL = new Matrix();
        this.LJIILJJIL = new Matrix();
        this.LJIILL = new Matrix();
        this.LJIIZILJ = 400L;
        this.LJIJ = new ARunnableS387S0100000_51(this, 18);
        this.LJIJJ = new RectF();
        this.LJIJJLI = false;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.LJIILLIIL = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.2f));
        this.LJIJI = new Scroller(context);
    }

    public final void LJIIIZ(Matrix matrix, long j, final Runnable runnable, AUListenerS233S0100000_51 aUListenerS233S0100000_51) {
        if (this.LJIILLIIL.isRunning()) {
            LJIIJ();
        }
        this.LJIILLIIL.setDuration(j);
        this.LJII.getValues(this.LJIIJ);
        matrix.getValues(this.LJIIJJI);
        this.LJIILLIIL.addUpdateListener(new AUListenerS236S0200000_51(this, aUListenerS233S0100000_51, 2));
        TimonTransmit.android_animation_Animator_addListener(this.LJIILLIIL, new AnimatorListenerAdapter() { // from class: X.1Gve
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.b.LJIILLIIL.removeAllUpdateListeners();
                this.b.LJIILLIIL.removeAllListeners();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.b.LJIILLIIL.removeAllUpdateListeners();
                this.b.LJIILLIIL.removeAllListeners();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        this.LJIILLIIL.start();
    }

    public static float LJ(float f, float f2, float f3, float f4, float f5) {
        float f6 = f2 - f;
        float f7 = f4 - f3;
        if (f6 < Math.min(f5 - f3, f4 - f5) * 2.0f) {
            return f5 - ((f2 + f) / 2.0f);
        }
        if (f6 < f7) {
            if (f5 < (f3 + f4) / 2.0f) {
                return f3 - f;
            }
            return f4 - f2;
        }
        if (f > f3) {
            return f3 - f;
        }
        if (f2 < f4) {
            return f4 - f2;
        }
        return 0.0f;
    }
}
