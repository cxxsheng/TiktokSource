package X;

import android.media.projection.MediaProjection;
import android.os.Handler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.avframework.utils.ThreadUtils;

/* renamed from: X.0Ocu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC627690Ocu implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C627660Ocr a;
    public final /* synthetic */ int b;

    public RunnableC627690Ocu(C627660Ocr c627660Ocr, int i) {
        this.a = c627660Ocr;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final Handler handler;
        C627660Ocr c627660Ocr;
        final RunnableC627640Ocp runnableC627640Ocp;
        final Handler handler2;
        int i = this.b;
        if (i != 1) {
            if ((i != 2 && i != 3) || (runnableC627640Ocp = (c627660Ocr = this.a).G) == null || (handler2 = c627660Ocr.C) == null) {
                return;
            }
            ThreadUtils.invokeAtFrontUninterruptibly(handler2, new Runnable() { // from class: X.0Ocz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    QmiHandler.removeCallbacks2(handler2, runnableC627640Ocp);
                }
            });
            return;
        }
        final C627660Ocr c627660Ocr2 = this.a;
        synchronized (c627660Ocr2) {
            c627660Ocr2.h = true;
            SurfaceTextureHelper surfaceTextureHelper = c627660Ocr2.f;
            if (surfaceTextureHelper != null && (handler = surfaceTextureHelper.getHandler()) != null) {
                ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: X.0Ocs
                    public CallbackRunnable _d_p;

                    public static void LIZ(MediaProjection mediaProjection) {
                        if (HeliosOptimize.shouldSkip(102102, mediaProjection)) {
                            mediaProjection.stop();
                            return;
                        }
                        Object[] objArr = new Object[0];
                        if (HeliosOptimize.shouldSkip(102102, mediaProjection, objArr)) {
                            mediaProjection.stop();
                            return;
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                        extraInfo.setHashTokenValue(-1628151725);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(102102, "android/media/projection/MediaProjection", "stop", mediaProjection, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                        mediaProjection.stop();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r13 = this;
                            java.lang.String r2 = "ScreenCaptureNode"
                            java.lang.String r1 = "MediaProjection stop "
                            X.0Ocr r0 = r2
                            X.0Ocx r3 = r0.k
                            if (r3 == 0) goto Lf
                            android.os.Handler r0 = r1
                            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r0, r3)
                        Lf:
                            X.0Ocr r0 = r2
                            com.ss.avframework.buffer.SurfaceTextureHelper r0 = r0.f
                            if (r0 == 0) goto L18
                            r0.stopListening()
                        L18:
                            X.0Ocr r0 = r2
                            android.hardware.display.VirtualDisplay r9 = r0.e
                            r3 = 0
                            r4 = 0
                            if (r9 == 0) goto L61
                            r5 = 102103(0x18ed7, float:1.43077E-40)
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9)
                            if (r0 != 0) goto L6f
                            java.lang.Object[] r10 = new java.lang.Object[r3]
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9, r10)
                            if (r0 != 0) goto L6f
                            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
                            r5.<init>()
                            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
                            java.lang.String r0 = "()V"
                            r12.<init>(r3, r0)
                            r0 = -1628151725(0xffffffff9ef46053, float:-2.5874344E-20)
                            r12.setHashTokenValue(r0)
                            r12.psm = r3
                            r6 = 102103(0x18ed7, float:1.43077E-40)
                            java.lang.String r7 = "android/hardware/display/VirtualDisplay"
                            java.lang.String r8 = "release"
                            java.lang.String r11 = "void"
                            com.bytedance.helios.statichook.api.Result r0 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
                            boolean r0 = r0.isIntercept()
                            if (r0 == 0) goto L6f
                        L58:
                            java.util.concurrent.atomic.AtomicInteger r0 = X.C627660Ocr.K
                            r0.incrementAndGet()
                            X.0Ocr r0 = r2
                            r0.e = r4
                        L61:
                            X.0Ocr r0 = r2
                            r0.p = r4
                            android.media.projection.MediaProjection r5 = r0.g
                            if (r5 == 0) goto Lb0
                            X.0Oct r0 = r0.b
                            r5.unregisterCallback(r0)
                            goto L73
                        L6f:
                            r9.release()
                            goto L58
                        L73:
                            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L86
                            r0.<init>(r1)     // Catch: java.lang.Exception -> L86
                            r0.append(r5)     // Catch: java.lang.Exception -> L86
                            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L86
                            com.ss.avframework.utils.AVLog.ioi(r2, r0)     // Catch: java.lang.Exception -> L86
                            LIZ(r5)     // Catch: java.lang.Exception -> L86
                            goto La7
                        L86:
                            r7 = move-exception
                            java.lang.String r6 = "c.b.ieslivestreamsdk.nodes.scr1.ScreenCaptureNode$stopCapture$$inlined$let$lambda$1"
                            java.lang.String r5 = "ru"
                            java.lang.String r1 = "java/lang/Exception"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r5, r1, r0)
                            java.lang.StringBuilder r1 = new java.lang.StringBuilder
                            java.lang.String r0 = "MediaProjection stop exception: "
                            r1.<init>(r0)
                            java.lang.String r0 = r7.getMessage()
                            r1.append(r0)
                            java.lang.String r0 = r1.toString()
                            com.ss.avframework.utils.AVLog.ioe(r2, r0)
                        La7:
                            X.0Ocr r2 = r2
                            r2.g = r4
                            r1 = 6
                            r0 = 3
                            r2.LJIIIIZZ(r1, r0, r3)
                        Lb0:
                            X.0Ocr r0 = r2
                            r0.j = r3
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC627670Ocs.run():void");
                    }
                });
            }
        }
    }
}
