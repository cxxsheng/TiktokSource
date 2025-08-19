package com.byted.cast.sdk.gl;

import android.opengl.GLES20;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* loaded from: classes30.dex */
public class Texture2DProgram {
    public int aPositionLoc;
    public int aTextureCoordLoc;
    public int programHandle;
    public int uMVPMatrixLoc;
    public int uTexMatrixLoc;

    public void release() {
        GLES20.glDeleteProgram(this.programHandle);
    }

    public int createTextureObject() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, iArr[0]);
        GlUtils.checkGlError("glBindTexture mTextureID");
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        GlUtils.checkGlError("glTexParameter");
        return iArr[0];
    }

    public Texture2DProgram() throws Exception {
        int iCreateProgram = createProgram("uniform mat4 uMVPMatrix;\nuniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
        this.programHandle = iCreateProgram;
        if (iCreateProgram != 0) {
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(iCreateProgram, "aPosition");
            this.aPositionLoc = iGlGetAttribLocation;
            checkLocation(iGlGetAttribLocation, "aPosition");
            int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.programHandle, "aTextureCoord");
            this.aTextureCoordLoc = iGlGetAttribLocation2;
            checkLocation(iGlGetAttribLocation2, "aTextureCoord");
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.programHandle, "uMVPMatrix");
            this.uMVPMatrixLoc = iGlGetUniformLocation;
            checkLocation(iGlGetUniformLocation, "uMVPMatrix");
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.programHandle, "uTexMatrix");
            this.uTexMatrixLoc = iGlGetUniformLocation2;
            checkLocation(iGlGetUniformLocation2, "uTexMatrix");
            return;
        }
        throw new RuntimeException("Unable to create program");
    }

    private void checkLocation(int i, String str) {
        if (i >= 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unable to locate '");
        sb.append(str);
        sb.append("' in program");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    private int createProgram(String str, String str2) throws Exception {
        int iLoadShader;
        int iLoadShader2 = loadShader(35633, str);
        if (iLoadShader2 == 0 || (iLoadShader = loadShader(35632, str2)) == 0) {
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GlUtils.checkGlError("glCreateProgram");
        if (iGlCreateProgram != 0) {
            GLES20.glAttachShader(iGlCreateProgram, iLoadShader2);
            GlUtils.checkGlError("glAttachShader");
            GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
            GlUtils.checkGlError("glAttachShader");
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] == 1) {
                return iGlCreateProgram;
            }
            String strGlGetProgramInfoLog = GLES20.glGetProgramInfoLog(iGlCreateProgram);
            GLES20.glDeleteProgram(iGlCreateProgram);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Could not link program: ");
            sb.append(strGlGetProgramInfoLog);
            throw new Exception(StringBuilderCache.release(sb));
        }
        throw new Exception("Could not create program");
    }

    private int loadShader(int i, String str) throws Exception {
        int iGlCreateShader = GLES20.glCreateShader(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("glCreateShader type=");
        sb.append(i);
        GlUtils.checkGlError(StringBuilderCache.release(sb));
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Could not compile shader ");
        sb2.append(i);
        sb2.append(": ");
        sb2.append(strGlGetShaderInfoLog);
        throw new Exception(StringBuilderCache.release(sb2));
    }

    public void draw(float[] fArr, FloatBuffer floatBuffer, int i, int i2, int i3, int i4, float[] fArr2, FloatBuffer floatBuffer2, int i5, int i6) {
        GlUtils.checkGlError("draw start");
        GLES20.glUseProgram(this.programHandle);
        GlUtils.checkGlError("glUseProgram");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i5);
        GLES20.glUniformMatrix4fv(this.uMVPMatrixLoc, 1, false, fArr, 0);
        GlUtils.checkGlError("glUniformMatrix4fv");
        GLES20.glUniformMatrix4fv(this.uTexMatrixLoc, 1, false, fArr2, 0);
        GlUtils.checkGlError("glUniformMatrix4fv");
        GLES20.glEnableVertexAttribArray(this.aPositionLoc);
        GlUtils.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.aPositionLoc, i3, 5126, false, i4, (Buffer) floatBuffer);
        GlUtils.checkGlError("glVertexAttribPointer");
        GLES20.glEnableVertexAttribArray(this.aTextureCoordLoc);
        GlUtils.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.aTextureCoordLoc, 2, 5126, false, i6, (Buffer) floatBuffer2);
        GlUtils.checkGlError("glVertexAttribPointer");
        GLES20.glDrawArrays(5, i, i2);
        GlUtils.checkGlError("glDrawArrays");
        GLES20.glDisableVertexAttribArray(this.aPositionLoc);
        GLES20.glDisableVertexAttribArray(this.aTextureCoordLoc);
        GLES20.glBindTexture(36197, 0);
        GLES20.glUseProgram(0);
    }
}
