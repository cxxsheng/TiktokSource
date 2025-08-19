package X;

import android.location.GpsStatus;

/* renamed from: X.19z7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21759819z7 implements GpsStatus.Listener {
    public CountDownTimerC21760419zD LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final boolean LIZLLL;
    public final /* synthetic */ C21760619zF LJ;

    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.19zD, android.os.CountDownTimer, java.lang.Object] */
    @Override // android.location.GpsStatus.Listener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onGpsStatusChanged(int r13) {
        /*
            r12 = this;
            X.19zF r0 = r12.LJ
            android.location.LocationManager r8 = r0.LIZJ
            if (r8 != 0) goto L7
            return
        L7:
            r4 = 1
            if (r13 == r4) goto Lae
            r0 = 2
            if (r13 == r0) goto La8
            r0 = 3
            if (r13 == r0) goto La2
            r0 = 4
            if (r13 != r0) goto Ld9
            r1 = 100040(0x186c8, float:1.40186E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8)
            r2 = 0
            r3 = 0
            if (r0 != 0) goto L7f
            java.lang.Object[] r9 = new java.lang.Object[r4]
            r9[r2] = r3
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8, r9)
            if (r0 != 0) goto L7f
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/location/GpsStatus;)Landroid/location/GpsStatus;"
            r11.<init>(r2, r0)
            r0 = 1357440095(0x50e8e45f, float:3.12582451E10)
            r11.setHashTokenValue(r0)
            r11.psm = r2
            r5 = 100040(0x186c8, float:1.40186E-40)
            java.lang.String r6 = "android/location/LocationManager"
            java.lang.String r7 = "getGpsStatus"
            java.lang.String r10 = "android.location.GpsStatus"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r1.getReturnValue()
            android.location.GpsStatus r0 = (android.location.GpsStatus) r0
        L55:
            int r5 = r0.getMaxSatellites()
            java.lang.Iterable r0 = r0.getSatellites()
            java.util.Iterator r4 = r0.iterator()
            r3 = 0
        L62:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L84
            if (r2 >= r5) goto L84
            java.lang.Object r0 = r4.next()
            android.location.GpsSatellite r0 = (android.location.GpsSatellite) r0
            float r1 = r0.getSnr()
            r0 = 1103626240(0x41c80000, float:25.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L7c
            int r3 = r3 + 1
        L7c:
            int r2 = r2 + 1
            goto L62
        L7f:
            android.location.GpsStatus r0 = r8.getGpsStatus(r3)
            goto L55
        L84:
            int r0 = r12.LIZIZ
            int r0 = java.lang.Math.max(r2, r0)
            r12.LIZIZ = r0
            r12.LIZJ = r3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ByteLocationManagerImpl: LocationGpsStatusListener onLocationChanged() and receive GPS_EVENT_SATELLITE_STATUS, satellite count:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.bdlocation.log.Logger.i(r0)
            return
        La2:
            java.lang.String r0 = "ByteLocationManagerImpl: LocationGpsStatusListener onLocationChanged() and receive GPS_EVENT_FIRST_FIX"
            com.bytedance.bdlocation.log.Logger.i(r0)
            return
        La8:
            java.lang.String r0 = "ByteLocationManagerImpl: LocationGpsStatusListener onLocationChanged() and receive GPS_EVENT_STOPPED"
            com.bytedance.bdlocation.log.Logger.i(r0)
            return
        Lae:
            java.lang.String r0 = "ByteLocationManagerImpl: LocationGpsStatusListener onLocationChanged() and receive GPS_EVENT_STARTED"
            com.bytedance.bdlocation.log.Logger.i(r0)
            boolean r0 = r12.LIZLLL
            if (r0 == 0) goto Ld9
            X.19zF r0 = r12.LJ
            com.bytedance.api.location.ByteLocationClientOption r0 = r0.LJ
            if (r0 == 0) goto Ld6
            X.19zF r0 = r12.LJ
            com.bytedance.api.location.ByteLocationClientOption r0 = r0.LJ
            long r1 = r0.LJFF
        Lc3:
            java.lang.String r0 = "ByteLocationManagerImpl: LocationGpsStatusListener startCountDownTimer() is executed."
            com.bytedance.bdlocation.log.Logger.i(r0)
            X.19zD r0 = new X.19zD
            r0.<init>(r1)
            r12.LIZ = r0
            com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.captureAndSet(r0)
            r0.start()
            return
        Ld6:
            r1 = 30000(0x7530, double:1.4822E-319)
            goto Lc3
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21759819z7.onGpsStatusChanged(int):void");
    }

    public C21759819z7(C21760619zF c21760619zF, boolean z) {
        this.LJ = c21760619zF;
        this.LIZLLL = z;
    }
}
