package com.bytedance.android.livesdk.chatroom.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class FastScrollRecyclerView extends RecyclerView {
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.FastScrollRecyclerView", "com_bytedance_android_livesdk_chatroom_ui_FastScrollRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r1 = r6.getScrollState()
            r0 = 2
            r4 = 1
            r3 = 0
            if (r1 != r0) goto L3a
            r2 = 1
        La:
            boolean r1 = super.onInterceptTouchEvent(r7)
            int r0 = r7.getActionMasked()
            if (r0 != 0) goto L38
            if (r2 == 0) goto L38
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            r0 = -1
            boolean r0 = r6.canScrollVertically(r0)
            if (r0 == 0) goto L2a
            boolean r0 = r6.canScrollVertically(r4)
            if (r0 != 0) goto L38
        L2a:
            r6.stopScroll()
        L2d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L5b
            boolean r5 = r0.booleanValue()
            goto L3c
        L38:
            r3 = r1
            goto L2d
        L3a:
            r2 = 0
            goto La
        L3c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L4e
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L4e
            if (r0 == 0) goto L5a
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L4e
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L4e
            if (r0 == 0) goto L5a
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L4e
            return r5
        L4e:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.ch.ui.FastScrollRecyclerView"
            java.lang.String r0 = "com_bytedance_android_livesdk_chatroom_ui_FastScrollRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L5a:
            return r5
        L5b:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.FastScrollRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public FastScrollRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FastScrollRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
