package X;

import com.bytedance.live.pipenode.VeLiveFrame;
import com.bytedance.live.pipenode.VeLivePipeNode;
import com.bytedance.live.pipenode.VeLiveVideoFrame;
import com.ss.avframework.livestreamv2.ILiveStream;
import javax.microedition.khronos.egl.EGL;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: X.0Oc0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C627130Oc0 extends VeLivePipeNode {
    public ILiveStream.ITextureFrameAvailableListener a;
    public EGLContext b;
    public boolean c;
    public boolean d;

    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public final boolean onSetStatus(int i) {
        return true;
    }

    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public final void release() {
        this.d = false;
        super.release();
    }

    public C627130Oc0() {
        super("LinkNode");
        this.c = true;
    }

    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public final boolean onProcess(VeLiveFrame veLiveFrame, boolean z) {
        if (this.c) {
            chainVeLiveFrame(veLiveFrame, 0);
        }
        ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener = this.a;
        if (iTextureFrameAvailableListener != null && veLiveFrame != null) {
            if (this.b == null) {
                EGL egl = EGLContext.getEGL();
                if (egl instanceof EGL10) {
                    this.b = ((EGL10) egl).eglGetCurrentContext();
                }
            }
            VeLiveVideoFrame veLiveVideoFrame = (VeLiveVideoFrame) veLiveFrame;
            int iLJFF = veLiveVideoFrame.LJFF();
            int iLIZIZ = veLiveVideoFrame.LIZIZ();
            float[] fArr = new float[16];
            veLiveVideoFrame.LIZJ(fArr);
            iTextureFrameAvailableListener.onTextureFrameAvailable(this.b, veLiveVideoFrame.LIZLLL(), veLiveVideoFrame.LJI(), iLJFF, iLIZIZ, 1000 * veLiveVideoFrame.LJ(), fArr, null, null);
        }
        return false;
    }
}
