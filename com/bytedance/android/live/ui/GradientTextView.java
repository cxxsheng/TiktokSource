package com.bytedance.android.live.ui;

import X.C0XNL;
import X.InterfaceC10938049l;
import android.content.Context;
import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GradientTextView extends AppCompatTextView {
    public boolean a;
    public int b;
    public int c;
    public InterfaceC10938049l d;

    public final InterfaceC10938049l getLinearGradientCreator() {
        return this.d;
    }

    public final void setLinearGradientCreator(InterfaceC10938049l interfaceC10938049l) {
        this.d = interfaceC10938049l;
        this.a = true;
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ui.GradientTextView", "com_bytedance_android_live_ui_GradientTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        LinearGradient linearGradientLIZ;
        super.onLayout(z, i, i2, i3, i4);
        if (this.a || this.b != getWidth() || this.c != getHeight()) {
            TextPaint paint = getPaint();
            InterfaceC10938049l interfaceC10938049l = this.d;
            if (interfaceC10938049l != null) {
                linearGradientLIZ = interfaceC10938049l.LIZ(getWidth(), getHeight());
            } else {
                linearGradientLIZ = null;
            }
            paint.setShader(linearGradientLIZ);
            this.b = getWidth();
            this.c = getHeight();
            this.a = false;
        }
    }
}
