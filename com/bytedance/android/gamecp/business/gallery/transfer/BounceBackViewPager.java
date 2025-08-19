package com.bytedance.android.gamecp.business.gallery.transfer;

import X.C0XNL;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Camera;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.gamecp.business.gallery.transfer.BounceBackViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class BounceBackViewPager extends ViewPager {
    public float a;
    public final Camera b;
    public final OverscrollEffect c;
    public int d;
    public float e;
    public final int f;
    public int g;
    public ViewPager.OnPageChangeListener h;
    public float i;
    public int j;
    public int k;

    public final class OverscrollEffect {
        public Animator mAnimator;
        public float mOverscroll;

        public final float getMOverscroll() {
            return this.mOverscroll;
        }

        public final boolean isOverscrolling() {
            BounceBackViewPager bounceBackViewPager = BounceBackViewPager.this;
            if (bounceBackViewPager.j == 0 && this.mOverscroll < 0.0f) {
                return true;
            }
            PagerAdapter adapter = bounceBackViewPager.getAdapter();
            Intrinsics.checkNotNull(adapter);
            if (adapter.getCount() - 1 == BounceBackViewPager.this.j && this.mOverscroll > 0.0f) {
                return true;
            }
            return false;
        }

        public final void onRelease() {
            Animator animator = this.mAnimator;
            if (animator != null) {
                Intrinsics.checkNotNull(animator);
                if (animator.isRunning()) {
                    Animator animator2 = this.mAnimator;
                    Intrinsics.checkNotNull(animator2);
                    TimonTransmit.android_animation_Animator_addListener(animator2, new Animator.AnimatorListener() { // from class: X.0X5j
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            this.a.startAnimation(0.0f);
                        }
                    });
                    Animator animator3 = this.mAnimator;
                    Intrinsics.checkNotNull(animator3);
                    animator3.cancel();
                    return;
                }
            }
            startAnimation(0.0f);
        }

        public final void setMOverscroll(float f) {
            this.mOverscroll = f;
        }

        public OverscrollEffect() {
        }

        public final void setPull(float f) {
            this.mOverscroll = f;
            BounceBackViewPager bounceBackViewPager = BounceBackViewPager.this;
            int childCount = bounceBackViewPager.getChildCount();
            for (int i = 0; i < childCount; i++) {
                bounceBackViewPager.getChildAt(i).invalidate();
            }
        }

        public final void startAnimation(float f) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "pull", this.mOverscroll, f);
            this.mAnimator = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            }
            float fAbs = Math.abs(f - this.mOverscroll);
            Animator animator = this.mAnimator;
            if (animator != null) {
                animator.setDuration((long) (BounceBackViewPager.this.getOverscrollAnimationDuration() * fAbs));
            }
            Animator animator2 = this.mAnimator;
            if (animator2 != null) {
                animator2.start();
            }
        }
    }

    public final int getOverscrollAnimationDuration() {
        return this.d;
    }

    public final float getOverscrollTranslation() {
        return this.a;
    }

    public final void setOverscrollAnimationDuration(int i) {
        this.d = i;
    }

    public final void setOverscrollTranslation(int i) {
        this.a = i;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zDispatchTouchEvent = false;
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(ev);
            return zDispatchTouchEvent;
        } catch (ArrayIndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gal.tra.bou", "dis2toe", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
            return zDispatchTouchEvent;
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.gal.tra.bou", "dis2toe", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            return zDispatchTouchEvent;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BounceBackViewPager(Context context) {
        super(context, null);
        Intrinsics.checkNotNull(context);
        this.b = new Camera();
        this.c = new OverscrollEffect();
        setStaticTransformationsEnabled(true);
        this.f = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
        super.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0X5i
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                ViewPager.OnPageChangeListener onPageChangeListener = this.a.h;
                if (onPageChangeListener != null) {
                    Intrinsics.checkNotNull(onPageChangeListener);
                    onPageChangeListener.onPageSelected(i);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                ViewPager.OnPageChangeListener onPageChangeListener = this.a.h;
                if (onPageChangeListener != null) {
                    Intrinsics.checkNotNull(onPageChangeListener);
                    onPageChangeListener.onPageScrollStateChanged(i);
                }
                if (i == 0) {
                    this.a.i = 0.0f;
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                ViewPager.OnPageChangeListener onPageChangeListener = this.a.h;
                if (onPageChangeListener != null) {
                    Intrinsics.checkNotNull(onPageChangeListener);
                    onPageChangeListener.onPageScrolled(i, f, i2);
                }
                BounceBackViewPager bounceBackViewPager = this.a;
                bounceBackViewPager.j = i;
                bounceBackViewPager.i = f;
                bounceBackViewPager.k = i;
                int childCount = bounceBackViewPager.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    bounceBackViewPager.getChildAt(i3).invalidate();
                }
            }
        });
        this.a = 400.0f;
        this.d = 400;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zOnInterceptTouchEvent = false;
        try {
            int action = ev.getAction() & 255;
            if (action != 0) {
                if (action == 5) {
                    int actionIndex = MotionEventCompat.getActionIndex(ev);
                    this.e = MotionEventCompat.getX(ev, actionIndex);
                    this.g = MotionEventCompat.getPointerId(ev, actionIndex);
                }
            } else {
                this.e = ev.getX();
                this.g = MotionEventCompat.getPointerId(ev, 0);
            }
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        } catch (ArrayIndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gal.tra.bou", "com_bytedance_android_gamecp_business_gallery_transfer_BounceBackViewPager__onInterceptTouchEvent$___twin___", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.gal.tra.bou", "com_bytedance_android_gamecp_business_gallery_transfer_BounceBackViewPager__onInterceptTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.g.bu.gal.tra.bou", "com_bytedance_android_gamecp_business_gallery_transfer_BounceBackViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gallery.transfer.BounceBackViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean getChildStaticTransformation(android.view.View r8, android.view.animation.Transformation r9) {
        /*
            r7 = this;
            java.lang.String r0 = "child"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "t"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r0 = r8.getWidth()
            r2 = 0
            if (r0 != 0) goto L12
            return r2
        L12:
            int r1 = r7.j
            r4 = 1
            if (r1 == 0) goto L9f
            androidx.viewpager.widget.PagerAdapter r0 = r7.getAdapter()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getCount()
            int r0 = r0 - r4
            if (r1 == r0) goto L9f
            r1 = 0
        L26:
            com.bytedance.android.gamecp.business.gallery.transfer.BounceBackViewPager$OverscrollEffect r0 = r7.c
            boolean r0 = r0.isOverscrolling()
            if (r0 == 0) goto La5
            if (r1 == 0) goto La5
            int r0 = r7.getWidth()
            int r0 = r0 / 2
            float r5 = (float) r0
            int r0 = r7.getHeight()
            int r6 = r0 / 2
            android.graphics.Matrix r0 = r9.getMatrix()
            r0.reset()
            float r3 = r7.a
            com.bytedance.android.gamecp.business.gallery.transfer.BounceBackViewPager$OverscrollEffect r0 = r7.c
            float r0 = r0.getMOverscroll()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L92
            com.bytedance.android.gamecp.business.gallery.transfer.BounceBackViewPager$OverscrollEffect r0 = r7.c
            float r1 = r0.getMOverscroll()
            r0 = 1065353216(0x3f800000, float:1.0)
            float r0 = java.lang.Math.min(r1, r0)
        L5d:
            float r3 = r3 * r0
            android.graphics.Camera r0 = r7.b
            r0.save()
            android.graphics.Camera r1 = r7.b
            float r0 = -r3
            r1.translate(r0, r2, r2)
            android.graphics.Camera r1 = r7.b
            android.graphics.Matrix r0 = r9.getMatrix()
            r1.getMatrix(r0)
            android.graphics.Camera r0 = r7.b
            r0.restore()
            android.graphics.Matrix r3 = r9.getMatrix()
            float r2 = -r5
            float r1 = (float) r6
            float r0 = -r1
            r3.preTranslate(r2, r0)
            android.graphics.Matrix r0 = r9.getMatrix()
            r0.postTranslate(r5, r1)
            int r0 = r7.getChildCount()
            if (r0 != r4) goto La1
            r7.invalidate()
            return r4
        L92:
            com.bytedance.android.gamecp.business.gallery.transfer.BounceBackViewPager$OverscrollEffect r0 = r7.c
            float r1 = r0.getMOverscroll()
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r0 = java.lang.Math.max(r1, r0)
            goto L5d
        L9f:
            r1 = 1
            goto L26
        La1:
            r8.invalidate()
            return r4
        La5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gallery.transfer.BounceBackViewPager.getChildStaticTransformation(android.view.View, android.view.animation.Transformation):boolean");
    }
}
