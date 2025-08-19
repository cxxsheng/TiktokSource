package com.bef.effectsdk;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.ParcelFileDescriptor;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Locale;

/* loaded from: classes30.dex */
public class OpenGLUtils {
    public static final String FAIL_RES = String.format(Locale.US, "{%s: false}", "\"res\"");

    public static void saveBitmap(Bitmap bitmap, String str) {
    }

    public static int getExternalOESTextureID() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        return iArr[0];
    }

    public static void checkGlError(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": glError 0x");
        sb.append(Integer.toHexString(iGlGetError));
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static Bitmap loadBitmap(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(new File(str));
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream);
                try {
                    fileInputStream.close();
                } catch (IOException unused) {
                }
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
            } catch (Exception unused2) {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String loadTexture(String str) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile == null) {
            return FAIL_RES;
        }
        return String.format(Locale.US, "{%s: true, %s: %d, %s: %d, %s: %d}", "\"res\"", "\"width\"", Integer.valueOf(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth()), "\"height\"", Integer.valueOf(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight()), "\"textureId\"", Integer.valueOf(loadTexture(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, -1, false)));
    }

    public static int loadTexture(Bitmap bitmap, int i) {
        return loadTexture(bitmap, i, false);
    }

    public static int loadShader(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        return iGlCreateShader;
    }

    public static int loadShader(String str, int i) {
        int[] iArr = new int[1];
        int iGlCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] == 0) {
            return 0;
        }
        return iGlCreateShader;
    }

    public static int loadProgram(String str, String str2) {
        int iLoadShader;
        int[] iArr = new int[1];
        int iLoadShader2 = loadShader(str, 35633);
        if (iLoadShader2 == 0 || (iLoadShader = loadShader(str2, 35632)) == 0) {
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iLoadShader2);
        GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] <= 0) {
            return 0;
        }
        GLES20.glDeleteShader(iLoadShader2);
        GLES20.glDeleteShader(iLoadShader);
        return iGlCreateProgram;
    }

    public static Bitmap loadBitmap(FileDescriptor fileDescriptor, long j, long j2) throws IOException {
        FileInputStream fileInputStreamCreateInputStream = new AssetFileDescriptor(ParcelFileDescriptor.dup(fileDescriptor), j, j2).createInputStream();
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStreamCreateInputStream);
        } finally {
            fileInputStreamCreateInputStream.close();
        }
    }

    public static int loadTexture(Bitmap bitmap, int i, boolean z) {
        if (bitmap == null) {
            return -1;
        }
        int[] iArr = new int[1];
        if (i == -1) {
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glBindTexture(3553, iArr[0]);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
        } else {
            GLES20.glBindTexture(3553, i);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            iArr[0] = i;
        }
        if (z) {
            bitmap.recycle();
        }
        return iArr[0];
    }

    public static void byte2Bitmap(byte[] bArr, int i, int i2, String str) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.eraseColor(-16776961);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
        saveBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, str);
    }

    public static Bitmap loadBitmap(byte[] bArr, int i, int i2, boolean z) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPremultiplied = z;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, i, i2, options);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray != null) {
            Bitmap.Config config = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getConfig();
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            if (config != config2) {
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.copy(config2, true);
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
    }

    public static int initEffectTexture(int i, int i2, int[] iArr, int i3) {
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(i3, iArr[0]);
        GLES20.glTexParameterf(i3, 10240, 9729.0f);
        GLES20.glTexParameterf(i3, 10241, 9729.0f);
        GLES20.glTexParameterf(i3, 10242, 33071.0f);
        GLES20.glTexParameterf(i3, 10243, 33071.0f);
        GLES20.glTexImage2D(i3, 0, 6408, i, i2, 0, 6408, 5121, null);
        return iArr[0];
    }
}
