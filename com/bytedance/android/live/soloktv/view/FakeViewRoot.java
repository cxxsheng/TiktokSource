package com.bytedance.android.live.soloktv.view;

import X.C0XNL;
import X.InterfaceC618910O9e;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FakeViewRoot extends ConstraintLayout {
    public InterfaceC618910O9e a;
    public boolean b;
    public Activity c;

    public final InterfaceC618910O9e getAllViewsDisplayCallback() {
        return this.a;
    }

    public final Activity getBindActivity() {
        return this.c;
    }

    public final void setAllViewsDisplayCallback(InterfaceC618910O9e interfaceC618910O9e) {
        this.a = interfaceC618910O9e;
    }

    public final void setBindActivity(Activity activity) {
        this.c = activity;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (!this.b) {
            boolean z = true;
            for (View view : UtilityKotlinExtentionsKt.LJII(this)) {
                if (view.getWidth() == 0 || view.getHeight() == 0) {
                    z = false;
                }
            }
            if (z) {
                InterfaceC618910O9e interfaceC618910O9e = this.a;
                if (interfaceC618910O9e != null) {
                    interfaceC618910O9e.LIZ();
                }
                this.b = true;
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.v.FakeViewRoot", "com_bytedance_android_live_soloktv_view_FakeViewRoot_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeViewRoot(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
