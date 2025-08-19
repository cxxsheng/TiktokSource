package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0HPZ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPZ {
    public static void LIZJ(File file) {
        if (file.exists()) {
            try {
                if (file.isDirectory()) {
                    LIZIZ(file);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.uti.FileUtil", "remfi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static long LIZ(String str) {
        File[] fileArrListFiles;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        File file = new File(str);
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                try {
                    length += LIZ(file2.getAbsolutePath());
                } catch (OutOfMemoryError e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.uti.FileUtil", "gfisi", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return 0L;
                } catch (StackOverflowError e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ham.im.uti.FileUtil", "gfisi", "java/lang/StackOverflowError", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return 0L;
                }
            }
        }
        return length;
    }

    public static void LIZIZ(File file) {
        File[] fileArrListFiles;
        try {
            if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return;
            }
            if (fileArrListFiles.length == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    LIZIZ(file2);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.uti.FileUtil", "remdir", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJ(String str, byte[] bArr) throws IOException {
        if (bArr.length == 0) {
            return;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        try {
            fileOutputStream.write(bArr, 0, bArr.length);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.uti.FileUtil", "writeBytesToFile", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                fileOutputStream.close();
                throw th;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.uti.FileUtil", "writeBytesToFile", "java/lang/Throwable", ProfileManager.VERSION);
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static void LIZLLL(File file, InputStream inputStream) {
        FileOutputStream fileOutputStream;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        try {
            if (!file.exists()) {
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    file.createNewFile();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("it's parent file is null. ");
                    sb.append(file.getAbsolutePath());
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            }
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 4096);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = bufferedInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            } else {
                                bufferedOutputStream.write(bArr, 0, i);
                            }
                        }
                        bufferedOutputStream.flush();
                        try {
                            bufferedInputStream.close();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.uti.FileUtil", "wr", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.uti.FileUtil", "wr", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        try {
                            bufferedOutputStream.close();
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ham.im.uti.FileUtil", "wr", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.uti.FileUtil", "wr", "java/lang/Throwable", ProfileManager.VERSION);
                            LogUtil.LIZJ("FileUtil", "FileUtils write", th);
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (Throwable th5) {
                                    CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.ham.im.uti.FileUtil", "wr", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th6) {
                                    CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.ham.im.uti.FileUtil", "wr", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            if (bufferedOutputStream != null) {
                                try {
                                    bufferedOutputStream.close();
                                } catch (Throwable th7) {
                                    CatcherTrace.reportThrowable(th7, "c.s.a.u.aw.ham.im.uti.FileUtil", "wr", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                        } catch (Throwable th8) {
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (Throwable th9) {
                                    CatcherTrace.reportThrowable(th9, "c.s.a.u.aw.ham.im.uti.FileUtil", "wr", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th10) {
                                    CatcherTrace.reportThrowable(th10, "c.s.a.u.aw.ham.im.uti.FileUtil", "wr", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            if (bufferedOutputStream != null) {
                                try {
                                    bufferedOutputStream.close();
                                    throw th8;
                                } catch (Throwable th11) {
                                    CatcherTrace.reportThrowable(th11, "c.s.a.u.aw.ham.im.uti.FileUtil", "wr", "java/lang/Throwable", ProfileManager.VERSION);
                                    throw th8;
                                }
                            }
                            throw th8;
                        }
                    }
                } catch (Throwable th12) {
                    th = th12;
                    bufferedOutputStream = null;
                }
            } catch (Throwable th13) {
                th = th13;
                fileOutputStream = null;
                bufferedOutputStream = null;
            }
        } catch (Throwable th14) {
            th = th14;
            fileOutputStream = null;
            bufferedInputStream = null;
            bufferedOutputStream = null;
        }
    }
}
