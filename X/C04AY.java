package X;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.ProgressBar;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.04AY, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04AY extends ProgressBar {
    @Override // android.view.View
    public final boolean isShown() {
        if (super.isShown() && getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void setInternalProgress(int i) {
        setProgress(i);
    }

    public C04AY(Context context) {
        super(context, null, R.attr.progressBarStyleHorizontal);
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.ProgressBarView", "com_minigame_merge_miniapp_component_nativeview_ProgressBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
