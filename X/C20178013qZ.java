package X;

import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.utils.ThreadUtil;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13qZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20178013qZ extends C13XY {
    public final WeakReference<SurfaceView> LJ;

    @Override // X.C13XY
    public final SurfaceHolder LIZ() {
        SurfaceView surfaceView;
        WeakReference<SurfaceView> weakReference = this.LJ;
        if (weakReference != null && (surfaceView = weakReference.get()) != null) {
            return surfaceView.getHolder();
        }
        return null;
    }

    public C20178013qZ(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        this.LJ = new WeakReference<>(surfaceView);
    }

    @Override // X.C13XY
    public final void LIZIZ(final TransmitHandler transmitHandler, final InterfaceC20178913qi callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ThreadUtil.LIZJ(new Runnable() { // from class: X.13qY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                WeakReference<SurfaceView> weakReference = this.a.LJ;
                Surface surface = null;
                if (weakReference != null && weakReference.get() != null) {
                    SurfaceHolder surfaceHolderLIZ = this.a.LIZ();
                    if (surfaceHolderLIZ != null) {
                        surface = surfaceHolderLIZ.getSurface();
                    }
                    WeakReference<SurfaceView> weakReference2 = this.a.LJ;
                    Intrinsics.checkNotNull(weakReference2);
                    SurfaceView surfaceView = weakReference2.get();
                    Intrinsics.checkNotNull(surfaceView);
                    C903810ZQy.LIZ(surfaceView);
                    C13XX.LJI(surface, false);
                    Handler handler = transmitHandler;
                    if (handler != null) {
                        final InterfaceC20178913qi interfaceC20178913qi = callback;
                        handler.post(new Runnable() { // from class: X.13qg
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                interfaceC20178913qi.LIZ();
                            }
                        });
                    } else {
                        callback.LIZ();
                    }
                }
            }
        });
    }
}
