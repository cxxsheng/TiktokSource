package com.byted.cast.engine;

import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.view.SurfaceHolder;
import com.GlobalProxyLancet;
import com.byted.cast.engine.VoipEngine;
import com.byted.cast.sdk.RTCMediaKind;
import com.byted.cast.sdk.RTCVideoRender;
import com.byted.cast.sdk.log.Logger;
import com.byted.cast.sdk.log.LoggerManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes30.dex */
public class VoipVideoRender implements GLSurfaceView.Renderer, VoipEngine.OnVoipStreamEventListener {
    public WeakReference<GLSurfaceView> mGLSurfaceView;
    public Handler mHandler;
    public boolean mIsPublished;
    public boolean mIsSubscribed;
    public boolean mIsWaitSubscribe;
    public Logger mLogger;
    public String mMirrorId;
    public RTCVideoRender.StatusListener mStatusListener;
    public long mRenderContext = -1;
    public String mUserId = "";
    public RTCMediaKind mMediaKind = RTCMediaKind.INVALID;
    public int mPreferedLayer = 1;
    public VoipEngine mVoipEngine = new VoipEngine(null);
    public AtomicInteger mInvalidateCounter = new AtomicInteger(0);

    public static void android_view_SurfaceHolder_fork_by_transmit_addCallback(SurfaceHolder surfaceHolder, SurfaceHolder.Callback callback) {
        if (callback != null) {
            CallbackContextCarrier.captureAndSet(callback);
        }
        surfaceHolder.addCallback(callback);
    }

    private native void draw(long j);

    private native void init(long j);

    private native void resize(long j, int i, int i2);

    private native void unbind(long j);

    public native void bind(long j, String str, int i);

    public native long create(String str);

    public native void destroy(long j);

    @Override // com.byted.cast.engine.VoipEngine.OnVoipStreamEventListener
    public void onStreamSubscribed(String str, RTCMediaKind rTCMediaKind) {
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipStreamEventListener
    public void onStreamUnsubscribed(String str, RTCMediaKind rTCMediaKind) {
    }

    public RTCMediaKind getMediaKind() {
        return this.mMediaKind;
    }

    public long getRenderContext() {
        return this.mRenderContext;
    }

    public String getUserId() {
        return this.mUserId;
    }

    public boolean isSubscribed() {
        if (isSetSource() && this.mIsSubscribed) {
            return true;
        }
        return false;
    }

    private void invalidate() {
        GLSurfaceView gLSurfaceView = this.mGLSurfaceView.get();
        if (gLSurfaceView != null) {
            this.mInvalidateCounter.incrementAndGet();
            gLSurfaceView.requestRender();
        }
    }

    public boolean isSetSource() {
        String str = this.mUserId;
        if (str != null && !"".equals(str) && this.mMediaKind != RTCMediaKind.INVALID) {
            return true;
        }
        return false;
    }

    public boolean clearSource() {
        long j = this.mRenderContext;
        if (j != -1) {
            unbind(j);
        }
        if (isSetSource()) {
            Logger logger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getContextTag());
            sb.append("clearSource");
            logger.i("VoipVideoRender", StringBuilderCache.release(sb));
            unsubscribe();
            this.mUserId = "";
            this.mMediaKind = RTCMediaKind.INVALID;
        }
        this.mIsPublished = false;
        this.mStatusListener = null;
        return true;
    }

    public String getContextTag() {
        return "[" + hashCode() + "][" + this.mRenderContext + "][" + this.mUserId + "][" + this.mMediaKind.toString() + "] ";
    }

    public boolean subscribe() {
        if (!isSetSource()) {
            Logger logger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getContextTag());
            sb.append("subscribe failed, video source is not set");
            logger.e("VoipVideoRender", StringBuilderCache.release(sb));
            return false;
        }
        if (this.mIsSubscribed) {
            return true;
        }
        if (this.mIsPublished) {
            Logger logger2 = this.mLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getContextTag());
            sb2.append("subscribe");
            logger2.i("VoipVideoRender", StringBuilderCache.release(sb2));
            return true;
        }
        this.mIsWaitSubscribe = true;
        return true;
    }

    public boolean unsubscribe() {
        if (!isSetSource()) {
            Logger logger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getContextTag());
            sb.append("unsubscribe failed, video source is not set");
            logger.e("VoipVideoRender", StringBuilderCache.release(sb));
            return false;
        }
        if (this.mIsSubscribed) {
            Logger logger2 = this.mLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getContextTag());
            sb2.append("unsubscribe");
            logger2.i("VoipVideoRender", StringBuilderCache.release(sb2));
        }
        this.mIsWaitSubscribe = false;
        this.mIsSubscribed = false;
        return true;
    }

    public void notifyVideoSimulcasted(final int i) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.engine.VoipVideoRender.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCVideoRender.StatusListener statusListener = VoipVideoRender.this.mStatusListener;
                if (statusListener != null) {
                    statusListener.onVideoSimulcasted(i);
                }
            }
        });
    }

    public void notifyVideoStatusChanged(final boolean z) {
        this.mHandler.post(new Runnable() { // from class: com.byted.cast.engine.VoipVideoRender.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                RTCVideoRender.StatusListener statusListener = VoipVideoRender.this.mStatusListener;
                if (statusListener != null) {
                    statusListener.onVideoStatusChanged(z);
                }
            }
        });
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        Logger logger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getContextTag());
        sb.append("onDrawFrame");
        logger.i("VoipVideoRender", StringBuilderCache.release(sb));
        if (this.mRenderContext != -1 && isSetSource() && this.mInvalidateCounter.get() > 0) {
            this.mInvalidateCounter.decrementAndGet();
            draw(this.mRenderContext);
        }
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipStreamEventListener
    public void onStreamUnpublished(String str, RTCMediaKind rTCMediaKind) {
        this.mIsPublished = false;
        notifyVideoStatusChanged(false);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        Logger logger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getContextTag());
        sb.append("onSurfaceCreated");
        logger.i("VoipVideoRender", StringBuilderCache.release(sb));
        long j = this.mRenderContext;
        if (j != -1) {
            init(j);
        }
    }

    public VoipVideoRender(GLSurfaceView gLSurfaceView, final String str) {
        this.mMirrorId = str;
        Logger logger = LoggerManager.getLogger(str);
        this.mLogger = logger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoipVideoRender construct  ");
        sb.append(gLSurfaceView.toString());
        logger.i("VoipVideoRender", StringBuilderCache.release(sb));
        this.mGLSurfaceView = new WeakReference<>(gLSurfaceView);
        android_view_SurfaceHolder_fork_by_transmit_addCallback(gLSurfaceView.getHolder(), new SurfaceHolder.Callback() { // from class: com.byted.cast.engine.VoipVideoRender.1
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_byted_cast_engine_VoipVideoRender$1_fork_by_transmit_surfaceCreated(surfaceHolder);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                Logger logger2 = VoipVideoRender.this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(VoipVideoRender.this.getContextTag());
                sb2.append("surfaceDestroyed -> context destroyed !");
                logger2.i("VoipVideoRender", StringBuilderCache.release(sb2));
                VoipVideoRender voipVideoRender = VoipVideoRender.this;
                voipVideoRender.mVoipEngine.removeVideoRender(voipVideoRender);
                VoipVideoRender voipVideoRender2 = VoipVideoRender.this;
                long j = voipVideoRender2.mRenderContext;
                if (j != -1) {
                    voipVideoRender2.destroy(j);
                    VoipVideoRender.this.mRenderContext = -1L;
                }
            }

            public void com_byted_cast_engine_VoipVideoRender$1_fork_by_transmit_surfaceCreated(SurfaceHolder surfaceHolder) {
                VoipVideoRender voipVideoRender = VoipVideoRender.this;
                voipVideoRender.mRenderContext = voipVideoRender.create(str);
                Logger logger2 = VoipVideoRender.this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(VoipVideoRender.this.getContextTag());
                sb2.append("surfaceCreated -> context created !");
                logger2.i("VoipVideoRender", StringBuilderCache.release(sb2));
                VoipVideoRender voipVideoRender2 = VoipVideoRender.this;
                voipVideoRender2.mVoipEngine.addVideoRender(voipVideoRender2);
                if (VoipVideoRender.this.isSetSource()) {
                    VoipVideoRender voipVideoRender3 = VoipVideoRender.this;
                    voipVideoRender3.bind(voipVideoRender3.mRenderContext, voipVideoRender3.mUserId, voipVideoRender3.mMediaKind.value());
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                Logger logger2 = VoipVideoRender.this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(VoipVideoRender.this.getContextTag());
                sb2.append("surfaceChanged -> ");
                sb2.append(i2);
                sb2.append("x");
                sb2.append(i3);
                logger2.i("VoipVideoRender", StringBuilderCache.release(sb2));
            }
        });
        this.mVoipEngine.addOnVoipStreamEventListener(this);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VoipVideoRender_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipStreamEventListener
    public void onStreamPublished(String str, RTCMediaKind rTCMediaKind, int i) {
        this.mIsPublished = true;
        notifyVideoStatusChanged(true);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        Logger logger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getContextTag());
        sb.append("onSurfaceChanged: ");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        logger.i("VoipVideoRender", StringBuilderCache.release(sb));
        long j = this.mRenderContext;
        if (j != -1) {
            resize(j, i, i2);
        }
    }

    public boolean setSource(String str, RTCMediaKind rTCMediaKind, RTCVideoRender.StatusListener statusListener) {
        if (str != null && !"".equals(str) && rTCMediaKind != RTCMediaKind.INVALID) {
            this.mUserId = str;
            this.mMediaKind = rTCMediaKind;
            this.mStatusListener = statusListener;
            Logger logger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getContextTag());
            sb.append("setSource");
            logger.i("VoipVideoRender", StringBuilderCache.release(sb));
            long j = this.mRenderContext;
            if (j != -1) {
                bind(j, this.mUserId, this.mMediaKind.value());
                return true;
            }
            return true;
        }
        Logger logger2 = this.mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getContextTag());
        sb2.append("setSource failed, invalid params: ");
        sb2.append(str);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(rTCMediaKind.toString());
        logger2.i("VoipVideoRender", StringBuilderCache.release(sb2));
        return false;
    }
}
