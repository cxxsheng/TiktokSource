package X;

import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEConfigCenter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.0vzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1767720vzb implements InterfaceC1768760w1H {
    public final /* synthetic */ TECameraServer LIZ;

    public C1767720vzb(TECameraServer tECameraServer) {
        this.LIZ = tECameraServer;
    }

    @Override // X.InterfaceC1768760w1H
    public final void LIZJ(String str, Object obj) {
        C1766350vxO.LIZLLL("TECameraServer", "stopCapture success!");
        LJI(4, 0, str, obj);
    }

    @Override // X.InterfaceC1768760w1H
    public final void LJ(int i, String str) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTorchSuccess ");
        sb.append(str);
        if (i == 0) {
            str2 = " close";
        } else {
            str2 = " open";
        }
        sb.append(str2);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1768760w1H
    public final void LJFF(int i, String str) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTorchError ");
        sb.append(str);
        if (i == 0) {
            str2 = " close";
        } else {
            str2 = " open";
        }
        sb.append(str2);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1768760w1H
    public final void LIZIZ(String str, Object obj) {
        C1766350vxO.LIZLLL("TECameraServer", "startCapture success!");
        TECameraServer tECameraServer = this.LIZ;
        tECameraServer.mStartPreviewError = false;
        if (tECameraServer.mCameraSettings != null && tECameraServer.mCameraInstance != null) {
            TECameraServer tECameraServer2 = this.LIZ;
            int iLJJLIIIJJIZ = tECameraServer2.mCameraSettings.z - tECameraServer2.mCameraInstance.LJJLIIIJJIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(", Retry preview times = ");
            sb.append(iLJJLIIIJJIZ);
            LJIIIIZZ(0, iLJJLIIIJJIZ, System.currentTimeMillis(), StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(", Retry preview times = ");
            sb2.append(iLJJLIIIJJIZ);
            LJI(0, iLJJLIIIJJIZ, StringBuilderCache.release(sb2), obj);
            if (!VEConfigCenter.getInstance().getValueIgnoreByteBench("veabtest_delay_report_camera_capacity", false).booleanValue()) {
                this.LIZ.mCameraInstance.LJJJ();
                C1766350vxO.LIZLLL("TECameraServer", "collect camera capabilities when preview success");
            }
        } else {
            LJI(0, 0, str, obj);
        }
        C1767520vzH.LIZ(0L, "te_record_camera_preview_ret");
    }

    @Override // X.InterfaceC1768760w1H
    public final void LJIIIZ(int i, InterfaceC1767730vzc interfaceC1767730vzc, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCameraClosed, CameraState = ");
        sb.append(this.LIZ.mCurrentCameraState);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        if (interfaceC1767730vzc == this.LIZ.mCameraInstance) {
            synchronized (this.LIZ.mStateLock) {
                this.LIZ.updateCameraState(0);
            }
            this.LIZ.mCameraObserver.onCaptureStopped(0);
            TECameraServer tECameraServer = this.LIZ;
            if (tECameraServer.mbNeedDestroy) {
                if (tECameraServer.decreaseClientCount() == 0) {
                    C1766350vxO.LIZLLL("TECameraServer", "destroy in onCameraClosed callback");
                    this.LIZ.destroy();
                }
                this.LIZ.mbNeedDestroy = false;
            }
        }
    }

    @Override // X.InterfaceC1768760w1H
    public final void LJIIIIZZ(int i, int i2, long j, String str) {
        this.LIZ.mCameraObserver.onInfoForTrack(i, i2, str, j);
    }

    @Override // X.InterfaceC1768760w1H
    public final void LIZLLL(int i, int i2, String str, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCameraError: code = ");
        sb.append(i2);
        sb.append(", msg = ");
        sb.append(str);
        C1766350vxO.LIZIZ("TECameraServer", StringBuilderCache.release(sb));
        InterfaceC1768100w0D interfaceC1768100w0D = this.LIZ.mCameraObserver;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onCameraError @");
        sb2.append(this.LIZ.mCameraSettings.b);
        sb2.append(",face:");
        sb2.append(this.LIZ.mCameraSettings.d);
        sb2.append(" ");
        sb2.append(this.LIZ.mCameraSettings.v.toString());
        sb2.append(" ");
        sb2.append(str);
        interfaceC1768100w0D.onError(i2, StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC1768760w1H
    public final void LJI(int i, int i2, String str, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCameraInfo: ");
        sb.append(i);
        sb.append(", ext: ");
        sb.append(i2);
        sb.append(" msg: ");
        sb.append(str);
        C1766350vxO.LIZ("TECameraServer", StringBuilderCache.release(sb));
        if (i == 108) {
            this.LIZ.updateCameraState(4);
        } else if (i == 109) {
            this.LIZ.updateCameraState(0);
        } else if (i == 127 && i2 == 0) {
            Iterator it = ((Set) obj).iterator();
            while (it.hasNext()) {
                long jLongValue = ((Long) it.next()).longValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append((String) ((HashMap) C1766340vxN.LJIIIZ).get(Long.valueOf(jLongValue)));
                sb2.append(" ");
                str = StringBuilderCache.release(sb2);
            }
        }
        this.LIZ.mCameraObserver.onInfo(i, i2, str);
    }

    @Override // X.InterfaceC1768760w1H
    public final void LIZ(int i, int i2, String str, Object obj) {
        TECameraServer tECameraServer = this.LIZ;
        if (tECameraServer.mCameraSettings.g1 && i2 == -437) {
            C1767520vzH.LIZ(i2, "te_record_camera_preview_ret");
            Handler handler = this.LIZ.mHandler;
            if (handler == null) {
                return;
            }
            handler.post(new Runnable() { // from class: X.0vzt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1768300w0X.LIZ("TECameraServer-onPreviewError-handlePreviewingFallback");
                    this.a.LIZ.handlePreviewingFallback();
                    C1768300w0X.LIZIZ();
                }
            });
            return;
        }
        synchronized (tECameraServer.mStateLock) {
            if (this.LIZ.mCameraInstance != null && this.LIZ.mCameraInstance.LJJLIIIJJIZ() > 0) {
                this.LIZ.mStartPreviewError = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Retry to startPreview. ");
                sb.append(this.LIZ.mCameraInstance.LJJLIIIJJIZ());
                sb.append(" times is waiting to retry.");
                C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb));
                this.LIZ.mCameraInstance.LJJIJIL();
                Handler handler2 = this.LIZ.mHandler;
                if (handler2 == null) {
                } else {
                    handler2.postDelayed(new Runnable() { // from class: X.0vzv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TECameraServer tECameraServer2 = this.a.LIZ;
                            tECameraServer2.start(tECameraServer2.mCameraClient);
                        }
                    }, 100L);
                }
            } else {
                LIZLLL(i, i2, str, obj);
                C1767520vzH.LIZ(i2, "te_record_camera_preview_ret");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0348  */
    @Override // X.InterfaceC1768760w1H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(int r12, int r13, X.InterfaceC1767730vzc r14, java.lang.Object r15) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1180
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1767720vzb.LJII(int, int, X.0vzc, java.lang.Object):void");
    }
}
