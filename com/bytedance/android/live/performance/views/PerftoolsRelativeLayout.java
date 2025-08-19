package com.bytedance.android.live.performance.views;

import X.C0XNL;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes23.dex */
public class PerftoolsRelativeLayout extends RelativeLayout {
    public Activity a;
    public Dialog b;

    public void setActivity(Activity activity) {
        this.a = activity;
    }

    public void setDialog(Dialog dialog) {
        this.b = dialog;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Dialog dialog = this.b;
        if (dialog != null) {
            dialog.dispatchKeyEvent(keyEvent);
        }
        Activity activity = this.a;
        if (activity != null) {
            activity.dispatchKeyEvent(keyEvent);
            return false;
        }
        return false;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pe.vie3.PerftoolsRelativeLayout", "com_bytedance_android_live_performance_views_PerftoolsRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public PerftoolsRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
