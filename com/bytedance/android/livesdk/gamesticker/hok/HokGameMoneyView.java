package com.bytedance.android.livesdk.gamesticker.hok;

import X.C0XNL;
import X.C1HQH;
import X.C830880Wbr;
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
public final class HokGameMoneyView extends ConstraintLayout implements C1HQH {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    @Override // X.C1HQH
    public View getView() {
        return this;
    }

    @Override // X.C1HQH
    public final void LLILLJJLI() {
        setMoneyCount(null);
    }

    private final View getMoneyDividerView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final TextView getMoneyFirstView() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getMoneySecondView() {
        Object value = this.c.getValue();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gam10.hok.HokGameMoneyView", "com_bytedance_android_livesdk_gamesticker_hok_HokGameMoneyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setMoneyCount(C830880Wbr c830880Wbr) {
        boolean z;
        if (c830880Wbr == null) {
            setVisibility(8);
            return;
        }
        String strLIZ = c830880Wbr.LIZ();
        String strLIZIZ = c830880Wbr.LIZIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && strLIZIZ != null && strLIZIZ.length() != 0) {
            setVisibility(0);
            C830890Wbs.LIZ(400, getMoneyFirstView().getPaint());
            C830890Wbs.LIZ(400, getMoneySecondView().getPaint());
            getMoneyFirstView().setText(strLIZIZ);
            getMoneySecondView().setText(strLIZ);
            getMoneyDividerView().setVisibility(0);
            getMoneyFirstView().setVisibility(0);
            getMoneySecondView().setVisibility(0);
            return;
        }
        if (strLIZ != null && strLIZ.length() != 0) {
            setVisibility(0);
            C830890Wbs.LIZ(400, getMoneySecondView().getPaint());
            getMoneySecondView().setText(strLIZ);
            getMoneyDividerView().setVisibility(8);
            getMoneyFirstView().setVisibility(8);
            getMoneySecondView().setVisibility(0);
            return;
        }
        if (strLIZIZ == null || strLIZIZ.length() == 0) {
            return;
        }
        setVisibility(0);
        C830890Wbs.LIZ(400, getMoneySecondView().getPaint());
        getMoneySecondView().setText(strLIZIZ);
        getMoneyDividerView().setVisibility(8);
        getMoneyFirstView().setVisibility(8);
        getMoneySecondView().setVisibility(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HokGameMoneyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HokGameMoneyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 40));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 39));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 41));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3c12, this);
    }
}
