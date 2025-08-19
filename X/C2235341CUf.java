package X;

import Y.AUListenerS1S0104000_47;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.1CUf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2235341CUf extends LinearLayout {
    public int a;
    public final Paint b;
    public int c;
    public float d;
    public int e;
    public int f;
    public int g;
    public float h;
    public float i;
    public ValueAnimator j;
    public int k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f4641m;
    public boolean n;
    public final /* synthetic */ TabLayout o;

    public final void LIZIZ() {
        int right;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, this.c);
        int left = -1;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() > 0) {
            left = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft();
            right = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight();
            if (this.d > 0.0f && this.c < getChildCount() - 1) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, this.c + 1);
                float left2 = this.d * viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLeft();
                float f = this.d;
                left = (int) (left2 + ((1.0f - f) * left));
                right = (int) ((f * viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getRight()) + ((1.0f - this.d) * right));
            }
        } else {
            right = -1;
        }
        if (left != this.f || right != this.g) {
            this.f = left;
            this.g = right;
            ViewCompat.postInvalidateOnAnimation(this);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.w.tab14.TabLayout$SlidingTabStrip", "com_ss_android_ugc_aweme_shortvideo_sticker_widget_tablayout_TabLayout$SlidingTabStrip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        super.draw(canvas);
        TabLayout tabLayout = this.o;
        if (!tabLayout.isForceHideIndicatorView && (i = this.f) >= 0 && this.g > i && !tabLayout.isHideIndicatorView) {
            tabLayout.getClass();
            TabLayout tabLayout2 = this.o;
            if (tabLayout2.isSupportCustomIndicator && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, tabLayout2.getSelectedTabPosition())) != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.pvg);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.zuo);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    if (this.o.mViewPager == null || !this.n) {
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() != 8) {
                            this.l = this.f + ((((this.g - r0) - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth()) - (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getRight() - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getRight())) / 2.0f);
                        } else {
                            this.l = this.f + (((this.g - r0) - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth()) / 2.0f);
                        }
                        this.f4641m = this.l + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
                    }
                    int i2 = this.e;
                    if (i2 != -1) {
                        float f = this.f4641m;
                        float f2 = this.l;
                        float f3 = f - f2;
                        if (i2 != ((int) f3)) {
                            float f4 = (f3 - i2) / 2.0f;
                            this.l = f2 + f4;
                            this.f4641m = f - f4;
                        }
                    }
                    canvas.drawRoundRect(new RectF(this.l, getHeight() - this.a, this.f4641m, getHeight()), this.h, this.i, this.b);
                    return;
                }
            }
            canvas.drawRoundRect(new RectF(this.f, getHeight() - this.a, this.g, getHeight()), this.h, this.i, this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2235341CUf(TabLayout tabLayout, Context context) {
        super(context);
        this.o = tabLayout;
        this.c = -1;
        this.e = -1;
        this.f = -1;
        this.g = -1;
        tabLayout.dpToPx(27);
        this.k = UserPublishActiveness.INVALID_VALUE;
        setWillNotDraw(false);
        this.b = new Paint();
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
            LIZIZ();
            return;
        }
        int left = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft();
        int right = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight();
        if (Math.abs(i - this.c) <= 1) {
            i4 = this.f;
            i3 = this.g;
        } else {
            int iDpToPx = this.o.dpToPx(24);
            if (i >= this.c ? !z : z) {
                i3 = left - iDpToPx;
            } else {
                i3 = iDpToPx + right;
            }
            i4 = i3;
        }
        if (i4 != left || i3 != right) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.j = valueAnimator2;
            valueAnimator2.setInterpolator(C2201711AzW.LIZ);
            valueAnimator2.setDuration(i2);
            valueAnimator2.setFloatValues(0.0f, 1.0f);
            valueAnimator2.addUpdateListener(new AUListenerS1S0104000_47(this, i4, left, i3, right, 3));
            TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.1CUh
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    C2235341CUf c2235341CUf = this.b;
                    c2235341CUf.c = i;
                    c2235341CUf.d = 0.0f;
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
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0) {
                iMax = Math.max(iMax, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth());
                this.k = Math.min(this.k, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth());
            }
        }
        TabLayout tabLayout = this.o;
        int i5 = tabLayout.mMode;
        if (i5 == 1) {
            if (tabLayout.mTabGravity != 1 || iMax <= 0) {
                return;
            }
            if (iMax * childCount <= getMeasuredWidth() - (tabLayout.dpToPx(16) * 2)) {
                boolean z2 = false;
                while (i3 < childCount) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3).getLayoutParams();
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
                TabLayout tabLayout2 = this.o;
                tabLayout2.mTabGravity = 0;
                tabLayout2.updateTabViews(false);
            }
            super.onMeasure(i, i2);
            return;
        }
        if (i5 != 0 || !tabLayout.isAutoFillWhenScrollable || tabLayout.mOriginalScreenOrientation != getResources().getConfiguration().orientation || iMax <= 0) {
            return;
        }
        int measuredWidth = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getVisibility() != 8) {
                measuredWidth += viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredWidth();
            }
        }
        if (measuredWidth > 0 && measuredWidth < this.o.getMeasuredWidth()) {
            int i7 = iMax * childCount;
            if (i7 < this.o.getMeasuredWidth()) {
                int measuredWidth2 = (this.o.getMeasuredWidth() - i7) / (childCount * 2);
                z = false;
                while (i3 < childCount) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3).getLayoutParams();
                    if (layoutParams2.width != iMax || layoutParams2.weight != 0.0f || layoutParams2.leftMargin != measuredWidth2 || layoutParams2.rightMargin != measuredWidth2) {
                        layoutParams2.width = iMax;
                        layoutParams2.weight = 0.0f;
                        layoutParams2.leftMargin = measuredWidth2;
                        layoutParams2.rightMargin = measuredWidth2;
                        z = true;
                    }
                    i3++;
                }
            } else {
                int measuredWidth3 = (this.o.getMeasuredWidth() - measuredWidth) / (childCount * 2);
                z = false;
                while (i3 < childCount) {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3).getVisibility() != 8) {
                        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3).getLayoutParams();
                        layoutParams3.leftMargin = measuredWidth3;
                        layoutParams3.rightMargin = measuredWidth3;
                        z = true;
                    }
                    i3++;
                }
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
            LIZ(this.c, Math.round((1.0f - this.j.getAnimatedFraction()) * this.j.getDuration()));
            return;
        }
        LIZIZ();
    }
}
