package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HPL, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(File file, ZipInputStream zipInputStream, C0HPM c0hpm) throws IOException {
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            while (nextEntry != null) {
                String name = nextEntry.getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "finalNextEntry.name");
                String name2 = c0hpm.LIZ(name);
                if (name2 == null) {
                    name2 = nextEntry.getName();
                }
                Intrinsics.checkExpressionValueIsNotNull(name2, "name");
                if (StringsKt__StringsKt.contains$default((CharSequence) name2, (CharSequence) "..", false, 2, (Object) null)) {
                    BdpLogger.e("MetaHelper", "filename contains ..");
                    return;
                }
                File file2 = new File(file, name2);
                String canonicalPath = file2.getCanonicalPath();
                Intrinsics.checkExpressionValueIsNotNull(canonicalPath, "file.canonicalPath");
                String canonicalPath2 = file.getCanonicalPath();
                Intrinsics.checkExpressionValueIsNotNull(canonicalPath2, "saveDir.canonicalPath");
                if (!StringsKt__StringsJVMKt.startsWith$default(canonicalPath, canonicalPath2, false, 2, null)) {
                    BdpLogger.e("MetaHelper", "unzip slip");
                    return;
                }
                if (StringsKt__StringsJVMKt.endsWith$default(name2, "/", false, 2, null)) {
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
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.met3.bas1.com.MetaHelper", "decompressFile", "java/io/IOException", ProfileManager.VERSION);
        }
    }
}
