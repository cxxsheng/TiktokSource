package com.bytedance.android.live.matchroom;

import X.C0XNL;
import X.C662590Ps6;
import X.InterfaceC662600Ps7;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MatchLandFullShadowConstraintLayout extends ConstraintLayout implements InterfaceC662600Ps7 {
    public String a;
    public String b;
    public boolean c;
    public final Paint d;

    @Override // X.InterfaceC662600Ps7
    public boolean getEnableShader() {
        return this.c;
    }

    @Override // X.InterfaceC662600Ps7
    public String getInputColors() {
        return this.a;
    }

    @Override // X.InterfaceC662600Ps7
    public String getInputPositions() {
        return this.b;
    }

    public void setEnableShader(boolean z) {
        this.c = z;
    }

    @Override // X.InterfaceC662600Ps7
    public void setInputColors(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    @Override // X.InterfaceC662600Ps7
    public void setInputPositions(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getEnableShader()) {
            setBackground(null);
        }
        C662590Ps6.LIZ(this, canvas, this.d, getHeight(), getWidth(), "MatchLandFullShadowConstraintLayout");
        super.onDraw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.mat15.MatchLandFullShadowConstraintLayout", "com_bytedance_android_live_matchroom_MatchLandFullShadowConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchLandFullShadowConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchLandFullShadowConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "";
        this.b = "";
        this.c = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040581, R.attr.__res_0x7f040c13, R.attr.__res_0x7f040c1b}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(1);
        setInputColors(string == null ? "#00000000,#26000000,#4D000000,#73000000,#99000000,#B2000000,#C7000000,#D9000000,#E5000000" : string);
        String string2 = typedArrayObtainStyledAttributes.getString(2);
        setInputPositions(string2 == null ? "0.0,0.11,0.21,0.32,0.45,0.58,0.7,0.84,1.0" : string2);
        setEnableShader(typedArrayObtainStyledAttributes.getBoolean(0, true));
        setWillNotDraw(false);
        this.d = new Paint();
    }

    @Override // X.InterfaceC662600Ps7
    public final void LLILZLL(String str, float f, float f2, Paint paint) {
        C662590Ps6.LIZIZ(this, paint, f, f2, str);
    }
}
