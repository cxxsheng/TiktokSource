package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* renamed from: X.0HPX, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPX {
    public static final /* synthetic */ int LIZ = 0;

    public static ByteArrayOutputStream LIZ(InputStream inputStream) throws IOException {
        try {
            if (inputStream != null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = inputStream.read(bArr, 0, 8192);
                        if (i != -1) {
                            byteArrayOutputStream.write(bArr, 0, i);
                        } else {
                            try {
                                inputStream.close();
                                return byteArrayOutputStream;
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.io.iou", "inp1outstr1", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                return byteArrayOutputStream;
                            }
                        }
                    }
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.u.ah.uti.io.iou", "inp1outstr1", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    try {
                        inputStream.close();
                        return null;
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.ie.u.ah.uti.io.iou", "inp1outstr1", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        return null;
                    }
                }
            } else {
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
                throw th;
            } catch (IOException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.ie.u.ah.uti.io.iou", "inp1outstr1", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                throw th;
            }
        }
    }

    public static String LIZIZ(InputStream inputStream, String str) throws IOException {
        String string = "";
        if (inputStream != null && str != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStreamLIZ = LIZ(inputStream);
                if (byteArrayOutputStreamLIZ == null) {
                    return "";
                }
                if (!Charset.isSupported(str)) {
                    str = "UTF-8";
                }
                string = byteArrayOutputStreamLIZ.toString(str);
                return string;
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.io.iou", "inpstr9str", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return string;
    }

    public static boolean LIZJ(InputStream inputStream, String str) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        File file = new File(str);
        if (C0HQ8.LJFF(file)) {
            BufferedOutputStream bufferedOutputStream2 = null;
            try {
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, false), 524288);
                } catch (Throwable th) {
                    th = th;
                    bufferedOutputStream = bufferedOutputStream2;
                }
            } catch (IOException e) {
                e = e;
            }
            try {
                byte[] bArr = new byte[524288];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        bufferedOutputStream.write(bArr, 0, i);
                    } else {
                        try {
                            break;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ie.u.ah.uti.io.iou", "wrfifis", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                }
                inputStream.close();
                try {
                    bufferedOutputStream.close();
                    return true;
                } catch (IOException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.ie.u.ah.uti.io.iou", "wrfifis", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    return true;
                }
            } catch (IOException e4) {
                e = e4;
                bufferedOutputStream2 = bufferedOutputStream;
                CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.io.iou", "wrfifis", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                try {
                    inputStream.close();
                } catch (IOException e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.ie.u.ah.uti.io.iou", "wrfifis", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                }
                if (bufferedOutputStream2 != null) {
                    try {
                        bufferedOutputStream2.close();
                        return false;
                    } catch (IOException e6) {
                        CatcherTrace.reportThrowable(e6, "c.b.ie.u.ah.uti.io.iou", "wrfifis", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                        return false;
                    }
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                try {
                    inputStream.close();
                } catch (IOException e7) {
                    CatcherTrace.reportThrowable(e7, "c.b.ie.u.ah.uti.io.iou", "wrfifis", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                }
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                        throw th;
                    } catch (IOException e8) {
                        CatcherTrace.reportThrowable(e8, "c.b.ie.u.ah.uti.io.iou", "wrfifis", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
                        throw th;
                    }
                }
                throw th;
            }
        }
        return false;
    }
}
