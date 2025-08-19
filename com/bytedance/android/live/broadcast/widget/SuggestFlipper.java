package com.bytedance.android.live.broadcast.widget;

import X.C0XNL;
import X.InterfaceC1926107Zo;
import X.RunnableC1925907Zm;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.widget.SuggestFlipper;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class SuggestFlipper extends FrameLayout {
    public long a;
    public View b;
    public View c;
    public Animation d;
    public Animation e;
    public int f;
    public int g;
    public final ArrayList<View> h;
    public boolean i;
    public final ArrayList<InterfaceC1926107Zo> j;
    public final RunnableC1925907Zm k;

    public final Animation getInAnim() {
        return this.d;
    }

    public final long getInterval() {
        return this.a;
    }

    public final Animation getOutAnim() {
        return this.e;
    }

    private final Animation getDefaultEnterAnim() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 2, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        return translateAnimation;
    }

    private final Animation getDefaultExitAnim() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 2, 0.0f, 1, -1.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        return translateAnimation;
    }

    public final void LIZ() {
        this.b = null;
        this.c = null;
        LIZIZ();
        this.f = 0;
        this.g = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Iterator<InterfaceC1926107Zo> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().LIZ(this.h);
        }
        this.h.clear();
    }

    public final void LIZIZ() {
        if (!this.i) {
            return;
        }
        int i = 0;
        this.i = false;
        this.d.cancel();
        this.e.cancel();
        MainThreadPostUtils.LIZLLL(this.k);
        Iterator<View> it = this.h.iterator();
        while (it.hasNext()) {
            View next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = next;
            if (i != this.f) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            } else {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
            view.clearAnimation();
            i = i2;
        }
    }

    public final void setInterval(long j) {
        this.a = j;
    }

    public final void setInAnim(Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "<set-?>");
        this.d = animation;
    }

    public final void setOutAnim(Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "<set-?>");
        this.e = animation;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        super.addView(view);
        if (view != null) {
            this.h.add(view);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.SuggestFlipper", "com_bytedance_android_live_broadcast_widget_SuggestFlipper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        super.addView(view, i);
        if (view != null) {
            this.h.add(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, layoutParams);
        if (view != null) {
            this.h.add(view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.07Zm] */
    public SuggestFlipper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 5L;
        Animation defaultEnterAnim = getDefaultEnterAnim();
        defaultEnterAnim.setAnimationListener(new Animation.AnimationListener() { // from class: X.07Zp
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                View view = this.a.b;
                if (view != null) {
                    view.clearAnimation();
                }
            }
        });
        this.d = defaultEnterAnim;
        Animation defaultExitAnim = getDefaultExitAnim();
        defaultExitAnim.setAnimationListener(new Animation.AnimationListener() { // from class: X.07Zn
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                View view = this.a.c;
                if (view != null) {
                    view.clearAnimation();
                }
                View view2 = this.a.c;
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view2);
                }
            }
        });
        this.e = defaultExitAnim;
        this.g = 1;
        this.h = new ArrayList<>();
        this.j = new ArrayList<>();
        this.k = new Runnable() { // from class: X.07Zm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SuggestFlipper suggestFlipper = this.a;
                Iterator<View> it = suggestFlipper.h.iterator();
                int i = 0;
                while (it.hasNext()) {
                    View next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    View view = next;
                    if (i != suggestFlipper.g && i != suggestFlipper.f) {
                        view.clearAnimation();
                        view.setVisibility(8);
                    }
                    i = i2;
                }
                SuggestFlipper suggestFlipper2 = this.a;
                View view2 = suggestFlipper2.h.get(suggestFlipper2.g);
                SuggestFlipper suggestFlipper3 = this.a;
                View view3 = view2;
                suggestFlipper3.b = view3;
                view3.setVisibility(0);
                view3.startAnimation(suggestFlipper3.getInAnim());
                Iterator<InterfaceC1926107Zo> it2 = suggestFlipper3.j.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZIZ(view3);
                }
                SuggestFlipper suggestFlipper4 = this.a;
                View view4 = suggestFlipper4.h.get(suggestFlipper4.f);
                SuggestFlipper suggestFlipper5 = this.a;
                View view5 = view4;
                suggestFlipper5.c = view5;
                view5.startAnimation(suggestFlipper5.getOutAnim());
                SuggestFlipper suggestFlipper6 = this.a;
                suggestFlipper6.g = (suggestFlipper6.g + 1) % suggestFlipper6.h.size();
                SuggestFlipper suggestFlipper7 = this.a;
                suggestFlipper7.f = (suggestFlipper7.f + 1) % suggestFlipper7.h.size();
                MainThreadPostUtils.LIZJ(this, 5000L);
            }
        };
    }
}
