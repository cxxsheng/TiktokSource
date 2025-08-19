package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oUY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479390oUY extends FrameLayout {
    public InterfaceC1479430oUc a;
    public final C1479410oUa b;

    public final InterfaceC1479430oUc getDragCallback() {
        return this.a;
    }

    public final void setDragCallback(InterfaceC1479430oUc interfaceC1479430oUc) {
        this.a = interfaceC1479430oUc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1479390oUY(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new C1479410oUa(this);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.a != null) {
            C1479410oUa c1479410oUa = this.b;
            c1479410oUa.getClass();
            int action = ev.getAction();
            zOnInterceptTouchEvent = true;
            if (action != 0) {
                if (action == 2 && C1479380oUX.LIZ(C1479380oUX.LIZJ(ev), c1479410oUa.LIZJ) >= c1479410oUa.LIZ) {
                    c1479410oUa.LIZIZ = C1479380oUX.LIZJ(ev);
                    c1479410oUa.LIZLLL.requestDisallowInterceptTouchEvent(true);
                    InterfaceC1479430oUc dragCallback = c1479410oUa.LIZLLL.getDragCallback();
                    if (dragCallback != null) {
                        dragCallback.LIZ();
                    }
                    InterfaceC1479430oUc dragCallback2 = c1479410oUa.LIZLLL.getDragCallback();
                    if (dragCallback2 != null) {
                        dragCallback2.LIZJ(C1479380oUX.LJ(C1479380oUX.LIZJ(ev), c1479410oUa.LIZJ));
                    }
                }
            } else {
                c1479410oUa.LIZJ = C1479380oUX.LIZJ(ev);
            }
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.drag.DraggableContainerView", "com_bytedance_android_live_broadcast_drag_DraggableContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0oUc r0 = r6.a
            if (r0 == 0) goto L77
            X.0oUa r3 = r6.b
            r3.getClass()
            int r1 = r7.getAction()
            r2 = 1
            if (r1 == 0) goto L60
            if (r1 == r2) goto L4f
            r0 = 2
            if (r1 == r0) goto L33
            r0 = 3
            if (r1 != r0) goto L77
            X.0oUY r0 = r3.LIZLLL
            X.0oUc r0 = r0.getDragCallback()
            if (r0 == 0) goto L28
            r0.LIZIZ()
        L28:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L9b
            boolean r5 = r0.booleanValue()
            goto L7c
        L33:
            X.0oUZ r1 = X.C1479380oUX.LIZJ(r7)
            X.0oUZ r0 = r3.LIZIZ
            X.0oUZ r1 = X.C1479380oUX.LJ(r1, r0)
            X.0oUZ r0 = X.C1479380oUX.LIZJ(r7)
            r3.LIZIZ = r0
            X.0oUY r0 = r3.LIZLLL
            X.0oUc r0 = r0.getDragCallback()
            if (r0 == 0) goto L28
            r0.LIZJ(r1)
            goto L28
        L4f:
            X.0oUY r0 = r3.LIZLLL
            X.0oUc r0 = r0.getDragCallback()
            if (r0 == 0) goto L5a
            r0.LIZIZ()
        L5a:
            X.0oUY r0 = r3.LIZLLL
            r0.performClick()
            goto L28
        L60:
            X.0oUZ r0 = X.C1479380oUX.LIZJ(r7)
            r3.LIZIZ = r0
            X.0oUY r0 = r3.LIZLLL
            r0.requestDisallowInterceptTouchEvent(r2)
            X.0oUY r0 = r3.LIZLLL
            X.0oUc r0 = r0.getDragCallback()
            if (r0 == 0) goto L28
            r0.LIZ()
            goto L28
        L77:
            boolean r2 = super.onTouchEvent(r7)
            goto L28
        L7c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L8e
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L8e
            if (r0 == 0) goto L9a
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L8e
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L8e
            if (r0 == 0) goto L9a
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L8e
            return r5
        L8e:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.bro.drag.DraggableContainerView"
            java.lang.String r0 = "com_bytedance_android_live_broadcast_drag_DraggableContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L9a:
            return r5
        L9b:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1479390oUY.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
