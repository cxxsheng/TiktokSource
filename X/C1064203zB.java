package X;

import android.animation.AnimatorListenerAdapter;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03zB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1064203zB extends FrameLayout implements InterfaceC945000aad, InterfaceC1064403zD, ByteXGenericLifecycleObserver {
    public Function4<? super View, ? super Boolean, ? super Runnable, ? super String, Unit> a;
    public Function4<? super View, ? super Boolean, ? super Boolean, ? super AnimatorListenerAdapter, Unit> b;

    public final String getEnterFrom() {
        return null;
    }

    public final String getEnterMethod() {
        return null;
    }

    public final String getPreviousPage() {
        return null;
    }

    public final String getScene() {
        return null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onLifecycleDestroy();
        }
    }

    public final Function4<View, Boolean, Runnable, String, Unit> getDialogDismiss() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onLifecycleDestroy() {
        throw null;
    }

    static {
        UnitUtils.dp2px(12.0d);
    }

    @Override // X.InterfaceC1064403zD
    public final void LIZ(Function4<? super View, ? super Boolean, ? super Runnable, ? super String, Unit> function4) {
        this.a = function4;
    }

    @Override // X.InterfaceC1064403zD
    public final void LIZJ(Function4<? super View, ? super Boolean, ? super Boolean, ? super AnimatorListenerAdapter, Unit> function4) {
        this.b = function4;
    }

    public final void setDialogDismiss(Function4<? super View, ? super Boolean, ? super Runnable, ? super String, Unit> function4) {
        this.a = function4;
    }

    @Override // X.InterfaceC1064403zD
    public final void LIZIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        lifecycleOwner.getLifecycle().addObserver(this);
        throw null;
    }

    @Override // X.InterfaceC945000aad
    public final void dismiss(String str) {
        Function4<? super View, ? super Boolean, ? super Runnable, ? super String, Unit> function4 = this.a;
        if (function4 != null) {
            function4.invoke(this, Boolean.TRUE, null, "button");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.shareim.OptionsHeaderView", "com_ss_android_ugc_aweme_feed_ui_shareim_OptionsHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
