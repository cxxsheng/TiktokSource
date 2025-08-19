package X;

import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0WtW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841830WtW implements InterfaceC551390Ld8 {
    public ImageView LIZ;
    public View LIZIZ;
    public ImageView LIZJ;
    public View LIZLLL;
    public boolean LJ;
    public Rect LJFF;
    public Rect LJI;
    public Animator LJII;
    public String LJIIIIZZ;
    public C841900Wtd LJIIIZ;
    public final TransmitHandler LJIIJ;
    public final long LJIIJJI;
    public long LJIIL;

    @Override // X.InterfaceC551390Ld8
    public final boolean LIZJ() {
        return this.LJ;
    }

    public C841830WtW() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StaggerEnterAnimationHelper_<init>_mainThread");
        this.LJIIJ = transmitHandler;
        this.LJIIJJI = 250L;
        this.LJIIL = 250L;
    }

    public final void LJIIL() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.LIZIZ;
        if (view != null) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setAlpha(1.0f);
        }
        View view2 = this.LIZIZ;
        if (view2 != null) {
            layoutParams = view2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(0);
        } else if (layoutParams instanceof FrameLayout.LayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams2.setMarginStart(0);
            marginLayoutParams2.setMarginEnd(0);
        } else {
            if (!(layoutParams instanceof RelativeLayout.LayoutParams)) {
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams3.setMarginStart(0);
            marginLayoutParams3.setMarginEnd(0);
        }
    }

    @Override // X.InterfaceC551390Ld8
    public final void LJ(long j) {
        this.LJIIL = j;
    }

    public final long LJI(boolean z) {
        if (z) {
            return this.LJIIL;
        }
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC551390Ld8
    public final void LIZ(final C1668390tPO c1668390tPO) {
        this.LJIIJ.postDelayed(new Runnable() { // from class: X.0WtX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C841830WtW c841830WtW = this;
                final Animator.AnimatorListener animatorListener = c1668390tPO;
                View view = c841830WtW.LIZIZ;
                if (view != null) {
                    view.setPivotX(0.0f);
                    view.setPivotY(0.0f);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                Animator animator = c841830WtW.LJII;
                if (animator != null) {
                    animator.cancel();
                }
                if (c841830WtW.LIZ != null && c841830WtW.LIZIZ != null) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(c841830WtW.LJIIJ(false), c841830WtW.LJIIJJI(false), c841830WtW.LJIIIZ(false), c841830WtW.LJII(false), c841830WtW.LJIIIIZZ(false), c841830WtW.LJFF(false));
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0Wta
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            Animator.AnimatorListener animatorListener2 = animatorListener;
                            if (animatorListener2 != null) {
                                animatorListener2.onAnimationRepeat(p0);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            ImageView imageView = c841830WtW.LIZ;
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                            Animator.AnimatorListener animatorListener2 = animatorListener;
                            if (animatorListener2 != null) {
                                animatorListener2.onAnimationCancel(p0);
                            }
                            c841830WtW.LJIIL();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            ImageView imageView = c841830WtW.LIZ;
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                            Animator.AnimatorListener animatorListener2 = animatorListener;
                            if (animatorListener2 != null) {
                                animatorListener2.onAnimationEnd(p0);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            ImageView imageView = c841830WtW.LIZ;
                            if (imageView != null) {
                                imageView.setVisibility(0);
                            }
                            Animator.AnimatorListener animatorListener2 = animatorListener;
                            if (animatorListener2 != null) {
                                animatorListener2.onAnimationStart(p0);
                            }
                        }
                    });
                    c841830WtW.LJII = animatorSet;
                    animatorSet.start();
                }
            }
        }, 100L);
    }

    @Override // X.InterfaceC551390Ld8
    public final void LJJL(String str) {
        Animator animator = this.LJII;
        if (animator != null) {
            animator.cancel();
        }
        LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
        String str2 = this.LJIIIIZZ;
        if (str2 != null) {
            str = str2;
        }
        SlidesStaggerScaleAnimStore.LIZ(str);
    }

    public final ValueAnimator LJFF(boolean z) {
        if (z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(this, 128));
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.setDuration(50L);
            valueAnimatorOfFloat.setStartDelay(20L);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0WtY
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    ImageView imageView = this.a.LIZ;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                }
            });
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            return valueAnimatorOfFloat;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS205S0100000_20(this, 129));
        Intrinsics.checkNotNull(valueAnimatorOfFloat2);
        return valueAnimatorOfFloat2;
    }

    public final ValueAnimator LJIIIIZZ(boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 32.0f, 26.0f);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(26.0f, 32.0f, 0.0f);
        }
        valueAnimatorOfFloat.setDuration(LJI(z));
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(this, 132));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator LJIIJ(boolean z) {
        int i;
        float f;
        int i2;
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
            Rect rect = this.LJFF;
            if (rect != null) {
                i2 = rect.left;
            } else {
                i2 = 0;
            }
            f2 = i2;
        } else {
            Rect rect2 = this.LJFF;
            if (rect2 != null) {
                i = rect2.left;
            } else {
                i = 0;
            }
            f = i;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(LJI(z));
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(this, 135));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator LJIIJJI(boolean z) {
        int i;
        float f;
        int i2;
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
            Rect rect = this.LJFF;
            if (rect != null) {
                i2 = rect.top;
            } else {
                i2 = 0;
            }
            f2 = i2 - 0.0f;
        } else {
            Rect rect2 = this.LJFF;
            if (rect2 != null) {
                i = rect2.top;
            } else {
                i = 0;
            }
            f = i - 0.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(LJI(z));
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(this, 136));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    @Override // X.InterfaceC551390Ld8
    public final void LIZIZ(final Animator.AnimatorListener animatorListener) {
        ViewGroup viewGroup;
        View view = this.LIZIZ;
        if (view != null) {
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        Animator animator = this.LJII;
        if (animator != null) {
            animator.cancel();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(LJI(true));
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(this, 137));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        animatorSet.playTogether(LJIIJ(true), LJIIJJI(true), LJIIIZ(true), LJII(true), LJIIIIZZ(true), LJFF(true), valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0WtZ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Animator.AnimatorListener animatorListener2 = animatorListener;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationRepeat(p0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Animator.AnimatorListener animatorListener2 = animatorListener;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationStart(p0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p0) {
                ViewGroup viewGroup2;
                Intrinsics.checkNotNullParameter(p0, "p0");
                Animator.AnimatorListener animatorListener2 = animatorListener;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationCancel(p0);
                }
                View view2 = this.LIZIZ;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                View view3 = this.LIZIZ;
                if ((view3 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view3) != null && Build.VERSION.SDK_INT >= 29) {
                    viewGroup2.suppressLayout(false);
                }
                this.LJIIL();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p0) {
                ViewGroup viewGroup2;
                Intrinsics.checkNotNullParameter(p0, "p0");
                View view2 = this.LIZIZ;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                Animator.AnimatorListener animatorListener2 = animatorListener;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationEnd(p0);
                }
                View view3 = this.LIZIZ;
                if ((view3 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view3) != null && Build.VERSION.SDK_INT >= 29) {
                    viewGroup2.suppressLayout(false);
                }
            }
        });
        this.LJII = animatorSet;
        View view2 = this.LIZIZ;
        if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null && Build.VERSION.SDK_INT >= 29) {
            viewGroup.suppressLayout(true);
        }
        animatorSet.start();
    }

    public final AnimatorSet LJII(boolean z) {
        int iHeight;
        float f;
        int iHeight2;
        float f2;
        float f3;
        float f4;
        float f5;
        int iHeight3;
        int iHeight4;
        AnimatorSet animatorSet = new AnimatorSet();
        if (z) {
            Rect rect = this.LJI;
            if (rect != null) {
                iHeight3 = rect.height();
            } else {
                iHeight3 = 0;
            }
            f = iHeight3 - 0.0f;
            Rect rect2 = this.LJFF;
            if (rect2 != null) {
                iHeight4 = rect2.height();
            } else {
                iHeight4 = 0;
            }
            f2 = iHeight4;
        } else {
            Rect rect3 = this.LJFF;
            if (rect3 != null) {
                iHeight = rect3.height();
            } else {
                iHeight = 0;
            }
            f = iHeight;
            Rect rect4 = this.LJI;
            if (rect4 != null) {
                iHeight2 = rect4.height();
            } else {
                iHeight2 = 0;
            }
            f2 = iHeight2 - 0.0f;
        }
        float f6 = 1.0f;
        if (z) {
            f3 = 1.0f;
            f4 = f2 / f;
            f5 = f / f2;
        } else {
            f3 = f / f2;
            f4 = 1.0f;
            f5 = 1.0f;
            f6 = f2 / f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f3, f4);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f5, f6);
        valueAnimatorOfFloat.setDuration(LJI(z));
        valueAnimatorOfFloat2.setDuration(LJI(z));
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(this, 130));
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS205S0100000_20(this, 131));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        return animatorSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.AnimatorSet LJIIIZ(boolean r10) {
        /*
            r9 = this;
            android.animation.AnimatorSet r2 = new android.animation.AnimatorSet
            r2.<init>()
            r8 = 0
            if (r10 == 0) goto L8c
            android.graphics.Rect r0 = r9.LJI
            if (r0 == 0) goto L96
            int r0 = r0.width()
        L10:
            float r5 = (float) r0
            if (r10 == 0) goto L81
            android.graphics.Rect r0 = r9.LJFF
            if (r0 == 0) goto L8a
            int r0 = r0.width()
        L1b:
            float r0 = (float) r0
            r7 = 1065353216(0x3f800000, float:1.0)
            if (r10 == 0) goto L78
            r4 = 1065353216(0x3f800000, float:1.0)
            float r3 = r0 / r5
            float r1 = r5 / r0
        L26:
            r5 = 2
            float[] r0 = new float[r5]
            r0[r8] = r4
            r6 = 1
            r0[r6] = r3
            android.animation.ValueAnimator r4 = android.animation.ValueAnimator.ofFloat(r0)
            float[] r0 = new float[r5]
            r0[r8] = r1
            r0[r6] = r7
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofFloat(r0)
            long r0 = r9.LJI(r10)
            r4.setDuration(r0)
            long r0 = r9.LJI(r10)
            r3.setDuration(r0)
            android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
            r0.<init>()
            r4.setInterpolator(r0)
            android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
            r0.<init>()
            r3.setInterpolator(r0)
            Y.AUListenerS205S0100000_20 r1 = new Y.AUListenerS205S0100000_20
            r0 = 133(0x85, float:1.86E-43)
            r1.<init>(r9, r0)
            r4.addUpdateListener(r1)
            Y.AUListenerS205S0100000_20 r1 = new Y.AUListenerS205S0100000_20
            r0 = 134(0x86, float:1.88E-43)
            r1.<init>(r9, r0)
            r3.addUpdateListener(r1)
            android.animation.Animator[] r0 = new android.animation.Animator[r5]
            r0[r8] = r4
            r0[r6] = r3
            r2.playTogether(r0)
            return r2
        L78:
            float r4 = r5 / r0
            r3 = 1065353216(0x3f800000, float:1.0)
            r1 = 1065353216(0x3f800000, float:1.0)
            float r7 = r0 / r5
            goto L26
        L81:
            android.graphics.Rect r0 = r9.LJI
            if (r0 == 0) goto L8a
            int r0 = r0.width()
            goto L1b
        L8a:
            r0 = 0
            goto L1b
        L8c:
            android.graphics.Rect r0 = r9.LJFF
            if (r0 == 0) goto L96
            int r0 = r0.width()
            goto L10
        L96:
            r0 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C841830WtW.LJIIIZ(boolean):android.animation.AnimatorSet");
    }

    @Override // X.InterfaceC551390Ld8
    public final void LIZLLL(String str, ImageView imageView, View view, ImageView imageView2, View view2) {
        Bitmap bitmap;
        Rect rect;
        Rect rect2;
        int iHeight;
        Bitmap bitmap2;
        ImageView imageView3;
        Bitmap bitmap3;
        LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
        C841900Wtd c841900WtdLIZIZ = SlidesStaggerScaleAnimStore.LIZIZ(str);
        this.LJIIIZ = c841900WtdLIZIZ;
        Bitmap bitmap4 = null;
        if (c841900WtdLIZIZ != null) {
            bitmap = c841900WtdLIZIZ.LJ;
        } else {
            bitmap = null;
        }
        if (bitmap != null && imageView != null && view != null) {
            this.LJ = true;
            this.LJIIIIZZ = str;
            this.LIZ = imageView;
            this.LIZIZ = view;
            this.LIZJ = imageView2;
            this.LIZLLL = view2;
            if (c841900WtdLIZIZ != null) {
                rect = c841900WtdLIZIZ.LIZJ;
            } else {
                rect = null;
            }
            this.LJFF = rect;
            if (c841900WtdLIZIZ != null) {
                rect2 = c841900WtdLIZIZ.LIZLLL;
            } else {
                rect2 = null;
            }
            this.LJI = rect2;
            if (c841900WtdLIZIZ != null && (bitmap2 = c841900WtdLIZIZ.LJFF) != null && !bitmap2.isRecycled() && (imageView3 = this.LIZJ) != null) {
                C841900Wtd c841900Wtd = this.LJIIIZ;
                if (c841900Wtd != null) {
                    bitmap3 = c841900Wtd.LJFF;
                } else {
                    bitmap3 = null;
                }
                imageView3.setImageDrawable(new BitmapDrawable(bitmap3));
            }
            ImageView imageView4 = this.LIZ;
            if (imageView4 != null) {
                C841900Wtd c841900Wtd2 = this.LJIIIZ;
                if (c841900Wtd2 != null) {
                    bitmap4 = c841900Wtd2.LJ;
                }
                ViewGroup.LayoutParams layoutParams = imageView4.getLayoutParams();
                int iWidth = -2;
                if (layoutParams != null) {
                    Rect rect3 = this.LJFF;
                    if (rect3 != null) {
                        iHeight = rect3.height();
                    } else {
                        iHeight = -2;
                    }
                    layoutParams.height = iHeight;
                    Rect rect4 = this.LJFF;
                    if (rect4 != null) {
                        iWidth = rect4.width();
                    }
                    layoutParams.width = iWidth;
                }
                imageView4.setPivotX(0.0f);
                imageView4.setPivotY(0.0f);
                imageView4.setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView4, layoutParams);
                if (bitmap4 != null && !bitmap4.isRecycled()) {
                    imageView4.setImageDrawable(new BitmapDrawable(bitmap4));
                }
            }
            View view3 = this.LIZIZ;
            if (view3 != null) {
                view3.setScaleX(0.0f);
                view3.setScaleY(0.0f);
                return;
            }
            return;
        }
        this.LJ = false;
    }
}
