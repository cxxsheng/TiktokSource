package com.bytedance.android.livesdk.ktvimpl.ktvroom.view;

import X.C0XNL;
import X.InterfaceC654430Pew;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FirstDrawWatcherFrameLayout extends FrameLayout implements InterfaceC654430Pew {
    public String a;
    public Function2<? super Boolean, ? super Long, Unit> b;

    @Override // X.InterfaceC654430Pew
    public Function2<Boolean, Long, Unit> getOneDrawCallback() {
        return this.b;
    }

    @Override // X.InterfaceC654460Pez
    public String getTypeName() {
        return this.a;
    }

    @Override // X.InterfaceC654430Pew
    public void setOneDrawCallback(Function2<? super Boolean, ? super Long, Unit> function2) {
        this.b = function2;
    }

    public void setTypeName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        Function2<Boolean, Long, Unit> oneDrawCallback = getOneDrawCallback();
        if (oneDrawCallback != null) {
            oneDrawCallback.invoke(Boolean.FALSE, Long.valueOf(System.currentTimeMillis()));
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.FirstDrawWatcherFrameLayout", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_FirstDrawWatcherFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirstDrawWatcherFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "container";
    }
}
