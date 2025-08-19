package X;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705250Rei {
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Reh] */
    public static SurfaceHolderCallbackC705240Reh LIZ(final C704350RdG c704350RdG, final Function0 doOnSurfaceCreated, final Function0 doOnSurfaceDestroyed) {
        final AFLambdaS314S0000000_16 doOnSurfaceChanged = AFLambdaS314S0000000_16.get$arr$(22);
        Intrinsics.checkNotNullParameter(c704350RdG, "<this>");
        Intrinsics.checkNotNullParameter(doOnSurfaceCreated, "doOnSurfaceCreated");
        Intrinsics.checkNotNullParameter(doOnSurfaceChanged, "doOnSurfaceChanged");
        Intrinsics.checkNotNullParameter(doOnSurfaceDestroyed, "doOnSurfaceDestroyed");
        return new SurfaceHolder.Callback() { // from class: X.0Reh
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder holder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    CukaieManifest.LJFF().i("CameraCapturePreOpener: surfaceCreated");
                    InterfaceC705260Rej interfaceC705260Rej = c704350RdG;
                    Surface surface = holder.getSurface();
                    Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
                    interfaceC705260Rej.LIZIZ(surface);
                    doOnSurfaceCreated.invoke();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                CukaieManifest.LJFF().i("CameraCapturePreOpener: surfaceDestroyed");
                InterfaceC705260Rej interfaceC705260Rej = c704350RdG;
                Intrinsics.checkNotNullExpressionValue(holder.getSurface(), "getSurface(...)");
                interfaceC705260Rej.onSurfaceDestroyed();
                doOnSurfaceDestroyed.invoke();
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                InterfaceC705260Rej interfaceC705260Rej = c704350RdG;
                Surface surface = holder.getSurface();
                Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
                interfaceC705260Rej.LIZ(surface, i2, i3);
                doOnSurfaceChanged.invoke();
            }
        };
    }
}
