package X;

import android.opengl.GLES20;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.core.ILayerControlExt;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;

/* renamed from: X.0OcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C627480OcZ {
    public int LIZ;
    public int LIZIZ;
    public GLThread LIZJ;
    public final int[] LIZLLL = new int[1];
    public IInputVideoStream LJ;

    public C627480OcZ(LiveCore liveCore, int i, int i2, VideoMixer.VideoMixerDescription videoMixerDescription) {
        this.LIZ = i;
        this.LIZIZ = i2;
        if (this.LIZJ == null) {
            GLThread gLThread = new GLThread("ExternalFramesTester");
            this.LIZJ = gLThread;
            ThreadMethodProxy.start(gLThread);
            ThreadUtils.invokeAtFrontUninterruptibly(this.LIZJ.getHandler(), new Runnable() { // from class: X.0Oca
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GLES20.glGenTextures(1, this.a.LIZLLL, 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.a.LIZLLL[0]);
                    GLES20.glTexParameterf(3553, 10241, GlUtil.getFilterType(9728));
                    GLES20.glTexParameterf(3553, 10240, GlUtil.getFilterType(9729));
                    GLES20.glTexParameterf(3553, 10242, 33071.0f);
                    GLES20.glTexParameterf(3553, 10243, 33071.0f);
                    GLES20.glBindTexture(3553, 0);
                }
            });
        }
        VideoMixer videoMixer = ((ILayerControlExt) liveCore.getLayerControl()).getVideoMixer();
        videoMixer.setEnable(true);
        TEBundle tEBundle = new TEBundle();
        videoMixer.getParameter(tEBundle);
        tEBundle.setInt("vmixer_bg_color", 2003199);
        videoMixer.setParameter(tEBundle);
        tEBundle.release();
        IInputVideoStream iInputVideoStreamCreateInputVideoStream = liveCore.createInputVideoStream("sonic_game_bg");
        this.LJ = iInputVideoStreamCreateInputVideoStream;
        iInputVideoStreamCreateInputVideoStream.start();
        this.LJ.setMixerDescription(videoMixerDescription);
    }
}
