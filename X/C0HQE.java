package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.exception.UnzipException;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HQE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HQE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        File file = new File(str);
        if (file.exists()) {
            File absoluteFile = file.getAbsoluteFile();
            Intrinsics.checkNotNullExpressionValue(absoluteFile, "getAbsoluteFile(...)");
            FilesKt__UtilsKt.deleteRecursively(absoluteFile);
        }
    }

    public static void LIZJ(String str, String str2) {
        String fileName = UGFileUtilsKt.getFileName(str, false);
        if (fileName != null) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Unzip][B][File: ");
            sb.append(fileName);
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("JKL", strRelease);
        }
        ZipFile zipFile = new ZipFile(str);
        File file = new File(str2);
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            LIZ(absolutePath);
        }
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        Intrinsics.checkNotNullExpressionValue(enumerationEntries, "entries(...)");
        byte[] bArr = new byte[8192];
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            Intrinsics.checkNotNullExpressionValue(zipEntryNextElement, "nextElement(...)");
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
                    Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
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
        if (fileName != null) {
            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[Unzip][B][End][File: ");
            sb2.append(fileName);
            sb2.append("][Suc]");
            String strRelease2 = StringBuilderCache.release(sb2);
            c2318031Fhe2.getClass();
            C2318031Fhe.LIZ("JKL", strRelease2);
        }
    }

    public static boolean LIZIZ(String str, String str2) throws Throwable {
        String canonicalPath;
        ZipInputStream zipInputStream;
        ZipInputStream zipInputStream2 = null;
        String fileName = UGFileUtilsKt.getFileName(str, false);
        if (fileName != null) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Unzip][A][Start][File: ");
            sb.append(fileName);
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("JKL", strRelease);
        }
        File file = new File(str2);
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            LIZ(absolutePath);
        }
        try {
            try {
                canonicalPath = file.getCanonicalPath();
                zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
            } catch (Throwable th) {
                th = th;
                if (zipInputStream2 != null) {
                }
                throw th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            while (nextEntry != null) {
                String name = nextEntry.getName();
                Intrinsics.checkNotNull(name);
                if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "../", false, 2, (Object) null)) {
                    zipInputStream.closeEntry();
                    nextEntry = zipInputStream.getNextEntry();
                } else {
                    File file2 = new File(file, name);
                    String canonicalPath2 = file2.getCanonicalPath();
                    Intrinsics.checkNotNull(canonicalPath2);
                    Intrinsics.checkNotNull(canonicalPath);
                    if (StringsKt__StringsJVMKt.startsWith$default(canonicalPath2, canonicalPath, false, 2, null)) {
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
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Entry is outside of the target dir: ");
                        sb2.append(nextEntry.getName());
                        throw new UnzipException(StringBuilderCache.release(sb2));
                    }
                }
            }
            if (fileName != null) {
                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[Unzip][A][End][File: ");
                sb3.append(fileName);
                sb3.append("][Suc]");
                String strRelease2 = StringBuilderCache.release(sb3);
                c2318031Fhe2.getClass();
                C2318031Fhe.LIZ("JKL", strRelease2);
            }
            try {
                zipInputStream.close();
                return true;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.ed.eff.dav.fil13", "unza", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return true;
            }
        } catch (Exception e3) {
            e = e3;
            zipInputStream2 = zipInputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.dav.fil13", "unza", "java/lang/Exception", ProfileManager.VERSION);
            if (zipInputStream2 != null) {
                try {
                    zipInputStream2.close();
                    return false;
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.ga.ed.eff.dav.fil13", "unza", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    return false;
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            zipInputStream2 = zipInputStream;
            try {
                zipInputStream2.close();
                throw th;
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.ga.ed.eff.dav.fil13", "unza", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                throw th;
            }
        }
    }
}
