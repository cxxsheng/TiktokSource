package com.bytedance.android.livesdk.ktvimpl.realtimechorus;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VerticalDragFrameLayout extends FrameLayout {
    public float a;
    public boolean b;
    public final float c;
    public int d;
    public int e;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (this.b && motionEvent != null) {
            float y = motionEvent.getY();
            if (motionEvent.getActionMasked() == 2) {
                float y2 = (getY() + y) - this.a;
                if (y2 > this.d && y2 < this.e) {
                    setY(y2);
                }
            }
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.VerticalDragFrameLayout", "com_bytedance_android_livesdk_ktvimpl_realtimechorus_VerticalDragFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r4 = 0
            if (r7 == 0) goto L16
            int r1 = r7.getActionMasked()
            float r3 = r7.getY()
            r2 = 1
            if (r1 == 0) goto L3c
            if (r1 == r2) goto L32
            r0 = 2
            if (r1 == r0) goto L21
            r0 = 3
            if (r1 == r0) goto L32
        L16:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto L86
            boolean r5 = r0.booleanValue()
            goto L62
        L21:
            float r0 = r6.a
            float r3 = r3 - r0
            float r1 = java.lang.Math.abs(r3)
            float r0 = r6.c
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L16
            r6.b = r2
            r4 = 1
            goto L16
        L32:
            r6.b = r4
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r4)
            goto L16
        L3c:
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            android.view.ViewParent r1 = r6.getParent()
        L47:
            boolean r0 = r1 instanceof X.C04E4
            if (r0 != 0) goto L58
            if (r1 == 0) goto L5d
            android.view.ViewParent r0 = r1.getParent()
            if (r0 == 0) goto L5d
            android.view.ViewParent r1 = r1.getParent()
            goto L47
        L58:
            X.04E4 r1 = (X.C04E4) r1
            r1.setDisallowInterceptOnce(r2)
        L5d:
            r6.a = r3
            r6.b = r4
            goto L16
        L62:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L79
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L85
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L79
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L85
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L79
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L79
            return r5
        L79:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.ktv.rea5.VerticalDragFrameLayout"
            java.lang.String r0 = "com_bytedance_android_livesdk_ktvimpl_realtimechorus_VerticalDragFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L85:
            return r5
        L86:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.VerticalDragFrameLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalDragFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 3.0f;
    }
}
