package com.bytedance.android.live.profit.scoreboard;

import X.C0XNL;
import X.C1478970oTs;
import X.C21210417sh;
import X.C21210517si;
import X.C21211417sr;
import X.InterfaceC21211817sv;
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
public final class ScoreboardBannerView extends FrameLayout {
    public InterfaceC21211817sv a;
    public final C21211417sr b;

    public final InterfaceC21211817sv getDragCallback() {
        return this.a;
    }

    public final void setDragCallback(InterfaceC21211817sv interfaceC21211817sv) {
        this.a = interfaceC21211817sv;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.17sr r4 = r6.b
            r4.getClass()
            int r1 = r7.getAction()
            r3 = 1
            if (r1 == 0) goto L5b
            r0 = 2
            if (r1 != r0) goto L61
            X.0oTs r1 = X.C21210517si.LIZJ(r7)
            X.0oTs r0 = r4.LIZJ
            float r1 = X.C21210417sh.LIZ(r1, r0)
            int r0 = r4.LIZ
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L61
            X.0oTs r0 = X.C21210517si.LIZJ(r7)
            r4.LIZIZ = r0
            com.bytedance.android.live.profit.scoreboard.ScoreboardBannerView r0 = r4.LIZLLL
            r0.requestDisallowInterceptTouchEvent(r3)
            com.bytedance.android.live.profit.scoreboard.ScoreboardBannerView r0 = r4.LIZLLL
            X.17sv r0 = r0.getDragCallback()
            if (r0 == 0) goto L3b
            r0.LIZ()
        L3b:
            com.bytedance.android.live.profit.scoreboard.ScoreboardBannerView r0 = r4.LIZLLL
            X.17sv r2 = r0.getDragCallback()
            if (r2 == 0) goto L50
            X.0oTs r1 = X.C21210517si.LIZJ(r7)
            X.0oTs r0 = r4.LIZJ
            X.0oTs r0 = X.C21210417sh.LIZIZ(r1, r0)
            r2.LIZJ(r0)
        L50:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L85
            boolean r5 = r0.booleanValue()
            goto L66
        L5b:
            X.0oTs r0 = X.C21210517si.LIZJ(r7)
            r4.LIZJ = r0
        L61:
            boolean r3 = super.onInterceptTouchEvent(r7)
            goto L50
        L66:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L78
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L84
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L78
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L84
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L78
            return r5
        L78:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.pro9.sco3.ScoreboardBannerView"
            java.lang.String r0 = "com_bytedance_android_live_profit_scoreboard_ScoreboardBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L84:
            return r5
        L85:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.scoreboard.ScoreboardBannerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C21211417sr c21211417sr = this.b;
        c21211417sr.getClass();
        int action = event.getAction();
        boolean zOnTouchEvent = true;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        zOnTouchEvent = super.onTouchEvent(event);
                    } else {
                        InterfaceC21211817sv dragCallback = c21211417sr.LIZLLL.getDragCallback();
                        if (dragCallback != null) {
                            dragCallback.LIZIZ();
                        }
                    }
                } else {
                    C1478970oTs c1478970oTsLIZIZ = C21210417sh.LIZIZ(C21210517si.LIZJ(event), c21211417sr.LIZIZ);
                    c21211417sr.LIZIZ = C21210517si.LIZJ(event);
                    InterfaceC21211817sv dragCallback2 = c21211417sr.LIZLLL.getDragCallback();
                    if (dragCallback2 != null) {
                        dragCallback2.LIZJ(c1478970oTsLIZIZ);
                    }
                }
            } else {
                InterfaceC21211817sv dragCallback3 = c21211417sr.LIZLLL.getDragCallback();
                if (dragCallback3 != null) {
                    dragCallback3.LIZIZ();
                }
                c21211417sr.LIZLLL.performClick();
            }
        } else {
            c21211417sr.LIZIZ = C21210517si.LIZJ(event);
            c21211417sr.LIZLLL.requestDisallowInterceptTouchEvent(true);
            InterfaceC21211817sv dragCallback4 = c21211417sr.LIZLLL.getDragCallback();
            if (dragCallback4 != null) {
                dragCallback4.LIZ();
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.sco3.ScoreboardBannerView", "com_bytedance_android_live_profit_scoreboard_ScoreboardBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScoreboardBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new C21211417sr(this);
    }
}
