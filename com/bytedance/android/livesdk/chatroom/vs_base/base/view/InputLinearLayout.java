package com.bytedance.android.livesdk.chatroom.vs_base.base.view;

import X.C0XNL;
import X.C1900107Po;
import X.C1900507Ps;
import X.InterfaceC1900607Pt;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class InputLinearLayout extends LinearLayout {
    public final C1900107Po a;
    public int b;
    public int c;

    public final C1900107Po getKeyBoardObservable() {
        return this.a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        C1900507Ps c1900507PsAfterDraw;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        C1900107Po c1900107Po = this.a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c1900107Po.getClass();
        InterfaceC1900607Pt interfaceC1900607Pt = c1900107Po.LIZ;
        if (interfaceC1900607Pt != null && (c1900507PsAfterDraw = interfaceC1900607Pt.afterDraw(context, this)) != null) {
            c1900107Po.LIZJ(c1900507PsAfterDraw.LIZ, c1900507PsAfterDraw.LIZIZ);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_.ba.v.InputLinearLayout", "com_bytedance_android_livesdk_chatroom_vs_base_base_view_InputLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InputLinearLayout(Context context, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer num = 0;
        super(context, attributeSet, num != null ? num.intValue() : 0);
        this.a = new C1900107Po(this);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        C1900507Ps c1900507PsOnBeforeMeasure;
        int i3 = this.c;
        int i4 = this.b;
        if (i3 == i4) {
            C1900107Po c1900107Po = this.a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1900107Po.getClass();
            InterfaceC1900607Pt interfaceC1900607Pt = c1900107Po.LIZ;
            if (interfaceC1900607Pt != null && (c1900507PsOnBeforeMeasure = interfaceC1900607Pt.onBeforeMeasure(context, i2)) != null) {
                c1900107Po.LIZJ(c1900507PsOnBeforeMeasure.LIZ, c1900507PsOnBeforeMeasure.LIZIZ);
            }
        } else {
            this.c = i4;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C1900507Ps c1900507PsAfterLayout;
        super.onLayout(z, i, i2, i3, i4);
        C1900107Po c1900107Po = this.a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c1900107Po.getClass();
        InterfaceC1900607Pt interfaceC1900607Pt = c1900107Po.LIZ;
        if (interfaceC1900607Pt != null && (c1900507PsAfterLayout = interfaceC1900607Pt.afterLayout(context, this, i, i2, i3, i4)) != null) {
            c1900107Po.LIZJ(c1900507PsAfterLayout.LIZ, c1900507PsAfterLayout.LIZIZ);
        }
    }
}
