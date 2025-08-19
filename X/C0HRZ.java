package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm6.util.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.zip.CRC32;
import java.util.zip.CheckedOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* renamed from: X.0HRZ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HRZ {
    public static final /* synthetic */ int LIZ = 0;

    public static File LJ(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, "cloudMessage");
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "cloudMessage");
        }
        if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists()) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdir();
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
    }

    public static void LIZLLL(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    if (file2.isFile()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    } else if (file.isDirectory()) {
                        LIZLLL(file2);
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static boolean LJI(String str) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            int length = fileArrListFiles.length;
            boolean z = true;
            for (int i = 0; i < length; i++) {
                if (!fileArrListFiles[i].isDirectory() ? !(!z || !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i])) : !(!z || !LJI(fileArrListFiles[i].getAbsolutePath()))) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z || !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                return false;
            }
        }
        return true;
    }

    public static void LIZIZ(String str, String... strArr) throws Throwable {
        CheckedOutputStream checkedOutputStream;
        FileOutputStream fileOutputStream;
        Closeable closeable;
        try {
            try {
                fileOutputStream = new FileOutputStream(new File(str));
                try {
                    checkedOutputStream = new CheckedOutputStream(fileOutputStream, new CRC32());
                    try {
                        ZipOutputStream zipOutputStream = new ZipOutputStream(checkedOutputStream);
                        try {
                            for (String str2 : strArr) {
                                File file = new File(str2);
                                if (file.exists()) {
                                    LIZ(file, zipOutputStream, "");
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(str2);
                                    sb.append("不存在！");
                                    throw new RuntimeException(StringBuilderCache.release(sb));
                                }
                            }
                            IOUtils.closeQuietly(zipOutputStream);
                            IOUtils.closeQuietly(checkedOutputStream);
                            IOUtils.closeQuietly(fileOutputStream);
                        } catch (Exception e) {
                            e = e;
                            throw new RuntimeException(e);
                        }
                    } catch (Exception e2) {
                        e = e2;
                    } catch (Throwable th) {
                        th = th;
                        closeable = null;
                        IOUtils.closeQuietly(closeable);
                        IOUtils.closeQuietly(checkedOutputStream);
                        IOUtils.closeQuietly(fileOutputStream);
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                } catch (Throwable th2) {
                    th = th2;
                    checkedOutputStream = null;
                    closeable = null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e4) {
            e = e4;
        } catch (Throwable th4) {
            th = th4;
            checkedOutputStream = null;
            fileOutputStream = null;
            closeable = null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0014 A[PHI: r1
      0x0014: PHI (r1v7 char) = (r1v0 char), (r1v0 char), (r1v0 char), (r1v1 char), (r1v0 char), (r1v0 char), (r1v0 char), (r1v2 char), (r1v0 char) binds: [B:3:0x0011, B:23:0x0051, B:20:0x0047, B:21:0x0049, B:17:0x003d, B:14:0x0033, B:11:0x0029, B:12:0x002b, B:8:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0018 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.io.File LJFF(java.lang.String r3, java.lang.String r4) {
        /*
            com.monitor.cloudmessage.CloudMessageManager r0 = com.monitor.cloudmessage.CloudMessageManager.getInstance()
            r0.getClass()
            android.content.Context r2 = com.monitor.cloudmessage.CloudMessageManager.LJI
            r3.getClass()
            int r0 = r3.hashCode()
            r1 = -1
            switch(r0) {
                case -1481211727: goto L4b;
                case -1427366653: goto L40;
                case -1301710629: goto L36;
                case -540898700: goto L2d;
                case 70125656: goto L22;
                case 1506669642: goto L19;
                default: goto L14;
            }
        L14:
            r0 = 0
            switch(r1) {
                case 0: goto L8a;
                case 1: goto L62;
                case 2: goto L80;
                case 3: goto L76;
                case 4: goto L54;
                case 5: goto L6c;
                default: goto L18;
            }
        L18:
            return r0
        L19:
            java.lang.String r0 = "data_package_file"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L6c
            goto L14
        L22:
            java.lang.String r0 = "sd_package"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L14
            r1 = 4
            goto L14
        L2d:
            java.lang.String r0 = "data_package_cache"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L76
            goto L14
        L36:
            java.lang.String r0 = "sd_package_cache"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L80
            goto L14
        L40:
            java.lang.String r0 = "sd_package_file"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L14
            r1 = 1
            goto L14
        L4b:
            java.lang.String r0 = "data_package"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L8a
            goto L14
        L54:
            java.io.File r1 = new java.io.File
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(r2, r0)
            java.io.File r0 = r0.getParentFile()
            r1.<init>(r0, r4)
            return r1
        L62:
            java.io.File r1 = new java.io.File
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(r2, r0)
            r1.<init>(r0, r4)
            return r1
        L6c:
            java.io.File r1 = new java.io.File
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r2)
            r1.<init>(r0, r4)
            return r1
        L76:
            java.io.File r1 = new java.io.File
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r2)
            r1.<init>(r0, r4)
            return r1
        L80:
            java.io.File r1 = new java.io.File
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(r2)
            r1.<init>(r0, r4)
            return r1
        L8a:
            java.io.File r1 = new java.io.File
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r2)
            java.io.File r0 = r0.getParentFile()
            r1.<init>(r0, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HRZ.LJFF(java.lang.String, java.lang.String):java.io.File");
    }

    public static boolean LIZJ(String str, String str2, String str3) throws Throwable {
        FileInputStream fileInputStream;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return false;
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Exception e) {
                e = e;
            }
        } finally {
            th = th;
            if (fileInputStream == null) {
            }
            try {
                fileInputStream.close();
                throw th;
            } catch (Exception unused) {
                throw th;
            }
        }
        try {
            boolean zLJII = LJII(fileInputStream, str2, str3);
            try {
                fileInputStream.close();
            } catch (Exception unused2) {
            }
            return zLJII;
        } catch (Exception e2) {
            e = e2;
            fileInputStream2 = fileInputStream;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (Exception unused3) {
                }
            }
            return false;
        } catch (Throwable th) {
            th = th;
            fileInputStream.close();
            throw th;
        }
    }

    public static boolean LJII(InputStream inputStream, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            File file = new File(str);
            if (!file.exists() && !file.mkdirs()) {
                try {
                    inputStream.close();
                } catch (Exception unused) {
                }
                return false;
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(new File(file, str2));
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        fileOutputStream2.write(bArr, 0, i);
                    } else {
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                        inputStream.close();
                        try {
                            inputStream.close();
                            return true;
                        } catch (Exception unused2) {
                            return true;
                        }
                    }
                }
            } catch (Exception unused3) {
                fileOutputStream = fileOutputStream2;
                try {
                    fileOutputStream.close();
                } catch (Exception unused4) {
                }
                try {
                    inputStream.close();
                } catch (Exception unused5) {
                }
                return false;
            } catch (Throwable th) {
                th = th;
                try {
                    fileOutputStream2.close();
                } catch (Exception unused6) {
                }
                try {
                    inputStream.close();
                } catch (Exception unused7) {
                }
                throw th;
            }
        } catch (Exception unused8) {
            if (0 != 0) {
            }
            inputStream.close();
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(File file, ZipOutputStream zipOutputStream, String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (file.isDirectory()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(file.getName());
            sb.append(File.separator);
            String strRelease = StringBuilderCache.release(sb);
            if (file.exists()) {
                for (File file2 : file.listFiles()) {
                    LIZ(file2, zipOutputStream, strRelease);
                }
                return;
            }
            return;
        }
        if (ApmContext.isDebugMode()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("压缩：");
            sb2.append(str);
            sb2.append(file.getName());
            Logger.d("cloudmessage", StringBuilderCache.release(sb2));
        }
        if (file.exists()) {
            FileInputStream fileInputStream3 = null;
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                    try {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str);
                        sb3.append(file.getName());
                        zipOutputStream.putNextEntry(new ZipEntry(StringBuilderCache.release(sb3)));
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i = bufferedInputStream.read(bArr, 0, 8192);
                            if (i != -1) {
                                zipOutputStream.write(bArr, 0, i);
                            } else {
                                IOUtils.closeQuietly(bufferedInputStream);
                                IOUtils.closeQuietly(fileInputStream);
                                return;
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        fileInputStream3 = bufferedInputStream;
                        fileInputStream2 = fileInputStream3;
                        fileInputStream3 = fileInputStream;
                        try {
                            throw new RuntimeException(e);
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream = fileInputStream3;
                            fileInputStream3 = fileInputStream2;
                            IOUtils.closeQuietly(fileInputStream3);
                            IOUtils.closeQuietly(fileInputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream3 = bufferedInputStream;
                        IOUtils.closeQuietly(fileInputStream3);
                        IOUtils.closeQuietly(fileInputStream);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e3) {
                e = e3;
                fileInputStream2 = null;
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
            }
        }
    }
}
