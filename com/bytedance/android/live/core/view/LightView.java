package com.bytedance.android.live.core.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LightView extends View {
    public boolean a;
    public final Lazy b;
    public final int c;
    public final Lazy d;
    public final Lazy e;

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    public final boolean getNeedDraw() {
        return this.a;
    }

    private final Paint getShadowBorderPaint() {
        return (Paint) this.b.getValue();
    }

    private final float getShadowContentLineHeight() {
        return ((Number) this.d.getValue()).floatValue();
    }

    private final Paint getShadowContentPaint() {
        return (Paint) this.e.getValue();
    }

    public final void setNeedDraw(boolean z) {
        this.a = z;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.v.LightView", "com_bytedance_android_live_core_view_LightView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.a) {
            int i = this.c;
            for (int i2 = 0; i2 < i; i2++) {
                if (i2 % 2 == 0) {
                    getShadowContentPaint().setColor(0);
                } else {
                    getShadowContentPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80F5D9DA"));
                }
                canvas.drawRect(0.0f, i2 * getShadowContentLineHeight(), getWidth(), (i2 + 1) * getShadowContentLineHeight(), getShadowContentPaint());
            }
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), getShadowBorderPaint());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(29));
        this.c = 10;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 38));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(30));
    }
}
