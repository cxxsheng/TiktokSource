package X;

import android.opengl.GLSurfaceView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PYo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650990PYo {
    public final GLSurfaceView LIZ;
    public final float LIZIZ;
    public final TransmitHandler LIZJ;
    public boolean LIZLLL;
    public final RunnableC650980PYn LJ;

    public final void LIZ() {
        QmiHandler.removeCallbacks2(this.LIZJ, this.LJ);
        if (!this.LIZLLL) {
            this.LIZJ.postDelayed(this.LJ, (long) (1000.0f / this.LIZIZ));
            this.LIZ.requestRender();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0PYn] */
    public C650990PYo(AbstractC657380Pjh glSurfaceView, float f) {
        Intrinsics.checkNotNullParameter(glSurfaceView, "glSurfaceView");
        this.LIZ = glSurfaceView;
        this.LIZIZ = f;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "FpsController_<init>_handler");
        this.LIZJ = transmitHandler;
        this.LJ = new Runnable() { // from class: X.0PYn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        };
        glSurfaceView.setRenderMode(0);
    }
}
