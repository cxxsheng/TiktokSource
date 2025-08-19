package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08K3, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08K3 extends FrameLayout {
    public final Lazy a;
    public final Lazy b;

    private final LandscapeActivityVM getActivityVM() {
        return (LandscapeActivityVM) this.a.getValue();
    }

    private final C2302608tR getPhysicalAttributesVM() {
        return (C2302608tR) this.b.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (super.dispatchTouchEvent(ev)) {
            C2302608tR physicalAttributesVM = getPhysicalAttributesVM();
            if (physicalAttributesVM != null) {
                physicalAttributesVM.d = true;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08K3(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 450));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 451));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.v.HandleChildContainer", "com_ss_android_ugc_aweme_longervideo_landscape_view_HandleChildContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L59
            int r0 = r7.getActionMasked()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r3 = 0
            r2 = 1
            if (r1 == 0) goto L59
            int r0 = r1.intValue()
            if (r0 != r2) goto L40
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r6.getActivityVM()
            if (r0 == 0) goto L35
            boolean r0 = r0.Bl1()
            if (r0 != r2) goto L35
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r1 = r6.getActivityVM()
            if (r1 == 0) goto L2a
            r0 = -2
            r1.ql1(r0)
        L2a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L7d
            boolean r5 = r0.booleanValue()
            goto L5e
        L35:
            X.08tR r0 = r6.getPhysicalAttributesVM()
            if (r0 == 0) goto L59
            boolean r0 = r0.c
            if (r0 != r2) goto L59
            goto L2a
        L40:
            int r1 = r1.intValue()
            r0 = 3
            if (r1 != r0) goto L59
            X.08tR r0 = r6.getPhysicalAttributesVM()
            if (r0 == 0) goto L59
            boolean r0 = r0.d
            if (r0 != r2) goto L59
            X.08tR r0 = r6.getPhysicalAttributesVM()
            if (r0 == 0) goto L59
            r0.d = r3
        L59:
            boolean r2 = super.onInterceptTouchEvent(r7)
            goto L2a
        L5e:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L70
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L7c
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L70
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L7c
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L70
            return r5
        L70:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.lon.lan.v.HandleChildContainer"
            java.lang.String r0 = "com_ss_android_ugc_aweme_longervideo_landscape_view_HandleChildContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L7c:
            return r5
        L7d:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C08K3.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }
}
