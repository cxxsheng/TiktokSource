package X;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792080wct implements InterfaceC1792010wcm {
    public InterfaceC1792040wcp LIZ;
    public final SurfaceHolder LIZIZ;

    @Override // X.InterfaceC1792010wcm
    public final Surface getSurface() {
        return this.LIZIZ.getSurface();
    }

    @Override // X.InterfaceC1792010wcm
    public final void LIZ(InterfaceC1792040wcp callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }

    public C1792080wct(SurfaceHolder mSurfaceHolder) {
        Intrinsics.checkNotNullParameter(mSurfaceHolder, "mSurfaceHolder");
        this.LIZIZ = mSurfaceHolder;
        mSurfaceHolder.setFormat(1);
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0wcs
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                C1792080wct c1792080wct = this.a;
                InterfaceC1792040wcp interfaceC1792040wcp = c1792080wct.LIZ;
                if (interfaceC1792040wcp != null) {
                    interfaceC1792040wcp.LIZ(c1792080wct);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder p0) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    C1792080wct c1792080wct = this.a;
                    InterfaceC1792040wcp interfaceC1792040wcp = c1792080wct.LIZ;
                    if (interfaceC1792040wcp != null) {
                        interfaceC1792040wcp.LIZJ(c1792080wct);
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder p0, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                C1792080wct c1792080wct = this.a;
                InterfaceC1792040wcp interfaceC1792040wcp = c1792080wct.LIZ;
                if (interfaceC1792040wcp != null) {
                    interfaceC1792040wcp.LIZIZ(c1792080wct, i2, i3);
                }
            }
        };
        CallbackContextCarrier.captureAndSet(callback);
        mSurfaceHolder.addCallback(callback);
    }
}
