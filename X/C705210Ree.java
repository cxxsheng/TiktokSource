package X;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ree, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705210Ree implements InterfaceC705130ReW<InterfaceC704210Rd2>, InterfaceC704210Rd2 {
    public final SurfaceView a;
    public boolean b;
    public final HashMap<InterfaceC705260Rej, SurfaceHolder.Callback> c;

    @Override // X.InterfaceC705130ReW
    public final C0RA2 getApi() {
        return this;
    }

    @Override // X.InterfaceC705130ReW
    public final void init() {
    }

    @Override // X.InterfaceC705130ReW
    public final void onDestroy() {
    }

    @Override // X.InterfaceC704210Rd2
    public final boolean LJIILJJIL() {
        return this.b;
    }

    @Override // X.InterfaceC704210Rd2
    public final View od() {
        return this.a;
    }

    @Override // X.InterfaceC704210Rd2
    public final Surface getSurface() {
        return this.a.getHolder().getSurface();
    }

    public C705210Ree(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        this.a = surfaceView;
        this.c = new HashMap<>();
    }

    @Override // X.InterfaceC704210Rd2
    public final void LJIIZILJ(C704350RdG callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        SurfaceHolderCallbackC705240Reh surfaceHolderCallbackC705240RehLIZ = C705250Rei.LIZ(callback, new ALambdaS847S0100000_16(this, 18), new ALambdaS847S0100000_16(this, 19));
        synchronized (this.c) {
            this.c.put(callback, surfaceHolderCallbackC705240RehLIZ);
            SurfaceHolder holder = this.a.getHolder();
            CallbackContextCarrier.captureAndSet(surfaceHolderCallbackC705240RehLIZ);
            holder.addCallback(surfaceHolderCallbackC705240RehLIZ);
        }
    }
}
