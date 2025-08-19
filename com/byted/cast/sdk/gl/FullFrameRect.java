package com.byted.cast.sdk.gl;

import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import com.byted.cast.common.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes30.dex */
public class FullFrameRect {
    public static final float[] FULL_RECTANGLE_COORDS = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    public static final float[] FULL_RECTANGLE_TEX_COORDS = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
    public Texture2DProgram program;
    public float[] mvpMatrix = new float[16];
    public boolean useCamera = true;
    public FloatBuffer FULL_RECTANGLE_BUF = createFloatBuffer(FULL_RECTANGLE_COORDS);
    public FloatBuffer FULL_RECTANGLE_TEX_BUF = createFloatBuffer(FULL_RECTANGLE_TEX_COORDS);

    public int createTextureObject() {
        return this.program.createTextureObject();
    }

    public void changeProgram(Texture2DProgram texture2DProgram) {
        this.program.release();
        this.program = texture2DProgram;
    }

    public void release(boolean z) {
        if (z) {
            this.program.release();
        }
    }

    public FullFrameRect(Texture2DProgram texture2DProgram) {
        this.program = texture2DProgram;
    }

    public static FloatBuffer createFloatBuffer(float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    public void setUseCamera(boolean z) {
        this.useCamera = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUseCamera:");
        sb.append(z);
        Logger.i("FullFrameRect", StringBuilderCache.release(sb));
    }

    public void drawFrame(int i, float[] fArr) {
        this.program.draw(this.mvpMatrix, this.FULL_RECTANGLE_BUF, 0, 4, 2, 8, fArr, this.FULL_RECTANGLE_TEX_BUF, i, 8);
    }

    public void setMVPMatrixAndViewPort(float f, Size size) {
        float f2;
        Matrix.setIdentityM(this.mvpMatrix, 0);
        if (this.useCamera) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setMVPMatrixAndViewPort, rotateM:");
            float f3 = 270.0f;
            if (f == 0.0f) {
                f2 = 270.0f;
            } else {
                f2 = f - 90.0f;
            }
            sb.append(f2);
            Logger.i("FullFrameRect", StringBuilderCache.release(sb));
            float[] fArr = this.mvpMatrix;
            if (f != 0.0f) {
                f3 = f - 90.0f;
            }
            Matrix.rotateM(fArr, 0, f3, 0.0f, 0.0f, -1.0f);
        } else {
            Logger.i("FullFrameRect", "setMVPMatrixAndViewPort, rotateM: 0");
            Matrix.rotateM(this.mvpMatrix, 0, 0.0f, 0.0f, 0.0f, -1.0f);
        }
        GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
    }
}
