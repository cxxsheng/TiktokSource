package X;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import bytedance.io.BdFileSystem;
import bytedance.io.BdMediaFileSystem;
import bytedance.util.DtfsUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.cache.ImageDiskEncryptUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMUnzipFolderSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Lazy;
import org.json.JSONException;

/* renamed from: X.0zR6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900090zR6 {
    public static File LJIILIIL() {
        Context contextLIZJ = C1740710vI2.LIZJ();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLIZJ);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
            return FileHelper.getCacheDir(contextLIZJ);
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
    }

    public static void LJFF(String str) {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
    }

    public static double LJIIJJI(String str) throws JSONException, IOException {
        long jLJIIIIZZ = LJIIIIZZ(str);
        if (jLJIIIIZZ <= 0) {
            return 0.0d;
        }
        return jLJIIIIZZ / 1024.0d;
    }

    public static boolean LJIILL(String str) {
        if (str != null && !TextUtils.isEmpty(str)) {
            return str.startsWith("/");
        }
        return false;
    }

    public static boolean LIZ(String str) {
        if (!LJIILL(str)) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(str));
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    public static boolean LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!LJIILL(str)) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(str));
        }
        File file = new File(str);
        if (!file.exists() || !file.isFile()) {
            return false;
        }
        return true;
    }

    public static boolean LJI(File file) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            IMLog.LIZJ("parentFile=null");
            return false;
        }
        if (!parentFile.exists()) {
            try {
                parentFile.mkdirs();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.FileUtils", "cfi", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LIZJ(e);
                return false;
            }
        }
        try {
            return file.createNewFile();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.FileUtils", "cfi", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LIZJ(e2);
            return false;
        }
    }

    public static ArrayList<File> LJII(File file) {
        if (file == null) {
            return null;
        }
        ArrayList<File> arrayList = new ArrayList<>();
        if (file.exists()) {
            if (file.isFile()) {
                arrayList.add(file);
            } else {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        ArrayList<File> arrayListLJII = LJII(file2);
                        if (arrayListLJII != null) {
                            arrayList.addAll(arrayListLJII);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static File LJIIL(Context context) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
            if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists()) {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdirs();
            }
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists();
            return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
    }

    public static boolean LJIILJJIL(String str) {
        if (LJIILL(str)) {
            return FileUtils.isGif(new File(str));
        }
        return "image/gif".equals(BdMediaFileSystem.getMimeType(C1740710vI2.LIZJ(), Uri.parse(str)));
    }

    public static boolean LJIILLIIL(String str) {
        if (LJIILL(str)) {
            return C0HQ7.LIZ(new File(str));
        }
        return "image/webp".equals(BdMediaFileSystem.getMimeType(C1740710vI2.LIZJ(), Uri.parse(str)));
    }

    public static long LJIIIIZZ(String str) throws JSONException, IOException {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        if (LJIILL(str)) {
            if (str.matches("[a-zA-z]+://[^\\s]*")) {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Accept-Encoding", "identity");
                    httpURLConnection.connect();
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) != 200) {
                        return -1L;
                    }
                    return httpURLConnection.getContentLength();
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.FileUtils", "gfilen", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (TextUtils.isEmpty(str)) {
                return -1L;
            }
            File file = new File(str);
            if (!file.exists()) {
                return -1L;
            }
            return file.length();
        }
        return BdMediaFileSystem.getLength(C1740710vI2.LIZJ(), Uri.parse(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072 A[Catch: IOException -> 0x0076, TRY_LEAVE, TryCatch #2 {IOException -> 0x0076, blocks: (B:34:0x006d, B:36:0x0072), top: B:45:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIZILJ(java.lang.String r9) {
        /*
            java.lang.String r8 = "1"
            java.lang.String r7 = "java/io/IOException"
            java.lang.String r6 = "reaconjfi"
            java.lang.String r5 = "c.s.a.u.aw.i.sd.ut.FileUtils"
            java.io.File r0 = new java.io.File
            r0.<init>(r9)
            boolean r0 = r0.exists()
            r4 = 0
            if (r0 == 0) goto L7e
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L43
            r3.<init>(r9)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L43
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.io.IOException -> L3b java.lang.Throwable -> L69
            java.lang.String r0 = "UTF-8"
            r2.<init>(r3, r0)     // Catch: java.io.IOException -> L3b java.lang.Throwable -> L69
            int r0 = r3.available()     // Catch: java.io.IOException -> L38 java.lang.Throwable -> L67
            char[] r1 = new char[r0]     // Catch: java.io.IOException -> L38 java.lang.Throwable -> L67
            r2.read(r1)     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L67
            r2.close()     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L67
            r3.close()     // Catch: java.io.IOException -> L36 java.lang.Throwable -> L67
            r2.close()     // Catch: java.io.IOException -> L58
            r3.close()     // Catch: java.io.IOException -> L58
            goto L5f
        L36:
            r0 = move-exception
            goto L47
        L38:
            r0 = move-exception
            r1 = r4
            goto L47
        L3b:
            r0 = move-exception
            r2 = r4
            r1 = r4
            goto L47
        L3f:
            r1 = move-exception
            r3 = r4
            r2 = r3
            goto L6b
        L43:
            r0 = move-exception
            r2 = r4
            r3 = r4
            r1 = r4
        L47:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L67
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L67
            if (r2 == 0) goto L52
            r2.close()     // Catch: java.io.IOException -> L58
        L52:
            if (r3 == 0) goto L5f
            r3.close()     // Catch: java.io.IOException -> L58
            goto L5f
        L58:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L5f:
            if (r1 == 0) goto L7e
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            return r0
        L67:
            r1 = move-exception
            goto L6b
        L69:
            r1 = move-exception
            r2 = r4
        L6b:
            if (r2 == 0) goto L70
            r2.close()     // Catch: java.io.IOException -> L76
        L70:
            if (r3 == 0) goto L7d
            r3.close()     // Catch: java.io.IOException -> L76
            throw r1
        L76:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L7d:
            throw r1
        L7e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1900090zR6.LJIIZILJ(java.lang.String):java.lang.String");
    }

    public static Pair<Long, StringBuilder> LJIIIZ(String str) throws JSONException, IOException {
        File file;
        long length;
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(str)) {
            sb.append(" TextUtils.isEmpty(filePath) -1");
            return new Pair<>(-1, sb);
        }
        if (LJIILL(str)) {
            boolean zMatches = str.matches("[a-zA-z]+://[^\\s]*");
            sb.append(" isPath isURL ");
            sb.append(zMatches);
            if (zMatches) {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Accept-Encoding", "identity");
                    httpURLConnection.connect();
                    sb.append(" conn.getResponseCode() ");
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection));
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 200) {
                        int contentLength = httpURLConnection.getContentLength();
                        sb.append(" contentLength ");
                        sb.append(contentLength);
                        return new Pair<>(Integer.valueOf(contentLength), sb);
                    }
                    sb.append(" -1");
                    return new Pair<>(-1, sb);
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.FileUtils", "getFileLengthOpt", "java/io/IOException", ProfileManager.VERSION);
                    sb.append(" IOException ");
                    sb.append(e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (TextUtils.isEmpty(str)) {
                file = null;
            } else {
                file = new File(str);
            }
            if (file != null && file.exists()) {
                length = file.length();
            } else {
                length = -1;
            }
            sb.append(" fileByPath exists ");
            sb.append(file.exists());
            sb.append(" fileLength " + length);
            return new Pair<>(Long.valueOf(length), sb);
        }
        long length2 = BdMediaFileSystem.getLength(C1740710vI2.LIZJ(), Uri.parse(str));
        sb.append("BdMediaFileSystem ");
        sb.append(" length " + length2);
        return new Pair<>(Long.valueOf(length2), sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x005b A[Catch: Exception -> 0x005f, TRY_LEAVE, TryCatch #1 {Exception -> 0x005f, blocks: (B:32:0x0056, B:34:0x005b), top: B:43:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(android.net.Uri r8, java.lang.String r9) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "copfi"
            java.lang.String r4 = "c.s.a.u.aw.i.sd.ut.FileUtils"
            r3 = 0
            java.io.File r0 = new java.io.File     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L67
            r0.<init>(r9)     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L67
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L67
            r2.<init>(r0)     // Catch: java.lang.Exception -> L36 java.lang.Throwable -> L67
            android.content.Context r0 = X.C1740710vI2.LIZJ()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            java.io.OutputStream r3 = bytedance.io.BdFileSystem.getOutputStream(r0, r8)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            boolean r1 = LJIJJLI(r2, r3)     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L53
            r2.close()     // Catch: java.lang.Exception -> L28
            if (r3 == 0) goto L2f
            r3.close()     // Catch: java.lang.Exception -> L28
            return r1
        L28:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L2f:
            return r1
        L30:
            r0 = move-exception
            goto L39
        L32:
            r1 = move-exception
            goto L54
        L34:
            r0 = move-exception
            goto L39
        L36:
            r0 = move-exception
            r2 = r3
            r3 = r2
        L39:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L53
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L53
            if (r2 == 0) goto L44
            r2.close()     // Catch: java.lang.Exception -> L4a
        L44:
            if (r3 == 0) goto L51
            r3.close()     // Catch: java.lang.Exception -> L4a
            goto L51
        L4a:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L51:
            r0 = 0
            return r0
        L53:
            r1 = move-exception
        L54:
            if (r2 == 0) goto L59
            r2.close()     // Catch: java.lang.Exception -> L5f
        L59:
            if (r3 == 0) goto L68
            r3.close()     // Catch: java.lang.Exception -> L5f
            throw r1
        L5f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            throw r1
        L67:
            r1 = move-exception
        L68:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1900090zR6.LIZLLL(android.net.Uri, java.lang.String):boolean");
    }

    public static boolean LJIJI(Uri uri, byte[] bArr) throws Throwable {
        if (bArr == null) {
            return false;
        }
        OutputStream outputStream = null;
        try {
            try {
                outputStream = BdFileSystem.getOutputStream(C1740710vI2.LIZJ(), uri);
                if (outputStream != null) {
                    try {
                        outputStream.write(bArr, 0, bArr.length);
                        outputStream.flush();
                        outputStream.close();
                        return true;
                    } catch (FileNotFoundException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.FileUtils", "saveBytesByUri", "java/io/FileNotFoundException", ProfileManager.VERSION);
                        IMLog.e(e);
                        if (outputStream == null) {
                            return true;
                        }
                        try {
                            outputStream.close();
                            return true;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.FileUtils", "saveBytesByUri", "java/lang/Exception", ProfileManager.VERSION);
                            IMLog.e(e2);
                            return true;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.FileUtils", "saveBytesByUri", "java/io/IOException", ProfileManager.VERSION);
                        IMLog.e(e);
                        if (outputStream != null) {
                            outputStream.close();
                            return true;
                        }
                        return true;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            outputStream.close();
                            throw th;
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.sd.ut.FileUtils", "saveBytesByUri", "java/lang/Exception", ProfileManager.VERSION);
                            IMLog.e(e4);
                            throw th;
                        }
                    }
                }
                return true;
            } catch (Throwable th2) {
                th = th2;
                if (outputStream != null) {
                }
                throw th;
            }
        } catch (FileNotFoundException e5) {
            e = e5;
        } catch (IOException e6) {
            e = e6;
        }
    }

    public static boolean LJIJJLI(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream == null || outputStream == null) {
            return false;
        }
        try {
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        outputStream.write(bArr, 0, i);
                    } else {
                        outputStream.flush();
                        outputStream.close();
                        outputStream = null;
                        inputStream.close();
                        try {
                            inputStream.close();
                            return true;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.FileUtils", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.FileUtils", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        throw th;
                    }
                }
                inputStream.close();
                throw th;
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.sd.ut.FileUtils", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.sd.ut.FileUtils", "saveInputStream", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    return false;
                }
            }
            inputStream.close();
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r8, java.lang.String r9) throws java.lang.Throwable {
        /*
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "1"
            java.lang.String r3 = "copfi"
            java.lang.String r2 = "c.s.a.u.aw.i.sd.ut.FileUtils"
            r6 = 0
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L8f
            r1.<init>(r8)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L8f
            boolean r0 = r1.exists()     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L8f
            if (r0 == 0) goto L72
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L8f
            r8.<init>(r1)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L8f
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L48
            r7.<init>(r9)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L48
            r0 = 2048(0x800, float:2.87E-42)
            byte[] r6 = new byte[r0]     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4b
        L22:
            int r1 = r8.read(r6)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4b
            r0 = -1
            if (r1 == r0) goto L2e
            r0 = 0
            r7.write(r6, r0, r1)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4b
            goto L22
        L2e:
            r7.flush()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4b
            r8.close()     // Catch: java.io.IOException -> L35
            goto L3c
        L35:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L3c:
            if (r7 == 0) goto L72
            r7.close()     // Catch: java.io.IOException -> L6b
            return
        L42:
            r1 = move-exception
            r7 = r6
            goto L46
        L45:
            r1 = move-exception
        L46:
            r6 = r8
            goto L76
        L48:
            r1 = move-exception
            r7 = r6
            goto L4c
        L4b:
            r1 = move-exception
        L4c:
            r6 = r8
            goto L50
        L4e:
            r1 = move-exception
            r7 = r6
        L50:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> L73
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L73
            if (r6 == 0) goto L65
            r6.close()     // Catch: java.io.IOException -> L5e
            goto L65
        L5e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L65:
            if (r7 == 0) goto L72
            r7.close()     // Catch: java.io.IOException -> L6b
            return
        L6b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L72:
            return
        L73:
            r1 = move-exception
            if (r6 == 0) goto L81
        L76:
            r6.close()     // Catch: java.io.IOException -> L7a
            goto L81
        L7a:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L81:
            if (r7 == 0) goto L90
            r7.close()     // Catch: java.io.IOException -> L87
            throw r1
        L87:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            throw r1
        L8f:
            r1 = move-exception
        L90:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1900090zR6.LIZJ(java.lang.String, java.lang.String):void");
    }

    public static String LJIL(String str, String str2) throws IOException {
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
        String str3 = "";
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry != null) {
                String name = nextEntry.getName();
                Lazy lazy = IMUnzipFolderSetting.LIZ;
                if (((Boolean) IMUnzipFolderSetting.LIZ.getValue()).booleanValue()) {
                    if (!name.contains("../")) {
                        if (!new File(str2, name).getCanonicalPath().startsWith(new File(str2).getCanonicalPath())) {
                            throw new SecurityException("unzip slip");
                        }
                    } else {
                        throw new SecurityException("unzip slip");
                    }
                }
                if (TextUtils.isEmpty(str3)) {
                    str3 = name;
                }
                if (nextEntry.isDirectory()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append(File.separator);
                    sb.append(name);
                    new File(StringBuilderCache.release(sb)).mkdirs();
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str2);
                    sb2.append(File.separator);
                    sb2.append(name);
                    File file = new File(StringBuilderCache.release(sb2));
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    } else {
                        file.getParentFile().mkdirs();
                    }
                    file.createNewFile();
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i = zipInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        bufferedOutputStream.write(bArr, 0, i);
                    }
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                }
            } else {
                zipInputStream.close();
                return str3;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0MiB] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0MiB] */
    public static String LJIIJ(Context context, String str) {
        int columnIndexOrThrow;
        String strConcat;
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFilePathByUri uri ");
        sb.append(str);
        IMLog.i("ImLog", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.startsWith("content://")) {
            Cursor cursor = null;
            try {
                try {
                    Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse(str), null, null, null, null);
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                        IMLog.i("ImLog", "getFilePathByUri null == cursor ");
                        return "";
                    }
                    int columnIndexOrThrow2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_display_name");
                    int columnIndexOrThrow3 = -1;
                    if (Build.VERSION.SDK_INT >= 29) {
                        columnIndexOrThrow = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("relative_path");
                    } else {
                        columnIndexOrThrow3 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_data");
                        columnIndexOrThrow = -1;
                    }
                    if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        strConcat = "";
                    } else {
                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow2);
                        if (string == null) {
                            string = "";
                        }
                        if (DtfsUtils.isAndroidQOrLater()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("");
                            sb2.append(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow));
                            strRelease = StringBuilderCache.release(sb2);
                        } else {
                            String string2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow3);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                            sb3.append(File.separator);
                            String strReplace = string2.replace(StringBuilderCache.release(sb3), "").replace(string, "");
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("");
                            sb4.append(strReplace);
                            strRelease = StringBuilderCache.release(sb4);
                        }
                        String str2 = File.separator;
                        if (strRelease.endsWith(str2)) {
                            strConcat = strRelease.concat(string);
                        } else {
                            strConcat = strRelease + str2 + string;
                        }
                    }
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    if (TextUtils.isEmpty(strConcat)) {
                        return "";
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                    sb5.append(File.separator);
                    sb5.append(strConcat);
                    return DtfsUtils.removeDupSlash(StringBuilderCache.release(sb5));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.FileUtils", "getFilePathByUri", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("getFilePathByUri error ");
                    sb6.append(e);
                    IMLog.i("ImLog", StringBuilderCache.release(sb6));
                    if (C579310Mh4.LJ == null) {
                        C579310Mh4.LJ = new Object() { // from class: X.0MiB
                            public static String LIZ(String str3) {
                                if (str3 == null) {
                                    return null;
                                }
                                if (str3.startsWith("file://")) {
                                    return str3.substring(7);
                                }
                                if (str3.startsWith("content://")) {
                                    return PlatformAbility.LIZIZ.getLegacy().LJJIJLIJ(C1740710vI2.LIZJ(), Uri.parse(str3));
                                }
                                return str3;
                            }
                        };
                    }
                    C579310Mh4.LJ.getClass();
                    String strLIZ = C580000MiB.LIZ(str);
                    if (0 != 0) {
                        cursor.close();
                    }
                    return strLIZ;
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }
        if (C579310Mh4.LJ == null) {
            C579310Mh4.LJ = new Object() { // from class: X.0MiB
                public static String LIZ(String str3) {
                    if (str3 == null) {
                        return null;
                    }
                    if (str3.startsWith("file://")) {
                        return str3.substring(7);
                    }
                    if (str3.startsWith("content://")) {
                        return PlatformAbility.LIZIZ.getLegacy().LJJIJLIJ(C1740710vI2.LIZJ(), Uri.parse(str3));
                    }
                    return str3;
                }
            };
        }
        C579310Mh4.LJ.getClass();
        return C580000MiB.LIZ(str);
    }

    public static boolean LJIJ(String str, String str2, byte[] bArr) throws Throwable {
        if (bArr == null) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists() && !file.mkdirs()) {
                    return false;
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(file, str2));
                try {
                    fileOutputStream2.write(bArr, 0, bArr.length);
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    return true;
                } catch (Exception e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.FileUtils", "sabyt1", "java/lang/Exception", ProfileManager.VERSION);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                            return false;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.FileUtils", "sabyt1", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            return false;
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    try {
                        fileOutputStream.close();
                        throw th;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.sd.ut.FileUtils", "sabyt1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                }
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    public static boolean LJIJJ(String str, String str2, String str3) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(new File(str));
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            if (fileInputStream2 != null) {
            }
            throw th;
        }
        try {
            boolean zLJIJ = LJIJ(str2, str3, ImageDiskEncryptUtils.decryptBytes(fileInputStream));
            try {
                fileInputStream.close();
                return zLJIJ;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.FileUtils", "saveEncryptImage", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return zLJIJ;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.FileUtils", "saveEncryptImage", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                    return false;
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.sd.ut.FileUtils", "saveEncryptImage", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    return false;
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            try {
                fileInputStream2.close();
                throw th;
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.i.sd.ut.FileUtils", "saveEncryptImage", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                throw th;
            }
        }
    }

    public static boolean LJ(InputStream inputStream, String str, String str2) throws Throwable {
        if (inputStream == null || StringUtils.isEmpty(str) || StringUtils.isEmpty(str2)) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists() && !file.mkdirs()) {
                    try {
                        inputStream.close();
                        return false;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.FileUtils", "copfi", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return false;
                    }
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(file, str2));
                try {
                    boolean zLJIJJLI = LJIJJLI(inputStream, fileOutputStream2);
                    try {
                        fileOutputStream2.close();
                        inputStream.close();
                        return zLJIJJLI;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.FileUtils", "copfi", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        return zLJIJJLI;
                    }
                } catch (Exception e3) {
                    e = e3;
                    fileOutputStream = fileOutputStream2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.FileUtils", "copfi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.sd.ut.FileUtils", "copfi", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            return false;
                        }
                    }
                    inputStream.close();
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    try {
                        fileOutputStream.close();
                        inputStream.close();
                        throw th;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.i.sd.ut.FileUtils", "copfi", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                }
                inputStream.close();
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
        }
    }
}
