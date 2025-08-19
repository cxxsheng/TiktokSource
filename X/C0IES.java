package X;

import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import bytedance.io.BdMediaFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.0IES, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IES extends PthreadAsyncTask<String, Void, Object> {
    public final Handler h;
    public final int i = 499;

    public C0IES(WeakHandler weakHandler) {
        this.h = weakHandler;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        this.h.obtainMessage(this.i, obj).sendToTarget();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) throws Throwable {
        String str;
        Boolean bool;
        String[] strArr = (String[]) objArr;
        if (strArr != null && strArr.length >= 1 && !TextUtils.isEmpty(strArr[0])) {
            if (C2308711FIk.LIZ) {
                str = "douyin";
            } else {
                str = "live";
            }
            ?? sb = new StringBuilder();
            sb.append(str);
            sb.append("_record_");
            sb.append(System.currentTimeMillis());
            sb.append(".mp4");
            Uri uriLIZJ = BdMediaFileSystem.LIZJ(C1621630sBy.LJI(), sb.toString());
            OutputStream outputStream = null;
            try {
                try {
                    try {
                        OutputStream outputStreamOpenOutputStream = C1621630sBy.LJI().getContentResolver().openOutputStream(uriLIZJ);
                        try {
                            ?? fileInputStream = new FileInputStream(strArr[0]);
                            try {
                                byte[] bArr = new byte[1048576];
                                while (true) {
                                    int i = fileInputStream.read(bArr);
                                    if (i < 0) {
                                        break;
                                    }
                                    outputStreamOpenOutputStream.write(bArr, 0, i);
                                }
                                if (outputStreamOpenOutputStream != null) {
                                    try {
                                        outputStreamOpenOutputStream.close();
                                    } catch (IOException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rec.sav1", "doinba", "java/io/IOException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                }
                                fileInputStream.close();
                                return uriLIZJ;
                            } catch (FileNotFoundException e2) {
                                e = e2;
                                outputStream = fileInputStream;
                                sb = outputStream;
                                outputStream = outputStreamOpenOutputStream;
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rec.sav1", "doinba", "java/io/FileNotFoundException", ProfileManager.VERSION);
                                bool = Boolean.FALSE;
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e3) {
                                        CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.rec.sav1", "doinba", "java/io/IOException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                    }
                                }
                                if (sb != 0) {
                                    sb.close();
                                    return bool;
                                }
                                return bool;
                            } catch (IOException e4) {
                                e = e4;
                                outputStream = fileInputStream;
                                sb = outputStream;
                                outputStream = outputStreamOpenOutputStream;
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rec.sav1", "doinba", "java/io/IOException", ProfileManager.VERSION);
                                bool = Boolean.FALSE;
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e5) {
                                        CatcherTrace.reportThrowable(e5, "c.b.a.li.ch.rec.sav1", "doinba", "java/io/IOException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                                    }
                                }
                                if (sb != 0) {
                                    sb.close();
                                    return bool;
                                }
                                return bool;
                            } catch (NullPointerException e6) {
                                e = e6;
                                outputStream = fileInputStream;
                                sb = outputStream;
                                outputStream = outputStreamOpenOutputStream;
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rec.sav1", "doinba", "java/lang/NullPointerException", ProfileManager.VERSION);
                                bool = Boolean.FALSE;
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e7) {
                                        CatcherTrace.reportThrowable(e7, "c.b.a.li.ch.rec.sav1", "doinba", "java/io/IOException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                                    }
                                }
                                if (sb != 0) {
                                    sb.close();
                                    return bool;
                                }
                                return bool;
                            } catch (Throwable th) {
                                th = th;
                                outputStream = fileInputStream;
                                sb = outputStream;
                                outputStream = outputStreamOpenOutputStream;
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e8) {
                                        CatcherTrace.reportThrowable(e8, "c.b.a.li.ch.rec.sav1", "doinba", "java/io/IOException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
                                    }
                                }
                                if (sb != 0) {
                                    try {
                                        sb.close();
                                        throw th;
                                    } catch (IOException e9) {
                                        CatcherTrace.reportThrowable(e9, "c.b.a.li.ch.rec.sav1", "doinba", "java/io/IOException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e9);
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        } catch (FileNotFoundException e10) {
                            e = e10;
                        } catch (IOException e11) {
                            e = e11;
                        } catch (NullPointerException e12) {
                            e = e12;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (FileNotFoundException e13) {
                    e = e13;
                    sb = 0;
                } catch (IOException e14) {
                    e = e14;
                    sb = 0;
                } catch (NullPointerException e15) {
                    e = e15;
                    sb = 0;
                } catch (Throwable th4) {
                    th = th4;
                    sb = 0;
                }
            } catch (IOException e16) {
                CatcherTrace.reportThrowable(e16, "c.b.a.li.ch.rec.sav1", "doinba", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e16);
                return uriLIZJ;
            }
        } else {
            return Boolean.FALSE;
        }
    }
}
