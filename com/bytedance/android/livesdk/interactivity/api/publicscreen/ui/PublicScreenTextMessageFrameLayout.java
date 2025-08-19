package com.bytedance.android.livesdk.interactivity.api.publicscreen.ui;

import X.C0XNL;
import X.InterfaceC834780Wi9;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PublicScreenTextMessageFrameLayout extends FrameLayout implements InterfaceC834780Wi9 {
    public InterfaceC834780Wi9 a;
    public InterfaceC834780Wi9 b;

    public final InterfaceC834780Wi9 getPublicScreenTouchInterceptor() {
        return this.a;
    }

    public final InterfaceC834780Wi9 getPublicScreenTouchInterceptorCache() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @Override // X.InterfaceC834780Wi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJJLI() {
        /*
            r2 = this;
            com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PUBLIC_SCREEN_INTERCEPTOR_VIEW r0 = com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PUBLIC_SCREEN_INTERCEPTOR_VIEW.INSTANCE
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            if (r0 == 0) goto L2a
            X.0Wi9 r0 = r2.a
            if (r0 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.LJIJJLI()
            if (r0 != 0) goto L29
        L1c:
            X.0Wi9 r0 = r2.b
            if (r0 == 0) goto L38
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.LJIJJLI()
            if (r0 == 0) goto L38
        L29:
            return r1
        L2a:
            X.0Wi9 r0 = r2.a
            if (r0 == 0) goto L38
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.LJIJJLI()
            if (r0 == 0) goto L38
            return r1
        L38:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.api.publicscreen.ui.PublicScreenTextMessageFrameLayout.LJIJJLI():boolean");
    }

    public final void setPublicScreenTouchInterceptor(InterfaceC834780Wi9 interfaceC834780Wi9) {
        this.a = interfaceC834780Wi9;
    }

    public final void setPublicScreenTouchInterceptorCache(InterfaceC834780Wi9 interfaceC834780Wi9) {
        this.b = interfaceC834780Wi9;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // X.InterfaceC834780Wi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(android.view.MotionEvent r3) {
        /*
            r2 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PUBLIC_SCREEN_INTERCEPTOR_VIEW r0 = com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PUBLIC_SCREEN_INTERCEPTOR_VIEW.INSTANCE
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            if (r0 == 0) goto L2f
            X.0Wi9 r0 = r2.a
            if (r0 == 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.LIZIZ(r3)
            if (r0 != 0) goto L2e
        L21:
            X.0Wi9 r0 = r2.b
            if (r0 == 0) goto L3d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.LIZIZ(r3)
            if (r0 == 0) goto L3d
        L2e:
            return r1
        L2f:
            X.0Wi9 r0 = r2.a
            if (r0 == 0) goto L3d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.LIZIZ(r3)
            if (r0 == 0) goto L3d
            return r1
        L3d:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.api.publicscreen.ui.PublicScreenTextMessageFrameLayout.LIZIZ(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC834780Wi9 interfaceC834780Wi9 = this.a;
        boolean zDispatchTouchEvent = false;
        if (interfaceC834780Wi9 != null) {
            Intrinsics.checkNotNull(interfaceC834780Wi9);
            if (interfaceC834780Wi9.LIZIZ(ev)) {
                return false;
            }
        }
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(ev);
            return zDispatchTouchEvent;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.pub.ui.pub34", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, "PublicScreenTextMessageFrameLayout");
            return zDispatchTouchEvent;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.pub.ui.pub34", "com_bytedance_android_livesdk_interactivity_api_publicscreen_ui_PublicScreenTextMessageFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublicScreenTextMessageFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
