package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.TimerTaskPendantState;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.14zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public abstract class AbstractC20490614zt extends FrameLayout {
    public InterfaceC20490714zu a;

    public abstract void LIZ(TimerTaskPendantState timerTaskPendantState, int i, Function0<Unit> function0, Function0<Unit> function02);

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC20490714zu interfaceC20490714zu = this.a;
        if (interfaceC20490714zu != null) {
            interfaceC20490714zu.onAttach();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC20490714zu interfaceC20490714zu = this.a;
        if (interfaceC20490714zu != null) {
            interfaceC20490714zu.LIZ(this);
        }
    }

    public AbstractC20490614zt(Context context) {
        super(context);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.tasktimer.v.AbsNormalTimerTaskPendantView", "com_bytedance_ug_sdk_luckydog_task_tasktimer_view_AbsNormalTimerTaskPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
