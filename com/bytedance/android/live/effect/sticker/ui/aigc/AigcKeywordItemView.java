package com.bytedance.android.live.effect.sticker.ui.aigc;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AigcKeywordItemView extends ConstraintLayout {
    public final Lazy a;
    public int b;

    public final int getPosition() {
        return this.b;
    }

    public final boolean getSelectStatus() {
        return isSelected();
    }

    private final TextView getTextView() {
        return (TextView) this.a.getValue();
    }

    public final String getText() {
        CharSequence text;
        String string;
        TextView textView = getTextView();
        if (textView == null || (text = textView.getText()) == null || (string = text.toString()) == null) {
            return "";
        }
        return string;
    }

    public final void setPosition(int i) {
        this.b = i;
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = getTextView();
        if (textView != null) {
            textView.setText(text);
        }
    }

    public final void setSelectStatus(boolean z) {
        int i;
        TextView textView = getTextView();
        if (textView != null) {
            if (z) {
                i = R.color.__res_0x7f061edc;
            } else {
                i = R.color.__res_0x7f061edd;
            }
            textView.setTextColor(C1621630sBy.LJ(i));
        }
        setSelected(z);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.aig.AigcKeywordItemView", "com_bytedance_android_live_effect_sticker_ui_aigc_AigcKeywordItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcKeywordItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 39));
        this.b = -1;
        ViewGroup.inflate(context, R.layout.__res_0x7f0d3aed, this);
    }
}
