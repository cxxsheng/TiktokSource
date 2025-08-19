package X;

import android.content.Context;
import com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout;
import com.ss.android.ugc.aweme.base.utils.SwipeBackHelperV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jzi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306510jzi extends DmtSlidingPaneLayout {
    public boolean w;
    public float x;
    public InterfaceC1296940jkH y;
    public final /* synthetic */ SwipeBackHelperV2 z;

    public final boolean getMEnableSliding() {
        return this.w;
    }

    public final InterfaceC1296940jkH getSwipeInterceptor() {
        return this.y;
    }

    public final void setMEnableSliding(boolean z) {
        this.w = z;
    }

    public final void setSwipeInterceptor(InterfaceC1296940jkH interfaceC1296940jkH) {
        this.y = interfaceC1296940jkH;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|2|(2:4|(4:6|(0)(3:8|(2:10|(0))|14)|15|(5:17|36|23|(2:27|28)|31)(2:32|33))(1:18))(1:19)|34|20|15|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.u.aw.ba.ut.swi21", "com_ss_android_ugc_aweme_base_utils_SwipeBackHelperV2$ImSlidingPanelLayout__onTouchEvent$___twin___", "java/lang/IllegalArgumentException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    @Override // com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r1 = androidx.core.view.MotionEventCompat.getActionMasked(r7)
            java.lang.String r4 = "c.s.a.u.aw.ba.ut.swi21"
            java.lang.String r3 = "1"
            r5 = 1
            if (r1 == 0) goto L35
            r2 = 0
            if (r1 == r5) goto L32
            r0 = 2
            if (r1 != r0) goto L3e
            boolean r0 = r6.w
            if (r0 == 0) goto L26
            float r1 = r6.x
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 == 0) goto L3e
            r0 = 1117782016(0x42a00000, float:80.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L3e
        L26:
            r5 = 0
        L27:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            if (r0 == 0) goto L6f
            boolean r5 = r0.booleanValue()
            goto L4f
        L32:
            r6.x = r2
            goto L3e
        L35:
            float r0 = r7.getX()
            r6.x = r0
            r7.getY()
        L3e:
            boolean r5 = super.onTouchEvent(r7)     // Catch: java.lang.IllegalArgumentException -> L43
            goto L27
        L43:
            r2 = move-exception
            java.lang.String r1 = "java/lang/IllegalArgumentException"
            java.lang.String r0 = "com_ss_android_ugc_aweme_base_utils_SwipeBackHelperV2$ImSlidingPanelLayout__onTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
            goto L27
        L4f:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L66
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L66
            if (r0 == 0) goto L6e
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L66
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L66
            if (r0 == 0) goto L6e
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L66
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L66
            return r5
        L66:
            r2 = move-exception
            java.lang.String r1 = "com_ss_android_ugc_aweme_base_utils_SwipeBackHelperV2$ImSlidingPanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r1, r0, r3)
        L6e:
            return r5
        L6f:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1306510jzi.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082 A[ADDED_TO_REGION, REMOVE] */
    @Override // com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            int r1 = androidx.core.view.MotionEventCompat.getActionMasked(r10)
            r3 = r9
            if (r1 == 0) goto L5b
            r0 = 2
            if (r1 != r0) goto L82
            if (r10 != 0) goto L1b
            boolean r0 = super.onInterceptTouchEvent(r10)
        L10:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto La6
            boolean r5 = r0.booleanValue()
            goto L87
        L1b:
            float r2 = r10.getX()
            float r1 = r10.getY()
            boolean r0 = r3.w
            if (r0 != 0) goto L2c
            boolean r0 = super.onInterceptTouchEvent(r10)
            goto L10
        L2c:
            boolean r0 = r3.LJIIL()
            if (r0 != 0) goto L4a
            r5 = 0
            float r0 = r3.x
            float r0 = r2 - r0
            int r6 = java.lang.Math.round(r0)
            int r7 = java.lang.Math.round(r2)
            int r8 = java.lang.Math.round(r1)
            r4 = r3
            boolean r0 = r3.LIZ(r4, r5, r6, r7, r8)
            if (r0 != 0) goto L4e
        L4a:
            boolean r0 = r3.w
            if (r0 != 0) goto L82
        L4e:
            android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r10)
            r0 = 3
            r1.setAction(r0)
            boolean r0 = super.onInterceptTouchEvent(r1)
            goto L10
        L5b:
            if (r10 == 0) goto L63
            float r0 = r10.getX()
            r3.x = r0
        L63:
            com.ss.android.ugc.aweme.base.utils.SwipeBackHelperV2 r0 = r3.z
            com.ss.android.ugc.aweme.base.utils.SwipeBackHelperV2$OnSwipeChangeListener r0 = r0.LJ
            if (r0 == 0) goto L80
            boolean r0 = r0.onSwipePreCancelConfirm()
            if (r0 == 0) goto L80
            X.0jkH r0 = r3.y
            r1 = 1
            if (r0 == 0) goto L7a
            boolean r0 = r0.LIZ(r10)
            if (r0 == 0) goto L80
        L7a:
            r3.w = r1
            if (r1 != 0) goto L82
            r0 = 0
            goto L10
        L80:
            r1 = 0
            goto L7a
        L82:
            boolean r0 = super.onInterceptTouchEvent(r10)
            goto L10
        L87:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L99
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto La5
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L99
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto La5
            defpackage.v2.LIZIZ(r5, r10, r3)     // Catch: java.lang.Exception -> L99
            return r5
        L99:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ba.ut.swi21"
            java.lang.String r0 = "com_ss_android_ugc_aweme_base_utils_SwipeBackHelperV2$ImSlidingPanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        La5:
            return r5
        La6:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1306510jzi.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1306510jzi(SwipeBackHelperV2 swipeBackHelperV2, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = swipeBackHelperV2;
        this.w = true;
    }
}
