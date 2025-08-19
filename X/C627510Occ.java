package X;

import android.graphics.Matrix;
import android.opengl.GLES20;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.livestreamv2.IPreMixControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.ThreadUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Occ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C627510Occ {
    public final LiveCore LIZ;
    public final float[] LIZIZ;
    public GLThread LIZJ;
    public final int[] LIZLLL;
    public int LJ;
    public final IPreMixControl LJFF;

    public final void LIZ() {
        IPreMixControl preMixControl;
        LiveCore liveCore = this.LIZ;
        if (liveCore != null && (preMixControl = liveCore.getPreMixControl()) != null) {
            preMixControl.pushVideoFrame(this.LJ, this.LIZLLL[0], false, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, 0, this.LIZIZ, System.currentTimeMillis() * 1000);
        }
    }

    public C627510Occ(LiveCore liveCore, VideoMixer.VideoMixerDescription renderDescription) {
        IPreMixControl preMixControl;
        int iCreatePreMixTrack;
        Intrinsics.checkNotNullParameter(renderDescription, "renderDescription");
        this.LIZ = liveCore;
        this.LIZIZ = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(new Matrix());
        this.LIZLLL = new int[1];
        if (liveCore != null) {
            preMixControl = liveCore.getPreMixControl();
        } else {
            preMixControl = null;
        }
        this.LJFF = preMixControl;
        if (this.LIZJ == null) {
            GLThread gLThread = new GLThread("MultiCastExternalFramesManager");
            this.LIZJ = gLThread;
            ThreadMethodProxy.start(gLThread);
            GLThread gLThread2 = this.LIZJ;
            ThreadUtils.invokeAtFrontUninterruptibly(gLThread2 != null ? gLThread2.getHandler() : null, new Runnable() { // from class: X.0Ocd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GLES20.glGenTextures(1, this.a.LIZLLL, 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.a.LIZLLL[0]);
                    GLES20.glTexParameterf(3553, 10240, GlUtil.getFilterType(9729));
                    GLES20.glTexParameterf(3553, 10241, GlUtil.getFilterType(9729));
                    GLES20.glTexParameterf(3553, 10242, 33071.0f);
                    GLES20.glTexParameterf(3553, 10243, 33071.0f);
                    GLES20.glBindTexture(3553, 0);
                }
            });
        }
        if (preMixControl != null) {
            preMixControl.enablePreMix(true);
            iCreatePreMixTrack = preMixControl.createPreMixTrack(renderDescription);
        } else {
            iCreatePreMixTrack = 0;
        }
        this.LJ = iCreatePreMixTrack;
        if (preMixControl != null) {
            preMixControl.setPreMixOriginVideoTrack(iCreatePreMixTrack);
        }
    }
}
