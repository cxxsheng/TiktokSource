package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HPy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444910HPy {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(File file) {
        if (file != null) {
            try {
                if (file.exists() && file.isDirectory()) {
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles != null) {
                        for (File file2 : fileArrListFiles) {
                            if (file2.isDirectory()) {
                                LIZJ(file2);
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                            }
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sw.t.com.FileUtils", "remdir", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }

    public static File LIZ(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!TextUtils.isEmpty(path)) {
            File file = new File(path);
            if (!file.exists()) {
                if (!z) {
                    file.mkdirs();
                } else {
                    try {
                        File parentFile = file.getParentFile();
                        Intrinsics.checkNotNull(parentFile);
                        if (!parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                        Result.m1866constructorimpl(Boolean.valueOf(file.createNewFile()));
                        return file;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sw.t.com.FileUtils", "cfi", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return file;
                    }
                }
            }
            return file;
        }
        return null;
    }

    public static void LIZIZ(File file, ZipOutputStream zipOutputStream, String str) throws Throwable {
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
                        LIZIZ(file2, zipOutputStream, StringBuilderCache.release(sb));
                    } else {
                        LIZIZ(file2, zipOutputStream, str);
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
                CatcherTrace.reportThrowable(th2, "c.b.sw.t.com.FileUtils", "rec21z", "java/lang/Throwable", ProfileManager.VERSION);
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
}
