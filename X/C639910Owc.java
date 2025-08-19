package X;

import android.content.Context;
import android.graphics.Matrix;
import android.os.Handler;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.livestreamv2.utils.GLConverter;
import com.ss.avframework.livestreamv2.utils.TinyGLTextureFrameBufferPool;
import com.ss.avframework.livestreamv2.utils.TinyTextureBufferPool;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.AVLog;

/* renamed from: X.0Owc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639910Owc implements InterfaceC639980Owj {
    public final C639920Owd LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public IInputVideoStream LIZLLL;
    public final View LJ;
    public RenderVideoSink LJFF;
    public boolean LJI;
    public boolean LJIIIIZZ;
    public final int LJIIIZ;
    public long LJIIJ;
    public final GLConverter LJIIJJI;
    public boolean LJII = true;
    public Boolean LJIIL = Boolean.FALSE;

    public final SurfaceView LIZ() {
        View view = this.LJ;
        if (view == null || !(view instanceof SurfaceView)) {
            return null;
        }
        return (SurfaceView) view;
    }

    public final TextureView LIZIZ() {
        View view = this.LJ;
        if (view == null || !(view instanceof TextureView)) {
            return null;
        }
        return (TextureView) view;
    }

    public final void LIZLLL() {
        IRenderFilter renderFilter;
        LiveCore liveCoreLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("begin release [");
        sb.append(this);
        sb.append("]");
        AVLog.ioi("InteractVideoSink", StringBuilderCache.release(sb));
        this.LJI = true;
        this.LJIIIIZZ = false;
        this.LJIIJ = 0L;
        this.LJIIJJI.release();
        C639920Owd c639920Owd = this.LIZ;
        if (c639920Owd != null && (liveCoreLIZ = c639920Owd.LIZ()) != null) {
            renderFilter = liveCoreLIZ.getRenderFilter();
        } else {
            renderFilter = null;
        }
        if (!this.LIZJ && this.LJIIL.booleanValue() && renderFilter != null && renderFilter.getStatus() == 1) {
            renderFilter.unRegisterVideoFrameRender(this.LIZIZ);
            this.LJIIL = Boolean.FALSE;
        }
        RenderVideoSink renderVideoSink = this.LJFF;
        if (renderVideoSink != null) {
            renderVideoSink.release();
            this.LJFF = null;
        }
        IInputVideoStream iInputVideoStream = this.LIZLLL;
        if (iInputVideoStream != null) {
            iInputVideoStream.stop();
            this.LIZLLL.release();
            this.LIZLLL = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("end release [");
        sb2.append(this);
        sb2.append("]");
        AVLog.ioi("InteractVideoSink", StringBuilderCache.release(sb2));
    }

    public final void LJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("render old state:");
        sb.append(this.LJII);
        sb.append(", new state:");
        sb.append(z);
        AVLog.ioi("InteractVideoSink", StringBuilderCache.release(sb));
        this.LJII = z;
    }

    public final void LIZJ(int i, boolean z, int i2, int i3, float[] fArr, long j, boolean z2, RunnableC640230Ox8 runnableC640230Ox8) {
        Matrix matrixConvertMatrixToAndroidGraphicsMatrix;
        if (!this.LJII) {
            if (runnableC640230Ox8 != null) {
                runnableC640230Ox8.run();
                return;
            }
            return;
        }
        if (fArr == null) {
            matrixConvertMatrixToAndroidGraphicsMatrix = new Matrix();
        } else {
            matrixConvertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
        }
        if (z2) {
            matrixConvertMatrixToAndroidGraphicsMatrix.preTranslate(0.0f, 0.5f);
            matrixConvertMatrixToAndroidGraphicsMatrix.preScale(1.0f, -1.0f);
            matrixConvertMatrixToAndroidGraphicsMatrix.preTranslate(0.0f, -0.5f);
        }
        RenderVideoSink renderVideoSink = this.LJFF;
        if (renderVideoSink != null) {
            if (runnableC640230Ox8 != null) {
                renderVideoSink.pushVideoFrame(i, z, i2, i3, 0, RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrixConvertMatrixToAndroidGraphicsMatrix), j * 1000, runnableC640230Ox8);
            } else {
                renderVideoSink.pushVideoFrame(i, z, i2, i3, 0, RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrixConvertMatrixToAndroidGraphicsMatrix), j * 1000);
            }
        }
        IInputVideoStream iInputVideoStream = this.LIZLLL;
        if (iInputVideoStream != null && this.LIZ.LIZJ == Config.MixStreamType.CLIENT_MIX) {
            iInputVideoStream.pushVideoFrame(i, z, i2, i3, 0, RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrixConvertMatrixToAndroidGraphicsMatrix), j * 1000);
        }
    }

    public C639910Owc(TinyTextureBufferPool tinyTextureBufferPool, TinyGLTextureFrameBufferPool tinyGLTextureFrameBufferPool, Handler handler, String str, boolean z, int i, boolean z2, C639860OwX c639860OwX, boolean z3) {
        LiveCore liveCoreLIZ;
        this.LIZIZ = str;
        C639920Owd c639920Owd = c639860OwX.g;
        this.LIZ = c639920Owd;
        this.LJIIIZ = i;
        this.LIZJ = z2;
        this.LJIIJJI = new GLConverter(tinyTextureBufferPool, tinyGLTextureFrameBufferPool, handler);
        if (c639920Owd.LIZJ == Config.MixStreamType.CLIENT_MIX && !z3 && this.LIZLLL == null && (liveCoreLIZ = c639920Owd.LIZ()) != null) {
            IInputVideoStream iInputVideoStreamCreateInputVideoStream = liveCoreLIZ.createInputVideoStream();
            this.LIZLLL = iInputVideoStreamCreateInputVideoStream;
            if (iInputVideoStreamCreateInputVideoStream != null) {
                iInputVideoStreamCreateInputVideoStream.start();
                this.LIZLLL.setMixerDescription(VideoMixer.VideoMixerDescription.INVISIABLE());
            }
        }
        if (!z2) {
            Context context = c639920Owd.LIZLLL;
            if (context == null) {
                AVLog.iow("InteractVideoSink", "Maybe livecore is being released.");
                return;
            } else if (z) {
                this.LJ = new TextureView(context);
            } else {
                this.LJ = new SurfaceView(context);
            }
        } else {
            LiveCore liveCoreLIZ2 = c639920Owd.LIZ();
            if (liveCoreLIZ2 != null && liveCoreLIZ2.getLayerControl() != null) {
                this.LJFF = c639920Owd.LIZ().createRenderVideoSink(str, 0, 0);
            }
        }
        if (this.LJ != null && c639920Owd.LIZ() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initMultiRenderView on work thread: @");
            sb.append(this);
            sb.append(" thread:");
            sb.append(ThreadMethodProxy.currentThread().getName());
            AVLog.iow("InteractVideoSink", StringBuilderCache.release(sb));
            this.LJFF = c639920Owd.LIZ().createRenderVideoSink(str, this.LJ, null, false);
        }
        this.LJIIIIZZ = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("new interactvideosink: uid ");
        sb2.append(str);
        sb2.append(", view ");
        sb2.append(this.LJ);
        sb2.append(", renderSink ");
        sb2.append(this.LJFF);
        AVLog.ioi("InteractVideoSink", StringBuilderCache.release(sb2));
    }
}
