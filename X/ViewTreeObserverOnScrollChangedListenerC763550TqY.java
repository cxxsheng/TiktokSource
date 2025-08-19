package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class ViewTreeObserverOnScrollChangedListenerC763550TqY extends ViewGroup implements ViewTreeObserver.OnScrollChangedListener {
    public static final /* synthetic */ int f = 0;
    public PointF a;
    public final int b;
    public C763560TqZ c;
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData<Boolean> e;

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        C763560TqZ c763560TqZ = this.c;
        if (c763560TqZ != null) {
            c763560TqZ.LIZ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(getViewTreeObserver(), this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(getViewTreeObserver(), this);
        C763560TqZ c763560TqZ = this.c;
        if (c763560TqZ != null) {
            QmiHandler.removeMessages2(c763560TqZ.LIZIZ, 100);
        }
    }

    public final void setRootContainerProxy(C769230Tzi rootContainerProxy) {
        Intrinsics.checkNotNullParameter(rootContainerProxy, "rootContainerProxy");
        this.c = new C763560TqZ(this, rootContainerProxy);
    }

    public ViewTreeObserverOnScrollChangedListenerC763550TqY(Context context) {
        super(context);
        this.b = ViewConfiguration.get(context).getScaledTouchSlop();
        Boolean bool = Boolean.FALSE;
        this.d = new MutableLiveData<>(bool);
        this.e = new MutableLiveData<>(bool);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (getChildCount() <= 1) {
        } else {
            throw new IllegalStateException("不能有多个子控件");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pu.set6.mon.SettingActionMonitor", "com_ss_android_ugc_aweme_publish_settingsmanager_monitor_SettingActionMonitor_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Boolean value = this.d.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            if (ev.getAction() == 0) {
                this.a = new PointF(ev.getX(), ev.getY());
            } else if (ev.getAction() == 1) {
                PointF pointF = new PointF(ev.getX(), ev.getY());
                PointF pointF2 = this.a;
                if (pointF2 != null) {
                    Intrinsics.checkNotNull(pointF2);
                    double d = 2.0f;
                    if (((float) Math.sqrt(((float) Math.pow(pointF2.x - pointF.x, d)) + ((float) Math.pow(pointF2.y - pointF.y, d)))) <= this.b) {
                        this.d.setValue(bool);
                    }
                }
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight(), 1073741824));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(0, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight());
        C763560TqZ c763560TqZ = this.c;
        if (c763560TqZ != null) {
            c763560TqZ.LIZ();
        }
    }
}
