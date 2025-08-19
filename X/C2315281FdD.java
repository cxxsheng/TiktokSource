package X;

import bytekn.foundation.encryption.MD5;
import bytekn.foundation.io.file.FileManager;
import bytekn.foundation.io.file.FileType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.1FdD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315281FdD {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJIIIIZZ(String str) {
        if (str == null) {
            return null;
        }
        FileManager.LIZ.getClass();
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, FileManager.LJFF, 0, false, 6, (Object) null);
        if (iLastIndexOf$default < 0) {
            return null;
        }
        String strSubstring = str.substring(0, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static String LIZ(String str) {
        if (str == null) {
            return null;
        }
        FileManager.LIZ.getClass();
        String str2 = FileManager.LJFF;
        if (StringsKt__StringsJVMKt.endsWith$default(str, str2, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(StringsKt___StringsKt.dropLast(str, 1));
            sb.append("_tmp");
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return Intrinsics.stringPlus(str, "_tmp");
    }

    public static boolean LJ(String str) {
        if (str == null) {
            return false;
        }
        FileManager.LIZ.getClass();
        boolean zLJIILJJIL = FileManager.LJIILJJIL(str);
        if (!zLJIILJJIL && FileManager.LIZLLL(str)) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove file: ");
            sb.append((Object) str);
            sb.append(" failed!");
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("FileUtils", strRelease, null);
            LJIIIZ(str, Intrinsics.stringPlus(str, "_dirty"), true);
        }
        return zLJIILJJIL;
    }

    public static String LJFF(String filePath) throws IOException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        FileManager.LIZ.getClass();
        C2315491FdY source = FileManager.LJIIJ(filePath);
        Intrinsics.checkNotNullParameter(source, "source");
        MD5 md5 = new MD5();
        byte[] bArr = new byte[1024];
        for (int iLIZ = source.LIZ(bArr, 1024); iLIZ > 0; iLIZ = source.LIZ(bArr, 1024)) {
            md5.LJFF(iLIZ, bArr);
        }
        byte[] bArrLJ = md5.LJ();
        source.close();
        return C1104620ek5.LIZ(bArrLJ);
    }

    public static String LJI(String str) {
        if (str == null) {
            return null;
        }
        FileManager.LIZ.getClass();
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, FileManager.LJFF, 0, false, 6, (Object) null);
        if (iLastIndexOf$default < 0) {
            return null;
        }
        String strSubstring = str.substring(iLastIndexOf$default + 1, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static void LIZLLL(C2315371FdM c2315371FdM) {
        if (c2315371FdM == null) {
            return;
        }
        FileManager.LIZ.getClass();
        if (!FileManager.LJIILIIL(c2315371FdM) && FileManager.LIZJ(c2315371FdM)) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove file: ");
            sb.append((Object) c2315371FdM.LIZ);
            sb.append(" failed!");
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("FileUtils", strRelease, null);
            String str = c2315371FdM.LIZ;
            LJIIIZ(str, Intrinsics.stringPlus(str, "_dirty"), true);
        }
    }

    public static long LJII(String str) {
        long jLongValue;
        if (str == null) {
            return 0L;
        }
        FileManager.LIZ.getClass();
        C2315341FdJ c2315341FdJLIZ = FileManager.LIZ(new File(str));
        if (c2315341FdJLIZ.LJI == FileType.Directory) {
            List<C2315341FdJ> listLJIIL = FileManager.LJIIL(str);
            if (listLJIIL == null) {
                return 0L;
            }
            long j = 0;
            for (C2315341FdJ c2315341FdJ : listLJIIL) {
                if (c2315341FdJ.LJI == FileType.Directory) {
                    jLongValue = LJII(c2315341FdJ.LIZIZ.LIZ);
                } else {
                    Long l = c2315341FdJ.LJFF;
                    if (l == null) {
                        jLongValue = 0;
                    } else {
                        jLongValue = l.longValue();
                    }
                }
                j += jLongValue;
            }
            return j;
        }
        Long l2 = c2315341FdJLIZ.LJFF;
        if (l2 == null) {
            return 0L;
        }
        return l2.longValue();
    }

    public static void LJIIJ(String outFilePath, C2315921FeF inputStream) {
        Intrinsics.checkNotNullParameter(outFilePath, "outFilePath");
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        FileManager.LIZ.getClass();
        LIZIZ(inputStream, FileManager.LJIIJJI(outFilePath, false), 0L, null);
    }

    public static void LJIIJJI(String zipFilePath, String unzipFileFolderPath) throws Exception {
        String strLIZ;
        Intrinsics.checkNotNullParameter(zipFilePath, "zipFilePath");
        Intrinsics.checkNotNullParameter(unzipFileFolderPath, "unzipFileFolderPath");
        if (!StringsKt__StringsKt.isBlank(zipFilePath) && !StringsKt__StringsKt.isBlank(unzipFileFolderPath) && (strLIZ = LIZ(unzipFileFolderPath)) != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            try {
                FileManager.LIZ.getClass();
                FileManager.LJIILJJIL(strLIZ);
                if (FileManager.LJIILLIIL(zipFilePath, strLIZ) && LJIIIZ(strLIZ, unzipFileFolderPath, false)) {
                    return;
                }
                FileManager.LJIILJJIL(strLIZ);
                FileManager.LJIILJJIL(unzipFileFolderPath);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.uti.FileUtils", "unz", "java/lang/Exception", ProfileManager.VERSION);
                try {
                    FileManager.LIZ.getClass();
                    FileManager.LJIILJJIL(strLIZ);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.u.eff1.uti.FileUtils", "unz", "java/lang/Exception", ProfileManager.VERSION);
                }
                try {
                    FileManager.LIZ.getClass();
                    FileManager.LJIILJJIL(unzipFileFolderPath);
                    throw e;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.u.eff1.uti.FileUtils", "unz", "java/lang/Exception", ProfileManager.VERSION);
                    throw e;
                }
            }
        }
    }

    public static boolean LJIIIZ(String str, String destPath, boolean z) {
        Intrinsics.checkNotNullParameter(destPath, "destPath");
        if (str == null) {
            return false;
        }
        FileManager.LIZ.getClass();
        if (!new File(str).getAbsoluteFile().renameTo(new File(destPath).getAbsoluteFile())) {
            if (!z) {
                return false;
            }
            return FileManager.LJIILL(new C2315371FdM(str), new C2315371FdM(destPath));
        }
        return true;
    }

    public static long LIZIZ(C2315491FdY source, C2315451FdU sink, long j, Function2 function2) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        byte[] bArr = new byte[8192];
        int iLIZ = source.LIZ(bArr, 8192);
        long j2 = 0;
        while (iLIZ > 0) {
            sink.LIZJ(bArr, iLIZ);
            j2 += iLIZ;
            if (j2 < j && j > 0 && function2 != null) {
                function2.invoke(Integer.valueOf((int) ((j2 / j) * 100)), Long.valueOf(j));
            }
            iLIZ = source.LIZ(bArr, 8192);
        }
        if (function2 != null) {
            function2.invoke(100, Long.valueOf(j));
        }
        sink.LIZ();
        sink.close();
        return j2;
    }

    public static String LIZJ(C2315491FdY source, C2315591Fdi sink, long j, Function2 function2) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        MD5 md5 = new MD5();
        byte[] bArr = new byte[8192];
        int iLIZ = source.LIZ(bArr, 8192);
        long j2 = 0;
        while (iLIZ > 0) {
            sink.LIZJ(bArr, iLIZ);
            j2 += iLIZ;
            md5.LJFF(iLIZ, bArr);
            if (j2 < j && j > 0 && function2 != null) {
                function2.invoke(Integer.valueOf((int) ((j2 / j) * 100)), Long.valueOf(j));
            }
            iLIZ = source.LIZ(bArr, 8192);
        }
        if (function2 != null) {
            function2.invoke(100, Long.valueOf(j));
        }
        byte[] bArrLJ = md5.LJ();
        sink.LIZ();
        sink.close();
        return C1104620ek5.LIZ(bArrLJ);
    }
}
