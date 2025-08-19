package com.bytedance.android.format.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes52.dex */
public class FormatLiveMessageRecyclerView extends LiveMessageRecyclerView {
    public float l;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    @Override // com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r1 = r7.getAction()
            if (r1 == 0) goto L28
            r0 = 2
            if (r1 != r0) goto L2e
            float r1 = r7.getY()
            float r0 = r6.l
            float r1 = r1 - r0
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L2e
            r0 = 1
            boolean r0 = r6.canScrollVertically(r0)
            if (r0 != 0) goto L2e
            r0 = 0
        L1d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L52
            boolean r5 = r0.booleanValue()
            goto L33
        L28:
            float r0 = r7.getY()
            r6.l = r0
        L2e:
            boolean r0 = super.onTouchEvent(r7)
            goto L1d
        L33:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L45
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L45
            if (r0 == 0) goto L51
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L45
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L45
            if (r0 == 0) goto L51
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L45
            return r5
        L45:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.for.ui.FormatLiveMessageRecyclerView"
            java.lang.String r0 = "com_bytedance_android_format_ui_FormatLiveMessageRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L51:
            return r5
        L52:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.ui.FormatLiveMessageRecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public FormatLiveMessageRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            super.onLayout(z, i, i2, i3, i4);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.ui.FormatLiveMessageRecyclerView", "olay", "java/lang/Throwable", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(th, "LiveMessageRecyclerView onLayout Error");
        }
    }
}
