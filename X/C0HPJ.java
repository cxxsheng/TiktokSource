package X;

import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HPJ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPJ {
    public static void LIZ(File file, File file2) throws IOException {
        try {
            ZipFile zipFile = new ZipFile(file);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                String name = zipEntryNextElement.getName();
                Intrinsics.checkNotNull(name);
                if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "../", false, 2, (Object) null)) {
                    String canonicalPath = new File(file2, name).getCanonicalPath();
                    Intrinsics.checkNotNullExpressionValue(canonicalPath, "getCanonicalPath(...)");
                    String canonicalPath2 = file2.getCanonicalPath();
                    Intrinsics.checkNotNullExpressionValue(canonicalPath2, "getCanonicalPath(...)");
                    if (StringsKt__StringsJVMKt.startsWith$default(canonicalPath, canonicalPath2, false, 2, null)) {
                        File file3 = new File(file2, name);
                        if (zipEntryNextElement.isDirectory()) {
                            file3.mkdirs();
                        } else {
                            File parentFile = file3.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            file3.createNewFile();
                            InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                            FileOutputStream fileOutputStream = new FileOutputStream(file3);
                            byte[] bArr = new byte[1024];
                            for (int i = inputStream.read(bArr); i != -1; i = inputStream.read(bArr)) {
                                fileOutputStream.write(bArr, 0, i);
                            }
                            fileOutputStream.close();
                            inputStream.close();
                        }
                    } else {
                        throw new SecurityException("unzip slip");
                    }
                } else {
                    throw new SecurityException("unzip slip");
                }
            }
        } catch (SecurityException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.con1.rem.sub3.unz", "unzfi", "java/lang/SecurityException", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ("unzip slip error");
        }
    }
}
