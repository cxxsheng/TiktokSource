package com.byted.cast.sdk.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import com.byted.cast.sdk.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class VideoGLSurfaceView extends GLSurfaceView implements IRenderView {
    public AsyncContext _async_context;
    public MeasureHelper mMeasureHelper;
    public VideoRenderer mRenderer;
    public IRenderView.IRenderCallback mSurfaceCallback;

    public boolean com_byted_cast_sdk_view_VideoGLSurfaceView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_byted_cast_sdk_view_VideoGLSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public void setVideoRotation(int i) {
    }

    public static final class VideoRenderer implements GLSurfaceView.Renderer, SurfaceTexture.OnFrameAvailableListener {
        public DelegateOnFrameAvailableListener _d_p;
        public Context mContext;
        public int mProgram;
        public IRenderView.IRenderCallback mRenderCallback;
        public SurfaceTexture mSurface;
        public int mTextureID;
        public FloatBuffer mVertices;
        public final float[] mVerticesData;
        public WeakReference<VideoGLSurfaceView> mWeakSurfaceView;
        public int maPositionHandle;
        public int maTextureHandle;
        public int muMVPMatrixHandle;
        public int muSTMatrixHandle;
        public boolean updateSurface;
        public final String mVertexShader = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
        public final String mFragmentShader = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
        public float[] mMVPMatrix = new float[16];
        public float[] mProjMatrix = new float[16];
        public float[] mMMatrix = new float[16];
        public float[] mVMatrix = new float[16];
        public float[] mSTMatrix = new float[16];
        public float mRatio = 1.0f;

        public SurfaceTexture getSurfaceTexture() {
            return this.mSurface;
        }

        public void addRenderCallback(IRenderView.IRenderCallback iRenderCallback) {
            this.mRenderCallback = iRenderCallback;
        }

        public void removeRenderCallback(IRenderView.IRenderCallback iRenderCallback) {
            this.mRenderCallback = null;
        }

        private void checkGlError(String str) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": glError ");
            sb.append(iGlGetError);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public synchronized void onFrameAvailable(SurfaceTexture surfaceTexture) {
            this.updateSurface = true;
            VideoGLSurfaceView videoGLSurfaceView = this.mWeakSurfaceView.get();
            if (videoGLSurfaceView != null) {
                videoGLSurfaceView.requestRender();
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                if (this.updateSurface) {
                    this.mSurface.updateTexImage();
                    this.mSurface.getTransformMatrix(this.mSTMatrix);
                    this.updateSurface = false;
                }
            }
            GLES20.glClear(16640);
            GLES20.glUseProgram(this.mProgram);
            checkGlError("glUseProgram");
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, this.mTextureID);
            this.mVertices.position(0);
            GLES20.glVertexAttribPointer(this.maPositionHandle, 3, 5126, false, 20, (Buffer) this.mVertices);
            checkGlError("glVertexAttribPointer maPosition");
            GLES20.glEnableVertexAttribArray(this.maPositionHandle);
            checkGlError("glEnableVertexAttribArray maPositionHandle");
            this.mVertices.position(3);
            GLES20.glVertexAttribPointer(this.maTextureHandle, 3, 5126, false, 20, (Buffer) this.mVertices);
            checkGlError("glVertexAttribPointer maTextureHandle");
            GLES20.glEnableVertexAttribArray(this.maTextureHandle);
            checkGlError("glEnableVertexAttribArray maTextureHandle");
            Matrix.setIdentityM(this.mMVPMatrix, 0);
            GLES20.glUniformMatrix4fv(this.muMVPMatrixHandle, 1, false, this.mMVPMatrix, 0);
            GLES20.glUniformMatrix4fv(this.muSTMatrixHandle, 1, false, this.mSTMatrix, 0);
            GLES20.glDrawArrays(5, 0, 4);
            checkGlError("glDrawArrays");
        }

        private int loadShader(int i, String str) {
            int iGlCreateShader = GLES20.glCreateShader(i);
            if (iGlCreateShader != 0) {
                GLES20.glShaderSource(iGlCreateShader, str);
                GLES20.glCompileShader(iGlCreateShader);
                int[] iArr = new int[1];
                GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
                if (iArr[0] == 0) {
                    GLES20.glDeleteShader(iGlCreateShader);
                    return 0;
                }
                return iGlCreateShader;
            }
            return iGlCreateShader;
        }

        private int createProgram(String str, String str2) {
            int iLoadShader;
            int iLoadShader2 = loadShader(35633, str);
            if (iLoadShader2 == 0 || (iLoadShader = loadShader(35632, str2)) == 0) {
                return 0;
            }
            int iGlCreateProgram = GLES20.glCreateProgram();
            if (iGlCreateProgram != 0) {
                GLES20.glAttachShader(iGlCreateProgram, iLoadShader2);
                checkGlError("glAttachShader");
                GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
                checkGlError("glAttachShader");
                GLES20.glLinkProgram(iGlCreateProgram);
                int[] iArr = new int[1];
                GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                if (iArr[0] != 1) {
                    GLES20.glDeleteProgram(iGlCreateProgram);
                    return 0;
                }
            }
            return iGlCreateProgram;
        }

        public VideoRenderer(Context context, VideoGLSurfaceView videoGLSurfaceView) {
            float[] fArr = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
            this.mVerticesData = fArr;
            this.mContext = context;
            this.mWeakSurfaceView = new WeakReference<>(videoGLSurfaceView);
            FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.mVertices = floatBufferAsFloatBuffer;
            floatBufferAsFloatBuffer.put(fArr);
            floatBufferAsFloatBuffer.position(0);
            Matrix.setIdentityM(this.mSTMatrix, 0);
            Matrix.setIdentityM(this.mMMatrix, 0);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            int iCreateProgram = createProgram("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
            this.mProgram = iCreateProgram;
            if (iCreateProgram == 0) {
                return;
            }
            this.maPositionHandle = GLES20.glGetAttribLocation(iCreateProgram, "aPosition");
            checkGlError("glGetAttribLocation aPosition");
            if (this.maPositionHandle != -1) {
                this.maTextureHandle = GLES20.glGetAttribLocation(this.mProgram, "aTextureCoord");
                checkGlError("glGetAttribLocation aTextureCoord");
                if (this.maTextureHandle != -1) {
                    this.muMVPMatrixHandle = GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix");
                    checkGlError("glGetUniformLocation uMVPMatrix");
                    if (this.muMVPMatrixHandle != -1) {
                        this.muSTMatrixHandle = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
                        checkGlError("glGetUniformLocation uSTMatrix");
                        if (this.muMVPMatrixHandle != -1) {
                            checkGlError("glGetUniformLocation uCRatio");
                            if (this.muMVPMatrixHandle != -1) {
                                int[] iArr = new int[1];
                                GLES20.glGenTextures(1, iArr, 0);
                                int i = iArr[0];
                                this.mTextureID = i;
                                GLES20.glBindTexture(36197, i);
                                checkGlError("glBindTexture mTextureID");
                                GLES20.glTexParameterf(36197, 10241, 9728.0f);
                                GLES20.glTexParameterf(36197, 10240, 9729.0f);
                                GLES20.glTexParameteri(36197, 10242, 33071);
                                GLES20.glTexParameteri(36197, 10243, 33071);
                                checkGlError("glTexParameteri mTextureID");
                                this.mSurface = new SurfaceTexture(this.mTextureID);
                                Surface surface = new Surface(this.mSurface);
                                IRenderView.IRenderCallback iRenderCallback = this.mRenderCallback;
                                if (iRenderCallback != null) {
                                    iRenderCallback.onSurfaceTextureCreated(this.mWeakSurfaceView.get(), surface);
                                }
                                TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this.mSurface, this);
                                Matrix.setLookAtM(this.mVMatrix, 0, 0.0f, 0.0f, 4.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
                                synchronized (this) {
                                    this.updateSurface = false;
                                }
                                return;
                            }
                            throw new RuntimeException("Could not get attrib location for uCRatio");
                        }
                        throw new RuntimeException("Could not get attrib location for uSTMatrix");
                    }
                    throw new RuntimeException("Could not get attrib location for uMVPMatrix");
                }
                throw new RuntimeException("Could not get attrib location for aTextureCoord");
            }
            throw new RuntimeException("Could not get attrib location for aPosition");
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            float f;
            float f2;
            GLES20.glViewport(0, 0, i, i2);
            if (i > i2) {
                f = i;
                f2 = i2;
            } else {
                f = i2;
                f2 = i;
            }
            float f3 = f / f2;
            if (i > i2) {
                Matrix.orthoM(this.mProjMatrix, 0, -f3, f3, -1.0f, 1.0f, 0.0f, 10.0f);
            } else {
                Matrix.orthoM(this.mProjMatrix, 0, -1.0f, 1.0f, -f3, f3, 0.0f, 10.0f);
            }
        }
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.mRenderer.getSurfaceTexture();
    }

    private void initView(Context context) {
        this.mMeasureHelper = new MeasureHelper(this);
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public void addRenderCallback(IRenderView.IRenderCallback iRenderCallback) {
        this.mRenderer.addRenderCallback(iRenderCallback);
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public void removeRenderCallback(IRenderView.IRenderCallback iRenderCallback) {
        this.mRenderer.removeRenderCallback(iRenderCallback);
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public void setAspectRatio(int i) {
        this.mMeasureHelper.setAspectRatio(i);
        requestLayout();
    }

    public VideoGLSurfaceView(Context context) {
        super(context, null);
        init(context);
        initView(context);
    }

    private void init(Context context) {
        setEGLContextClientVersion(2);
        VideoRenderer videoRenderer = new VideoRenderer(context, this);
        this.mRenderer = videoRenderer;
        setRenderer(videoRenderer);
        setRenderMode(0);
    }

    public VideoGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
        initView(context);
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public void setVideoSampleAspectRatio(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.mMeasureHelper.setVideoSampleAspectRatio(i, i2);
            requestLayout();
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        this.mMeasureHelper.doMeasure(i, i2);
        setMeasuredDimension(this.mMeasureHelper.getMeasuredWidth(), this.mMeasureHelper.getMeasuredHeight());
    }

    @Override // com.byted.cast.sdk.view.IRenderView
    public void setVideoSize(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.mMeasureHelper.setVideoSize(i, i2);
            getHolder().setFixedSize(i, i2);
            requestLayout();
        }
    }

    public static boolean com_byted_cast_sdk_view_VideoGLSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(VideoGLSurfaceView videoGLSurfaceView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(videoGLSurfaceView.com_byted_cast_sdk_view_VideoGLSurfaceView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, videoGLSurfaceView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
