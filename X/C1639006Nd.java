package X;

import android.animation.Animator;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.uikit.rtl.AutoRTLTextView;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.06Nd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1639006Nd extends C1638706Na {
    public float k;
    public LiveVerticalViewPager l;

    /* renamed from: m, reason: collision with root package name */
    public float f1204m;
    public int n;
    public Animator.AnimatorListener o;
    public C06M4 p;

    @Override // X.C1638706Na, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1774606qT.LIZIZ().LIZ();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1774606qT.LIZIZ().LIZLLL();
    }

    public void setAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.o = animatorListener;
    }

    public void setRepeatCount(int i) {
        this.n = i;
    }

    public void setViewPager(LiveVerticalViewPager liveVerticalViewPager) {
        this.l = liveVerticalViewPager;
    }

    @Override // X.C1638706Na
    public void setClickListener(C06M4 c06m4) {
        if (C274600Ail.LIZJ() != null && C274600Ail.LIZJ().LIZLLL) {
            this.p = c06m4;
        }
    }

    public final void LJFF(int i) {
        UIUtils.updateLayout(this.a, -1, (int) UIUtils.dip2Px(C1621630sBy.LJI(), 210.0f));
        UIUtils.updateLayoutMargin(this.a, i, -3, -3, -3);
        AutoRTLTextView autoRTLTextView = this.c;
        if (autoRTLTextView != null) {
            autoRTLTextView.setTextSize(1, 24.0f);
        }
        View view = this.b;
        if (view != null && (view.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams.addRule(13);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
        }
    }

    @Override // X.C1638706Na, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!isEnabled()) {
            z = false;
        } else {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            LiveVerticalViewPager liveVerticalViewPager = this.l;
                            if (liveVerticalViewPager.x1) {
                                try {
                                    liveVerticalViewPager.LJIIIZ();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.sli6.str16", "com_bytedance_android_livesdk_slideuptip_StrengthSlideGuideView__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                                    ALogger.e("endFakeDrag", e.getMessage());
                                }
                            }
                        }
                    } else {
                        float y = motionEvent.getY() - this.k;
                        this.k = motionEvent.getY();
                        if (y < 0.0f || this.f1204m < 0.0f) {
                            LiveVerticalViewPager liveVerticalViewPager2 = this.l;
                            if (!liveVerticalViewPager2.x1) {
                                liveVerticalViewPager2.LIZLLL();
                            }
                            try {
                                this.l.LJIIJ(y);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.li.sli6.str16", "com_bytedance_android_livesdk_slideuptip_StrengthSlideGuideView__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                                ALogger.e("fakeDragBy", e2.getMessage());
                            }
                            this.f1204m += y;
                        }
                    }
                } else {
                    LiveVerticalViewPager liveVerticalViewPager3 = this.l;
                    if (liveVerticalViewPager3.x1) {
                        try {
                            liveVerticalViewPager3.LJIIIZ();
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.a.li.sli6.str16", "com_bytedance_android_livesdk_slideuptip_StrengthSlideGuideView__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                            ALogger.e("endFakeDrag", e3.getMessage());
                        }
                    }
                    C06M4 c06m4 = this.p;
                    if (c06m4 != null) {
                        c06m4.onClick();
                    }
                    this.f1204m = 0.0f;
                }
            } else {
                this.k = motionEvent.getY();
                this.l.LIZLLL();
            }
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.b.a.li.sli6.str16", "com_bytedance_android_livesdk_slideuptip_StrengthSlideGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1639006Nd(Context context, LiveVerticalViewPager liveVerticalViewPager) {
        super(context);
        this.n = -1;
        this.l = liveVerticalViewPager;
    }

    @Override // X.C1638706Na
    public final void LIZJ(String str, String str2) {
        boolean z;
        if (this.a == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.equals(this.f)) {
            return;
        }
        this.f = str;
        this.a.setAnimation(str);
        this.a.setImageAssetsFolder(str2);
        LottieAnimationView lottieAnimationView = this.a;
        if (this.n == -1) {
            z = true;
        } else {
            z = false;
        }
        lottieAnimationView.loop(z);
        Animator.AnimatorListener animatorListener = this.o;
        if (animatorListener != null) {
            this.a.addAnimatorListener(animatorListener);
        }
        this.a.playAnimation();
    }
}
