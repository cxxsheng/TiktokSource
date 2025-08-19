package X;

import Y.AUListenerS191S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.073T, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C073T {
    public final C073V LIZ;
    public final C073L LIZIZ;
    public final WindowManager LIZJ;
    public final WindowManager.LayoutParams LIZLLL;
    public ValueAnimator LJ;
    public TimeInterpolator LJFF;
    public int LJI;
    public int LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public boolean LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public final int LJIJ;
    public final int LJIJI;
    public boolean LJIJJ;

    public final void LIZIZ() {
        ValueAnimator duration;
        if (this.LIZ.LJII == null) {
            if (this.LJFF == null) {
                this.LJFF = new DecelerateInterpolator();
            }
            this.LIZ.LJII = this.LJFF;
        }
        ValueAnimator valueAnimator = this.LJ;
        if (valueAnimator != null) {
            valueAnimator.setInterpolator(this.LIZ.LJII);
        }
        ValueAnimator valueAnimator2 = this.LJ;
        if (valueAnimator2 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.073W
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ValueAnimator valueAnimator3 = this.a.LJ;
                    if (valueAnimator3 != null) {
                        valueAnimator3.removeAllUpdateListeners();
                    }
                    ValueAnimator valueAnimator4 = this.a.LJ;
                    if (valueAnimator4 != null) {
                        valueAnimator4.removeAllListeners();
                    }
                    this.a.LJ = null;
                }
            });
        }
        ValueAnimator valueAnimator3 = this.LJ;
        if (valueAnimator3 != null && (duration = valueAnimator3.setDuration(this.LIZ.LJI)) != null) {
            duration.start();
        }
    }

    public final void LIZ() {
        if (this.LJIILJJIL) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.LIZLLL.type = 2038;
            } else {
                this.LIZLLL.type = 2002;
            }
            try {
                WindowManager windowManager = this.LIZJ;
                if (windowManager != null) {
                    C073L c073l = this.LIZIZ;
                    WindowManager.LayoutParams layoutParams = this.LIZLLL;
                    WindowViewHook.onWindowViewAdded(new Object[]{c073l, layoutParams});
                    windowManager.addView(c073l, layoutParams);
                }
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.fl.rep85", "in", "java/lang/IllegalStateException", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message != null && StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "has already been added to the window manager", false, 2, (Object) null)) {
                    WindowManager windowManager2 = this.LIZJ;
                    if (windowManager2 != null) {
                        C073L c073l2 = this.LIZIZ;
                        WindowViewHook.onWindowViewRemoved(new Object[]{c073l2});
                        windowManager2.removeView(c073l2);
                    }
                    WindowManager windowManager3 = this.LIZJ;
                    if (windowManager3 != null) {
                        C073L c073l3 = this.LIZIZ;
                        WindowManager.LayoutParams layoutParams2 = this.LIZLLL;
                        WindowViewHook.onWindowViewAdded(new Object[]{c073l3, layoutParams2});
                        windowManager3.addView(c073l3, layoutParams2);
                    }
                } else {
                    throw e;
                }
            }
            this.LJIJJ = false;
            this.LJIILJJIL = false;
            this.LJIILL = true;
        } else {
            if (this.LJIILL) {
                return;
            }
            this.LIZIZ.setVisibility(0);
            this.LJIILL = true;
        }
        C073P c073p = this.LIZ.LJIIIZ;
        if (c073p != null) {
            c073p.onShow();
        }
        this.LIZ.getClass();
    }

    public final void LIZJ(int i, int i2) {
        if (this.LJIJJ) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.LIZLLL;
        layoutParams.x = i;
        this.LJI = i;
        layoutParams.y = i2;
        this.LJII = i2;
        WindowManager windowManager = this.LIZJ;
        if (windowManager != null) {
            windowManager.updateViewLayout(this.LIZIZ, layoutParams);
        }
    }

    public C073T(C073V builder, C073L mFloatView) {
        WindowManager windowManager;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(mFloatView, "mFloatView");
        this.LIZ = builder;
        this.LIZIZ = mFloatView;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.LIZLLL = layoutParams;
        this.LJIILJJIL = true;
        this.LJIJJ = true;
        mFloatView.setFloatViewListener(builder.LJIIIZ);
        Object systemService = C1621630sBy.LJI().getSystemService("window");
        if (systemService instanceof WindowManager) {
            windowManager = (WindowManager) systemService;
        } else {
            windowManager = null;
        }
        this.LIZJ = windowManager;
        layoutParams.format = 1;
        layoutParams.flags = 552;
        if (builder.LJIIJJI) {
            layoutParams.flags = 8744;
        }
        layoutParams.windowAnimations = 0;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(mFloatView, new View.OnTouchListener() { // from class: X.073U
            public float a;
            public float b;
            public float c;
            public float d;
            public int e;
            public int f;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View v, MotionEvent event) {
                ValueAnimator valueAnimator;
                boolean z;
                int iLJJI;
                C073P c073p;
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(event, "event");
                int action = event.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            this.c = event.getRawX() - this.a;
                            this.d = event.getRawY() - this.b;
                            if (Math.abs(this.c) > 0.0f || Math.abs(this.d) > 0.0f) {
                                C073T c073t = this.g;
                                int i = (int) (c073t.LJI + this.c);
                                this.e = i;
                                this.f = (int) (c073t.LJII + this.d);
                                C073V c073v = c073t.LIZ;
                                if (c073v.LJIIJ) {
                                    int i2 = c073v.LJ;
                                    if (i < i2) {
                                        this.e = i2;
                                    }
                                    int i3 = this.e;
                                    int width = c073t.LJIILLIIL - v.getWidth();
                                    C073T c073t2 = this.g;
                                    int i4 = c073t2.LIZ.LJFF;
                                    if (i3 > width - i4) {
                                        this.e = (c073t2.LJIILLIIL - i4) - v.getWidth();
                                    }
                                    int i5 = this.f;
                                    this.g.LIZ.getClass();
                                    if (i5 < 0) {
                                        this.g.LIZ.getClass();
                                        this.f = 0;
                                    }
                                    int i6 = this.f;
                                    int height = this.g.LJIIZILJ - v.getHeight();
                                    this.g.LIZ.getClass();
                                    if (i6 > height) {
                                        C073T c073t3 = this.g;
                                        int i7 = c073t3.LJIIZILJ;
                                        c073t3.LIZ.getClass();
                                        this.f = i7 - v.getHeight();
                                    }
                                }
                                C073T c073t4 = this.g;
                                if (c073t4.LIZ.LIZLLL != 5) {
                                    c073t4.LIZJ(this.e, this.f);
                                }
                            }
                            this.a = event.getRawX();
                            this.b = event.getRawY();
                        }
                    } else {
                        this.g.LJIIJ = event.getRawX();
                        this.g.LJIIJJI = event.getRawY();
                        this.g.LJIILIIL = ViewConfiguration.get(C1621630sBy.LJI()).getScaledTouchSlop();
                        C073T c073t5 = this.g;
                        float fAbs = Math.abs(c073t5.LJIIJ - c073t5.LJIIIIZZ);
                        C073T c073t6 = this.g;
                        if (fAbs <= c073t6.LJIILIIL && Math.abs(c073t6.LJIIJJI - c073t6.LJIIIZ) <= this.g.LJIILIIL) {
                            z = false;
                        } else {
                            z = true;
                        }
                        c073t5.LJIIL = z;
                        C073T c073t7 = this.g;
                        C073V c073v2 = c073t7.LIZ;
                        int i8 = c073v2.LIZLLL;
                        if (i8 != 3) {
                            if (i8 != 4) {
                                if (!c073t7.LJIIL && (c073p = c073v2.LJIIIZ) != null) {
                                    c073p.onClick();
                                }
                            } else {
                                PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt("x", c073t7.LJI, 0);
                                Intrinsics.checkNotNullExpressionValue(propertyValuesHolderOfInt, "ofInt(...)");
                                c073t7.LIZ.getClass();
                                PropertyValuesHolder propertyValuesHolderOfInt2 = PropertyValuesHolder.ofInt("y", c073t7.LJII, 0);
                                Intrinsics.checkNotNullExpressionValue(propertyValuesHolderOfInt2, "ofInt(...)");
                                ValueAnimator valueAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(propertyValuesHolderOfInt, propertyValuesHolderOfInt2);
                                c073t7.LJ = valueAnimatorOfPropertyValuesHolder;
                                if (valueAnimatorOfPropertyValuesHolder != null) {
                                    valueAnimatorOfPropertyValuesHolder.addUpdateListener(new AUListenerS191S0100000_3(c073t7, 15));
                                }
                                c073t7.LIZIZ();
                            }
                        } else if (c073t7.LJIIL) {
                            int i9 = c073t7.LJI;
                            if ((i9 * 2) + v.getWidth() > C1621630sBy.LJJI()) {
                                iLJJI = (C1621630sBy.LJJI() - v.getWidth()) - c073t7.LJIJI;
                            } else {
                                iLJJI = c073t7.LJIJ;
                            }
                            int i10 = c073t7.LJII;
                            if (i10 >= 0 && i10 > C1621630sBy.LJIL()) {
                                C1621630sBy.LJIL();
                            }
                            ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(i9, iLJJI);
                            c073t7.LJ = valueAnimatorOfInt;
                            if (valueAnimatorOfInt != null) {
                                valueAnimatorOfInt.addUpdateListener(new AUListenerS191S0100000_3(c073t7, 16));
                            }
                            c073t7.LIZIZ();
                        }
                    }
                } else {
                    this.g.LJIIIIZZ = event.getRawX();
                    this.g.LJIIIZ = event.getRawY();
                    this.a = event.getRawX();
                    this.b = event.getRawY();
                    C073T c073t8 = this.g;
                    ValueAnimator valueAnimator2 = c073t8.LJ;
                    if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = c073t8.LJ) != null) {
                        valueAnimator.cancel();
                    }
                    this.g.LJIIZILJ = C1621630sBy.LJIL();
                    this.g.LJIILLIIL = C1621630sBy.LJJI();
                }
                return this.g.LJIIL;
            }
        });
        int i = builder.LIZIZ;
        int i2 = builder.LIZJ;
        layoutParams.width = i;
        layoutParams.height = i2;
        layoutParams.gravity = 8388659;
        layoutParams.x = 0;
        this.LJI = 0;
        layoutParams.y = 0;
        this.LJII = 0;
        this.LJIJ = builder.LJ;
        this.LJIJI = builder.LJFF;
    }
}
