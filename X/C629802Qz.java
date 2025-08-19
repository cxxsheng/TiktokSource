package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.aweme.storage.autoclean.CommonAutoCleanSettingsBugfix;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C629802Qz {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v18, types: [T] */
    /* JADX WARN: Type inference failed for: r1v20, types: [X.02R0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, X.02R0] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(android.content.Context r23) {
        /*
            Method dump skipped, instructions count: 1060
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C629802Qz.LIZJ(android.content.Context):void");
    }

    public static boolean LIZ(File file, long j) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return true;
        }
        Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
        while (it.hasNext()) {
            File file2 = (File) it.next();
            if (file2.isDirectory()) {
                Intrinsics.checkNotNull(file2);
                if (!LIZ(file2, j)) {
                    return false;
                }
            } else if (file2.lastModified() > j) {
                return false;
            }
        }
        return true;
    }

    public static String LJ(Context context, String path) {
        File parentFile;
        String absolutePath;
        String absolutePath2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        String str = "invalid";
        if (StringsKt__StringsJVMKt.startsWith$default(path, "internal", false, 2, null)) {
            File parentFile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParentFile();
            if (parentFile2 != null && (absolutePath2 = parentFile2.getAbsolutePath()) != null) {
                str = absolutePath2;
            }
            return StringsKt__StringsJVMKt.replace$default(path, "internal", str, false, 4, (Object) null);
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(path, "external", false, 2, null)) {
            return path;
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && (parentFile = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getParentFile()) != null && (absolutePath = parentFile.getAbsolutePath()) != null) {
            str = absolutePath;
        }
        return StringsKt__StringsJVMKt.replace$default(path, "external", str, false, 4, (Object) null);
    }

    public static void LIZIZ(File directory, long j) {
        int length;
        Intrinsics.checkNotNullParameter(directory, "directory");
        long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(j);
        if (!directory.isDirectory()) {
            if (directory.lastModified() <= jCurrentTimeMillis) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(directory);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clean file: ");
                sb.append(directory.getAbsolutePath());
                StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cant clean file: ");
                sb2.append(directory.getAbsolutePath());
                StringBuilderCache.release(sb2);
            }
        }
        File[] fileArrListFiles = directory.listFiles();
        if (fileArrListFiles != null) {
            length = fileArrListFiles.length;
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file = (File) it.next();
                if (file.isDirectory()) {
                    Intrinsics.checkNotNull(file);
                    if (LIZ(file, jCurrentTimeMillis)) {
                        FilesKt__UtilsKt.deleteRecursively(file);
                    }
                } else if (file.lastModified() <= jCurrentTimeMillis) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("clean child file: ");
                    sb3.append(file.getAbsolutePath());
                    StringBuilderCache.release(sb3);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("cant clean child file: ");
                    sb4.append(file.getAbsolutePath());
                    StringBuilderCache.release(sb4);
                }
            }
        } else {
            length = 0;
        }
        if (directory.isDirectory()) {
            File[] fileArrListFiles2 = directory.listFiles();
            if ((fileArrListFiles2 == null || fileArrListFiles2.length == 0) && length > 0 && ((Boolean) CommonAutoCleanSettingsBugfix.LIZ.getValue()).booleanValue()) {
                FilesKt__UtilsKt.deleteRecursively(directory);
            }
        }
    }

    public static void LIZLLL(long j, String pathWithPattern) {
        List listSplit$default;
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(pathWithPattern, "pathWithPattern");
        if (StringsKt__StringsKt.contains$default((CharSequence) pathWithPattern, (CharSequence) "$$", false, 2, (Object) null) && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) pathWithPattern, new String[]{"$$"}, false, 0, 6, (Object) null)) != null && !listSplit$default.isEmpty() && listSplit$default.size() <= 2) {
            String str = (String) listSplit$default.get(0);
            String str2 = (String) listSplit$default.get(1);
            if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
                File file = new File(str);
                if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                    try {
                        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2);
                        Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                        while (it.hasNext()) {
                            File file2 = (File) it.next();
                            String name = file2.getName();
                            if (name != null && name.length() != 0 && patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(name).find()) {
                                Intrinsics.checkNotNull(file2);
                                LIZIZ(file2, j);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.aw.sto1.aut3.com333", "delexp1fil3wpat1", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
    }
}
