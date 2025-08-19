package X;

import Y.ARunnableS90S0300000_40;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.utils.ThreadUtil;
import java.lang.ref.WeakReference;

/* renamed from: X.13qX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20177813qX extends C13XY {
    public final WeakReference<SurfaceView> LJ;

    @Override // X.C13XY
    public final SurfaceHolder LIZ() {
        if (this.LJ.get() == null) {
            return null;
        }
        return this.LJ.get().getHolder();
    }

    public C20177813qX(SurfaceView surfaceView) {
        this.LJ = new WeakReference<>(surfaceView);
    }

    @Override // X.C13XY
    public final void LIZIZ(TransmitHandler transmitHandler, InterfaceC20178913qi interfaceC20178913qi) {
        ThreadUtil.LIZJ(new ARunnableS90S0300000_40(this, transmitHandler, interfaceC20178913qi, 5));
    }
}
