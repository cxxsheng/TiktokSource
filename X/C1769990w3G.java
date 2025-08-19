package X;

import X.C1769990w3G;
import X.InterfaceC1769620w2f;
import android.content.Context;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.bytedance.creativex.litecam.preview.PreviewSurfaceViewHandler$callback$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w3G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1769990w3G implements InterfaceC1769900w37 {
    public final InterfaceC1769620w2f LIZ;
    public final SurfaceHolder.Callback LIZIZ;
    public final boolean LIZJ;
    public Surface LIZLLL;
    public final SurfaceView LJ;
    public final PreviewSurfaceViewHandler$callback$1 LJFF;

    @Override // X.InterfaceC1769900w37
    public final Surface LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1769900w37
    public final View LIZIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1769900w37
    public final void release() {
        this.LJ.getHolder().removeCallback(this.LJFF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.SurfaceHolder$Callback, com.bytedance.creativex.litecam.preview.PreviewSurfaceViewHandler$callback$1, java.lang.Object] */
    public C1769990w3G(Context context, InterfaceC1769620w2f previewController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previewController, "previewController");
        this.LIZ = previewController;
        this.LIZIZ = null;
        this.LIZJ = true;
        SurfaceView surfaceView = new SurfaceView(context);
        this.LJ = surfaceView;
        ?? r1 = new SurfaceHolder.Callback() { // from class: com.bytedance.creativex.litecam.preview.PreviewSurfaceViewHandler$callback$1
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(surfaceHolder);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                SurfaceHolder.Callback callback = this.a.LIZIZ;
                if (callback != null) {
                    callback.surfaceCreated(holder);
                }
                this.a.LIZLLL = holder.getSurface();
                Surface surface = holder.getSurface();
                if (surface != null) {
                    InterfaceC1769620w2f interfaceC1769620w2f = this.a.LIZ;
                    String DEVICE = Build.DEVICE;
                    Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
                    interfaceC1769620w2f.LJIIJJI(surface, DEVICE, AFLambdaS365S0000000_12.get$arr$(78));
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1769990w3G c1769990w3G = this.a;
                c1769990w3G.LIZ.LJ(AFLambdaS365S0000000_12.get$arr$(79), c1769990w3G.LIZJ);
                C1769990w3G c1769990w3G2 = this.a;
                c1769990w3G2.LIZLLL = null;
                SurfaceHolder.Callback callback = c1769990w3G2.LIZIZ;
                if (callback != null) {
                    callback.surfaceDestroyed(holder);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                SurfaceHolder.Callback callback = this.a.LIZIZ;
                if (callback != null) {
                    callback.surfaceChanged(holder, i, i2, i3);
                }
            }
        };
        this.LJFF = r1;
        SurfaceHolder holder = surfaceView.getHolder();
        CallbackContextCarrier.captureAndSet(r1);
        holder.addCallback(r1);
    }
}
