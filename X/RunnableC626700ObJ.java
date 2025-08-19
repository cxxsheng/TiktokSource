package X;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.GlTextureFrameBuffer;
import com.ss.avframework.livestreamv2.capture.CameraVideoCapturer;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.ScopeMonitor;
import com.ss.avframework.utils.TimeUtils;

/* renamed from: X.0ObJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC626700ObJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ CameraVideoCapturer b;

    @Override // java.lang.Runnable
    public final void run() {
        CameraVideoCapturer cameraVideoCapturer = this.b;
        if (cameraVideoCapturer.x == null) {
            cameraVideoCapturer.x = new GlRenderDrawer();
        }
        CameraVideoCapturer cameraVideoCapturer2 = this.b;
        if (cameraVideoCapturer2.v == null) {
            cameraVideoCapturer2.v = new GlTextureFrameBuffer(6408);
            CameraVideoCapturer cameraVideoCapturer3 = this.b;
            cameraVideoCapturer3.v.setSize(cameraVideoCapturer3.mOutWidth, cameraVideoCapturer3.mOutHeight);
        }
        CameraVideoCapturer cameraVideoCapturer4 = this.b;
        if (cameraVideoCapturer4.w == null) {
            cameraVideoCapturer4.w = new GlTextureFrameBuffer(6408);
            CameraVideoCapturer cameraVideoCapturer5 = this.b;
            cameraVideoCapturer5.w.setSize(cameraVideoCapturer5.mOutWidth, cameraVideoCapturer5.mOutHeight);
        }
        try {
            SurfaceTexture surfaceTexture = this.b.g;
            if (surfaceTexture != null) {
                surfaceTexture.updateTexImage();
            }
            ScopeMonitor.CalcElapse(4, this.a, TimeUtils.currentTimeMs());
            CameraVideoCapturer cameraVideoCapturer6 = this.b;
            SurfaceTexture surfaceTexture2 = cameraVideoCapturer6.g;
            if (surfaceTexture2 != null) {
                surfaceTexture2.getTransformMatrix(cameraVideoCapturer6.r);
            }
            final long jNanoTime = TimeUtils.nanoTime() / 1000;
            try {
                if ((this.b.y && !this.b.mBufferAlreadyReturn) || (!this.b.y && this.b.mBufferAlreadyReturn)) {
                    CameraVideoCapturer cameraVideoCapturer7 = this.b;
                    cameraVideoCapturer7.v.setSize(cameraVideoCapturer7.mOutWidth, cameraVideoCapturer7.mOutHeight);
                    GLES20.glBindFramebuffer(36160, this.b.v.getFrameBufferId());
                    this.b.y = false;
                } else if ((this.b.y && this.b.mBufferAlreadyReturn) || (!this.b.y && !this.b.mBufferAlreadyReturn)) {
                    CameraVideoCapturer cameraVideoCapturer8 = this.b;
                    cameraVideoCapturer8.w.setSize(cameraVideoCapturer8.mOutWidth, cameraVideoCapturer8.mOutHeight);
                    GLES20.glBindFramebuffer(36160, this.b.w.getFrameBufferId());
                    this.b.y = true;
                }
                Matrix matrixConvertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(this.b.r);
                matrixConvertMatrixToAndroidGraphicsMatrix.preTranslate(0.5f, 0.5f);
                matrixConvertMatrixToAndroidGraphicsMatrix.preScale(1.0f, -1.0f);
                matrixConvertMatrixToAndroidGraphicsMatrix.preTranslate(-0.5f, -0.5f);
                float[] fArrConvertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrixConvertMatrixToAndroidGraphicsMatrix);
                CameraVideoCapturer cameraVideoCapturer9 = this.b;
                cameraVideoCapturer9.x.drawOes(cameraVideoCapturer9.b, null, fArrConvertMatrixFromAndroidGraphicsMatrix, 0, 0, cameraVideoCapturer9.mOutWidth, cameraVideoCapturer9.mOutHeight);
                if (GLThreadManager.isNeedFinish()) {
                    GLES20.glFinish();
                } else {
                    GLES20.glFlush();
                }
                GlUtil.checkNoGLES2Error("checkGlError drawOes");
                GLES20.glBindFramebuffer(36160, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.CameraVideoCapturer$9", "ru", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GlError drawOes: ");
                sb.append(e.toString());
                AVLog.ioe("CameraVideoCapturer", StringBuilderCache.release(sb));
            }
            ScopeMonitor.CalcElapse(2, this.a, TimeUtils.currentTimeMs());
            this.b.i.post(new Runnable() { // from class: X.0ObI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CameraVideoCapturer cameraVideoCapturer10;
                    GlTextureFrameBuffer glTextureFrameBuffer;
                    CameraVideoCapturer cameraVideoCapturer11;
                    GlTextureFrameBuffer glTextureFrameBuffer2;
                    float f;
                    CameraVideoCapturer cameraVideoCapturer12;
                    GlTextureFrameBuffer glTextureFrameBuffer3;
                    CameraVideoCapturer cameraVideoCapturer13;
                    GlTextureFrameBuffer glTextureFrameBuffer4;
                    RunnableC626700ObJ runnableC626700ObJ = this.b;
                    if (runnableC626700ObJ.b.G2) {
                        ScopeMonitor.CalcElapseCrossPeriod(3, runnableC626700ObJ.a, TimeUtils.currentTimeMs());
                    } else {
                        ScopeMonitor.CalcElapse(3, runnableC626700ObJ.a, TimeUtils.currentTimeMs());
                    }
                    Matrix matrix = new Matrix();
                    if (this.b.b.isCamera2Like()) {
                        matrix.preTranslate(0.5f, 0.5f);
                        matrix.preRotate(this.b.b.n);
                        CameraVideoCapturer cameraVideoCapturer14 = this.b.b;
                        float f2 = -1.0f;
                        if (cameraVideoCapturer14.mHorizontalMirror) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (!cameraVideoCapturer14.mVerticalMirror) {
                            f2 = 1.0f;
                        }
                        matrix.preScale(f, f2);
                        matrix.preTranslate(-0.5f, -0.5f);
                        matrix.postConcat(RendererCommon.convertMatrixToAndroidGraphicsMatrix(this.b.b.r));
                        if (this.b.b.y && (glTextureFrameBuffer4 = (cameraVideoCapturer13 = this.b.b).w) != null) {
                            int textureId = glTextureFrameBuffer4.getTextureId();
                            RunnableC626700ObJ runnableC626700ObJ2 = this.b;
                            CameraVideoCapturer cameraVideoCapturer15 = runnableC626700ObJ2.b;
                            cameraVideoCapturer13.pushVideoFrame(textureId, false, cameraVideoCapturer15.mOutWidth, cameraVideoCapturer15.mOutHeight, matrix, jNanoTime, (Bundle) null, runnableC626700ObJ2.a);
                            return;
                        }
                        if (this.b.b.y || (glTextureFrameBuffer3 = (cameraVideoCapturer12 = this.b.b).v) == null) {
                            return;
                        }
                        int textureId2 = glTextureFrameBuffer3.getTextureId();
                        RunnableC626700ObJ runnableC626700ObJ3 = this.b;
                        CameraVideoCapturer cameraVideoCapturer16 = runnableC626700ObJ3.b;
                        cameraVideoCapturer12.pushVideoFrame(textureId2, false, cameraVideoCapturer16.mOutWidth, cameraVideoCapturer16.mOutHeight, matrix, jNanoTime, (Bundle) null, runnableC626700ObJ3.a);
                        return;
                    }
                    if (this.b.b.y && (glTextureFrameBuffer2 = (cameraVideoCapturer11 = this.b.b).w) != null) {
                        int textureId3 = glTextureFrameBuffer2.getTextureId();
                        RunnableC626700ObJ runnableC626700ObJ4 = this.b;
                        CameraVideoCapturer cameraVideoCapturer17 = runnableC626700ObJ4.b;
                        cameraVideoCapturer11.pushVideoFrame(textureId3, false, cameraVideoCapturer17.mOutWidth, cameraVideoCapturer17.mOutHeight, cameraVideoCapturer17.n, cameraVideoCapturer17.r, jNanoTime, null, runnableC626700ObJ4.a, null);
                        return;
                    }
                    if (this.b.b.y || (glTextureFrameBuffer = (cameraVideoCapturer10 = this.b.b).v) == null) {
                        return;
                    }
                    int textureId4 = glTextureFrameBuffer.getTextureId();
                    RunnableC626700ObJ runnableC626700ObJ5 = this.b;
                    CameraVideoCapturer cameraVideoCapturer18 = runnableC626700ObJ5.b;
                    cameraVideoCapturer10.pushVideoFrame(textureId4, false, cameraVideoCapturer18.mOutWidth, cameraVideoCapturer18.mOutHeight, cameraVideoCapturer18.n, cameraVideoCapturer18.r, jNanoTime, null, runnableC626700ObJ5.a, null);
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.liv2.cap.CameraVideoCapturer$9", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            AVLog.logToIODevice2(6, "CameraVideoCapturer", th.getMessage(), (Throwable) null, 17, 10000);
        }
    }

    public RunnableC626700ObJ(CameraVideoCapturer cameraVideoCapturer, long j) {
        this.b = cameraVideoCapturer;
        this.a = j;
    }
}
