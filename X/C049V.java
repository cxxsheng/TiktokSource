package X;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.049V, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C049V extends FrameLayout {
    public Activity a;
    public Scroller b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean h;

    @Override // android.view.View
    public final void computeScroll() {
        Activity activity;
        Scroller scroller = this.b;
        if (scroller == null) {
            return;
        }
        if (scroller.computeScrollOffset()) {
            scrollTo(this.b.getCurrX(), 0);
            postInvalidate();
        } else {
            if ((-getScrollX()) < getWidth() || (activity = this.a) == null) {
                return;
            }
            activity.finish();
        }
    }

    public C049V(Context context) {
        super(context, null, 0);
        this.b = new Scroller(context);
        this.g = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z = false;
        if (action != 0) {
            if (action != 1 && action == 2) {
                int i = x - this.c;
                int i2 = y - this.d;
                int i3 = (i * i) + (i2 * i2);
                int i4 = this.g;
                if (i3 > i4 * i4 && i > 0 && Math.abs(i) > Math.abs(i2) * 3) {
                    z = true;
                }
                this.c = x;
                this.d = y;
            }
        } else {
            this.c = x;
            this.d = y;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ui.SlidingLayout", "com_bytedance_android_gamecp_business_impl_service_ui_SlidingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int i = x - this.e;
                    int i2 = y - this.f;
                    if (!this.h && Math.abs(i) > Math.abs(i2) * 3) {
                        this.h = true;
                    }
                    if (this.h) {
                        int x2 = this.e - ((int) motionEvent.getX());
                        if (getScrollX() + x2 >= 0) {
                            scrollTo(0, 0);
                        } else {
                            scrollBy(x2, 0);
                        }
                    }
                    this.e = x;
                    this.f = y;
                }
            } else {
                this.h = false;
                if ((-getScrollX()) < getWidth() / 3) {
                    if (this.b != null) {
                        this.b.startScroll(getScrollX(), 0, -getScrollX(), 0, 300);
                        invalidate();
                    }
                } else if (this.b != null) {
                    this.b.startScroll(getScrollX(), 0, (-getScrollX()) - getWidth(), 0, 300);
                    invalidate();
                }
            }
        } else {
            this.e = x;
            this.f = y;
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ui.SlidingLayout", "com_bytedance_android_gamecp_business_impl_service_ui_SlidingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
