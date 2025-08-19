package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0rc6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1599390rc6 {
    public final boolean LIZ;
    public final InterfaceC1583400rCJ LIZIZ;
    public final InterfaceC1599400rc7 LIZJ;
    public boolean LIZLLL;

    public final void LIZ() {
        InterfaceC1583400rCJ interfaceC1583400rCJ;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        if (this.LIZ && this.LIZLLL && (interfaceC1583400rCJ = this.LIZIZ) != null && (liveStream = interfaceC1583400rCJ.getLiveStream()) != null && (value = liveStream.getValue()) != null) {
            int iLJI = value.LJI(false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" close contour algorithm, res:");
            sb.append(iLJI);
            ALogger.i("CARNIVAL_MESSAGE", StringBuilderCache.release(sb));
            this.LIZLLL = false;
            C914650Zng.LIZJ(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0rc9] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r6 = this;
            X.0rc7 r0 = r6.LIZJ
            r5 = 1
            if (r0 == 0) goto L70
            boolean r0 = r0.k30()
            if (r0 != 0) goto L70
            boolean r0 = X.C1599360rc3.LIZJ()
            if (r0 == 0) goto L70
            X.0rCJ r0 = r6.LIZIZ
            r4 = 0
            if (r0 == 0) goto L74
            X.06ep r0 = r0.getLiveStream()
            if (r0 == 0) goto L74
            java.lang.Object r3 = r0.getValue()
            X.0OtK r3 = (X.InterfaceC637870OtK) r3
            if (r3 == 0) goto L75
            r3.LJ()
            int r0 = r3.LJI(r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L2f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " open contour algorithm，res = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CARNIVAL_MESSAGE"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            X.0ra2 r0 = com.bytedance.android.livesdk.interactivity.api.monitor.DanmakuMonitor.LIZ
            if (r2 == 0) goto L71
            int r0 = r2.intValue()
            if (r0 != 0) goto L71
            java.lang.String r0 = "success"
        L50:
            com.bytedance.android.livesdk.interactivity.api.monitor.DanmakuMonitor.LIZIZ(r0, r4)
            if (r2 == 0) goto L77
            int r0 = r2.intValue()
            if (r0 != 0) goto L77
            r6.LIZLLL = r5
            X.C914650Zng.LIZJ(r5)
            X.05vl r1 = new X.05vl
            r1.<init>()
            r3.LJIIIZ()
            X.0rc9 r0 = new X.0rc9
            r0.<init>()
            r3.LJIIJJI(r0)
        L70:
            return
        L71:
            java.lang.String r0 = "fail"
            goto L50
        L74:
            r3 = r4
        L75:
            r2 = r4
            goto L2f
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1599390rc6.LIZIZ():void");
    }

    public C1599390rc6(boolean z, InterfaceC1583400rCJ interfaceC1583400rCJ, InterfaceC1599400rc7 interfaceC1599400rc7) {
        this.LIZ = z;
        this.LIZIZ = interfaceC1583400rCJ;
        this.LIZJ = interfaceC1599400rc7;
    }
}
