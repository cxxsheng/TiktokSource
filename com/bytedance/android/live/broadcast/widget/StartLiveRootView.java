package com.bytedance.android.live.broadcast.widget;

import X.AbstractC788500Uph;
import X.AbstractC788510Upi;
import X.C042A;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StartLiveRootView extends ConstraintLayout {
    public StartLiveRootView() {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AbstractC788500Uph next;
        Iterator<AbstractC788500Uph> it = C042A.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next != null || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        AbstractC788510Upi next;
        Intrinsics.checkNotNullParameter(ev, "ev");
        Iterator<AbstractC788510Upi> it = C042A.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next != null || super.dispatchTouchEvent(ev)) {
            return true;
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.StartLiveRootView", "com_bytedance_android_live_broadcast_widget_StartLiveRootView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartLiveRootView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
