package X;

import Y.AUListenerS1S0104000_47;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dux.DuxComponentServiceImpl;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.1CUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2235421CUn extends LinearLayout {
    public int a;
    public int b;
    public final Paint c;
    public int d;
    public int e;
    public int f;
    public float g;
    public int h;
    public int i;
    public ValueAnimator j;
    public int k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f4642m;
    public boolean n;
    public int o;
    public int p;
    public final /* synthetic */ DmtTabLayout q;

    public final void LIZIZ() {
        int right;
        int left;
        View childAt = getChildAt(this.e);
        if (childAt != null && childAt.getWidth() > 0) {
            left = childAt.getLeft();
            right = childAt.getRight();
            if (this.g > 0.0f && this.e < getChildCount() - 1) {
                View childAt2 = getChildAt(this.e + 1);
                float left2 = this.g * childAt2.getLeft();
                float f = this.g;
                left = (int) (left2 + ((1.0f - f) * left));
                right = (int) ((f * childAt2.getRight()) + ((1.0f - this.g) * right));
            }
        } else {
            right = -1;
            left = -1;
        }
        if (left != this.h || right != this.i) {
            this.h = left;
            this.i = right;
            ViewCompat.postInvalidateOnAnimation(this);
        }
        DmtTabLayout dmtTabLayout = this.q;
        int i = this.f;
        int i2 = this.e;
        for (int size = dmtTabLayout.z.size() - 1; size >= 0; size--) {
            dmtTabLayout.z.get(size).LIZ(i, i2);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.tab14.DmtTabLayout$SlidingTabStrip", "com_bytedance_ies_dmt_ui_widget_tablayout_DmtTabLayout$SlidingTabStrip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r13) {
        /*
            r12 = this;
            int r1 = r12.h
            r4 = r13
            if (r1 < 0) goto La5
            int r0 = r12.i
            if (r0 <= r1) goto La5
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = r12.q
            int r0 = r0.getSelectedTabPosition()
            android.view.View r1 = r12.getChildAt(r0)
            if (r1 == 0) goto L69
            r0 = 2131388784(0x7f0a6970, float:1.8398093E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r3 == 0) goto L69
            com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout r0 = r12.q
            androidx.viewpager.widget.ViewPager r0 = r0.C
            if (r0 == 0) goto L28
            boolean r0 = r12.n
            if (r0 != 0) goto L40
        L28:
            int r2 = r12.h
            int r1 = r12.i
            int r1 = r1 - r2
            int r0 = r3.getWidth()
            int r1 = r1 - r0
            int r0 = r1 / 2
            int r2 = r2 + r0
            float r1 = (float) r2
            r12.l = r1
            int r0 = r3.getWidth()
            float r0 = (float) r0
            float r1 = r1 + r0
            r12.f4642m = r1
        L40:
            float r5 = r12.l
            int r0 = r12.o
            float r0 = (float) r0
            float r5 = r5 + r0
            int r1 = r12.getHeight()
            int r0 = r12.a
            int r1 = r1 - r0
            int r0 = r12.p
            int r1 = r1 - r0
            float r6 = (float) r1
            float r7 = r12.f4642m
            int r0 = r12.o
            float r0 = (float) r0
            float r7 = r7 - r0
            int r1 = r12.getHeight()
            int r0 = r12.p
            int r1 = r1 - r0
            float r8 = (float) r1
            int r0 = r12.d
            float r9 = (float) r0
            float r10 = (float) r0
            android.graphics.Paint r11 = r12.c
            r4.drawRoundRect(r5, r6, r7, r8, r9, r10, r11)
            return
        L69:
            int r3 = r12.b
            if (r3 <= 0) goto La9
            int r2 = r12.i
            int r1 = r12.h
            int r0 = r2 - r1
            if (r3 >= r0) goto La9
            int r1 = r1 + r2
            float r7 = (float) r1
            r1 = 1056964608(0x3f000000, float:0.5)
            float r7 = r7 * r1
            float r0 = (float) r3
            float r0 = r0 * r1
            float r5 = r7 - r0
            float r0 = (float) r3
            float r0 = r0 * r1
            float r7 = r7 + r0
        L81:
            int r0 = r12.o
            float r0 = (float) r0
            float r5 = r5 + r0
            int r1 = r12.getHeight()
            int r0 = r12.a
            int r1 = r1 - r0
            int r0 = r12.p
            int r1 = r1 - r0
            float r6 = (float) r1
            int r0 = r12.o
            float r0 = (float) r0
            float r7 = r7 - r0
            int r1 = r12.getHeight()
            int r0 = r12.p
            int r1 = r1 - r0
            float r8 = (float) r1
            int r0 = r12.d
            float r9 = (float) r0
            float r10 = (float) r0
            android.graphics.Paint r11 = r12.c
            r4.drawRoundRect(r5, r6, r7, r8, r9, r10, r11)
        La5:
            super.draw(r4)
            return
        La9:
            int r0 = r12.h
            float r5 = (float) r0
            int r0 = r12.i
            float r7 = (float) r0
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2235421CUn.draw(android.graphics.Canvas):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2235421CUn(DmtTabLayout dmtTabLayout, Context context) {
        super(context);
        this.q = dmtTabLayout;
        this.e = -1;
        this.f = -1;
        this.h = -1;
        this.i = -1;
        this.k = UserPublishActiveness.INVALID_VALUE;
        setWillNotDraw(false);
        this.c = new Paint();
    }

    public final void LIZ(final int i, int i2) {
        boolean z;
        int i3;
        int i4;
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.j.cancel();
        }
        if (ViewCompat.getLayoutDirection(this) == 1) {
            z = true;
        } else {
            z = false;
        }
        View childAt = getChildAt(i);
        if (childAt == null) {
            LIZIZ();
            return;
        }
        int left = childAt.getLeft();
        int right = childAt.getRight();
        if (Math.abs(i - this.e) <= 1) {
            i4 = this.h;
            i3 = this.i;
        } else {
            int iLJIIIZ = this.q.LJIIIZ(24);
            if (i >= this.e ? !z : z) {
                i3 = left - iLJIIIZ;
            } else {
                i3 = iLJIIIZ + right;
            }
            i4 = i3;
        }
        if (i4 != left || i3 != right) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.j = valueAnimator2;
            valueAnimator2.setInterpolator(DmtTabLayout.S);
            valueAnimator2.setDuration(i2);
            valueAnimator2.setFloatValues(0.0f, 1.0f);
            valueAnimator2.addUpdateListener(new AUListenerS1S0104000_47(this, i4, left, i3, right, 2));
            TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.1CUp
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    C2235421CUn c2235421CUn = this.b;
                    int i5 = c2235421CUn.e;
                    c2235421CUn.f = i5;
                    int i6 = i;
                    c2235421CUn.e = i6;
                    c2235421CUn.g = 0.0f;
                    DmtTabLayout dmtTabLayout = c2235421CUn.q;
                    int size = dmtTabLayout.z.size();
                    while (true) {
                        size--;
                        if (size >= 0) {
                            dmtTabLayout.z.get(size).LIZ(i5, i6);
                        } else {
                            return;
                        }
                    }
                }
            });
            valueAnimator2.start();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            return;
        }
        int childCount = getChildCount();
        int i3 = 0;
        int iMax = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() == 0) {
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
                this.k = Math.min(this.k, childAt.getMeasuredWidth());
            }
        }
        DmtTabLayout dmtTabLayout = this.q;
        int i5 = dmtTabLayout.u;
        if (i5 == 1) {
            if (dmtTabLayout.f7591t != 1 || iMax <= 0) {
                return;
            }
            if (iMax * childCount <= getMeasuredWidth() - (dmtTabLayout.LJIIIZ(16) * 2)) {
                boolean z2 = false;
                while (i3 < childCount) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i3).getLayoutParams();
                    if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                        layoutParams.width = iMax;
                        layoutParams.weight = 0.0f;
                        z2 = true;
                    }
                    i3++;
                }
                if (!z2) {
                    return;
                }
            } else {
                DmtTabLayout dmtTabLayout2 = this.q;
                dmtTabLayout2.f7591t = 0;
                dmtTabLayout2.LJJI(false);
            }
            super.onMeasure(i, i2);
            return;
        }
        if (i5 == 0 && dmtTabLayout.w) {
            if ((dmtTabLayout.P != getResources().getConfiguration().orientation && !DuxComponentServiceImpl.LIZ().isPad()) || iMax <= 0) {
                return;
            }
            int measuredWidth = 0;
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt2 = getChildAt(i6);
                if (childAt2.getVisibility() != 8) {
                    measuredWidth += childAt2.getMeasuredWidth();
                }
            }
            if (measuredWidth <= 0) {
                return;
            }
            int measuredWidth2 = (this.q.getMeasuredWidth() - this.q.d.getPaddingLeft()) - this.q.d.getPaddingRight();
            if (measuredWidth < measuredWidth2) {
                if (iMax * childCount < measuredWidth2) {
                    z = false;
                    for (int i7 = 0; i7 < childCount; i7++) {
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) getChildAt(i7).getLayoutParams();
                        if (layoutParams2.width != 0 || layoutParams2.weight != 1.0f) {
                            layoutParams2.width = 0;
                            layoutParams2.weight = 1.0f;
                            z = true;
                        }
                    }
                } else {
                    int i8 = (measuredWidth2 - measuredWidth) / (childCount * 2);
                    z = false;
                    while (i3 < childCount) {
                        if (getChildAt(i3).getVisibility() != 8) {
                            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) getChildAt(i3).getLayoutParams();
                            layoutParams3.leftMargin = i8;
                            layoutParams3.rightMargin = i8;
                            z = true;
                        }
                        i3++;
                    }
                }
            } else if (this.q.a) {
                z = false;
                for (int i9 = 0; i9 < childCount; i9++) {
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) getChildAt(i9).getLayoutParams();
                    if (layoutParams4.width != 0 || layoutParams4.weight != 1.0f) {
                        layoutParams4.width = 0;
                        layoutParams4.weight = 1.0f;
                        z = true;
                    }
                }
            } else {
                return;
            }
            if (z) {
                super.onMeasure(i, i2);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.j.cancel();
            LIZ(this.e, Math.round((1.0f - this.j.getAnimatedFraction()) * this.j.getDuration()));
            return;
        }
        LIZIZ();
    }
}
