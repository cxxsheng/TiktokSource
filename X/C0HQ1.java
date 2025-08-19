package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HQ1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HQ1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String str, Collection collection) throws IOException {
        if (str != null) {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(str));
            try {
                Iterator it = ((ArrayList) collection).iterator();
                while (it.hasNext() && LIZJ(new File((String) it.next()), "", zipOutputStream)) {
                }
            } finally {
                zipOutputStream.finish();
                zipOutputStream.close();
            }
        }
    }

    public static List LIZIZ(File file, File file2) throws Throwable {
        ZipFile zipFile = null;
        if (file == null || file2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            ZipFile zipFile2 = new ZipFile(file);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                Intrinsics.checkNotNullExpressionValue(enumerationEntries, "entries(...)");
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    Intrinsics.checkNotNull(zipEntryNextElement, "null cannot be cast to non-null type java.util.zip.ZipEntry");
                    ZipEntry zipEntry = zipEntryNextElement;
                    String name = zipEntry.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(name, "\\", "/", false, 4, (Object) null);
                    if (!StringsKt__StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "../", false, 2, (Object) null) && !LIZ(file2, arrayList, zipFile2, zipEntry, strReplace$default)) {
                        zipFile2.close();
                        return arrayList;
                    }
                }
                zipFile2.close();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                zipFile = zipFile2;
                if (zipFile != null) {
                    zipFile.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean LIZJ(File file, String str, ZipOutputStream zipOutputStream) throws IOException {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        if (str != null) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                if (!Character.isWhitespace(str.charAt(i))) {
                    str2 = File.separator;
                    break;
                }
            }
            str2 = "";
        } else {
            str2 = "";
        }
        sb.append(str2);
        sb.append(file.getName());
        String strRelease = StringBuilderCache.release(sb);
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                while (it.hasNext()) {
                    File file2 = (File) it.next();
                    Intrinsics.checkNotNull(file2);
                    if (!LIZJ(file2, strRelease, zipOutputStream)) {
                        return false;
                    }
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append('/');
                ZipEntry zipEntry = new ZipEntry(StringBuilderCache.release(sb2));
                zipEntry.setComment(null);
                zipOutputStream.putNextEntry(zipEntry);
                zipOutputStream.closeEntry();
            }
            return true;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        try {
            ZipEntry zipEntry2 = new ZipEntry(strRelease);
            zipEntry2.setComment(null);
            zipOutputStream.putNextEntry(zipEntry2);
            byte[] bArr = new byte[8192];
            while (true) {
                int i2 = bufferedInputStream.read(bArr, 0, 8192);
                if (i2 != -1) {
                    zipOutputStream.write(bArr, 0, i2);
                } else {
                    zipOutputStream.closeEntry();
                    return true;
                }
            }
        } finally {
            bufferedInputStream.close();
        }
    }

    public static boolean LIZ(File file, List list, ZipFile zipFile, ZipEntry zipEntry, String str) throws Throwable {
        File file2 = new File(file, str);
        ((ArrayList) list).add(file2);
        if (zipEntry.isDirectory()) {
            return C0HQ8.LJ(file2);
        }
        if (!C0HQ8.LJFF(file2)) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream = null;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntry));
        try {
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file2));
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i != -1) {
                        bufferedOutputStream2.write(bArr, 0, i);
                    } else {
                        bufferedInputStream.close();
                        bufferedOutputStream2.close();
                        return true;
                    }
                }
            } catch (Throwable th) {
                th = th;
                bufferedOutputStream = bufferedOutputStream2;
                bufferedInputStream.close();
                if (bufferedOutputStream != null) {
                    bufferedOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
