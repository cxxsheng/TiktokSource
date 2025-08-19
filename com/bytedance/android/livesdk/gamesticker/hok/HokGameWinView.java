package com.bytedance.android.livesdk.gamesticker.hok;

import X.C0XNL;
import X.C1HQH;
import X.C830870Wbq;
import X.C830890Wbs;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HokGameWinView extends ConstraintLayout implements C1HQH {
    public final Lazy a;
    public final Lazy b;

    @Override // X.C1HQH
    public View getView() {
        return this;
    }

    @Override // X.C1HQH
    public final void LLILLJJLI() {
        setLiveInfo(null);
    }

    private final TextView getWinRateView() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getWinStreakView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gam10.hok.HokGameWinView", "com_bytedance_android_livesdk_gamesticker_hok_HokGameWinView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setLiveInfo(C830870Wbq c830870Wbq) {
        if (c830870Wbq == null) {
            setVisibility(8);
            return;
        }
        Integer numLIZIZ = c830870Wbq.LIZIZ();
        if ((numLIZIZ == null || numLIZIZ.intValue() != 0) && c830870Wbq.LIZIZ() != null) {
            D1(getWinStreakView(), c830870Wbq.LIZJ());
            D1(getWinRateView(), c830870Wbq.LIZ());
        } else {
            setVisibility(0);
            D1(getWinStreakView(), "");
            D1(getWinRateView(), "");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HokGameWinView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D1(TextView textView, String str) {
        if (str != null && str.length() != 0) {
            setVisibility(0);
            C830890Wbs.LIZ(400, textView.getPaint());
            textView.setText(str);
            textView.setVisibility(0);
            return;
        }
        textView.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HokGameWinView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 44));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 45));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3c14, this);
    }
}
