package X;

import android.graphics.Bitmap;
import android.media.Image;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEJpegUtils;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: X.0vql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762240vql {
    public static void LIZIZ(String str, ByteBuffer byteBuffer) {
        FileOutputStream fileOutputStream;
        if (byteBuffer == null) {
            C1765120vvP.LIZJ("VEImageUtils", "Input null buffer, failed to save yuv!");
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                }
                throw th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            fileOutputStream.write(bArr);
            byteBuffer.rewind();
            try {
                fileOutputStream.close();
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.ve.VEImageUtils", "saveYUVToPath", "java/io/IOException", ProfileManager.VERSION);
                C1765120vvP.LIZJ("VEImageUtils", "close FileOutputStream failed!");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEImageUtils", "saveYUVToPath", "java/io/IOException", ProfileManager.VERSION);
            C1765120vvP.LIZJ("VEImageUtils", "save yuv failed!");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.ve.VEImageUtils", "saveYUVToPath", "java/io/IOException", ProfileManager.VERSION);
                    C1765120vvP.LIZJ("VEImageUtils", "close FileOutputStream failed!");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                fileOutputStream.close();
                throw th;
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.ve.VEImageUtils", "saveYUVToPath", "java/io/IOException", ProfileManager.VERSION);
                C1765120vvP.LIZJ("VEImageUtils", "close FileOutputStream failed!");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                throw th;
            }
        }
    }

    public static void LIZJ(byte[] bArr, String str) {
        FileOutputStream fileOutputStream;
        if (bArr == null) {
            C1765120vvP.LIZJ("VEImageUtils", "Input null byte data, failed to save yuv!");
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            fileOutputStream = fileOutputStream2;
            if (fileOutputStream != null) {
            }
            throw th;
        }
        try {
            fileOutputStream.write(bArr);
            try {
                fileOutputStream.close();
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.ve.VEImageUtils", "saveYUVToPath", "java/io/IOException", ProfileManager.VERSION);
                C1765120vvP.LIZJ("VEImageUtils", "close FileOutputStream failed!");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEImageUtils", "saveYUVToPath", "java/io/IOException", ProfileManager.VERSION);
            C1765120vvP.LIZJ("VEImageUtils", "save yuv failed!");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.ve.VEImageUtils", "saveYUVToPath", "java/io/IOException", ProfileManager.VERSION);
                    C1765120vvP.LIZJ("VEImageUtils", "close FileOutputStream failed!");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                fileOutputStream.close();
                throw th;
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.ve.VEImageUtils", "saveYUVToPath", "java/io/IOException", ProfileManager.VERSION);
                C1765120vvP.LIZJ("VEImageUtils", "close FileOutputStream failed!");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                throw th;
            }
        }
    }

    public static void LIZ(Bitmap bitmap, int i, String str) {
        if (bitmap.isRecycled()) {
            C1765120vvP.LIZJ("VEImageUtils", "Can't compress a recycled bitmap");
        } else if (i >= 0 && i <= 100) {
            TEJpegUtils.compressToJPEG(bitmap, i, str);
        } else {
            C1765120vvP.LIZJ("VEImageUtils", "quality must be 0..100");
        }
    }

    public static void LIZLLL(Image.Plane[] planeArr, int i, int i2, String str) {
        FileOutputStream fileOutputStream;
        if (planeArr == null) {
            C1765120vvP.LIZJ("VEImageUtils", "Input null plane, failed to save yuv!");
            return;
        }
        if (planeArr[0] != null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            byteBufferAllocate.putInt(i);
            byteBufferAllocate.putInt(i2);
            byteBufferAllocate.putInt(planeArr[0].getPixelStride());
            byteBufferAllocate.putInt(planeArr[0].getRowStride());
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(str);
                } catch (Throwable th) {
                    th = th;
                    if (fileOutputStream2 != null) {
                    }
                    throw th;
                }
            } catch (IOException e) {
                e = e;
            }
            try {
                fileOutputStream.write(byteBufferAllocate.array());
                for (Image.Plane plane : planeArr) {
                    ByteBuffer buffer = plane.getBuffer();
                    byte[] bArr = new byte[buffer.remaining()];
                    buffer.get(bArr);
                    fileOutputStream.write(bArr);
                    buffer.rewind();
                }
                try {
                    fileOutputStream.close();
                    return;
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.ve.VEImageUtils", "saveYUVToPath", "java/io/IOException", ProfileManager.VERSION);
                    C1765120vvP.LIZJ("VEImageUtils", "close FileOutputStream failed!");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return;
                }
            } catch (IOException e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEImageUtils", "saveYUVToPath", "java/io/IOException", ProfileManager.VERSION);
                C1765120vvP.LIZJ("VEImageUtils", "save yuv failed!");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                        return;
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.ve.VEImageUtils", "saveYUVToPath", "java/io/IOException", ProfileManager.VERSION);
                        C1765120vvP.LIZJ("VEImageUtils", "close FileOutputStream failed!");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        return;
                    }
                }
                return;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                try {
                    fileOutputStream2.close();
                    throw th;
                } catch (IOException e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.ve.VEImageUtils", "saveYUVToPath", "java/io/IOException", ProfileManager.VERSION);
                    C1765120vvP.LIZJ("VEImageUtils", "close FileOutputStream failed!");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    throw th;
                }
            }
        }
        C1765120vvP.LIZJ("VEImageUtils", "save yuv failed, plane is null");
    }
}
