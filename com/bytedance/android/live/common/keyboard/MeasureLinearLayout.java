package com.bytedance.android.live.common.keyboard;

import X.C0XNL;
import X.C1582890rBU;
import X.C435330GvQ;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes48.dex */
public class MeasureLinearLayout extends LinearLayout {
    public KeyBoardObservable a;
    public int b;
    public int c;
    public boolean d;

    public KeyBoardObservable getKeyBoardObservable() {
        return this.a;
    }

    public void onScreenChange() {
        if (C435330GvQ.LIZ().booleanValue()) {
            this.b++;
        }
    }

    public void setKeyBoardObservable(KeyBoardObservable keyBoardObservable) {
        this.a = keyBoardObservable;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        KeyBoardObservable keyBoardObservable = this.a;
        KeyBoardResult keyBoardResultAfterDraw = keyBoardObservable.LIZ.afterDraw(getContext(), this);
        if (keyBoardResultAfterDraw != null) {
            keyBoardObservable.LIZIZ(keyBoardResultAfterDraw.getKeyboardVisible(), keyBoardResultAfterDraw.getKeyboardHeight());
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.com.ke.MeasureLinearLayout", "com_bytedance_android_live_common_keyboard_MeasureLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public MeasureLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.d = true;
        this.a = new KeyBoardObservable(this);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.c;
        int i4 = this.b;
        if (i3 == i4) {
            this.d = this.a.LIZ(i2, getContext());
        } else {
            this.c = i4;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!this.d) {
            C1582890rBU.LIZJ("【skip layout】", true);
            return;
        }
        super.onLayout(z, i, i2, i3, i4);
        KeyBoardObservable keyBoardObservable = this.a;
        KeyBoardResult keyBoardResultAfterLayout = keyBoardObservable.LIZ.afterLayout(getContext(), this, i, i2, i3, i4);
        if (keyBoardResultAfterLayout != null) {
            keyBoardObservable.LIZIZ(keyBoardResultAfterLayout.getKeyboardVisible(), keyBoardResultAfterLayout.getKeyboardHeight());
        }
    }
}
