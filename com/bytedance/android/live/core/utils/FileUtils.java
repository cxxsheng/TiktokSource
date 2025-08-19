package com.bytedance.android.live.core.utils;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_FIX_UNZIP_SECURITY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes30.dex */
public class FileUtils {
    public static final String[] LIZ = {"mp4", "flv", "mov", "mkv"};

    public static boolean ensureDirExists(File file) {
        if (file != null && !file.exists()) {
            file.mkdirs();
        }
        return file.exists();
    }

    public static File getExternalCacheDir(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
            ensureDirExists(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir);
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
    }

    public static boolean checkFileExists(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    public static boolean isVideo(String str) {
        str.substring(str.lastIndexOf(".") + 1);
        for (String str2 : LIZ) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static long getFileSize(File file) {
        long jAvailable = 0;
        if (file == null) {
            return 0L;
        }
        if (file.exists()) {
            try {
                jAvailable = new FileInputStream(file).available();
                return jAvailable;
            } catch (FileNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.FileUtils", "gfisi", "java/io/FileNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.co.ut.FileUtils", "gfisi", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return jAvailable;
            }
        }
        return jAvailable;
    }

    public static boolean isGIF(File file) {
        String strSubstring = file.getName().substring(file.getName().lastIndexOf(".") + 1);
        if ("gif".equals(strSubstring) || LiveAudienceAvatarConfig.V2.equals(strSubstring)) {
            return true;
        }
        return false;
    }

    public static boolean isVideo(File file) {
        String strSubstring = file.getName().substring(file.getName().lastIndexOf(".") + 1);
        for (String str : LIZ) {
            if (str.equals(strSubstring)) {
                return true;
            }
        }
        return false;
    }

    public static void removeDir(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    removeDir(file2);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static String calculateMD5(File file) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[8192];
                while (true) {
                    try {
                        try {
                            int i = fileInputStream.read(bArr);
                            if (i > 0) {
                                messageDigest.update(bArr, 0, i);
                            } else {
                                String strReplace = String.format("%32s", new BigInteger(1, messageDigest.digest()).toString(16)).replace(' ', '0');
                                try {
                                    fileInputStream.close();
                                    return strReplace;
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.FileUtils", "cal2md5", "java/io/IOException", ProfileManager.VERSION);
                                    return strReplace;
                                }
                            }
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.l.co.ut.FileUtils", "cal2md5", "java/io/IOException", ProfileManager.VERSION);
                            try {
                                fileInputStream.close();
                                return "";
                            } catch (IOException e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.a.l.co.ut.FileUtils", "cal2md5", "java/io/IOException", ProfileManager.VERSION);
                                return "";
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (IOException e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.a.l.co.ut.FileUtils", "cal2md5", "java/io/IOException", ProfileManager.VERSION);
                            throw th;
                        }
                    }
                }
            } catch (FileNotFoundException e5) {
                CatcherTrace.reportThrowable(e5, "c.b.a.l.co.ut.FileUtils", "cal2md5", "java/io/FileNotFoundException", ProfileManager.VERSION);
                return null;
            }
        } catch (NoSuchAlgorithmException e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.l.co.ut.FileUtils", "cal2md5", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String readFromFile(java.io.File r9) throws java.lang.Throwable {
        /*
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "1"
            java.lang.String r4 = "reaffi"
            java.lang.String r3 = "c.b.a.l.co.ut.FileUtils"
            java.lang.String r0 = r9.getPath()
            boolean r0 = checkFileExists(r0)
            java.lang.String r8 = ""
            if (r0 == 0) goto L8c
            r0 = 0
            java.io.FileReader r7 = new java.io.FileReader     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L47
            r7.<init>(r9)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L47
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L6f
            r2.<init>(r7)     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L6f
        L1f:
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L6d
            if (r1 == 0) goto L2f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L6d
            r0.<init>()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L6d
            java.lang.String r8 = O.O.C(r8, r1)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L6d
            goto L1f
        L2f:
            r7.close()     // Catch: java.io.IOException -> L33
            goto L3a
        L33:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L3a:
            r2.close()     // Catch: java.io.IOException -> L65
            return r8
        L3e:
            r1 = move-exception
            goto L4a
        L40:
            r1 = move-exception
            r2 = r0
            goto L4a
        L43:
            r1 = move-exception
            r7 = r0
            r2 = r7
            goto L71
        L47:
            r1 = move-exception
            r7 = r0
            r2 = r7
        L4a:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)     // Catch: java.lang.Throwable -> L6d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L6d
            if (r7 == 0) goto L5f
            r7.close()     // Catch: java.io.IOException -> L58
            goto L5f
        L58:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L5f:
            if (r2 == 0) goto L6c
            r2.close()     // Catch: java.io.IOException -> L65
            return r8
        L65:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L6c:
            return r8
        L6d:
            r1 = move-exception
            goto L71
        L6f:
            r1 = move-exception
            r2 = r0
        L71:
            if (r7 == 0) goto L7e
            r7.close()     // Catch: java.io.IOException -> L77
            goto L7e
        L77:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L7e:
            if (r2 == 0) goto L8b
            r2.close()     // Catch: java.io.IOException -> L84
            throw r1
        L84:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L8b:
            throw r1
        L8c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.utils.FileUtils.readFromFile(java.io.File):java.lang.String");
    }

    public static boolean renameFile(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists() || !file.renameTo(file2)) {
            return false;
        }
        return true;
    }

    public static boolean writeFile(String str, String str2) throws IOException {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            FileWriter fileWriter = new FileWriter(str, false);
            fileWriter.write(str2);
            fileWriter.flush();
            fileWriter.close();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.FileUtils", "wrfi", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4 A[Catch: IOException -> 0x00b2, TryCatch #8 {IOException -> 0x00b2, blocks: (B:58:0x009f, B:60:0x00a4, B:62:0x00a9, B:64:0x00ae), top: B:81:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9 A[Catch: IOException -> 0x00b2, TryCatch #8 {IOException -> 0x00b2, blocks: (B:58:0x009f, B:60:0x00a4, B:62:0x00a9, B:64:0x00ae), top: B:81:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae A[Catch: IOException -> 0x00b2, TRY_LEAVE, TryCatch #8 {IOException -> 0x00b2, blocks: (B:58:0x009f, B:60:0x00a4, B:62:0x00a9, B:64:0x00ae), top: B:81:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x009f A[EXC_TOP_SPLITTER, PHI: r5 r6 r13
      0x009f: PHI (r5v8 'th' java.lang.Throwable) = (r5v3 'th' java.lang.Throwable), (r5v10 'th' java.lang.Throwable) binds: [B:57:0x009d, B:18:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r6v5 java.nio.channels.FileChannel) = (r6v0 java.nio.channels.FileChannel), (r6v8 java.nio.channels.FileChannel) binds: [B:57:0x009d, B:18:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r13v2 java.nio.channels.FileChannel) = (r13v0 java.nio.channels.FileChannel), (r13v6 java.nio.channels.FileChannel) binds: [B:57:0x009d, B:18:0x0042] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean fileChannelCopy(java.io.FileInputStream r14, java.io.FileOutputStream r15) throws java.lang.Throwable {
        /*
            java.lang.String r2 = "java/io/IOException"
            java.lang.String r4 = "1"
            java.lang.String r1 = "ficha2cop"
            java.lang.String r3 = "c.b.a.l.co.ut.FileUtils"
            r7 = 0
            java.lang.String r5 = "mounted"
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState()     // Catch: java.lang.Exception -> Lba
            boolean r0 = r5.equals(r0)     // Catch: java.lang.Exception -> Lba
            if (r0 == 0) goto Lc2
            r13 = 0
            java.nio.channels.FileChannel r8 = r14.getChannel()     // Catch: java.io.IOException -> L4d java.io.FileNotFoundException -> L72 java.lang.Throwable -> L9b
            java.nio.channels.FileChannel r13 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(r15)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L45 java.io.FileNotFoundException -> L49
            r9 = 0
            long r11 = r8.size()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L45 java.io.FileNotFoundException -> L49
            r8.transferTo(r9, r11, r13)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L45 java.io.FileNotFoundException -> L49
            r14.close()     // Catch: java.io.IOException -> L38
            r8.close()     // Catch: java.io.IOException -> L38
            if (r15 == 0) goto L32
            r15.close()     // Catch: java.io.IOException -> L38
        L32:
            if (r13 == 0) goto L3f
            r13.close()     // Catch: java.io.IOException -> L38
            goto L3f
        L38:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r1, r2, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L3f:
            r0 = 1
            return r0
        L41:
            r5 = move-exception
            r6 = r13
            r13 = r8
            goto L9f
        L45:
            r0 = move-exception
            r6 = r13
            r13 = r8
            goto L4f
        L49:
            r5 = move-exception
            r6 = r13
            r13 = r8
            goto L74
        L4d:
            r0 = move-exception
            r6 = r13
        L4f:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r1, r2, r4)     // Catch: java.lang.Throwable -> L99
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L99
            if (r14 == 0) goto L5a
            r14.close()     // Catch: java.io.IOException -> L6a
        L5a:
            if (r13 == 0) goto L5f
            r13.close()     // Catch: java.io.IOException -> L6a
        L5f:
            if (r15 == 0) goto L64
            r15.close()     // Catch: java.io.IOException -> L6a
        L64:
            if (r6 == 0) goto L71
            r6.close()     // Catch: java.io.IOException -> L6a
            return r7
        L6a:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r1, r2, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L71:
            return r7
        L72:
            r5 = move-exception
            r6 = r13
        L74:
            java.lang.String r0 = "java/io/FileNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r1, r0, r4)     // Catch: java.lang.Throwable -> L99
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)     // Catch: java.lang.Throwable -> L99
            if (r14 == 0) goto L81
            r14.close()     // Catch: java.io.IOException -> L91
        L81:
            if (r13 == 0) goto L86
            r13.close()     // Catch: java.io.IOException -> L91
        L86:
            if (r15 == 0) goto L8b
            r15.close()     // Catch: java.io.IOException -> L91
        L8b:
            if (r6 == 0) goto L98
            r6.close()     // Catch: java.io.IOException -> L91
            return r7
        L91:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r1, r2, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L98:
            return r7
        L99:
            r5 = move-exception
            goto L9d
        L9b:
            r5 = move-exception
            r6 = r13
        L9d:
            if (r14 == 0) goto La2
        L9f:
            r14.close()     // Catch: java.io.IOException -> Lb2
        La2:
            if (r13 == 0) goto La7
            r13.close()     // Catch: java.io.IOException -> Lb2
        La7:
            if (r15 == 0) goto Lac
            r15.close()     // Catch: java.io.IOException -> Lb2
        Lac:
            if (r6 == 0) goto Lb9
            r6.close()     // Catch: java.io.IOException -> Lb2
            throw r5
        Lb2:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r1, r2, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        Lb9:
            throw r5
        Lba:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "issdcwri"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r3, r0, r1, r4)
        Lc2:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.utils.FileUtils.fileChannelCopy(java.io.FileInputStream, java.io.FileOutputStream):boolean");
    }

    public static boolean writeStreamToFile(InputStream inputStream, String str) {
        FileOutputStream fileOutputStream;
        boolean z = false;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(new File(str));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (FileNotFoundException e) {
                e = e;
            } catch (IOException e2) {
                e = e2;
            }
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
                fileOutputStream.flush();
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.l.co.ut.FileUtils", "wrstr1tfi", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.a.l.co.ut.FileUtils", "wrstr1tfi", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                }
                z = true;
            } catch (FileNotFoundException e5) {
                e = e5;
                fileOutputStream2 = fileOutputStream;
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.FileUtils", "wrstr1tfi", "java/io/FileNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e6) {
                        CatcherTrace.reportThrowable(e6, "c.b.a.l.co.ut.FileUtils", "wrstr1tfi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                    }
                }
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                    return false;
                }
                return z;
            } catch (IOException e7) {
                e = e7;
                fileOutputStream2 = fileOutputStream;
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.FileUtils", "wrstr1tfi", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e8) {
                        CatcherTrace.reportThrowable(e8, "c.b.a.l.co.ut.FileUtils", "wrstr1tfi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
                    }
                }
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                    return false;
                }
                return z;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e9) {
                        CatcherTrace.reportThrowable(e9, "c.b.a.l.co.ut.FileUtils", "wrstr1tfi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e9);
                    }
                }
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                        throw th;
                    } catch (IOException e10) {
                        CatcherTrace.reportThrowable(e10, "c.b.a.l.co.ut.FileUtils", "wrstr1tfi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e10);
                        throw th;
                    }
                }
                throw th;
            }
            return z;
        } catch (IOException e11) {
            CatcherTrace.reportThrowable(e11, "c.b.a.l.co.ut.FileUtils", "wrstr1tfi", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e11);
            return false;
        }
    }

    public static void unZipFolder(String str, String str2) {
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry != null) {
                String name = nextEntry.getName();
                if (LiveConfigSettingKeysCollection$LIVE_FIX_UNZIP_SECURITY.INSTANCE.getValue().booleanValue()) {
                    if (name.contains("../")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unZipFolder slip exception; name=");
                        sb.append(name);
                        sb.append(", outPath=");
                        sb.append(str2);
                        sb.append(", zipFilePath=");
                        sb.append(str);
                        ALogger.e("file_path", StringBuilderCache.release(sb));
                        SafetyGuard.ensureNotReachHere(new SecurityException("live unzip slip exception;"));
                    } else if (!new File(str2, name).getCanonicalPath().startsWith(new File(str2).getCanonicalPath())) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("unZipFolder slip exception; name=");
                        sb2.append(name);
                        sb2.append(", outPath=");
                        sb2.append(str2);
                        sb2.append(", zipFilePath=");
                        sb2.append(str);
                        ALogger.e("file_path", StringBuilderCache.release(sb2));
                        SafetyGuard.ensureNotReachHere(new SecurityException("live unzip slip exception;"));
                    }
                }
                if (nextEntry.isDirectory()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str2);
                    sb3.append(File.separator);
                    sb3.append(name);
                    new File(StringBuilderCache.release(sb3)).mkdirs();
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str2);
                    sb4.append(File.separator);
                    sb4.append(name);
                    File file = new File(StringBuilderCache.release(sb4));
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
                        } else {
                            bufferedOutputStream.write(bArr, 0, i);
                        }
                    }
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                }
            } else {
                zipInputStream.close();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("UNZIP FINISH; zipFilePath=");
                sb5.append(str);
                sb5.append(", outPath=");
                sb5.append(str2);
                ALogger.i("file_path", StringBuilderCache.release(sb5));
                return;
            }
        }
    }

    public static void saveImageToGallery(Context context, String str, String str2) throws FileNotFoundException {
        try {
            MediaStore.Images.Media.insertImage(context.getContentResolver(), str, str2, (String) null);
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.FileUtils", "saimtgal", "java/io/FileNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse(O.C("file://", str))));
    }
}
