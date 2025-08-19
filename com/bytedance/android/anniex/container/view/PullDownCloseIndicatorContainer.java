package com.bytedance.android.anniex.container.view;

import X.C1048503we;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* loaded from: classes12.dex */
public class PullDownCloseIndicatorContainer extends FrameLayout {
    public C1048503we a;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r1 = r7.getAction()
            X.03we r0 = r6.a
            if (r0 != 0) goto L18
            android.view.ViewParent r0 = r6.getParent()
            boolean r0 = r0 instanceof X.C1048503we
            if (r0 == 0) goto L18
            android.view.ViewParent r0 = r6.getParent()
            X.03we r0 = (X.C1048503we) r0
            r6.a = r0
        L18:
            r2 = 1
            if (r1 == 0) goto L3b
            if (r1 == r2) goto L32
            r0 = 2
            if (r1 == r0) goto L3b
            r0 = 3
            if (r1 == r0) goto L32
            boolean r2 = super.onTouchEvent(r7)
        L27:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L62
            boolean r5 = r0.booleanValue()
            goto L43
        L32:
            X.03we r1 = r6.a
            if (r1 == 0) goto L27
            r0 = 0
            r1.setForceInterceptTouchEvent(r0)
            goto L27
        L3b:
            X.03we r0 = r6.a
            if (r0 == 0) goto L27
            r0.setForceInterceptTouchEvent(r2)
            goto L27
        L43:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L55
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L55
            if (r0 == 0) goto L61
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L55
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L55
            if (r0 == 0) goto L61
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L55
            return r5
        L55:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.ann1.con.v.PullDownCloseIndicatorContainer"
            java.lang.String r0 = "com_bytedance_android_anniex_container_view_PullDownCloseIndicatorContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L61:
            return r5
        L62:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.container.view.PullDownCloseIndicatorContainer.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public PullDownCloseIndicatorContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
