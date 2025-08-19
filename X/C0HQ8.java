package X;

import android.app.Application;
import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HQ8, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HQ8 {
    public static final /* synthetic */ int LIZ = 0;

    static {
        System.getProperty("line.separator");
    }

    public static boolean LJII(String str) {
        return LJI(new File(str));
    }

    public static void LJIIIIZZ(String str) {
        LJIIJJI(new File(str), new FileFilter() { // from class: X.0HQA
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return true;
            }
        });
    }

    public static void LJIIJ(String str) {
        LJIIJJI(new File(str), new FileFilter() { // from class: X.0HQ9
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return file.isFile();
            }
        });
    }

    public static boolean LJ(File file) {
        boolean zMkdirs;
        if (file != null) {
            if (file.exists()) {
                zMkdirs = file.isDirectory();
            } else {
                zMkdirs = file.mkdirs();
            }
            if (zMkdirs) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZLLL(String str) throws IOException {
        File file = new File(str);
        if ((file.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) || !LJ(file.getParentFile())) {
            return;
        }
        try {
            file.createNewFile();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.io.FileUtil", "cfibdelolfi", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static boolean LJFF(File file) {
        if (file.exists()) {
            return file.isFile();
        }
        if (LJ(file.getParentFile())) {
            try {
                return file.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.io.FileUtil", "corexi2fi", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return false;
    }

    public static boolean LJI(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            return LJIIIZ(file);
        }
        if (file.exists()) {
            if (!file.isFile() || !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static long LJIIL(File file) {
        long length;
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            long j = 0;
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                while (it.hasNext()) {
                    File file2 = (File) it.next();
                    if (file2.isDirectory()) {
                        Intrinsics.checkNotNull(file2);
                        length = LJIIL(file2);
                    } else {
                        length = file2.length();
                    }
                    j += length;
                }
            }
            return j;
        }
        return -1L;
    }

    public static String LJIILIIL(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) filePath, '.', 0, false, 6, (Object) null);
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) filePath, separator, 0, false, 6, (Object) null);
        if (iLastIndexOf$default != -1 && iLastIndexOf$default2 < iLastIndexOf$default) {
            String strSubstring = filePath.substring(iLastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return "";
    }

    public static String LJIILJJIL(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) filePath, separator, 0, false, 6, (Object) null);
        if (iLastIndexOf$default == -1) {
            return filePath;
        }
        String strSubstring = filePath.substring(iLastIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static boolean LJIIIZ(File file) {
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file2 = (File) it.next();
                if (file2.isFile()) {
                    if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                        return false;
                    }
                } else if (file2.isDirectory() && !LJIIIZ(file2)) {
                    return false;
                }
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static boolean LJIILL(String str) {
        ContentResolver contentResolver;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        if (!new File(str).exists()) {
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    Uri uri = Uri.parse(str);
                    Application application = C440190H7u.LIZ;
                    if (application != null && (contentResolver = application.getContentResolver()) != null && (assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r")) != null) {
                        try {
                            assetFileDescriptorOpenAssetFileDescriptor.close();
                            return true;
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.io.FileUtil", "isFileExistsApi29", "java/io/IOException", ProfileManager.VERSION);
                            return true;
                        }
                    }
                    return false;
                } catch (FileNotFoundException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.u.ah.uti.io.FileUtil", "isFileExistsApi29", "java/io/FileNotFoundException", ProfileManager.VERSION);
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public static boolean LIZ(String str, String str2) {
        File file = new File(str);
        File file2 = new File(str2);
        if (file.isDirectory()) {
            return LIZIZ(file, file2);
        }
        return LIZJ(file, file2);
    }

    public static boolean LIZJ(File file, File file2) {
        if (!Intrinsics.areEqual(file, file2) && file.exists() && file.isFile() && ((!file2.exists() || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) && LJ(file2.getParentFile()))) {
            try {
                if (C0HPX.LIZJ(new FileInputStream(file), file2.getAbsolutePath())) {
                    return true;
                }
            } catch (FileNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.io.FileUtil", "copormovfi", "java/io/FileNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    public static boolean LJIIJJI(File file, FileFilter fileFilter) {
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file2 = (File) it.next();
                if (fileFilter.accept(file2)) {
                    if (file2.isFile()) {
                        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                            return false;
                        }
                    } else if (file2.isDirectory() && !LJIIIZ(file2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean LIZIZ(File file, File file2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getPath());
        String str = File.separator;
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(file2.getPath());
        sb2.append(str);
        String strRelease2 = StringBuilderCache.release(sb2);
        if (StringsKt__StringsKt.contains$default((CharSequence) strRelease2, (CharSequence) strRelease, false, 2, (Object) null) || !file.exists() || !file.isDirectory() || !LJ(file2)) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file3 = (File) it.next();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease2);
                sb3.append(file3.getName());
                File file4 = new File(StringBuilderCache.release(sb3));
                if (file3.isFile()) {
                    if (!LIZJ(file3, file4)) {
                        return false;
                    }
                } else if (file3.isDirectory() && !LIZIZ(file3, file4)) {
                    return false;
                }
            }
        }
        return true;
    }
}
