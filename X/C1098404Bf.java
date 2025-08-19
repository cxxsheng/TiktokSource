package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1098404Bf extends FrameLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1098404Bf(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.im.no.CallingPushView", "com_bytedance_android_xr_impl_notification_CallingPushView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        boolean z;
        if (configuration != null) {
            if (configuration.orientation == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Math.min(currentActivity.getResources().getDisplayMetrics().heightPixels, currentActivity.getResources().getDisplayMetrics().widthPixels), -2);
                    layoutParams.gravity = 49;
                    layoutParams.topMargin = UIUtils.getStatusBarHeight(getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
                }
            } else if (configuration != null && configuration.orientation == 2) {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 556.0f), -2);
                layoutParams2.gravity = 49;
                layoutParams2.topMargin = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 8.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams2);
            }
        }
        super.onConfigurationChanged(configuration);
    }
}
