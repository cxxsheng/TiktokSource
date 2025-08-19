package X;

import Y.ACallableS437S0100000_51;
import android.content.Context;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import bolts.Task;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HKt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class SurfaceHolderCallbackC2360281HKt implements SurfaceHolder.Callback {
    public AsyncContext _async_context;
    public final /* synthetic */ C2360271HKs a;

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

    public final void LIZIZ() {
        C2360271HKs c2360271HKs = this.a;
        InterfaceC2360561HLv interfaceC2360561HLv = c2360271HKs.f;
        if (interfaceC2360561HLv != null) {
            IQRCodeScanner iQRCodeScanner = c2360271HKs.e;
            if (iQRCodeScanner != null) {
                iQRCodeScanner.enableCameraScan(true, interfaceC2360561HLv.LIZIZ());
            }
        } else {
            IQRCodeScanner iQRCodeScanner2 = c2360271HKs.e;
            if (iQRCodeScanner2 != null) {
                iQRCodeScanner2.enableCameraScan(true, 65536L);
            }
        }
        this.a.startScan();
        this.a.getClass();
        C2360271HKs c2360271HKs2 = this.a;
        Context context = c2360271HKs2.getContext();
        if (context != null && !c2360271HKs2.k) {
            C10876047b c10876047bLJI = QrCodeImpl.LJIIJJI().LJI(context, c2360271HKs2._$_findCachedViewById(R.id.i5__res_0x7f0a3e96).getLeft(), c2360271HKs2._$_findCachedViewById(R.id.i5__res_0x7f0a3e96).getTop(), c2360271HKs2._$_findCachedViewById(R.id.i5__res_0x7f0a3e96).getRight(), c2360271HKs2._$_findCachedViewById(R.id.i5__res_0x7f0a3e96).getBottom());
            c2360271HKs2.l = c10876047bLJI;
            ViewGroup viewGroup = c2360271HKs2.j;
            if (viewGroup != null) {
                viewGroup.addView(c10876047bLJI, 2);
            }
            c2360271HKs2.k = true;
        }
    }

    public SurfaceHolderCallbackC2360281HKt(C2360271HKs c2360271HKs) {
        this.a = c2360271HKs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1GPG] */
    public final void LIZ(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2360271HKs c2360271HKs = this.a;
        synchronized (c2360271HKs) {
            c2360271HKs.d = true;
        }
        C2360271HKs c2360271HKs2 = this.a;
        if (c2360271HKs2.e == null) {
            c2360271HKs2.uV(new C1HL5() { // from class: X.1GPG
                @Override // X.C1HL5
                public final void onReady() {
                    Task.call(new ACallableS437S0100000_51(this.LIZ, 5), MainThreadExecutor.INSTANCE);
                }
            });
        } else {
            LIZIZ();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.a.getClass();
        C2360271HKs c2360271HKs = this.a;
        synchronized (c2360271HKs) {
            c2360271HKs.d = false;
        }
        C2360271HKs c2360271HKs2 = this.a;
        if (c2360271HKs2.e != null) {
            synchronized (c2360271HKs2) {
                IQRCodeScanner iQRCodeScanner = c2360271HKs2.e;
                if (iQRCodeScanner != null) {
                    iQRCodeScanner.stop();
                    IQRCodeScanner iQRCodeScanner2 = c2360271HKs2.e;
                    if (iQRCodeScanner2 != null) {
                        iQRCodeScanner2.release();
                    }
                    IQRCodeScanner iQRCodeScanner3 = c2360271HKs2.e;
                    if (iQRCodeScanner3 != null) {
                        iQRCodeScanner3.setCloseCameraInfoCallbackTime(c2360271HKs2.n, System.currentTimeMillis());
                    }
                    IQRCodeScanner iQRCodeScanner4 = c2360271HKs2.e;
                    if (iQRCodeScanner4 != null) {
                        iQRCodeScanner4.setCloseCameraVerification((SurfaceView) c2360271HKs2._$_findCachedViewById(R.id.zj9));
                    }
                }
            }
        }
    }
}
