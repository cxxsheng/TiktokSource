package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* renamed from: X.0HPS, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPS {
    public static final /* synthetic */ int LIZ = 0;

    static {
        System.getProperty("line.separator");
        new Random();
    }

    public static File LIZJ(String str) {
        if (str != null) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                if (!Character.isWhitespace(str.charAt(i))) {
                    return new File(str);
                }
            }
            return null;
        }
        return null;
    }

    public static boolean LJ(String str) {
        try {
            return LJFF(str, new File(str).getParent());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.com.fil.fil1", "unz", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static boolean LIZIZ(File file) {
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                        return false;
                    }
                } else if (file2.isDirectory() && !LIZIZ(file2)) {
                    return false;
                }
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static void LIZ(String str, String str2) throws Throwable {
        File parentFile;
        File fileLIZJ = LIZJ(str);
        File fileLIZJ2 = LIZJ(str2);
        if (fileLIZJ != null && fileLIZJ2 != null && !fileLIZJ.equals(fileLIZJ2) && fileLIZJ.exists() && fileLIZJ.isFile()) {
            if ((fileLIZJ2.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZJ2)) || (parentFile = fileLIZJ2.getParentFile()) == null) {
                return;
            }
            if (parentFile.exists()) {
                if (!parentFile.isDirectory()) {
                    return;
                }
            } else if (!parentFile.mkdirs()) {
                return;
            }
            try {
                LJI(fileLIZJ2, new FileInputStream(fileLIZJ));
            } catch (FileNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.os.com.fil.fil1", "copormovfi", "java/io/FileNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static boolean LJI(File file, InputStream inputStream) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            } catch (Throwable th) {
                th = th;
                bufferedOutputStream = bufferedOutputStream2;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i = inputStream.read(bArr, 0, 8192);
                if (i != -1) {
                    bufferedOutputStream.write(bArr, 0, i);
                } else {
                    try {
                        break;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.os.com.fil.fil1", "wrfifis", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
            }
            inputStream.close();
            try {
                bufferedOutputStream.close();
                return true;
            } catch (IOException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.os.com.fil.fil1", "wrfifis", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                return true;
            }
        } catch (IOException e4) {
            e = e4;
            bufferedOutputStream2 = bufferedOutputStream;
            CatcherTrace.reportThrowable(e, "c.b.os.com.fil.fil1", "wrfifis", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            try {
                inputStream.close();
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.b.os.com.fil.fil1", "wrfifis", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
            }
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                    return false;
                } catch (IOException e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.os.com.fil.fil1", "wrfifis", "java/io/IOException", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e7, "c.b.os.com.fil.fil1", "wrfifis", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
            }
            if (bufferedOutputStream != null) {
                try {
                    bufferedOutputStream.close();
                    throw th;
                } catch (IOException e8) {
                    CatcherTrace.reportThrowable(e8, "c.b.os.com.fil.fil1", "wrfifis", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static boolean LJFF(String str, String str2) {
        FileOutputStream fileOutputStream;
        ZipInputStream zipInputStream = null;
        FileOutputStream fileOutputStream2 = null;
        try {
            ZipInputStream zipInputStream2 = new ZipInputStream(new FileInputStream(str));
            while (true) {
                try {
                    ZipEntry nextEntry = zipInputStream2.getNextEntry();
                    if (nextEntry != null) {
                        String name = nextEntry.getName();
                        if (nextEntry.isDirectory()) {
                            String strSubstring = name.substring(0, name.length() - 1);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str2);
                            sb.append(File.separator);
                            sb.append(strSubstring);
                            new File(StringBuilderCache.release(sb)).mkdirs();
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str2);
                            sb2.append(File.separator);
                            sb2.append(name);
                            File file = new File(StringBuilderCache.release(sb2));
                            if (!file.exists()) {
                                file.getParentFile().mkdirs();
                                file.createNewFile();
                            }
                            fileOutputStream = new FileOutputStream(file);
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = zipInputStream2.read(bArr);
                                    if (i == -1) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, i);
                                    fileOutputStream.flush();
                                }
                                fileOutputStream.close();
                                fileOutputStream2 = fileOutputStream;
                            } catch (Throwable th) {
                                th = th;
                                zipInputStream = zipInputStream2;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.b.os.com.fil.fil1", "unz", "java/lang/Throwable", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                    if (zipInputStream != null) {
                                        try {
                                            zipInputStream.close();
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.b.os.com.fil.fil1", "unz", "java/lang/Throwable", ProfileManager.VERSION);
                                            return false;
                                        }
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                        return false;
                                    }
                                    return false;
                                } catch (Throwable th3) {
                                    if (zipInputStream != null) {
                                        try {
                                            zipInputStream.close();
                                        } catch (Throwable th4) {
                                            CatcherTrace.reportThrowable(th4, "c.b.os.com.fil.fil1", "unz", "java/lang/Throwable", ProfileManager.VERSION);
                                            return false;
                                        }
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                        throw th3;
                                    }
                                    throw th3;
                                }
                            }
                        }
                    } else {
                        try {
                            break;
                        } catch (Throwable th5) {
                            CatcherTrace.reportThrowable(th5, "c.b.os.com.fil.fil1", "unz", "java/lang/Throwable", ProfileManager.VERSION);
                            return false;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    fileOutputStream = fileOutputStream2;
                }
            }
            zipInputStream2.close();
            if (fileOutputStream2 == null) {
                return true;
            }
            fileOutputStream2.close();
            return true;
        } catch (Throwable th7) {
            th = th7;
            fileOutputStream = null;
        }
    }

    public static List LIZLLL(File file, C857860XeH c857860XeH, boolean z) {
        if (file != null && file.exists() && file.isDirectory()) {
            ArrayList arrayList = new ArrayList();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    arrayList.add(file2);
                    if (z && file2.isDirectory()) {
                        arrayList.addAll(LIZLLL(file2, c857860XeH, true));
                    }
                }
            }
            return arrayList;
        }
        return null;
    }
}
