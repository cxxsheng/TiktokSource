package X;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import t.TimonTransmit;

/* renamed from: X.0wQ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784150wQ6 implements SurfaceTexture.OnFrameAvailableListener {
    public DelegateOnFrameAvailableListener _d_p;
    public final PthreadHandlerThreadV2 a;
    public SurfaceTexture b;
    public Surface c;
    public int d;
    public final Object e = new Object();
    public boolean f = false;

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.e) {
            if (this.f) {
                throw new RuntimeException("frameAvailable already set, frame could be dropped");
            }
            this.f = true;
            this.e.notifyAll();
        }
    }

    public C1784150wQ6(int i, int i2) {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = 0;
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i3 = iArr[0];
        GLES20.glBindTexture(36197, i3);
        C1784030wPu.LIZLLL("glBindTexture textureID");
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        C1784030wPu.LIZLLL("glTexParameter");
        this.d = i3;
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.d);
        this.b = surfaceTexture;
        if (i != -1 && i2 != -1) {
            surfaceTexture.setDefaultBufferSize(i, i2);
        }
        this.c = new Surface(this.b);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("VideoInputSurface Thread");
        this.a = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this.b, this, new TransmitHandler(pthreadHandlerThreadV2.getLooper()));
    }
}
