package X;

import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.util.ViewExtKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XB4, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XB4 {
    public final C0XB8 LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public int LJII;
    public final TransmitHandler LJIIIIZZ;
    public final C0XB5 LJIIIZ;
    public final C0XB6 LJIIJ;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r8 = this;
            boolean r0 = r8.LIZIZ
            r5 = 0
            if (r0 == 0) goto L1f
            boolean r0 = r8.LIZJ
            if (r0 == 0) goto L1f
            boolean r0 = r8.LIZLLL
            if (r0 == 0) goto L1f
            boolean r0 = r8.LJ
            if (r0 == 0) goto L1f
            boolean r0 = r8.LJFF
            if (r0 == 0) goto L1f
            boolean r0 = r8.LJI
            if (r0 == 0) goto L1f
            r4 = 0
        L1a:
            int r1 = r8.LJII
            if (r1 != r4) goto L21
            return
        L1f:
            r4 = 4
            goto L1a
        L21:
            X.0XB8 r0 = r8.LIZ
            int r0 = r0.getVisibility()
            if (r1 != r0) goto L41
            X.0XB8 r0 = r8.LIZ
            float r1 = r0.getTranslationX()
            if (r4 != 0) goto L77
            r0 = 0
        L32:
            float r1 = r1 - r0
            float r0 = java.lang.Math.abs(r1)
            double r6 = (double) r0
            r1 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 >= 0) goto L60
        L41:
            X.0XB8 r1 = r8.LIZ
            int r0 = r8.LJII
            r1.setVisibility(r0)
            X.0XB8 r1 = r8.LIZ
            int r0 = r8.LJII
            if (r0 != 0) goto L73
            r0 = 0
        L4f:
            r1.setTranslationX(r0)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r8.LJIIIIZZ
            X.0XB5 r0 = r8.LJIIIZ
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r8.LJIIIIZZ
            X.0XB6 r0 = r8.LJIIJ
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
        L60:
            r8.LJII = r4
            r2 = 50
            if (r4 != 0) goto L7b
            X.0XB8 r0 = r8.LIZ
            r0.setVisibility(r5)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r8.LJIIIIZZ
            X.0XB5 r0 = r8.LJIIIZ
            r1.postDelayed(r0, r2)
            return
        L73:
            r0 = 1287568416(0x4cbebc20, float:1.0E8)
            goto L4f
        L77:
            r0 = 1287568416(0x4cbebc20, float:1.0E8)
            goto L32
        L7b:
            X.0XB8 r1 = r8.LIZ
            r0 = 1287568416(0x4cbebc20, float:1.0E8)
            r1.setTranslationX(r0)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r8.LJIIIIZZ
            X.0XB6 r0 = r8.LJIIJ
            r1.postDelayed(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0XB4.LIZ():void");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0XB5] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0XB6] */
    public C0XB4(C0XB8 surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        this.LIZ = surfaceView;
        this.LIZIZ = true;
        this.LIZJ = true;
        this.LJ = true;
        this.LJFF = true;
        this.LJI = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DanmakuSurfaceViewVisibilityManager_<init>_handler");
        this.LJIIIIZZ = transmitHandler;
        this.LJIIIZ = new Runnable() { // from class: X.0XB5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.setTranslationX(0.0f);
            }
        };
        this.LJIIJ = new Runnable() { // from class: X.0XB6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0XB4 c0xb4 = this.a;
                c0xb4.LIZ.setVisibility(c0xb4.LJII);
            }
        };
        ViewExtKt.getContainerVisible(surfaceView);
    }
}
