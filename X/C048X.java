package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.ref.WeakReference;

/* renamed from: X.048X, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C048X extends View {
    public WeakReference<View> a;
    public Drawable b;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a.get() != null) {
            this.a.clear();
        }
    }

    public C048X(Context context) {
        super(context, null, 0);
        this.a = new WeakReference<>(null);
    }

    public void setHostView(View view) {
        if (this.a.get() == view) {
            return;
        }
        this.a.clear();
        this.a = new WeakReference<>(view);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        try {
            View view = this.a.get();
            int width = getWidth();
            int height = getHeight();
            if (view != null) {
                view.draw(canvas);
            }
            Drawable drawable = this.b;
            if (drawable != null) {
                drawable.setBounds(0, 0, width, height);
                this.b.draw(canvas);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.w.sli29.UndergroundView", "odra", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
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
                CatcherTrace.reportThrowable(e, "c.s.a.w.sli29.UndergroundView", "com_ss_android_widget_slider_UndergroundView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
