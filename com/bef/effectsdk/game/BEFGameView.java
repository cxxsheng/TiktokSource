package com.bef.effectsdk.game;

import X.C0XNL;
import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import com.bef.effectsdk.OpenGLUtils;
import com.bef.effectsdk.game.NativeInterface;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import java.nio.Buffer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.opengles.GL10;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class BEFGameView extends GLSurfaceView implements GLSurfaceView.Renderer, NativeInterface.NativeMessageListener {
    public AsyncContext _async_context;
    public long mAnimationInterval;
    public Queue<Runnable> mCacheMessages;
    public double mCurrentFps;
    public int mDstTexture;
    public int mFBO;
    public boolean mFirstLoopGuard;
    public long mFps;
    public String mGameBundlePath;
    public int mGlMatrixHandle;
    public int mGlPosHandle;
    public int mGlProgram;
    public int mGlTextureSampleHandle;
    public int mGlUvHandle;
    public long mHandle;
    public long mLastTickInNanoSeconds;
    public HashSet<MessageListener> mListeners;
    public float[] mMatrix;
    public boolean mMultipleTouchEnabled;
    public boolean mNativeInited;
    public int mSrcTexture;
    public long mStartTimeStampNanoSeconds;
    public boolean mSwallowTouches;
    public int[] mTouch_ids;
    public float[] mTouch_xs;
    public float[] mTouch_ys;

    public interface MessageListener {
        int onMsgReceived(long j, long j2, long j3, String str);
    }

    public void destroyBEFGame() {
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bef_effectsdk_game_BEFGameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public synchronized double getCurrentFps() {
        return this.mCurrentFps;
    }

    public synchronized boolean getNativeInited() {
        return this.mNativeInited;
    }

    public void pauseGame() {
        TimonTransmit.android_opengl_GLSurfaceView_queueEvent(this, new Runnable() { // from class: com.bef.effectsdk.game.BEFGameView.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                long j = BEFGameView.this.mHandle;
                if (j != 0) {
                    NativeInterface.pause(j);
                }
            }
        });
    }

    public void resumeGame() {
        TimonTransmit.android_opengl_GLSurfaceView_queueEvent(this, new Runnable() { // from class: com.bef.effectsdk.game.BEFGameView.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                long j = BEFGameView.this.mHandle;
                if (j != 0) {
                    NativeInterface.resume(j);
                }
            }
        });
    }

    public void deleteBuffers() {
        GLES20.glDeleteTextures(1, new int[]{this.mSrcTexture}, 0);
        GLES20.glDeleteTextures(1, new int[]{this.mDstTexture}, 0);
        GLES20.glDeleteBuffers(1, new int[]{this.mFBO}, 0);
    }

    public void initRenderObject() {
        int iLoadProgram = OpenGLUtils.loadProgram("attribute vec2 attUV;\nattribute vec2 attPosition;\nvarying vec2 textureCoord;\nuniform mat4 mvpMatrix;\n\nvoid main() {\n    gl_Position  = mvpMatrix * vec4(attPosition, 0.,1.);\n    textureCoord = attUV;\n}\n", "precision highp float;\n\nuniform sampler2D uTexture;\nvarying vec2 textureCoord;\nvoid main() {\n    gl_FragColor = texture2D(uTexture, textureCoord);\n}\n");
        this.mGlProgram = iLoadProgram;
        this.mGlUvHandle = GLES20.glGetAttribLocation(iLoadProgram, "attUV");
        this.mGlPosHandle = GLES20.glGetAttribLocation(this.mGlProgram, "attPosition");
        this.mGlMatrixHandle = GLES20.glGetUniformLocation(this.mGlProgram, "mvpMatrix");
        this.mGlTextureSampleHandle = GLES20.glGetUniformLocation(this.mGlProgram, "uTexture");
        getWidth();
        getHeight();
        this.mSrcTexture = RenderTextureUtils.generateBlankTexture(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
        this.mDstTexture = RenderTextureUtils.generateBlankTexture(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        int i = iArr[0];
        this.mFBO = i;
        GLES20.glBindFramebuffer(36160, i);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mDstTexture, 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public void renderTextureToView() {
        GLES20.glBindFramebuffer(36160, 0);
        int width = getWidth();
        int height = getHeight();
        GLES20.glViewport(0, 0, width, height);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glUseProgram(this.mGlProgram);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.mDstTexture);
        GLES20.glUniform1i(this.mGlTextureSampleHandle, 0);
        Matrix.setIdentityM(this.mMatrix, 0);
        GLES20.glUniformMatrix4fv(this.mGlMatrixHandle, 1, false, this.mMatrix, 0);
        GLES20.glEnableVertexAttribArray(this.mGlPosHandle);
        float f = height / 2.0f;
        GLES20.glVertexAttribPointer(this.mGlPosHandle, 2, 5126, false, 0, (Buffer) RenderTextureUtils.getVertexBufferWithParams(-1.0f, 1.0f, ((((width * 1.0f) / 720.0f) * 1280.0f) - f) / f, -1.0f));
        GLES20.glEnableVertexAttribArray(this.mGlUvHandle);
        GLES20.glVertexAttribPointer(this.mGlUvHandle, 2, 5126, false, 0, (Buffer) RenderTextureUtils.getUVBuffer());
        GLES20.glDrawArrays(5, 0, 4);
    }

    public void setNativeInited(boolean z) {
        this.mNativeInited = z;
    }

    public void setSwallowTouches(boolean z) {
        this.mSwallowTouches = z;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        super.surfaceDestroyed(surfaceHolder);
    }

    public class BEFGameContextFactory implements GLSurfaceView.EGLContextFactory {
        public int EGL_CONTEXT_CLIENT_VERSION;

        public BEFGameContextFactory() {
            this.EGL_CONTEXT_CLIENT_VERSION = 12440;
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{this.EGL_CONTEXT_CLIENT_VERSION, 2, 12344});
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            egl10.eglDestroyContext(eGLDisplay, eGLContext);
            if (BEFGameView.this.getNativeInited()) {
                BEFGameView.this.setNativeInited(false);
                NativeInterface.destroy(BEFGameView.this.mHandle);
                BEFGameView.this.deleteBuffers();
            }
        }
    }

    public int addMessageListener(MessageListener messageListener) {
        if (messageListener == null) {
            return 3;
        }
        this.mListeners.add(messageListener);
        return 0;
    }

    public int removeMessageListener(MessageListener messageListener) {
        if (messageListener == null) {
            return 3;
        }
        this.mListeners.remove(messageListener);
        return 0;
    }

    public void render(double d) {
        NativeInterface.setSize(this.mHandle, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
        renderGameToTexture(d);
        renderTextureToView();
    }

    public void setGameBundlePath(final String str) {
        TimonTransmit.android_opengl_GLSurfaceView_queueEvent(this, new Runnable() { // from class: com.bef.effectsdk.game.BEFGameView.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (BEFGameView.this.mGameBundlePath.equals(str)) {
                    return;
                }
                BEFGameView bEFGameView = BEFGameView.this;
                bEFGameView.mGameBundlePath = str;
                if (bEFGameView.getNativeInited()) {
                    NativeInterface.setGameBundlePath(BEFGameView.this.mHandle, str);
                    BEFGameView.this.mFirstLoopGuard = true;
                }
            }
        });
    }

    public void setFps(long j) {
        if (j >= 60) {
            this.mFps = 60L;
        } else {
            this.mFps = j;
        }
        long j2 = this.mFps;
        this.mCurrentFps = j2;
        this.mAnimationInterval = (long) ((1.0f / j2) * 1.0E9f);
    }

    public void renderGameToTexture(double d) {
        GLES20.glBindFramebuffer(36160, this.mFBO);
        GLES20.glViewport(0, 0, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        NativeInterface.processFrame(this.mHandle, this.mSrcTexture, this.mDstTexture, d);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public BEFGameView(Context context) {
        super(context);
        this.mGameBundlePath = "";
        this.mMatrix = new float[16];
        this.mFirstLoopGuard = true;
        this.mMultipleTouchEnabled = true;
        this.mTouch_ids = new int[10];
        this.mTouch_xs = new float[10];
        this.mTouch_ys = new float[10];
        setEGLContextClientVersion(2);
        setPreserveEGLContextOnPause(true);
        setEGLConfigChooser(8, 8, 8, 8, 16, 0);
        getHolder().setFormat(-3);
        setZOrderMediaOverlay(true);
        setEGLContextFactory(new BEFGameContextFactory());
        setRenderer(this);
        setRenderMode(1);
        this.mListeners = new HashSet<>();
        this.mCacheMessages = new LinkedList();
        setFps(60L);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) throws InterruptedException {
        if (getNativeInited() && !this.mGameBundlePath.isEmpty()) {
            if (this.mFirstLoopGuard) {
                this.mStartTimeStampNanoSeconds = System.nanoTime();
                this.mLastTickInNanoSeconds = System.nanoTime();
            }
            if (!this.mFirstLoopGuard) {
                while (!this.mCacheMessages.isEmpty()) {
                    this.mCacheMessages.poll().run();
                }
            }
            render((System.nanoTime() - this.mStartTimeStampNanoSeconds) / 1.0E9d);
            if (System.nanoTime() - this.mLastTickInNanoSeconds < this.mAnimationInterval) {
                try {
                    Thread.sleep((long) (((r7 - r2) * 1.0d) / 1000000.0d));
                } catch (Exception unused) {
                }
            }
            double dNanoTime = 1.0d / (((System.nanoTime() - this.mLastTickInNanoSeconds) * 1.0d) / 1.0E9d);
            this.mCurrentFps = dNanoTime;
            long j = this.mFps;
            if (dNanoTime >= j) {
                this.mCurrentFps = j;
            }
            this.mLastTickInNanoSeconds = System.nanoTime();
            this.mFirstLoopGuard = false;
        }
    }

    public boolean com_bef_effectsdk_game_BEFGameView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        if (pointerCount > 10) {
            pointerCount = 10;
        }
        for (int i = 0; i < pointerCount; i++) {
            this.mTouch_ids[i] = motionEvent.getPointerId(i);
            this.mTouch_xs[i] = motionEvent.getX(i);
            this.mTouch_ys[i] = motionEvent.getY(i);
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 5) {
                        if (action == 6) {
                            int action2 = motionEvent.getAction() >> 8;
                            if (this.mMultipleTouchEnabled || action2 == 0) {
                                convertTouchesToNormalizedPos(this.mTouch_xs, this.mTouch_ys, pointerCount);
                                final int[] iArr = {this.mTouch_ids[action2]};
                                final float[] fArr = {this.mTouch_xs[action2]};
                                final float[] fArr2 = {this.mTouch_ys[action2]};
                                TimonTransmit.android_opengl_GLSurfaceView_queueEvent(this, new Runnable() { // from class: com.bef.effectsdk.game.BEFGameView.9
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        NativeInterface.touchesEnd(BEFGameView.this.mHandle, iArr, fArr, fArr2);
                                    }
                                });
                                return true;
                            }
                        }
                    } else {
                        int action3 = motionEvent.getAction() >> 8;
                        if (this.mMultipleTouchEnabled || action3 == 0) {
                            convertTouchesToNormalizedPos(this.mTouch_xs, this.mTouch_ys, pointerCount);
                            final int[] iArr2 = {this.mTouch_ids[action3]};
                            final float[] fArr3 = {this.mTouch_xs[action3]};
                            final float[] fArr4 = {this.mTouch_ys[action3]};
                            TimonTransmit.android_opengl_GLSurfaceView_queueEvent(this, new Runnable() { // from class: com.bef.effectsdk.game.BEFGameView.5
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public void run() {
                                    NativeInterface.touchesBegin(BEFGameView.this.mHandle, iArr2, fArr3, fArr4);
                                }
                            });
                            return true;
                        }
                    }
                } else {
                    convertTouchesToNormalizedPos(this.mTouch_xs, this.mTouch_ys, pointerCount);
                    if (!this.mMultipleTouchEnabled) {
                        final int[] iArr3 = {this.mTouch_ids[0]};
                        final float[] fArr5 = {this.mTouch_xs[0]};
                        final float[] fArr6 = {this.mTouch_ys[0]};
                        TimonTransmit.android_opengl_GLSurfaceView_queueEvent(this, new Runnable() { // from class: com.bef.effectsdk.game.BEFGameView.7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                NativeInterface.touchesMove(BEFGameView.this.mHandle, iArr3, fArr5, fArr6);
                            }
                        });
                    } else {
                        for (int i2 = 0; i2 < pointerCount; i2++) {
                            final int[] iArr4 = {this.mTouch_ids[i2]};
                            final float[] fArr7 = {this.mTouch_xs[i2]};
                            final float[] fArr8 = {this.mTouch_ys[i2]};
                            TimonTransmit.android_opengl_GLSurfaceView_queueEvent(this, new Runnable() { // from class: com.bef.effectsdk.game.BEFGameView.8
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public void run() {
                                    NativeInterface.touchesMove(BEFGameView.this.mHandle, iArr4, fArr7, fArr8);
                                }
                            });
                        }
                        return true;
                    }
                }
                return this.mSwallowTouches;
            }
            convertTouchesToNormalizedPos(this.mTouch_xs, this.mTouch_ys, 1);
            final int[] iArr5 = {this.mTouch_ids[0]};
            final float[] fArr9 = {this.mTouch_xs[0]};
            final float[] fArr10 = {this.mTouch_ys[0]};
            TimonTransmit.android_opengl_GLSurfaceView_queueEvent(this, new Runnable() { // from class: com.bef.effectsdk.game.BEFGameView.10
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    NativeInterface.touchesEnd(BEFGameView.this.mHandle, iArr5, fArr9, fArr10);
                }
            });
            return true;
        }
        convertTouchesToNormalizedPos(this.mTouch_xs, this.mTouch_ys, 1);
        final int[] iArr6 = {this.mTouch_ids[0]};
        final float[] fArr11 = {this.mTouch_xs[0]};
        final float[] fArr12 = {this.mTouch_ys[0]};
        TimonTransmit.android_opengl_GLSurfaceView_queueEvent(this, new Runnable() { // from class: com.bef.effectsdk.game.BEFGameView.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                NativeInterface.touchesBegin(BEFGameView.this.mHandle, iArr6, fArr11, fArr12);
            }
        });
        return true;
    }

    public static boolean com_bef_effectsdk_game_BEFGameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BEFGameView bEFGameView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(bEFGameView.com_bef_effectsdk_game_BEFGameView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, bEFGameView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.mStartTimeStampNanoSeconds = System.nanoTime();
        this.mLastTickInNanoSeconds = System.nanoTime();
        long[] jArr = new long[2];
        NativeInterface.createHandle(jArr);
        long j = jArr[0];
        this.mHandle = j;
        NativeInterface.init(j, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
        NativeInterface.addMessageListener(this.mHandle, this);
        initRenderObject();
        setNativeInited(true);
        if (!this.mGameBundlePath.isEmpty()) {
            NativeInterface.setGameBundlePath(this.mHandle, this.mGameBundlePath);
        }
    }

    public void convertTouchesToNormalizedPos(float[] fArr, float[] fArr2, int i) {
        float width = getWidth();
        float f = ((width * 1.0f) / 720.0f) * 1280.0f;
        float height = getHeight() - f;
        for (int i2 = 0; i2 < i; i2++) {
            float f2 = fArr[i2];
            float f3 = fArr2[i2];
            fArr[i2] = ((f2 * 2.0f) / width) - 1.0f;
            fArr2[i2] = 1.0f - (((f3 - height) * 2.0f) / f);
        }
    }

    public int postMessage(final long j, final long j2, final long j3, final String str) {
        TimonTransmit.android_opengl_GLSurfaceView_queueEvent(this, new Runnable() { // from class: com.bef.effectsdk.game.BEFGameView.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BEFGameView.this.mCacheMessages.add(new Runnable() { // from class: com.bef.effectsdk.game.BEFGameView.2.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        NativeInterface.postMessage(BEFGameView.this.mHandle, j, j2, j3, str);
                    }
                });
            }
        });
        return 0;
    }

    @Override // com.bef.effectsdk.game.NativeInterface.NativeMessageListener
    public int nativeOnMsgReceived(long j, long j2, long j3, String str) {
        Iterator<MessageListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().onMsgReceived(j, j2, j3, str);
        }
        return 0;
    }
}
