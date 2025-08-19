package X;

import com.bytedance.android.livesdkapi.eventbus.LiveRealStartEvent;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1419420mvp implements InterfaceC1417500msj {
    public final int LIZ;
    public final C1419480mvv LIZIZ;
    public final InterfaceC1419440mvr LIZJ;

    @Override // X.InterfaceC1417500msj
    public final void LIZ() {
    }

    @Override // X.InterfaceC1417500msj
    public final void onCancel() {
        this.LIZJ.onResult(this.LIZ);
    }

    @Override // X.InterfaceC1417500msj
    public final void LIZIZ(LiveRealStartEvent liveRealStartEvent) {
        if (liveRealStartEvent == null) {
            this.LIZJ.onResult(this.LIZ);
            return;
        }
        if (!liveRealStartEvent.LIZIZ() && !liveRealStartEvent.LIZ()) {
            int i = liveRealStartEvent.LIZ;
            if (i == 0) {
                if (liveRealStartEvent.LIZIZ == 1) {
                    this.LIZJ.onResult(-20054);
                    return;
                }
            } else if (i == 3 && liveRealStartEvent.LIZIZ == 0) {
                this.LIZJ.onResult(this.LIZ);
                return;
            }
            this.LIZJ.onResult(this.LIZ);
            return;
        }
        this.LIZJ.onResult(0);
    }

    @Override // X.InterfaceC1417500msj
    public final void LIZJ(HashMap<String, String> map) {
        if (Intrinsics.areEqual(map.get("current_type"), "2")) {
            HashMap<String, String> map2 = this.LIZIZ.LJI;
            if (map2 == null || map2.isEmpty() || Intrinsics.areEqual(map2.get("live_agreement"), "0")) {
                C1419480mvv c1419480mvv = this.LIZIZ;
                c1419480mvv.getClass();
                c1419480mvv.LJI = map;
            }
            this.LIZJ.onResult(0);
            return;
        }
        C1419480mvv c1419480mvv2 = this.LIZIZ;
        c1419480mvv2.getClass();
        c1419480mvv2.LJI = map;
        this.LIZJ.onResult(this.LIZ);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r2 < 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        r1 = r3.get(r2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "get(...)");
        r6 = r1.intValue();
     */
    @Override // X.InterfaceC1417500msj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C1417240msJ r8) {
        /*
            r7 = this;
            boolean r1 = r8.LIZ()
            r6 = 0
            r0 = 1
            if (r1 != r0) goto L19
            X.0mvv r0 = r7.LIZIZ
            java.util.HashMap<java.lang.String, java.lang.String> r2 = r0.LJI
            java.lang.String r1 = "live_agreement"
            java.lang.String r0 = "1"
            r2.put(r1, r0)
            X.0mvr r0 = r7.LIZJ
            r0.onResult(r6)
        L18:
            return
        L19:
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IHostApp> r0 = com.bytedance.android.livehostapi.foundation.IHostApp.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livehostapi.foundation.IHostApp r0 = (com.bytedance.android.livehostapi.foundation.IHostApp) r0
            android.app.Activity r0 = r0.getTopActivity()
            if (r0 == 0) goto L2f
            int r5 = r0.hashCode()
        L2b:
            X.0mw1 r4 = X.C1419540mw1.a
            monitor-enter(r4)
            goto L31
        L2f:
            r5 = 0
            goto L2b
        L31:
            java.util.LinkedList<java.lang.Integer> r3 = X.C1419540mw1.b     // Catch: java.lang.Throwable -> L73
            int r0 = r3.size()     // Catch: java.lang.Throwable -> L73
            int r0 = r0 + (-1)
            if (r0 < 0) goto L64
        L3b:
            int r2 = r0 + (-1)
            java.lang.Object r1 = r3.get(r0)     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L73
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L73
            int r0 = r1.intValue()     // Catch: java.lang.Throwable -> L73
            if (r0 != r5) goto L4f
            goto L53
        L4f:
            if (r2 < 0) goto L64
            r0 = r2
            goto L3b
        L53:
            if (r2 < 0) goto L64
            java.lang.Object r1 = r3.get(r2)     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L73
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L73
            int r6 = r1.intValue()     // Catch: java.lang.Throwable -> L73
        L64:
            monitor-exit(r4)
            X.0mvv r0 = r7.LIZIZ
            int r0 = r0.LJFF
            if (r6 != r0) goto L18
            X.0mvr r1 = r7.LIZJ
            int r0 = r7.LIZ
            r1.onResult(r0)
            return
        L73:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1419420mvp.LIZLLL(X.0msJ):void");
    }

    public C1419420mvp(int i, C1419480mvv dataContext, InterfaceC1419440mvr callback) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = i;
        this.LIZIZ = dataContext;
        this.LIZJ = callback;
    }
}
