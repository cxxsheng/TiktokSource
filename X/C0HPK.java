package X;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HPK, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(File file, ZipInputStream zipInputStream) throws IOException {
        String name;
        File file2;
        String canonicalPath;
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        String saveDirCanonicalPath = file.getCanonicalPath();
        while (nextEntry != null) {
            do {
                name = nextEntry.getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "..", false, 2, (Object) null)) {
                    file2 = new File(file, name);
                    String canonicalPath2 = file2.getCanonicalPath();
                    Intrinsics.checkExpressionValueIsNotNull(canonicalPath2, "file.canonicalPath");
                    Intrinsics.checkExpressionValueIsNotNull(saveDirCanonicalPath, "saveDirCanonicalPath");
                    if (StringsKt__StringsJVMKt.startsWith$default(canonicalPath2, saveDirCanonicalPath, false, 2, null)) {
                        canonicalPath = file2.getCanonicalPath();
                        Intrinsics.checkExpressionValueIsNotNull(canonicalPath, "file.canonicalPath");
                    } else {
                        throw new SecurityException("unzip slip");
                    }
                } else {
                    throw new SecurityException("unzip slip");
                }
            } while (!StringsKt__StringsKt.contains$default((CharSequence) canonicalPath, (CharSequence) saveDirCanonicalPath, false, 2, (Object) null));
            if (StringsKt__StringsJVMKt.endsWith$default(name, "/", false, 2, null)) {
                file2.mkdirs();
            } else {
                File parentFile = file2.getParentFile();
                if (parentFile != null && !parentFile.exists()) {
                    parentFile.mkdirs();
                }
                if (!file2.exists()) {
                    file2.createNewFile();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = zipInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        bufferedOutputStream.write(bArr, 0, i);
                    }
                }
                bufferedOutputStream.close();
                fileOutputStream.close();
            }
            zipInputStream.closeEntry();
            nextEntry = zipInputStream.getNextEntry();
        }
    }
}
