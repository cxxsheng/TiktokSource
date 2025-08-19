package X;

import Y.ACallableS437S0100000_51;
import android.view.SurfaceHolder;
import bolts.Task;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.1HKU, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HKU implements SurfaceHolder.Callback {
    public AsyncContext _async_context;
    public final /* synthetic */ ScanQRCodeActivityV2 a;

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    public final void LIZ() {
        ScanQRCodeActivityV2 scanQRCodeActivityV2 = this.a;
        InterfaceC2360561HLv interfaceC2360561HLv = scanQRCodeActivityV2.i;
        if (interfaceC2360561HLv != null) {
            scanQRCodeActivityV2.h.enableCameraScan(true, interfaceC2360561HLv.LIZIZ());
        } else {
            scanQRCodeActivityV2.h.enableCameraScan(true, 65536L);
        }
        this.a.startScan();
        ScanQRCodeActivityV2 scanQRCodeActivityV22 = this.a;
        if (scanQRCodeActivityV22.f11935J) {
            scanQRCodeActivityV22.TK();
        } else {
            scanQRCodeActivityV22.k4();
        }
    }

    public C1HKU(ScanQRCodeActivityV2 scanQRCodeActivityV2) {
        this.a = scanQRCodeActivityV2;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        ScanQRCodeActivityV2 scanQRCodeActivityV2;
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            synchronized (this) {
                scanQRCodeActivityV2 = this.a;
                scanQRCodeActivityV2.f11937m = true;
            }
            if (scanQRCodeActivityV2.h == null) {
                scanQRCodeActivityV2.c4(new InterfaceC2360121HKd() { // from class: X.1HKb
                    @Override // X.InterfaceC2360121HKd
                    public final void onReady() {
                        C1HKU c1hku = this.LIZ;
                        c1hku.getClass();
                        Task.call(new ACallableS437S0100000_51(c1hku, 13), MainThreadExecutor.INSTANCE);
                    }
                });
            } else {
                LIZ();
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        ScanQRCodeActivityV2 scanQRCodeActivityV2;
        this.a.vq();
        synchronized (this) {
            scanQRCodeActivityV2 = this.a;
            scanQRCodeActivityV2.f11937m = false;
        }
        if (scanQRCodeActivityV2.h != null) {
            synchronized (scanQRCodeActivityV2) {
                IQRCodeScanner iQRCodeScanner = this.a.h;
                if (iQRCodeScanner != null) {
                    iQRCodeScanner.stop();
                    this.a.h.release();
                    this.a.getClass();
                    if (AvOutsideServiceImpl.LIZ().abTestService().abNewScanByAlgorithm()) {
                        this.a.h.stopPicScan();
                    }
                    ScanQRCodeActivityV2 scanQRCodeActivityV22 = this.a;
                    scanQRCodeActivityV22.h.setCloseCameraInfoCallbackTime(scanQRCodeActivityV22.E, System.currentTimeMillis());
                    ScanQRCodeActivityV2 scanQRCodeActivityV23 = this.a;
                    scanQRCodeActivityV23.h.setCloseCameraVerification(scanQRCodeActivityV23.g);
                }
            }
        }
    }
}
