package X;

import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.xrsdk_api.base.ab.XrUseSurfaceViewExp;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.realx.video.EglBase;
import com.bytedance.realx.video.GlRectDrawer;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.TextureBufferImpl;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.opengl.YuvConverter;
import com.ss.bytertc.engine.data.VideoBufferType;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.mediaio.SurfaceEglRender;
import com.ss.bytertc.engine.mediaio.TextureEglRenderer;
import com.ss.bytertc.engine.video.IVideoFrame;
import com.ss.bytertc.engine.video.IVideoSink;
import com.ss.bytertc.engine.video.converter.WebRTCConverter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class TextureViewSurfaceTextureListenerC2362791HUk implements IVideoSink, TextureBufferImpl.ToI420Interface, TextureView.SurfaceTextureListener, View.OnLayoutChangeListener {
    public final C1828450xZY a;
    public boolean b;
    public TextureEglRenderer c = new TextureEglRenderer("rtc-video-sink");
    public SurfaceEglRender d;
    public Looper e;
    public long f;
    public YuvConverter g;

    @Override // com.ss.bytertc.engine.video.IVideoSink
    public final int getRenderElapse() {
        return 0;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    public final boolean LIZ() {
        TextureView innerTextureView;
        Float fValueOf;
        TextureEglRenderer textureEglRenderer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xr/sink, RTCRenderVideoSink onStart...");
        sb.append(ThreadMethodProxy.currentThread().getName());
        IMLog.i(StringBuilderCache.release(sb));
        synchronized (this) {
            TextureEglRenderer textureEglRenderer2 = this.c;
            if (textureEglRenderer2 != null) {
                textureEglRenderer2.init(null, EglBase.CONFIG_PLAIN, new GlRectDrawer());
            }
            TextureEglRenderer textureEglRenderer3 = this.c;
            if (textureEglRenderer3 != null) {
                textureEglRenderer3.setSurfaceTextureListener(this);
            }
            C1828450xZY c1828450xZY = this.a;
            if (c1828450xZY != null && (innerTextureView = c1828450xZY.getInnerTextureView()) != null) {
                TextureEglRenderer textureEglRenderer4 = this.c;
                if (textureEglRenderer4 != null) {
                    textureEglRenderer4.bind(innerTextureView, null);
                }
                Float fValueOf2 = Float.valueOf(innerTextureView.getMeasuredHeight());
                if (innerTextureView.isShown() && fValueOf2 != null && !Intrinsics.areEqual(fValueOf2, 0.0f) && (fValueOf = Float.valueOf(innerTextureView.getMeasuredWidth() / fValueOf2.floatValue())) != null && (textureEglRenderer = this.c) != null) {
                    textureEglRenderer.setLayoutAspectRatio(fValueOf.floatValue());
                }
            }
            if (XrUseSurfaceViewExp.LIZIZ()) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1HUl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SurfaceView innerSurfaceView;
                        SurfaceEglRender surfaceEglRender;
                        SurfaceEglRender surfaceEglRender2 = this.a.d;
                        if (surfaceEglRender2 != null) {
                            surfaceEglRender2.init(null, EglBase.CONFIG_PLAIN, new GlRectDrawer());
                        }
                        C1828450xZY c1828450xZY2 = this.a.a;
                        if (c1828450xZY2 != null && (innerSurfaceView = c1828450xZY2.getInnerSurfaceView()) != null && (surfaceEglRender = this.a.d) != null) {
                            surfaceEglRender.bind(innerSurfaceView);
                        }
                    }
                });
            }
            C1828450xZY c1828450xZY2 = this.a;
            if (c1828450xZY2 != null) {
                c1828450xZY2.addOnLayoutChangeListener(this);
            }
        }
        this.b = true;
        return true;
    }

    @Override // com.ss.avframework.buffer.TextureBufferImpl.ToI420Interface
    public final VideoFrame.I420Buffer toI420(VideoFrame.TextureBuffer textureBuffer) {
        if (this.g == null) {
            this.g = new YuvConverter();
        }
        YuvConverter yuvConverter = this.g;
        Intrinsics.checkNotNull(yuvConverter);
        VideoFrame.I420Buffer i420BufferConvert = yuvConverter.convert(textureBuffer);
        Intrinsics.checkNotNullExpressionValue(i420BufferConvert, "convert(...)");
        return i420BufferConvert;
    }

    @Override // com.ss.bytertc.engine.video.IVideoSink
    public final void onFrame(IVideoFrame frame) {
        com.bytedance.realx.video.VideoFrame videoFrameConvertByteI420Frame2WebrtcI420Frame;
        Intrinsics.checkNotNullParameter(frame, "frame");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            this.f = jCurrentTimeMillis;
        }
        if (!this.b) {
            return;
        }
        synchronized (this) {
            if (frame.bufferType() == VideoBufferType.GL_TEXTURE) {
                if (this.e == null) {
                    this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                }
                videoFrameConvertByteI420Frame2WebrtcI420Frame = WebRTCConverter.convertByteTexFrame2WebrtcTexFrame(frame, this.e);
            } else if (frame.pixelFormat() == VideoPixelFormat.I420) {
                videoFrameConvertByteI420Frame2WebrtcI420Frame = WebRTCConverter.convertByteI420Frame2WebrtcI420Frame(frame);
            }
            if (videoFrameConvertByteI420Frame2WebrtcI420Frame != null) {
                if (XrUseSurfaceViewExp.LIZIZ()) {
                    C1828450xZY c1828450xZY = this.a;
                    if (c1828450xZY != null && c1828450xZY.getUseSurface()) {
                        SurfaceEglRender surfaceEglRender = this.d;
                        if (surfaceEglRender != null) {
                            surfaceEglRender.onFrame(videoFrameConvertByteI420Frame2WebrtcI420Frame);
                        }
                    } else {
                        TextureEglRenderer textureEglRenderer = this.c;
                        if (textureEglRenderer != null) {
                            textureEglRenderer.onFrame(videoFrameConvertByteI420Frame2WebrtcI420Frame);
                        }
                    }
                } else {
                    TextureEglRenderer textureEglRenderer2 = this.c;
                    if (textureEglRenderer2 != null) {
                        textureEglRenderer2.onFrame(videoFrameConvertByteI420Frame2WebrtcI420Frame);
                    }
                }
                videoFrameConvertByteI420Frame2WebrtcI420Frame.release();
            }
        }
    }

    public TextureViewSurfaceTextureListenerC2362791HUk(C1828450xZY c1828450xZY, C1824290xSq c1824290xSq) {
        SurfaceEglRender surfaceEglRender;
        this.a = c1828450xZY;
        if (XrUseSurfaceViewExp.LIZIZ()) {
            surfaceEglRender = new SurfaceEglRender("rtc-video-sink-surface");
        } else {
            surfaceEglRender = null;
        }
        this.d = surfaceEglRender;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        SurfaceEglRender surfaceEglRender;
        com.ss.avframework.utils.ThreadUtils.checkIsOnMainThread();
        synchronized (this) {
            if (XrUseSurfaceViewExp.LIZIZ() && (surfaceEglRender = this.d) != null) {
                surfaceEglRender.setLayoutAspectRatio((i3 - i) / (i4 - i2));
            }
            TextureEglRenderer textureEglRenderer = this.c;
            if (textureEglRenderer != null) {
                textureEglRenderer.setLayoutAspectRatio((i3 - i) / (i4 - i2));
            }
        }
    }
}
