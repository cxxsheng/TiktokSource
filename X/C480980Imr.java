package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Imr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480980Imr {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir);
        sb.append("/StarkContainer");
        return StringBuilderCache.release(sb);
    }

    public static String LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir);
        sb.append("/StarkContainer");
        return StringBuilderCache.release(sb);
    }

    public static String LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
        sb.append("/StarkContainer");
        return StringBuilderCache.release(sb);
    }

    public static String LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir);
        sb.append("/StarkContainer");
        return StringBuilderCache.release(sb);
    }

    public static String LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir);
        sb.append("/_uccache");
        return StringBuilderCache.release(sb);
    }

    public static String LJIIIIZZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir);
        sb.append("/_uccache");
        return StringBuilderCache.release(sb);
    }

    public static String LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
        sb.append("/_ucfiles");
        return StringBuilderCache.release(sb);
    }

    public static String LJIIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir);
        sb.append("/_ucfiles");
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZ(File file) {
        if (file == null || !file.exists() || !file.isDirectory()) {
            return false;
        }
        if (file.list() != null) {
            String[] list = file.list();
            Intrinsics.checkNotNull(list);
            if (list.length != 0) {
                return false;
            }
        }
        return true;
    }

    public static void LIZJ(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (file.isFile()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                for (File childFile : fileArrListFiles) {
                    Intrinsics.checkNotNullExpressionValue(childFile, "childFile");
                    LIZJ(childFile);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.com.ut.uni26", "del", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("StarkPathUtil", e);
        }
    }

    public static void LJIIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(LJIIIZ(context));
        File file2 = new File(LJIIIIZZ(context));
        File file3 = new File(LJIIJ(context));
        File file4 = new File(LJII(context));
        File file5 = new File(LJFF(context));
        File file6 = new File(LJ(context));
        File file7 = new File(LJI(context));
        File file8 = new File(LIZLLL(context));
        if (file.exists() && !file5.exists()) {
            file.renameTo(file5);
        }
        if (file2.exists() && !file6.exists()) {
            file2.renameTo(file6);
        }
        if (file3.exists() && !file7.exists()) {
            file3.renameTo(file7);
        }
        if (file4.exists() && !file8.exists()) {
            file4.renameTo(file8);
        }
    }

    public static String LIZIZ(String dir, String... path) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = new StringBuilder(dir);
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (StringsKt__StringsJVMKt.endsWith$default(dir, separator, false, 2, null)) {
            sb.deleteCharAt(sb.length() - 1);
        }
        for (String str : path) {
            if (!TextUtils.isEmpty(str)) {
                sb.append(File.separator);
                sb.append(str);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public static void LJIIJJI(File src, File dest) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(dest, "dest");
        if (Intrinsics.areEqual(src.getPath(), dest.getPath()) || !src.exists()) {
            return;
        }
        if (!src.isDirectory()) {
            String path = dest.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "dest.path");
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            if (StringsKt__StringsJVMKt.endsWith$default(path, separator, false, 2, null)) {
                dest.mkdirs();
                dest = new File(dest, src.getName());
            } else if (dest.getParentFile() != null) {
                File parentFile = dest.getParentFile();
                Intrinsics.checkNotNull(parentFile);
                if (!parentFile.exists()) {
                    File parentFile2 = dest.getParentFile();
                    Intrinsics.checkNotNull(parentFile2);
                    parentFile2.mkdirs();
                }
            }
            src.renameTo(dest);
            return;
        }
        File[] fileArrListFiles = src.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file : fileArrListFiles) {
                if (!dest.exists()) {
                    dest.mkdirs();
                }
                LJIIJJI(file, new File(dest, file.getName()));
            }
        }
        LIZJ(src);
    }
}
