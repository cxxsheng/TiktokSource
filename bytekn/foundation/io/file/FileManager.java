package bytekn.foundation.io.file;

import X.C2314431Fbq;
import X.C2315341FdJ;
import X.C2315371FdM;
import X.C2315451FdU;
import X.C2315491FdY;
import X.C2315711Fdu;
import X.C2318031Fhe;
import X.C444680HPb;
import X.InterfaceC2314441Fbr;
import X.InterfaceC2316301Fer;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS48S2000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class FileManager {
    public static Function0<Unit> LIZIZ;
    public static boolean LIZJ;
    public static final String LJFF;
    public static final FileManager LIZ = new FileManager();
    public static final String LIZLLL = "effect_platform_children.tag";
    public static final String LJ = "ck.tag";

    private final native boolean nativeUnzip(String str, String str2);

    static {
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        LJFF = separator;
    }

    public static void LIZIZ(InterfaceC2316301Fer closeable) {
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        try {
            closeable.close();
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static boolean LIZJ(C2315371FdM c2315371FdM) {
        String str;
        if (c2315371FdM == null || (str = c2315371FdM.LIZ) == null) {
            return false;
        }
        return LIZLLL(str);
    }

    public static String LJ(String str) {
        if (str == null) {
            return null;
        }
        return new File(str).getName();
    }

    public static boolean LJIILIIL(C2315371FdM c2315371FdM) {
        String str;
        if (c2315371FdM != null && (str = c2315371FdM.LIZ) != null) {
            return LJIILJJIL(str);
        }
        return false;
    }

    public static boolean LIZLLL(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return new File(str).getAbsoluteFile().exists();
    }

    public static void LJIIIIZZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        new File(path).getAbsoluteFile().mkdirs();
    }

    public static C2315491FdY LJIIJ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        FileInputStream fileInputStream = new FileInputStream(new File(path).getAbsoluteFile());
        C2315491FdY c2315491FdY = new C2315491FdY();
        c2315491FdY.LIZ = fileInputStream;
        return c2315491FdY;
    }

    public static String LJI(String str) {
        int iLastIndexOf$default;
        if (str == null || (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, LJFF, 0, false, 6, (Object) null)) < 0) {
            return null;
        }
        String strSubstring = str.substring(iLastIndexOf$default + 1, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static List LJIIL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File[] fileArrListFiles = new File(path).getAbsoluteFile().listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        int length = fileArrListFiles.length;
        int i = 0;
        while (i < length) {
            File it = fileArrListFiles[i];
            i++;
            FileManager fileManager = LIZ;
            Intrinsics.checkNotNullExpressionValue(it, "it");
            fileManager.getClass();
            arrayList.add(LIZ(it));
        }
        return arrayList;
    }

    public static C2315341FdJ LIZ(File file) {
        FileType fileType;
        if (file.isDirectory()) {
            fileType = FileType.Directory;
        } else if (file.isFile()) {
            fileType = FileType.Regular;
        } else {
            fileType = FileType.Unknown;
        }
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "file.name");
        return new C2315341FdJ(name, new C2315371FdM(file.getAbsolutePath()), new C2315371FdM(file.getCanonicalPath()), Double.valueOf(0.0d), Double.valueOf(file.lastModified()), Long.valueOf(file.length()), fileType);
    }

    public static boolean LJIILJJIL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        int i = 0;
        if (!file.exists()) {
            return false;
        }
        List<InterfaceC2314441Fbr> list = C2314431Fbq.LIZ;
        if (file.isDirectory()) {
            if (C2314431Fbq.LIZIZ.contains(file.getPath())) {
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Remove][AllTagFile][");
                sb.append((Object) file.getPath());
                sb.append(']');
                String strRelease = StringBuilderCache.release(sb);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZLLL("JKL", strRelease);
                File[] files = file.listFiles();
                Intrinsics.checkNotNullExpressionValue(files, "files");
                int length = files.length;
                while (i < length) {
                    File file2 = files[i];
                    i++;
                    if (file2.isDirectory()) {
                        C2314431Fbq.LIZ(file2);
                    }
                }
            } else {
                C2314431Fbq.LIZ(file);
            }
        }
        File absoluteFile = file.getAbsoluteFile();
        Intrinsics.checkNotNullExpressionValue(absoluteFile, "file.absoluteFile");
        return FilesKt__UtilsKt.deleteRecursively(absoluteFile);
    }

    public static List LJFF(String str) {
        File absoluteFile;
        Object objValueOf;
        if (str == null || (absoluteFile = new File(str).getAbsoluteFile()) == null || !absoluteFile.exists()) {
            return null;
        }
        if (!absoluteFile.isDirectory()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = absoluteFile.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList2 = new ArrayList(fileArrListFiles.length);
            int length = fileArrListFiles.length;
            int i = 0;
            while (i < length) {
                File file = fileArrListFiles[i];
                i++;
                if (file.isDirectory()) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "it.name");
                    if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "__MACOSX", false, 2, (Object) null)) {
                        FileManager fileManager = LIZ;
                        String absolutePath = file.getAbsolutePath();
                        fileManager.getClass();
                        List listLJFF = LJFF(absolutePath);
                        if (listLJFF == null) {
                            objValueOf = null;
                        } else {
                            objValueOf = Boolean.valueOf(arrayList.addAll(listLJFF));
                        }
                    } else {
                        objValueOf = Unit.INSTANCE;
                    }
                } else {
                    String absolutePath2 = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "it.absolutePath");
                    objValueOf = Boolean.valueOf(arrayList.add(absolutePath2));
                }
                arrayList2.add(objValueOf);
            }
        }
        return arrayList;
    }

    public static C2315451FdU LJIIJJI(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        FileOutputStream fileOutputStream = new FileOutputStream(new File(path).getAbsoluteFile(), z);
        C2315451FdU c2315451FdU = new C2315451FdU();
        c2315451FdU.LIZ = fileOutputStream;
        return c2315451FdU;
    }

    public static boolean LJIILLIIL(String zipFilePath, String unzipFileFolderPath) {
        Intrinsics.checkNotNullParameter(zipFilePath, "zipFilePath");
        Intrinsics.checkNotNullParameter(unzipFileFolderPath, "unzipFileFolderPath");
        return LJIJ(zipFilePath, unzipFileFolderPath, new ALambdaS48S2000000_50(zipFilePath, unzipFileFolderPath, 0));
    }

    public static boolean LJIILL(C2315371FdM c2315371FdM, C2315371FdM c2315371FdM2) {
        if (c2315371FdM == null || c2315371FdM2 == null) {
            return false;
        }
        if (LIZJ(c2315371FdM2)) {
            LJIILIIL(c2315371FdM2);
        }
        File file = new File(c2315371FdM.LIZ);
        File file2 = new File(c2315371FdM2.LIZ);
        if (!file.exists()) {
            return false;
        }
        return file.renameTo(file2);
    }

    public final boolean LJIIIZ(String zipPath, String destDir) {
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(destDir, "destDir");
        Function0<Unit> function0 = LIZIZ;
        if (function0 == null) {
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZIZ("JKL", "[UnzipNative][初始化SO加载失败]", null);
            return LJIIZILJ(zipPath, destDir);
        }
        function0.invoke();
        if (!LIZJ) {
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZJ("JKL", "[UnzipNative][初始化SO加载成功]");
            LIZJ = true;
        }
        return nativeUnzip(zipPath, destDir);
    }

    public static String LJII(FileManager fileManager, C2315491FdY inputStream) {
        Charset charset;
        ContentEncoding contentEncoding = ContentEncoding.Utf8;
        fileManager.getClass();
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(contentEncoding, "contentEncoding");
        InputStream inputStream2 = inputStream.LIZ;
        if (inputStream2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputStream");
            inputStream2 = null;
        }
        if (C2315711Fdu.LIZ[contentEncoding.ordinal()] == 1) {
            charset = Charsets.US_ASCII;
        } else {
            charset = Charsets.UTF_8;
        }
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream2, charset.name());
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[1024];
            for (int i = inputStreamReader.read(cArr); i != -1; i = inputStreamReader.read(cArr)) {
                stringWriter.write(cArr, 0, i);
            }
            String string = stringWriter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "writer.toString()");
            CloseableKt.closeFinally(inputStreamReader, null);
            return string;
        } finally {
        }
    }

    public static boolean LJIIZILJ(String zipFilePath, String unzipFileFolderPath) throws UnzipException {
        Intrinsics.checkNotNullParameter(zipFilePath, "zipFilePath");
        Intrinsics.checkNotNullParameter(unzipFileFolderPath, "unzipFileFolderPath");
        try {
            LJIJI(zipFilePath, unzipFileFolderPath);
            return true;
        } catch (Exception e) {
            String strLJI = LJI(zipFilePath);
            if (strLJI != null) {
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Unzip][B][File: ");
                sb.append(strLJI);
                sb.append("][");
                sb.append(C444680HPb.LIZ(3, e));
                sb.append(']');
                String strRelease = StringBuilderCache.release(sb);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZIZ("JKL", strRelease, null);
            }
            try {
                return LJIJ(zipFilePath, unzipFileFolderPath, null);
            } catch (Exception e2) {
                String message = e2.getMessage();
                if (message == null) {
                    message = "Unzip Failed";
                }
                throw new UnzipException(message);
            }
        }
    }

    public static void LJIJI(String str, String str2) throws java.io.IOException {
        String strLJI = LJI(str);
        if (strLJI != null) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Unzip][B][File: ");
            sb.append(strLJI);
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("JKL", strRelease);
        }
        ZipFile zipFile = new ZipFile(str);
        File file = new File(str2);
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "targetDirectory.absolutePath");
            LJIILJJIL(absolutePath);
        }
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        Intrinsics.checkNotNullExpressionValue(enumerationEntries, "archive.entries()");
        byte[] bArr = new byte[8192];
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            Intrinsics.checkNotNullExpressionValue(zipEntryNextElement, "e.nextElement()");
            ZipEntry zipEntry = zipEntryNextElement;
            File file2 = new File(file, zipEntry.getName());
            String name = zipEntry.getName();
            if (name != null && !StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "../", false, 2, (Object) null)) {
                if (zipEntry.isDirectory()) {
                    file2.mkdirs();
                } else {
                    if (file2.getParentFile() != null && !file2.getParentFile().exists()) {
                        file2.getParentFile().mkdirs();
                    }
                    InputStream inputStream = zipFile.getInputStream(zipEntry);
                    Intrinsics.checkNotNullExpressionValue(inputStream, "archive.getInputStream(entry)");
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            bufferedOutputStream.write(bArr, 0, i);
                        }
                    }
                    inputStream.close();
                    bufferedOutputStream.close();
                }
            }
        }
        if (strLJI != null) {
            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[Unzip][B][End][File: ");
            sb2.append(strLJI);
            sb2.append("][Suc]");
            String strRelease2 = StringBuilderCache.release(sb2);
            c2318031Fhe2.getClass();
            C2318031Fhe.LIZ("JKL", strRelease2);
        }
    }

    public static void LJIJJ(FileManager fileManager, String path, String contents) {
        ContentEncoding encoding = ContentEncoding.Utf8;
        fileManager.getClass();
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(contents, "contents");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        File absoluteFile = new File(path).getAbsoluteFile();
        if (!absoluteFile.exists()) {
            File parentFile = absoluteFile.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            absoluteFile.createNewFile();
        }
        if (encoding == ContentEncoding.Base64) {
            byte[] bytes = contents.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            contents = Base64.encodeToString(bytes, 0);
            Intrinsics.checkNotNullExpressionValue(contents, "encodeToString(sourceStr…s.UTF_8), Base64.DEFAULT)");
        } else if (C2315711Fdu.LIZ[encoding.ordinal()] == 1) {
            byte[] bytes2 = contents.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            contents = new String(bytes2, Charsets.US_ASCII);
        }
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(absoluteFile, false));
            try {
                outputStreamWriter.write(contents);
                outputStreamWriter.flush();
                CloseableKt.closeFinally(outputStreamWriter, null);
                contents.length();
            } finally {
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static boolean LJIJ(String str, String str2, Function0 function0) throws java.io.IOException {
        ZipInputStream zipInputStream;
        String strLJI = LJI(str);
        if (strLJI != null) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Unzip][A][Start][File: ");
            sb.append(strLJI);
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("JKL", strRelease);
        }
        File file = new File(str2);
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "dir.absolutePath");
            LJIILJJIL(absolutePath);
        }
        boolean z = true;
        try {
            try {
                String canonicalDirPath = file.getCanonicalPath();
                zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    while (nextEntry != null) {
                        String szName = nextEntry.getName();
                        Intrinsics.checkNotNullExpressionValue(szName, "szName");
                        if (StringsKt__StringsKt.contains$default((CharSequence) szName, (CharSequence) "../", false, 2, (Object) null)) {
                            zipInputStream.closeEntry();
                            nextEntry = zipInputStream.getNextEntry();
                        } else {
                            File file2 = new File(file, szName);
                            String canonicalDestPath = file2.getCanonicalPath();
                            Intrinsics.checkNotNullExpressionValue(canonicalDestPath, "canonicalDestPath");
                            Intrinsics.checkNotNullExpressionValue(canonicalDirPath, "canonicalDirPath");
                            if (StringsKt__StringsJVMKt.startsWith$default(canonicalDestPath, canonicalDirPath, false, 2, null)) {
                                if (nextEntry.isDirectory()) {
                                    file2.mkdirs();
                                    nextEntry = zipInputStream.getNextEntry();
                                } else {
                                    File parentFile = file2.getParentFile();
                                    if (parentFile != null && !parentFile.exists()) {
                                        parentFile.mkdirs();
                                    } else if (file2.exists()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                    }
                                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                                    byte[] bArr = new byte[8192];
                                    while (true) {
                                        int i = zipInputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        bufferedOutputStream.write(bArr, 0, i);
                                    }
                                    bufferedOutputStream.flush();
                                    bufferedOutputStream.close();
                                    zipInputStream.closeEntry();
                                    nextEntry = zipInputStream.getNextEntry();
                                }
                            } else {
                                throw new UnzipException(Intrinsics.stringPlus("Entry is outside of the target dir: ", nextEntry.getName()));
                            }
                        }
                    }
                    if (strLJI != null) {
                        C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[Unzip][A][End][File: ");
                        sb2.append(strLJI);
                        sb2.append("][Suc]");
                        String strRelease2 = StringBuilderCache.release(sb2);
                        c2318031Fhe2.getClass();
                        C2318031Fhe.LIZ("JKL", strRelease2);
                    }
                    try {
                        zipInputStream.close();
                        return true;
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return true;
                    }
                } catch (Exception e2) {
                    e = e2;
                    if (function0 != null) {
                        if (strLJI != null) {
                            try {
                                C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
                                String str3 = "[Unzip][A][File: " + strLJI + "][" + C444680HPb.LIZ(3, e) + ']';
                                c2318031Fhe3.getClass();
                                C2318031Fhe.LIZIZ("JKL", str3, null);
                            } catch (Exception e3) {
                                String message = e3.getMessage();
                                if (message == null) {
                                    message = "";
                                }
                                throw new UnzipException(message);
                            }
                        }
                        function0.invoke();
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        z = false;
                    }
                    if (zipInputStream != null) {
                        try {
                            zipInputStream.close();
                            return z;
                        } catch (Exception e4) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            return z;
                        }
                    }
                    return z;
                }
            } catch (Throwable th) {
                if (zipInputStream != null) {
                    try {
                        zipInputStream.close();
                        throw th;
                    } catch (Exception e5) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            zipInputStream = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
