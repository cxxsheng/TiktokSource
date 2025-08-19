package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HPx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444900HPx {
    public static void LIZ(File file, ZipOutputStream zipOutputStream, String str) throws Throwable {
        int iLastIndexOf$default;
        int i = 0;
        if (file.isDirectory()) {
            File[] files = file.listFiles();
            Intrinsics.checkNotNullExpressionValue(files, "files");
            int length = files.length;
            while (i < length) {
                File file2 = files[i];
                i++;
                if (file2 != null) {
                    if (file2.isDirectory()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(file.getName());
                        String str2 = File.separator;
                        sb.append((Object) str2);
                        sb.append((Object) file2.getName());
                        sb.append((Object) str2);
                        LIZ(file2, zipOutputStream, StringBuilderCache.release(sb));
                    } else {
                        LIZ(file2, zipOutputStream, str);
                    }
                }
            }
            return;
        }
        byte[] bArr = new byte[2048];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        Throwable th = null;
        try {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "file.name");
            if (StringsKt__StringsKt.contains$default((CharSequence) name, '.', false, 2, (Object) null) && (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) name, '.', 0, false, 6, (Object) null)) >= 0) {
                String strSubstring = name.substring(0, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String strReplace$default = StringsKt__StringsJVMKt.replace$default(strSubstring, '.', '_', false, 4, (Object) null);
                String strSubstring2 = name.substring(iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                name = Intrinsics.stringPlus(strReplace$default, strSubstring2);
            }
            zipOutputStream.putNextEntry(new ZipEntry(Intrinsics.stringPlus(str, name)));
            while (true) {
                int i2 = bufferedInputStream.read(bArr);
                if (i2 != -1) {
                    zipOutputStream.write(bArr, 0, i2);
                } else {
                    CloseableKt.closeFinally(bufferedInputStream, null);
                    return;
                }
            }
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.sw.t.ut.zip", "rec21z", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(bufferedInputStream, th);
                throw th;
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(String dir, String fileName, List filePathList) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(filePathList, "filePathList");
        if (filePathList.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(dir);
            sb.append((Object) File.separator);
            sb.append(fileName);
            File file = new File(StringBuilderCache.release(sb));
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
            Throwable th = null;
            try {
                Iterator it = filePathList.iterator();
                while (it.hasNext()) {
                    File file2 = new File((String) it.next());
                    if (file2.exists()) {
                        if (file2.isDirectory()) {
                            LIZ(file2, zipOutputStream, Intrinsics.stringPlus(file2.getName(), File.separator));
                        } else {
                            LIZ(file2, zipOutputStream, "");
                        }
                    }
                }
                zipOutputStream.flush();
                file.getAbsolutePath();
                CloseableKt.closeFinally(zipOutputStream, null);
            } finally {
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sw.t.ut.zip", "z", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
