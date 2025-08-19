package X;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wcn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792020wcn implements InterfaceC1792010wcm {
    public final SurfaceHolder LIZ;
    public InterfaceC1792040wcp LIZIZ;

    @Override // X.InterfaceC1792010wcm
    public final Surface getSurface() {
        SurfaceHolder mHolder = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(mHolder, "mHolder");
        return mHolder.getSurface();
    }

    @Override // X.InterfaceC1792010wcm
    public final void LIZ(InterfaceC1792040wcp callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ = callback;
    }

    public C1792020wcn(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        SurfaceHolder holder = surfaceView.getHolder();
        this.LIZ = holder;
        holder.setFormat(1);
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0wco
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder2) {
                Intrinsics.checkNotNullParameter(holder2, "holder");
                C1792020wcn c1792020wcn = this.a;
                InterfaceC1792040wcp interfaceC1792040wcp = c1792020wcn.LIZIZ;
                if (interfaceC1792040wcp != null) {
                    interfaceC1792040wcp.LIZ(c1792020wcn);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder holder2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Intrinsics.checkNotNullParameter(holder2, "holder");
                    C1792020wcn c1792020wcn = this.a;
                    InterfaceC1792040wcp interfaceC1792040wcp = c1792020wcn.LIZIZ;
                    if (interfaceC1792040wcp != null) {
                        interfaceC1792040wcp.LIZJ(c1792020wcn);
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder2, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(holder2, "holder");
                C1792020wcn c1792020wcn = this.a;
                InterfaceC1792040wcp interfaceC1792040wcp = c1792020wcn.LIZIZ;
                if (interfaceC1792040wcp != null) {
                    interfaceC1792040wcp.LIZIZ(c1792020wcn, i2, i3);
                }
            }
        };
        CallbackContextCarrier.captureAndSet(callback);
        holder.addCallback(callback);
    }
}
