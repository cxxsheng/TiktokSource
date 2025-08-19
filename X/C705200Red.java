package X;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.basefunction.CKCameraViewLayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Red, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705200Red implements InterfaceC705130ReW<InterfaceC704210Rd2>, InterfaceC704210Rd2 {
    public final C0RAP a;
    public SurfaceView b;
    public boolean c;
    public final HashMap<InterfaceC705260Rej, SurfaceHolder.Callback> d;

    @Override // X.InterfaceC705130ReW
    public final C0RA2 getApi() {
        return this;
    }

    @Override // X.InterfaceC705130ReW
    public final void onDestroy() {
    }

    @Override // X.InterfaceC704210Rd2
    public final boolean LJIILJJIL() {
        return this.c;
    }

    @Override // X.InterfaceC704210Rd2
    public final View od() {
        SurfaceView surfaceView = this.b;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            return null;
        }
        return surfaceView;
    }

    @Override // X.InterfaceC704210Rd2
    public final Surface getSurface() {
        SurfaceView surfaceView = this.b;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            surfaceView = null;
        }
        return surfaceView.getHolder().getSurface();
    }

    @Override // X.InterfaceC705130ReW
    public final void init() {
        this.b = new SurfaceView(this.a.getActivity());
        C0RAV ckCameraViewLikeFunction = this.a.LIZ().getCkCameraViewLikeFunction();
        SurfaceView surfaceView = this.b;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            surfaceView = null;
        }
        ckCameraViewLikeFunction.LJ(surfaceView, new FrameLayout.LayoutParams(-1, -1), CKCameraViewLayer.Bottom.LIZ);
    }

    public C705200Red(C0RAP ckCameraViewContext) {
        Intrinsics.checkNotNullParameter(ckCameraViewContext, "ckCameraViewContext");
        this.a = ckCameraViewContext;
        this.d = new HashMap<>();
    }

    @Override // X.InterfaceC704210Rd2
    public final void LJIIZILJ(C704350RdG callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        SurfaceHolderCallbackC705240Reh surfaceHolderCallbackC705240RehLIZ = C705250Rei.LIZ(callback, new ALambdaS847S0100000_16(this, 20), new ALambdaS847S0100000_16(this, 21));
        synchronized (this.d) {
            this.d.put(callback, surfaceHolderCallbackC705240RehLIZ);
            SurfaceView surfaceView = this.b;
            if (surfaceView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
                surfaceView = null;
            }
            SurfaceHolder holder = surfaceView.getHolder();
            CallbackContextCarrier.captureAndSet(surfaceHolderCallbackC705240RehLIZ);
            holder.addCallback(surfaceHolderCallbackC705240RehLIZ);
        }
    }
}
