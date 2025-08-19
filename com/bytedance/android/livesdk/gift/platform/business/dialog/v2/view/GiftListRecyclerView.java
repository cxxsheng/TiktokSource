package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GiftListRecyclerView extends RecyclerView {
    public long a;

    public GiftListRecyclerView() {
        throw null;
    }

    public final long getStartTime() {
        return this.a;
    }

    public final void setStartTime(long j) {
        this.a = j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.GiftListRecyclerView", "com_bytedance_android_livesdk_gift_platform_business_dialog_v2_view_GiftListRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L3d
            int r0 = r7.getAction()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            if (r4 == 0) goto L3e
            int r0 = r4.intValue()
            if (r0 != 0) goto L27
            long r0 = java.lang.System.currentTimeMillis()
            r6.a = r0
        L18:
            boolean r0 = super.onInterceptTouchEvent(r7)
        L1c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L75
            boolean r5 = r0.booleanValue()
            goto L56
        L27:
            int r1 = r4.intValue()
            r0 = 2
            if (r1 != r0) goto L3e
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = r6.a
            long r3 = r3 - r0
            r1 = 500(0x1f4, double:2.47E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L18
            r0 = 0
            goto L1c
        L3d:
            r4 = 0
        L3e:
            r2 = 0
            if (r4 == 0) goto L53
            int r1 = r4.intValue()
            r0 = 1
            if (r1 == r0) goto L50
            int r1 = r4.intValue()
            r0 = 3
            if (r1 != r0) goto L53
        L50:
            r6.a = r2
            goto L18
        L53:
            r6.a = r2
            goto L18
        L56:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L68
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L68
            if (r0 == 0) goto L74
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L68
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L68
            if (r0 == 0) goto L74
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L68
            return r5
        L68:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.gi.pla.bu.di.v2.v.GiftListRecyclerView"
            java.lang.String r0 = "com_bytedance_android_livesdk_gift_platform_business_dialog_v2_view_GiftListRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L74:
            return r5
        L75:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GiftListRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftListRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
