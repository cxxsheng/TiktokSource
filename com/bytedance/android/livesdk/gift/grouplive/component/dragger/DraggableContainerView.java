package com.bytedance.android.livesdk.gift.grouplive.component.dragger;

import X.C0XNL;
import X.C21210417sh;
import X.C21210517si;
import X.C21211517ss;
import X.InterfaceC21211917sw;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DraggableContainerView extends FrameLayout {
    public InterfaceC21211917sw a;
    public final C21211517ss b;

    public final InterfaceC21211917sw getDragCallback() {
        return this.a;
    }

    public final void setDragCallback(InterfaceC21211917sw interfaceC21211917sw) {
        this.a = interfaceC21211917sw;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.a != null) {
            C21211517ss c21211517ss = this.b;
            c21211517ss.getClass();
            int action = ev.getAction();
            zOnInterceptTouchEvent = true;
            if (action != 0) {
                if (action == 2 && C21210417sh.LIZ(C21210517si.LIZJ(ev), c21211517ss.LIZJ) >= c21211517ss.LIZ) {
                    c21211517ss.LIZIZ = C21210517si.LIZJ(ev);
                    c21211517ss.LIZLLL.requestDisallowInterceptTouchEvent(true);
                    InterfaceC21211917sw dragCallback = c21211517ss.LIZLLL.getDragCallback();
                    if (dragCallback != null) {
                        dragCallback.LIZ();
                    }
                    InterfaceC21211917sw dragCallback2 = c21211517ss.LIZLLL.getDragCallback();
                    if (dragCallback2 != null) {
                        dragCallback2.LIZJ(C21210417sh.LIZIZ(C21210517si.LIZJ(ev), c21211517ss.LIZJ));
                    }
                }
            } else {
                c21211517ss.LIZJ = C21210517si.LIZJ(ev);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.gro6.com3.dragger.DraggableContainerView", "com_bytedance_android_livesdk_gift_grouplive_component_dragger_DraggableContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
            X.17sw r0 = r6.a
            if (r0 == 0) goto L77
            X.17ss r3 = r6.b
            r3.getClass()
            int r1 = r7.getAction()
            r2 = 1
            if (r1 == 0) goto L60
            if (r1 == r2) goto L4f
            r0 = 2
            if (r1 == r0) goto L33
            r0 = 3
            if (r1 != r0) goto L77
            com.bytedance.android.livesdk.gift.grouplive.component.dragger.DraggableContainerView r0 = r3.LIZLLL
            X.17sw r0 = r0.getDragCallback()
            if (r0 == 0) goto L28
            r0.LIZIZ()
        L28:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L9b
            boolean r5 = r0.booleanValue()
            goto L7c
        L33:
            X.0oTs r1 = X.C21210517si.LIZJ(r7)
            X.0oTs r0 = r3.LIZIZ
            X.0oTs r1 = X.C21210417sh.LIZIZ(r1, r0)
            X.0oTs r0 = X.C21210517si.LIZJ(r7)
            r3.LIZIZ = r0
            com.bytedance.android.livesdk.gift.grouplive.component.dragger.DraggableContainerView r0 = r3.LIZLLL
            X.17sw r0 = r0.getDragCallback()
            if (r0 == 0) goto L28
            r0.LIZJ(r1)
            goto L28
        L4f:
            com.bytedance.android.livesdk.gift.grouplive.component.dragger.DraggableContainerView r0 = r3.LIZLLL
            X.17sw r0 = r0.getDragCallback()
            if (r0 == 0) goto L5a
            r0.LIZIZ()
        L5a:
            com.bytedance.android.livesdk.gift.grouplive.component.dragger.DraggableContainerView r0 = r3.LIZLLL
            r0.performClick()
            goto L28
        L60:
            X.0oTs r0 = X.C21210517si.LIZJ(r7)
            r3.LIZIZ = r0
            com.bytedance.android.livesdk.gift.grouplive.component.dragger.DraggableContainerView r0 = r3.LIZLLL
            r0.requestDisallowInterceptTouchEvent(r2)
            com.bytedance.android.livesdk.gift.grouplive.component.dragger.DraggableContainerView r0 = r3.LIZLLL
            X.17sw r0 = r0.getDragCallback()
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
            java.lang.String r1 = "c.b.a.li.gi.gro6.com3.dragger.DraggableContainerView"
            java.lang.String r0 = "com_bytedance_android_livesdk_gift_grouplive_component_dragger_DraggableContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L9a:
            return r5
        L9b:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.grouplive.component.dragger.DraggableContainerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new C21211517ss(this);
    }
}
