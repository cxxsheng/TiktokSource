package X;

import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0404, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0404 extends FrameLayout {
    public View a;
    public final int b;
    public boolean c;
    public int d;
    public int e;
    public ValueAnimator f;
    public boolean g;
    public final AnonymousClass0405 h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        View view = this.a;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0405] */
    public AnonymousClass0404(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 400;
        this.h = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0405
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int height;
                AnonymousClass0404 anonymousClass0404 = this.a;
                View view = anonymousClass0404.a;
                if (view != null && !anonymousClass0404.c && (height = view.getHeight()) > 0 && height != this.a.getHeight()) {
                    AnonymousClass0404 anonymousClass04042 = this.a;
                    if (!anonymousClass04042.g) {
                        anonymousClass04042.getLayoutParams().height = height;
                        this.a.requestLayout();
                        return;
                    }
                    int height2 = anonymousClass04042.getHeight();
                    anonymousClass04042.d = height2;
                    anonymousClass04042.e = height;
                    if (height2 == height) {
                        return;
                    }
                    ValueAnimator valueAnimator = anonymousClass04042.f;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    anonymousClass04042.c = true;
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(anonymousClass04042.d, anonymousClass04042.e);
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) anonymousClass04042, 154));
                    anonymousClass04042.f = valueAnimatorOfInt;
                    valueAnimatorOfInt.setDuration(anonymousClass04042.b);
                    ValueAnimator valueAnimator2 = anonymousClass04042.f;
                    if (valueAnimator2 != null) {
                        C902903Ya.LIZ(valueAnimator2, new ALambdaS885S0100000_1(anonymousClass04042, 172));
                    }
                    ValueAnimator valueAnimator3 = anonymousClass04042.f;
                    if (valueAnimator3 == null) {
                        return;
                    }
                    valueAnimator3.start();
                }
            }
        };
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.userlist.HeightTrackingView", "com_ss_android_ugc_aweme_feed_recommend_userlist_HeightTrackingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
