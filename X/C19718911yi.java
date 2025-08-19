package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19718911yi extends AndroidView {
    public boolean a;
    public Activity b;
    public C19718811yh c;

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Application application;
        super.onDetachedFromWindow();
        C19718811yh c19718811yh = this.c;
        if (c19718811yh != null) {
            Activity activityLIZIZ = LIZIZ();
            if (c19718811yh.a && activityLIZIZ != null && (application = activityLIZIZ.getApplication()) != null) {
                c19718811yh.a = false;
                application.unregisterActivityLifecycleCallbacks(c19718811yh);
            }
        }
    }

    public final Float getMonitorDuration() {
        C19718811yh c19718811yh = this.c;
        if (c19718811yh != null) {
            float fCurrentTimeMillis = c19718811yh.c;
            if (c19718811yh.b > 0) {
                fCurrentTimeMillis += (System.currentTimeMillis() - c19718811yh.b) / 1000.0f;
            }
            return Float.valueOf(fCurrentTimeMillis);
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Application application;
        super.onAttachedToWindow();
        C19718811yh c19718811yh = this.c;
        if (c19718811yh != null) {
            Activity activityLIZIZ = LIZIZ();
            if (!c19718811yh.a && activityLIZIZ != null && (application = activityLIZIZ.getApplication()) != null) {
                c19718811yh.a = true;
                c19718811yh.LIZ();
                application.registerActivityLifecycleCallbacks(c19718811yh);
            }
        }
    }

    public final Activity LIZIZ() {
        Activity activity = this.b;
        if (activity != null) {
            return activity;
        }
        if (getContext() instanceof Activity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            this.b = (Activity) context;
        }
        View view = this;
        while (true) {
            if (view.getParent() == null || !(view.getParent() instanceof View)) {
                break;
            }
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            view = (View) parent;
            if (view.getContext() instanceof Activity) {
                Context context2 = view.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                this.b = (Activity) context2;
                break;
            }
        }
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19718911yi(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2 = true;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            z = true;
        } else {
            z = false;
        }
        if ((z || (motionEvent != null && motionEvent.getAction() == 1)) && System.currentTimeMillis() - 0 > 500) {
            if (Build.VERSION.SDK_INT >= 29) {
                View.AccessibilityDelegate accessibilityDelegate = getAccessibilityDelegate();
                if (accessibilityDelegate != null) {
                    accessibilityDelegate.sendAccessibilityEvent(this, 1);
                }
            } else {
                try {
                    View.AccessibilityDelegate accessibilityDelegate2 = (View.AccessibilityDelegate) Reflect.on(this).get("mAccessibilityDelegate", View.AccessibilityDelegate.class);
                    if (accessibilityDelegate2 != null) {
                        accessibilityDelegate2.sendAccessibilityEvent(this, 1);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.ly.ui.gam99", "ref1gvaccdel7", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        if (!this.a && !super.onTouchEvent(motionEvent)) {
            z2 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.ly.ui.gam99", "com_bytedance_android_gamecp_hybrid_impl_lynx_ui_GamecpView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
