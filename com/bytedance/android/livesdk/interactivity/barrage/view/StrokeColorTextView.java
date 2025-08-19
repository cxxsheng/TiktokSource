package com.bytedance.android.livesdk.interactivity.barrage.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.livesdk.chatroom.ui.StrokeTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StrokeColorTextView extends StrokeTextView {
    public LinearGradient f;
    public LinearGradient g;

    public StrokeColorTextView() {
        throw null;
    }

    public final void setStrokeColor(int i) {
        AppCompatTextView outlineTextView = getOutlineTextView();
        if (outlineTextView != null) {
            outlineTextView.setTextColor(i);
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        this.f = null;
        getPaint().setShader(null);
        super.setTextColor(i);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.StrokeTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.bar.v.StrokeColorTextView", "com_bytedance_android_livesdk_interactivity_barrage_view_StrokeColorTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrokeColorTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIJJLI(int i, int i2) {
        this.f = new LinearGradient(0.0f, 1.0f, getPaint().measureText(getText(), 0, getText().length()), 1.0f, i, i2, Shader.TileMode.CLAMP);
        getPaint().setShader(this.f);
        invalidate();
    }

    public final void LJIL(int[] intArray, float[] position) {
        Intrinsics.checkNotNullParameter(intArray, "intArray");
        Intrinsics.checkNotNullParameter(position, "position");
        this.f = new LinearGradient(0.0f, 0.0f, getPaint().measureText(getText(), 0, getText().length()), 0.0f, intArray, position, Shader.TileMode.CLAMP);
        getPaint().setShader(this.f);
        invalidate();
    }
}
