package X;

import android.view.SurfaceHolder;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.qrcode.view.ScanSurfaceView;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class SurfaceHolderCallbackC2360191HKk implements SurfaceHolder.Callback {
    public AsyncContext _async_context;
    public final /* synthetic */ ScanSurfaceView a;

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(surfaceHolder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public SurfaceHolderCallbackC2360191HKk(ScanSurfaceView scanSurfaceView) {
        this.a = scanSurfaceView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1HKl] */
    public final void LIZ(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final ScanSurfaceView scanSurfaceView = this.a;
        if (scanSurfaceView.b != null) {
            synchronized (this) {
                scanSurfaceView.setMIsSurfaceCreated(true);
            }
            InterfaceC2360231HKo mISurfaceLifeCycle = scanSurfaceView.getMISurfaceLifeCycle();
            if (mISurfaceLifeCycle != null) {
                mISurfaceLifeCycle.LIZIZ();
            }
            IQRCodeScanner iQRCodeScanner = this.a.b;
            if (iQRCodeScanner != null) {
                iQRCodeScanner.enableCameraScan(true, 65536L);
            }
            this.a.LJIIJ();
            return;
        }
        scanSurfaceView.LJ(new InterfaceC2360241HKp() { // from class: X.1HKl
            @Override // X.InterfaceC2360241HKp
            public final void LIZ(IQRCodeScanner scanner) {
                Intrinsics.checkNotNullParameter(scanner, "scanner");
                ScanSurfaceView scanSurfaceView2 = scanSurfaceView;
                synchronized (this) {
                    scanSurfaceView2.setMIsSurfaceCreated(true);
                }
                InterfaceC2360231HKo mISurfaceLifeCycle2 = scanSurfaceView.getMISurfaceLifeCycle();
                if (mISurfaceLifeCycle2 != null) {
                    mISurfaceLifeCycle2.LIZIZ();
                }
                SurfaceHolderCallbackC2360191HKk surfaceHolderCallbackC2360191HKk = this;
                IQRCodeScanner iQRCodeScanner2 = surfaceHolderCallbackC2360191HKk.a.b;
                if (iQRCodeScanner2 != null) {
                    iQRCodeScanner2.enableCameraScan(true, 65536L);
                }
                surfaceHolderCallbackC2360191HKk.a.LJIIJ();
            }
        }, "surfaceCreated");
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder holder) {
        IQRCodeScanner iQRCodeScanner;
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC2360231HKo mISurfaceLifeCycle = this.a.getMISurfaceLifeCycle();
        if (mISurfaceLifeCycle != null) {
            mISurfaceLifeCycle.LIZ();
        }
        ScanSurfaceView scanSurfaceView = this.a;
        synchronized (this) {
            scanSurfaceView.setMIsSurfaceCreated(false);
        }
        IQRCodeScanner iQRCodeScanner2 = this.a.b;
        if (holder.getSurface() != null && iQRCodeScanner2 != null) {
            ScanSurfaceView scanSurfaceView2 = this.a;
            iQRCodeScanner2.stop();
            iQRCodeScanner2.release();
            if (AvOutsideServiceImpl.LIZ().abTestService().abNewScanByAlgorithm() && (iQRCodeScanner = scanSurfaceView2.b) != null) {
                iQRCodeScanner.stopPicScan();
            }
            iQRCodeScanner2.setCloseCameraInfoCallbackTime(scanSurfaceView2.a, System.currentTimeMillis());
            IQRCodeScanner iQRCodeScanner3 = scanSurfaceView2.b;
            if (iQRCodeScanner3 != null) {
                iQRCodeScanner3.setCloseCameraVerification(scanSurfaceView2);
            }
        }
    }
}
