package com.byted.cast.sdk.gl.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.Matrix;
import com.GlobalProxyLancet;
import com.byted.cast.sdk.gl.drawer.TextureDrawer;
import com.byted.cast.sdk.log.Logger;
import com.byted.cast.sdk.log.LoggerManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* loaded from: classes30.dex */
public class GLUtils {
    public static int GL_VERSION = 2;
    public static final float[] IDENTITY_MATRIX;
    public static final Object GL_RENDER_FENCE = new Object();
    public static float[] VERTEX_POSITION = {-1.0f, -1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f};
    public static float[] TEXTURE_COORDINATE = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
    public static float[] TEXTURE_COORDINATE_VERTICAL_FLIP = {0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};

    public enum DISPLAY_MODE {
        FIT,
        FULL
    }

    public static int createFBO() {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        return iArr[0];
    }

    public static int createTexture() {
        return createTextures(1)[0];
    }

    public static int createVAO() {
        int[] iArr = new int[1];
        GLES30.glGenVertexArrays(1, iArr, 0);
        return iArr[0];
    }

    public static boolean isGL3() {
        if (GL_VERSION > 2) {
            return true;
        }
        return false;
    }

    static {
        float[] fArr = new float[16];
        IDENTITY_MATRIX = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    public static int[] createTextures(int i) {
        int[] iArr = new int[i];
        GLES20.glGenTextures(i, iArr, 0);
        return iArr;
    }

    public static FloatBuffer createFloatBuffer(float[] fArr) {
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    public static ShortBuffer createShortBuffer(short[] sArr) {
        ShortBuffer shortBufferAsShortBuffer = ByteBuffer.allocateDirect(sArr.length * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
        shortBufferAsShortBuffer.put(sArr);
        shortBufferAsShortBuffer.position(0);
        return shortBufferAsShortBuffer;
    }

    public static boolean isSupportEGL14(String str) {
        Logger logger = LoggerManager.getLogger(str);
        try {
            EGL14.eglGetCurrentContext();
            return true;
        } catch (NoClassDefFoundError unused) {
            logger.i("GLUtils", "EGL14 isn't supported on this platform, change to use EGL10.");
            return false;
        }
    }

    public static boolean checkGlError(String str, String str2) {
        Logger logger = LoggerManager.getLogger(str2);
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": glError 0x");
            sb.append(Integer.toHexString(iGlGetError));
            logger.e("GLUtils", StringBuilderCache.release(sb));
            return false;
        }
        return true;
    }

    public static boolean validateProgram(int i, String str) {
        Logger logger = LoggerManager.getLogger(str);
        GLES20.glValidateProgram(i);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(i, 35715, iArr, 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Results of validating program: ");
        sb.append(iArr[0]);
        sb.append("\nLog:");
        sb.append(GLES20.glGetProgramInfoLog(i));
        logger.d("GLUtils", StringBuilderCache.release(sb));
        if (iArr[0] != 0) {
            return true;
        }
        return false;
    }

    public static int loadTextureByBitmap(Bitmap bitmap, String str) {
        Logger logger = LoggerManager.getLogger(str);
        if (bitmap == null) {
            logger.e("GLUtils", "loadTextureByBitmap，load bitmap error, check the file path is correct!");
            return 0;
        }
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i = iArr[0];
        if (i != 0) {
            GLES20.glBindTexture(3553, i);
            GLES20.glTexParameteri(3553, 10240, 9729);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            android.opengl.GLUtils.texImage2D(3553, 0, bitmap, 0);
        }
        if (iArr[0] == 0) {
            logger.e("GLUtils", "loadTextureByBitmap, the texture id is 0!");
        }
        return iArr[0];
    }

    public static TextureDrawer createAndSetupTexDrawer(int i, int i2, String str) {
        TextureDrawer textureDrawer = new TextureDrawer(str);
        textureDrawer.setViewportSize(i, i2);
        textureDrawer.setup();
        return textureDrawer;
    }

    public static int compileShader(int i, String str, String str2) {
        Logger logger = LoggerManager.getLogger(str2);
        int iGlCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] == 0) {
            GLES20.glDeleteShader(iGlCreateShader);
            logger.e("GLUtils", "Compilation of shader failed.");
            return 0;
        }
        return iGlCreateShader;
    }

    public static Bitmap getResizedBitmap(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.postScale(i / width, i2 / height);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, false);
        bitmap.recycle();
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static int createProgram(String str, String str2, String str3) {
        Logger logger = LoggerManager.getLogger(str3);
        int iCompileShader = compileShader(35633, str, str3);
        int iCompileShader2 = compileShader(35632, str2, str3);
        if (iCompileShader == 0 || iCompileShader2 == 0) {
            return -1;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iCompileShader);
        GLES20.glAttachShader(iGlCreateProgram, iCompileShader2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 0) {
            GLES20.glDeleteProgram(iGlCreateProgram);
            logger.d("GLUtils", "Linking of program failed !");
            return -1;
        }
        if (!validateProgram(iGlCreateProgram, str3)) {
            return -1;
        }
        return iGlCreateProgram;
    }

    public static int createImageTexture(ByteBuffer byteBuffer, int i, int i2, int i3, String str) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i4 = iArr[0];
        checkGlError("glGenTextures", str);
        GLES20.glBindTexture(3553, i4);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        checkGlError("loadImageTexture", str);
        GLES20.glTexImage2D(3553, 0, i3, i, i2, 0, i3, 5121, byteBuffer);
        checkGlError("loadImageTexture", str);
        return i4;
    }

    public static Bitmap loadSuitableBitmap(Context context, Uri uri, int i, int i2, String str) throws IOException {
        Logger logger = LoggerManager.getLogger(str);
        if (context != null && uri != null) {
            try {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                if (i > 0 && i2 > 0) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    int i3 = 1;
                    options.inJustDecodeBounds = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream, null, options);
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    options.inJustDecodeBounds = false;
                    int i4 = options.outWidth;
                    int i5 = options.outHeight;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadSuitableBitmap, bitmap size = ");
                    sb.append(i4);
                    sb.append("x");
                    sb.append(i5);
                    logger.i("GLUtils", StringBuilderCache.release(sb));
                    int i6 = i4 / i;
                    int i7 = i5 / i2;
                    if (i6 >= i7) {
                        i6 = i7;
                    }
                    if (i6 > 0) {
                        i3 = i6;
                    }
                    options.inSampleSize = i3;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("loadSuitableBitmap, inSampleSize = ");
                    sb2.append(i3);
                    logger.i("GLUtils", StringBuilderCache.release(sb2));
                    try {
                        InputStream inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream2, null, options);
                        try {
                            inputStreamOpenInputStream2.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getWidth() != i || bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getHeight() != i2) {
                            return getResizedBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, i, i2);
                        }
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                    } catch (FileNotFoundException e3) {
                        e3.printStackTrace();
                        return null;
                    }
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream);
                try {
                    inputStreamOpenInputStream.close();
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream2;
                } catch (IOException e4) {
                    e4.printStackTrace();
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream2;
                }
            } catch (FileNotFoundException e5) {
                e5.printStackTrace();
                logger.e("GLUtils", "loadSuitableBitmap error : parsing uri error!");
                return null;
            }
        }
        logger.e("GLUtils", "loadSuitableBitmap error : context and uri can'tt be null!");
        return null;
    }
}
