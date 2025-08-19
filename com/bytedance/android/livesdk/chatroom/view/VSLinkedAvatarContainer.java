package com.bytedance.android.livesdk.chatroom.view;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VSLinkedAvatarContainer extends FrameLayout {
    public final Lazy a;
    public float b;
    public float c;
    public float d;
    public final Lazy e;
    public boolean f;

    public final float getCenterX() {
        return this.b;
    }

    public final float getCenterY() {
        return this.c;
    }

    public final boolean getEnableCircle() {
        return this.f;
    }

    public final float getRadius() {
        return this.d;
    }

    private final Paint getMCirclePaint() {
        return (Paint) this.e.getValue();
    }

    private final Paint getMPaint() {
        return (Paint) this.a.getValue();
    }

    public final void setCenterX(float f) {
        this.b = f;
    }

    public final void setCenterY(float f) {
        this.c = f;
    }

    public final void setEnableCircle(boolean z) {
        this.f = z;
    }

    public final void setRadius(float f) {
        this.d = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.v.VSLinkedAvatarContainer", "com_bytedance_android_livesdk_chatroom_view_VSLinkedAvatarContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.f) {
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, (getWidth() / 2) - ((C1621630sBy.LJI().getApplicationContext().getResources().getDisplayMetrics().density * 1) + 0.5f), getMCirclePaint());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSLinkedAvatarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(17));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 19));
        setWillNotDraw(false);
        setLayerType(2, null);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Object tag;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (view != null) {
            tag = view.getTag();
        } else {
            tag = null;
        }
        if (Intrinsics.areEqual(tag, "living_view")) {
            float f = this.d;
            if (f > 0.0f) {
                canvas.drawCircle(this.b, this.c, f, getMPaint());
            }
            return super.drawChild(canvas, view, j);
        }
        return super.drawChild(canvas, view, j);
    }
}
