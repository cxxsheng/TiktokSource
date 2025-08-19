package X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HHf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442640HHf {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return file.length() / 1024;
    }

    public static File LIZJ(Uri uri, int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (uri != null) {
            InputStream inputStreamOpenInputStream = null;
            try {
                try {
                    inputStreamOpenInputStream = AppContextManager.INSTANCE.getApplicationContext().getContentResolver().openInputStream(uri);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream);
                    Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
                    File fileLIZIZ = LIZIZ(i, path, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                            return fileLIZIZ;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.ut.com51", "com3im", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    return fileLIZIZ;
                } catch (Throwable th) {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                            throw th;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.en.ut.com51", "com3im", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.en.ut.com51", "com3im", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                File file = new File(path);
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                        return file;
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.en.ut.com51", "com3im", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        return file;
                    }
                }
                return file;
            }
        }
        return new File(path);
    }

    public static File LIZIZ(int i, String path, Bitmap bitmap) throws IOException {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(path, "path");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileOutputStream fileOutputStream = new FileOutputStream(path);
        try {
            try {
                int i2 = 100;
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                double d = 1024;
                int size = (int) ((byteArrayOutputStream.size() / d) / d);
                boolean z3 = true;
                int i3 = 6;
                if (size >= 0 && size < 6) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i3 = 2;
                } else {
                    if (6 <= size && size < 11) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        if (10 > size || size >= 21) {
                            z3 = false;
                        }
                        if (z3) {
                            i3 = 12;
                        } else {
                            i3 = 20;
                        }
                    }
                }
                while (byteArrayOutputStream.size() / d > i) {
                    byteArrayOutputStream.reset();
                    i2 -= i3;
                    bitmap.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream);
                }
                byteArrayOutputStream.writeTo(fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.ut.com51", "com3bit", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            return new File(path);
        } catch (Throwable th) {
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            throw th;
        }
    }
}
