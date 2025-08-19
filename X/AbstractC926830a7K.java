package X;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a7K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC926830a7K extends FrameLayout {
    public boolean a;
    public InterfaceC926890a7Q b;
    public boolean c;

    public InterfaceC282640Avj getCurrentFragment() {
        return null;
    }

    public final void setTouchEventInterceptor(InterfaceC926890a7Q interfaceC926890a7Q) {
        this.b = interfaceC926890a7Q;
    }

    public final void setTouchInterceptorDisable(boolean z) {
        this.c = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.c
            if (r0 != 0) goto L1a
            X.0a7Q r0 = r6.b
            r1 = 1
            if (r0 == 0) goto L1a
            boolean r0 = r0.onInterceptTouchEvent(r7)
            if (r0 != r1) goto L1a
        Lf:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto L3e
            boolean r5 = r0.booleanValue()
            goto L1f
        L1a:
            boolean r1 = super.onInterceptTouchEvent(r7)
            goto Lf
        L1f:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L31
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L31
            if (r0 == 0) goto L3d
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L31
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L31
            if (r0 == 0) goto L3d
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L31
            return r5
        L31:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.l.mul.AbsLiveRoomWrapperView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_live_multitab_AbsLiveRoomWrapperView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L3d:
            return r5
        L3e:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC926830a7K.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.c
            if (r0 != 0) goto L1a
            X.0a7Q r0 = r6.b
            r1 = 1
            if (r0 == 0) goto L1a
            boolean r0 = r0.onTouchEvent(r7)
            if (r0 != r1) goto L1a
        Lf:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto L3e
            boolean r5 = r0.booleanValue()
            goto L1f
        L1a:
            boolean r1 = super.onTouchEvent(r7)
            goto Lf
        L1f:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L31
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L31
            if (r0 == 0) goto L3d
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L31
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L31
            if (r0 == 0) goto L3d
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L31
            return r5
        L31:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.l.mul.AbsLiveRoomWrapperView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_live_multitab_AbsLiveRoomWrapperView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L3d:
            return r5
        L3e:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC926830a7K.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC926830a7K(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
