package com.bef.effectsdk.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bef.effectsdk.AssetResourceFinder;
import com.bef.effectsdk.GLTextureView;
import com.bef.effectsdk.ResourceFinder;
import com.bef.effectsdk.message.MessageCenter;
import com.bef.effectsdk.view.ViewControllerInterface;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes48.dex */
public class BEFView extends GLTextureView implements GLSurfaceView.Renderer, ViewControllerInterface.NativeMessageListener, MessageCenter.Listener {
    public String mAdBundlePath;
    public AssetResourceFinder mAssetResourceFinder;
    public long mAttachedEffect;
    public Queue<Runnable> mCacheMessages;
    public boolean mDestroyed;
    public long mHandle;
    public long mLastAttachedEffect;
    public long mLastTickInNanoSeconds;
    public HashSet<MessageListener> mListeners;
    public float[] mMatrix;
    public boolean mMultipleTouchEnabled;
    public boolean mNativeInited;
    public Builder.Params mParams;
    public int mSourceTexture;
    public int[] mTouch_ids;
    public float[] mTouch_xs;
    public float[] mTouch_ys;

    /* loaded from: classes31.dex */
    public enum BEFViewSceneKey {
        SHOOT,
        LIVE,
        LIVE_OGC,
        GAME,
        M10N
    }

    /* loaded from: classes9.dex */
    public enum FitMode {
        FIT_WIDTH,
        FIT_HEIGHT,
        FILL_SCREEN,
        FIT_WIDTH_BOTTOM,
        NO_CLIP
    }

    /* loaded from: classes31.dex */
    public interface MessageListener {
        void onMessageReceived(long j, long j2, long j3, String str);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
    }

    @Override // com.bef.effectsdk.GLTextureView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bef_effectsdk_view_BEFView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static class Color {
        public float a;
        public float b;
        public float g;
        public float r;

        public float alpha() {
            return this.a;
        }

        public float blue() {
            return this.b;
        }

        public float green() {
            return this.g;
        }

        public float red() {
            return this.r;
        }

        public Color() {
            setColor(0.0f, 0.0f, 0.0f, 0.0f);
        }

        public Color(float f, float f2, float f3, float f4) {
            setColor(f, f2, f3, f4);
        }

        public void setColor(float f, float f2, float f3, float f4) {
            this.r = f;
            this.g = f2;
            this.b = f3;
            this.a = f4;
        }
    }

    public boolean getNativeInited() {
        return this.mNativeInited;
    }

    @Override // com.bef.effectsdk.GLTextureView
    public void onExitContext() {
        destoryRender();
    }

    @Override // com.bef.effectsdk.GLTextureView
    public void onDestroy() {
        if (this.mDestroyed) {
            return;
        }
        queueEvent(new Runnable() { // from class: com.bef.effectsdk.view.BEFView.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BEFView.this.destoryRender();
            }
        });
        super.onDestroy();
        this.mDestroyed = true;
    }

    @Override // com.bef.effectsdk.GLTextureView
    public void onPause() {
        if (this.mDestroyed) {
            return;
        }
        queueEvent(new Runnable() { // from class: com.bef.effectsdk.view.BEFView.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BEFView bEFView = BEFView.this;
                Builder.Params params = bEFView.mParams;
                if (params.mSceneKey != BEFViewSceneKey.GAME && !params.mKeepStatusAtPause) {
                    bEFView.destoryRender();
                } else {
                    ViewControllerInterface.onPause(bEFView.mHandle);
                }
            }
        });
        super.onPause();
    }

    @Override // com.bef.effectsdk.GLTextureView
    public void onResume() {
        if (this.mDestroyed) {
            return;
        }
        super.onResume();
        queueEvent(new Runnable() { // from class: com.bef.effectsdk.view.BEFView.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (!BEFView.this.getNativeInited()) {
                    BEFView.this.initRender();
                } else {
                    ViewControllerInterface.onResume(BEFView.this.mHandle);
                }
            }
        });
    }

    /* renamed from: com.bef.effectsdk.view.BEFView$12, reason: invalid class name */
    /* loaded from: classes9.dex */
    public static /* synthetic */ class AnonymousClass12 {
        public static final /* synthetic */ int[] $SwitchMap$com$bef$effectsdk$view$BEFView$FitMode;

        static {
            int[] iArr = new int[FitMode.values().length];
            $SwitchMap$com$bef$effectsdk$view$BEFView$FitMode = iArr;
            try {
                iArr[FitMode.FIT_WIDTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$bef$effectsdk$view$BEFView$FitMode[FitMode.FIT_HEIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$bef$effectsdk$view$BEFView$FitMode[FitMode.FILL_SCREEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$bef$effectsdk$view$BEFView$FitMode[FitMode.NO_CLIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes31.dex */
    public static final class Builder {
        public Params mParams = new Params();

        public static Builder obtain() {
            Builder builder = new Builder();
            Params params = builder.mParams;
            params.mRenderWidth = OpenOptimizeTakePhotoMaxW.OPTION_W;
            params.mRenderHeight = OpenOptimizeTakePhotoMaxH.OPTION_H;
            params.mFPS = 30.0d;
            params.mFitMode = FitMode.FILL_SCREEN;
            params.mResourceFinder = null;
            params.mSceneKey = BEFViewSceneKey.SHOOT;
            params.mNeglectTouchEvent = false;
            params.mKeepStatusAtPause = false;
            return builder;
        }

        public class Params {
            public double mFPS;
            public FitMode mFitMode;
            public boolean mKeepStatusAtPause;
            public boolean mNeglectTouchEvent;
            public int mRenderHeight;
            public int mRenderWidth;
            public ResourceFinder mResourceFinder;
            public BEFViewSceneKey mSceneKey;

            public Params() {
            }
        }

        public Builder setFPS(double d) {
            this.mParams.mFPS = d;
            return this;
        }

        public Builder setFitMode(FitMode fitMode) {
            this.mParams.mFitMode = fitMode;
            return this;
        }

        public Builder setKeepStatusAtPause(boolean z) {
            this.mParams.mKeepStatusAtPause = z;
            return this;
        }

        public Builder setNeglectTouchEvent(boolean z) {
            this.mParams.mNeglectTouchEvent = z;
            return this;
        }

        public Builder setResourceFinder(ResourceFinder resourceFinder) {
            this.mParams.mResourceFinder = resourceFinder;
            return this;
        }

        public Builder setSceneKey(BEFViewSceneKey bEFViewSceneKey) {
            this.mParams.mSceneKey = bEFViewSceneKey;
            return this;
        }

        public BEFView build(Context context) {
            BEFView bEFView = new BEFView(context);
            bEFView.setParams(this.mParams);
            return bEFView;
        }

        public Builder setRenderSize(int i, int i2) {
            Params params = this.mParams;
            params.mRenderWidth = i;
            params.mRenderHeight = i2;
            return this;
        }

        public BEFView build(Context context, AttributeSet attributeSet) {
            BEFView bEFView = new BEFView(context, attributeSet);
            bEFView.setParams(this.mParams);
            return bEFView;
        }
    }

    public void destoryRender() {
        if (getNativeInited()) {
            setNativeInited(false);
            ResourceFinder resourceFinder = this.mParams.mResourceFinder;
            if (resourceFinder != null) {
                resourceFinder.release(this.mHandle);
            }
            AssetResourceFinder assetResourceFinder = this.mAssetResourceFinder;
            if (assetResourceFinder != null) {
                assetResourceFinder.release(0L);
            }
            ViewControllerInterface.removeMessageListener(this.mHandle, this);
            ViewControllerInterface.destroy(this.mHandle);
            this.mHandle = 0L;
            ViewControllerInterface.deleteTexture(this.mSourceTexture);
            this.mSourceTexture = 0;
            MessageCenter.removeListener(this);
            MessageCenter.destroy();
            this.mLastAttachedEffect = 0L;
        }
    }

    public void initRender() {
        setNativeInited(false);
        long j = this.mHandle;
        if (j != 0) {
            try {
                ViewControllerInterface.destroy(j);
                this.mHandle = 0L;
            } catch (Exception unused) {
            }
        }
        int i = this.mSourceTexture;
        if (i > 0) {
            ViewControllerInterface.deleteTexture(i);
        }
        if (this.mHandle == 0) {
            long[] jArr = new long[2];
            ViewControllerInterface.createHandle(jArr, this.mParams.mSceneKey.ordinal());
            long j2 = jArr[0];
            this.mHandle = j2;
            ResourceFinder resourceFinder = this.mParams.mResourceFinder;
            if (resourceFinder != null) {
                ViewControllerInterface.setResourceFinder(j2, resourceFinder.createNativeResourceFinder(j2), 0L);
            } else {
                ViewControllerInterface.setResourceFinder(j2, 0L, 0L);
            }
            long j3 = this.mHandle;
            Builder.Params params = this.mParams;
            ViewControllerInterface.init(j3, params.mRenderWidth, params.mRenderHeight);
        }
        ViewControllerInterface.addMessageListener(this.mHandle, this);
        MessageCenter.init();
        MessageCenter.addListener(this);
        this.mLastTickInNanoSeconds = System.nanoTime();
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        int[] iArr3 = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        Builder.Params params2 = this.mParams;
        GLES20.glTexImage2D(3553, 0, 6408, params2.mRenderWidth, params2.mRenderHeight, 0, 6408, 5121, null);
        GLES20.glBindTexture(3553, 0);
        GLES20.glGetIntegerv(36006, iArr3, 0);
        GLES20.glGenFramebuffers(1, iArr2, 0);
        GLES20.glBindFramebuffer(36160, iArr2[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr[0], 0);
        Builder.Params params3 = this.mParams;
        GLES20.glViewport(0, 0, params3.mRenderWidth, params3.mRenderHeight);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glBindFramebuffer(36160, iArr3[0]);
        GLES20.glDeleteFramebuffers(1, iArr2, 0);
        this.mSourceTexture = iArr[0];
        String str = this.mAdBundlePath;
        if (str != "") {
            ViewControllerInterface.setStickerPath(this.mHandle, str);
        }
        this.mLastAttachedEffect = 0L;
        setNativeInited(true);
    }

    public void setNativeInited(boolean z) {
        this.mNativeInited = z;
    }

    public void setParams(Builder.Params params) {
        this.mParams = params;
    }

    public synchronized void attachEffect(long j) {
        this.mAttachedEffect = j;
    }

    public synchronized void setStickerPath(final String str) {
        queueEvent(new Runnable() { // from class: com.bef.effectsdk.view.BEFView.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (BEFView.this.getNativeInited()) {
                    BEFView bEFView = BEFView.this;
                    String str2 = str;
                    bEFView.mAdBundlePath = str2;
                    ViewControllerInterface.setStickerPath(bEFView.mHandle, str2);
                }
            }
        });
    }

    public synchronized int addMessageListener(MessageListener messageListener) {
        if (messageListener == null) {
            return -1;
        }
        this.mListeners.add(messageListener);
        return 0;
    }

    public synchronized int removeMessageListener(MessageListener messageListener) {
        if (messageListener == null) {
            return -1;
        }
        this.mListeners.remove(messageListener);
        return 0;
    }

    public synchronized boolean setExternalTouchEvent(MotionEvent motionEvent) {
        if (getNativeInited() && this.mAdBundlePath != "") {
            dealWithTouches(motionEvent);
            return true;
        }
        return false;
    }

    public BEFView(Context context) {
        super(context);
        this.mAdBundlePath = "";
        this.mMatrix = new float[16];
        this.mTouch_ids = new int[10];
        this.mTouch_xs = new float[10];
        this.mTouch_ys = new float[10];
        this.mMultipleTouchEnabled = true;
        init(context);
    }

    private void init(Context context) {
        setPreserveEGLContextOnPause(true);
        setEGLConfigChooser(8, 8, 8, 8, 16, 0);
        setRenderer(this);
        setRenderMode(1);
        this.mListeners = new HashSet<>();
        this.mCacheMessages = new LinkedList();
        AssetResourceFinder assetResourceFinder = new AssetResourceFinder(context.getAssets(), "");
        this.mAssetResourceFinder = assetResourceFinder;
        assetResourceFinder.createNativeResourceFinder(0L);
        this.mDestroyed = false;
    }

    public boolean com_bef_effectsdk_view_BEFView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        if (getNativeInited() && this.mAdBundlePath != "" && !this.mParams.mNeglectTouchEvent) {
            dealWithTouches(motionEvent);
            ((ViewGroup) getParent()).requestDisallowInterceptTouchEvent(true);
            return true;
        }
        return false;
    }

    private void dealWithTouches(MotionEvent motionEvent) {
        final int pointerCount = motionEvent.getPointerCount();
        if (pointerCount > 10) {
            pointerCount = 10;
        }
        for (int i = 0; i < pointerCount; i++) {
            this.mTouch_ids[i] = motionEvent.getPointerId(i);
            this.mTouch_xs[i] = motionEvent.getX(i);
            this.mTouch_ys[i] = motionEvent.getY(i);
        }
        convertTouchesToNormalizedPos(this.mTouch_xs, this.mTouch_ys, pointerCount);
        int actionIndex = motionEvent.getActionIndex();
        if (this.mMultipleTouchEnabled || actionIndex == 0) {
            int action = motionEvent.getAction() & 255;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 5) {
                            if (action != 6) {
                                return;
                            }
                        }
                    } else {
                        final int[] iArr = new int[pointerCount];
                        final float[] fArr = new float[pointerCount];
                        final float[] fArr2 = new float[pointerCount];
                        for (int i2 = 0; i2 < pointerCount; i2++) {
                            iArr[i2] = this.mTouch_ids[i2];
                            fArr[i2] = this.mTouch_xs[i2];
                            fArr2[i2] = this.mTouch_ys[i2];
                        }
                        queueEvent(new Runnable() { // from class: com.bef.effectsdk.view.BEFView.4
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                ViewControllerInterface.touchMoveEvent(BEFView.this.mHandle, iArr, fArr, fArr2, pointerCount);
                            }
                        });
                        return;
                    }
                }
                final int[] iArr2 = {this.mTouch_ids[actionIndex]};
                final float[] fArr3 = {this.mTouch_xs[actionIndex]};
                final float[] fArr4 = {this.mTouch_ys[actionIndex]};
                queueEvent(new Runnable() { // from class: com.bef.effectsdk.view.BEFView.5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        ViewControllerInterface.touchEndEvent(BEFView.this.mHandle, iArr2, fArr3, fArr4, pointerCount);
                    }
                });
                return;
            }
            final int[] iArr3 = {this.mTouch_ids[actionIndex]};
            final float[] fArr5 = {this.mTouch_xs[actionIndex]};
            final float[] fArr6 = {this.mTouch_ys[actionIndex]};
            queueEvent(new Runnable() { // from class: com.bef.effectsdk.view.BEFView.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ViewControllerInterface.touchBeginEvent(BEFView.this.mHandle, iArr3, fArr5, fArr6, pointerCount);
                }
            });
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) throws InterruptedException {
        if (!getNativeInited()) {
            return;
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        long j = this.mAttachedEffect;
        if (j != this.mLastAttachedEffect) {
            ViewControllerInterface.attachEffect(this.mHandle, j);
            this.mLastAttachedEffect = this.mAttachedEffect;
        }
        long jNanoTime = System.nanoTime() - this.mLastTickInNanoSeconds;
        double d = (1.0d / this.mParams.mFPS) * 1.0E9d;
        double d2 = jNanoTime;
        if (d2 < d) {
            try {
                Thread.sleep((long) (((d - d2) * 1.0d) / 1000000.0d));
            } catch (Exception unused) {
            }
        }
        this.mLastTickInNanoSeconds = System.nanoTime();
        while (!this.mCacheMessages.isEmpty()) {
            this.mCacheMessages.poll().run();
        }
        double dNanoTime = System.nanoTime() / 1.0E9d;
        int width = getWidth();
        int height = getHeight();
        Matrix.setIdentityM(this.mMatrix, 0);
        Builder.Params params = this.mParams;
        RectF rectF = new RectF(0.0f, 0.0f, params.mRenderWidth, params.mRenderHeight);
        float f = width;
        RectF rectF2 = new RectF(0.0f, 0.0f, f, height);
        PointF pointFFitResolution = fitResolution(new PointF(0.0f, 0.0f), rectF, rectF2, this.mParams.mFitMode);
        Builder.Params params2 = this.mParams;
        PointF pointFFitResolution2 = fitResolution(new PointF(params2.mRenderWidth, params2.mRenderHeight), rectF, rectF2, this.mParams.mFitMode);
        if (this.mParams.mFitMode == FitMode.FIT_WIDTH_BOTTOM) {
            pointFFitResolution = new PointF(0.0f, 0.0f);
            Builder.Params params3 = this.mParams;
            pointFFitResolution2 = new PointF(f, (params3.mRenderHeight * width) / params3.mRenderWidth);
        }
        float f2 = pointFFitResolution.x;
        float f3 = pointFFitResolution.y;
        float[] fArr = {f2, f3, pointFFitResolution2.x - f2, pointFFitResolution2.y - f3};
        long j2 = this.mHandle;
        int i = this.mSourceTexture;
        Builder.Params params4 = this.mParams;
        ViewControllerInterface.processFrame(j2, i, params4.mRenderWidth, params4.mRenderHeight, this.mMatrix, fArr, dNanoTime);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        initRender();
    }

    public synchronized void setRenderCacheData(final String str, final String str2) {
        queueEvent(new Runnable() { // from class: com.bef.effectsdk.view.BEFView.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (BEFView.this.getNativeInited()) {
                    ViewControllerInterface.setRenderCacheData(BEFView.this.mHandle, str, str2);
                }
            }
        });
    }

    public synchronized void setRenderCacheTexture(final String str, final String str2) {
        queueEvent(new Runnable() { // from class: com.bef.effectsdk.view.BEFView.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (BEFView.this.getNativeInited()) {
                    ViewControllerInterface.setRenderCacheTexture(BEFView.this.mHandle, str, str2);
                }
            }
        });
    }

    public static boolean com_bef_effectsdk_view_BEFView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BEFView bEFView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(bEFView.com_bef_effectsdk_view_BEFView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, bEFView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public BEFView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mAdBundlePath = "";
        this.mMatrix = new float[16];
        this.mTouch_ids = new int[10];
        this.mTouch_xs = new float[10];
        this.mTouch_ys = new float[10];
        this.mMultipleTouchEnabled = true;
        init(context);
    }

    private void convertTouchesToNormalizedPos(float[] fArr, float[] fArr2, int i) {
        PointF pointFFitResolution;
        int width = getWidth();
        int height = getHeight();
        for (int i2 = 0; i2 < i; i2++) {
            float f = fArr[i2];
            float f2 = fArr2[i2];
            PointF pointF = new PointF(f, f2);
            float f3 = width;
            float f4 = height;
            RectF rectF = new RectF(0.0f, 0.0f, f3, f4);
            new PointF();
            FitMode fitMode = this.mParams.mFitMode;
            FitMode fitMode2 = FitMode.FILL_SCREEN;
            if (fitMode == fitMode2) {
                Builder.Params params = this.mParams;
                pointFFitResolution = fitResolution(pointF, rectF, new RectF(0.0f, 0.0f, params.mRenderWidth, params.mRenderHeight), FitMode.NO_CLIP);
            } else if (fitMode == FitMode.NO_CLIP) {
                Builder.Params params2 = this.mParams;
                pointFFitResolution = fitResolution(pointF, rectF, new RectF(0.0f, 0.0f, params2.mRenderWidth, params2.mRenderHeight), fitMode2);
            } else if (fitMode == FitMode.FIT_WIDTH_BOTTOM) {
                float f5 = ((f3 * 1.0f) / r3.mRenderWidth) * r3.mRenderHeight;
                fArr[i2] = (f * 1.0f) / f3;
                fArr2[i2] = ((f2 - (f4 - f5)) * 1.0f) / f5;
            } else {
                Builder.Params params3 = this.mParams;
                pointFFitResolution = fitResolution(pointF, rectF, new RectF(0.0f, 0.0f, params3.mRenderWidth, params3.mRenderHeight), this.mParams.mFitMode);
            }
            float f6 = pointFFitResolution.x;
            Builder.Params params4 = this.mParams;
            fArr[i2] = f6 / params4.mRenderWidth;
            fArr2[i2] = pointFFitResolution.y / params4.mRenderHeight;
        }
    }

    @Override // com.bef.effectsdk.message.MessageCenter.Listener
    public void onMessageReceived(int i, int i2, int i3, String str) {
        postMessage(i, i2, i3, str);
    }

    public synchronized int postMessage(final long j, final long j2, final long j3, final String str) {
        queueEvent(new Runnable() { // from class: com.bef.effectsdk.view.BEFView.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BEFView.this.mCacheMessages.add(new Runnable() { // from class: com.bef.effectsdk.view.BEFView.2.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        ViewControllerInterface.postMessage(BEFView.this.mHandle, j, j2, j3, str);
                    }
                });
            }
        });
        return 0;
    }

    public synchronized void setRenderCacheTextureWithBuffer(final String str, final byte[] bArr, final int i, final int i2) {
        queueEvent(new Runnable() { // from class: com.bef.effectsdk.view.BEFView.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (BEFView.this.getNativeInited()) {
                    ViewControllerInterface.setRenderCacheTextureWithBuffer(BEFView.this.mHandle, str, bArr, i, i2);
                }
            }
        });
    }

    @Override // com.bef.effectsdk.view.ViewControllerInterface.NativeMessageListener
    public synchronized int nativeOnMsgReceived(long j, long j2, long j3, String str) {
        Iterator<MessageListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().onMessageReceived(j, j2, j3, str);
        }
        return 0;
    }

    private PointF fitResolution(PointF pointF, RectF rectF, RectF rectF2, FitMode fitMode) {
        PointF pointF2 = new PointF();
        float f = rectF2.left;
        float f2 = rectF2.top;
        float fWidth = rectF2.width();
        float fHeight = rectF2.height();
        float fWidth2 = (pointF.x - rectF.left) / rectF.width();
        float fHeight2 = (pointF.y - rectF.top) / rectF.height();
        int i = AnonymousClass12.$SwitchMap$com$bef$effectsdk$view$BEFView$FitMode[fitMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (fWidth / rectF.width() > fHeight / rectF.height()) {
                            return fitResolution(pointF, rectF, rectF2, FitMode.FIT_HEIGHT);
                        }
                        return fitResolution(pointF, rectF, rectF2, FitMode.FIT_WIDTH);
                    }
                } else {
                    if (fWidth / rectF.width() < fHeight / rectF.height()) {
                        return fitResolution(pointF, rectF, rectF2, FitMode.FIT_HEIGHT);
                    }
                    return fitResolution(pointF, rectF, rectF2, FitMode.FIT_WIDTH);
                }
            } else {
                float fHeight3 = fHeight / rectF.height();
                pointF2.x = (int) (f + ((fWidth - (rectF.width() * fHeight3)) / 2.0f) + (fWidth2 * fHeight3 * rectF.width()));
                pointF2.y = (int) (f2 + (fHeight2 * fHeight));
                return pointF2;
            }
        } else {
            float fWidth3 = fWidth / rectF.width();
            pointF2.x = (int) (f + (fWidth2 * fWidth));
            pointF2.y = (int) (f2 + ((fHeight - (rectF.height() * fWidth3)) / 2.0f) + (fHeight2 * fWidth3 * rectF.height()));
        }
        return pointF2;
    }
}
