package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;

/* renamed from: X.0GZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421910GZm {
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0097: MOVE (r7 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:33947799), block:B:47:0x0097 */
    public static Bitmap LIZ(int i, File file) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3 = null;
        if (file.exists()) {
            try {
                if (i > 0) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        fileInputStream2 = new FileInputStream(file);
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream2, null, options);
                            fileInputStream2.close();
                            if (options.outWidth > 0 && options.outHeight > 0) {
                                int i2 = 1;
                                while (true) {
                                    int i3 = options.outWidth / 2;
                                    options.outWidth = i3;
                                    int i4 = options.outHeight / 2;
                                    options.outHeight = i4;
                                    if (i3 < i || i4 < i) {
                                        break;
                                    }
                                    i2 *= 2;
                                }
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inSampleSize = i2;
                                options2.inPurgeable = true;
                                FileInputStream fileInputStream4 = new FileInputStream(file);
                                try {
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream4, null, options2);
                                    fileInputStream4.close();
                                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream == null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                    }
                                    try {
                                        fileInputStream4.close();
                                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.BitmapDecodeUtils", "decodeResizeBitmap", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    fileInputStream2 = fileInputStream4;
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.BitmapDecodeUtils", "decodeResizeBitmap", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    try {
                                        fileInputStream2.close();
                                        return null;
                                    } catch (Exception e3) {
                                        CatcherTrace.reportThrowable(e3, "c.s.a.u.t.ut.BitmapDecodeUtils", "decodeResizeBitmap", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                        return null;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    fileInputStream3 = fileInputStream4;
                                    try {
                                        fileInputStream3.close();
                                        throw th;
                                    } catch (Exception e4) {
                                        CatcherTrace.reportThrowable(e4, "c.s.a.u.t.ut.BitmapDecodeUtils", "decodeResizeBitmap", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                                        throw th;
                                    }
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                            try {
                                fileInputStream2.close();
                                return null;
                            } catch (Exception e5) {
                                CatcherTrace.reportThrowable(e5, "c.s.a.u.t.ut.BitmapDecodeUtils", "decodeResizeBitmap", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                                return null;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        fileInputStream2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream3 = fileInputStream;
            }
        }
        return null;
    }
}
