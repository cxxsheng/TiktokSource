package X;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: X.0HPU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPU {
    public static final List<String> LIZ = new ArrayList();

    public static File LIZ(Context context, String str) {
        String strMapLibraryName = System.mapLibraryName("monitorcollector-lib");
        if (context == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context) == null) {
            return null;
        }
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "libso");
        if (!file.exists()) {
            new File(file.getAbsolutePath()).mkdirs();
        }
        if (!TextUtils.isEmpty(str)) {
            str = str.replace(context.getPackageName(), "").replace(Constants.COLON_SEPARATOR, "");
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_");
                str = StringBuilderCache.release(sb);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(strMapLibraryName);
        return new File(file, StringBuilderCache.release(sb2));
    }

    public static synchronized boolean LIZIZ(Context context, String str) {
        List<String> list = LIZ;
        if (((ArrayList) list).contains("monitorcollector-lib")) {
            return true;
        }
        try {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("monitorcollector-lib");
                ((ArrayList) list).add("monitorcollector-lib");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mon.uti.jni.SafelyLibraryLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.mon.uti.jni.SafelyLibraryLoader", "lolib", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            C1284320jPv.LIZJ("APM-LoadLibrary", "System loadFailed", e);
            File fileLIZ = LIZ(context, str);
            if (fileLIZ == null) {
                return false;
            }
            if (fileLIZ.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ);
            }
            if (LIZJ(context, fileLIZ) != null) {
                return false;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(fileLIZ.getAbsolutePath());
                ((ArrayList) LIZ).add("monitorcollector-lib");
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.mon.uti.jni.SafelyLibraryLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                C1284320jPv.LIZJ("APM-LoadLibrary", "Unpack loadFailed", th2);
                return false;
            }
        }
        return true;
    }

    public static String LIZJ(Context context, File file) {
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        ZipFile zipFile = null;
        try {
            ZipFile zipFile2 = new ZipFile(new File(context.getApplicationInfo().sourceDir), 1);
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lib/");
                String str = Build.CPU_ABI;
                sb.append(str);
                sb.append("/");
                sb.append(System.mapLibraryName("monitorcollector-lib"));
                ZipEntry entry = zipFile2.getEntry(StringBuilderCache.release(sb));
                if (entry == null) {
                    int iIndexOf = str.indexOf(45);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("lib/");
                    if (iIndexOf <= 0) {
                        iIndexOf = str.length();
                    }
                    sb2.append(str.substring(0, iIndexOf));
                    sb2.append("/");
                    sb2.append(System.mapLibraryName("monitorcollector-lib"));
                    String strRelease = StringBuilderCache.release(sb2);
                    entry = zipFile2.getEntry(strRelease);
                    if (entry == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Library entry not found:");
                        sb3.append(strRelease);
                        String strRelease2 = StringBuilderCache.release(sb3);
                        C0HPT.LIZIZ(zipFile2);
                        return strRelease2;
                    }
                }
                file.createNewFile();
                inputStream = zipFile2.getInputStream(entry);
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i > 0) {
                                fileOutputStream.write(bArr, 0, i);
                            } else {
                                C0HPT.LIZJ(file.getAbsolutePath());
                                C0HPT.LIZ(fileOutputStream);
                                C0HPT.LIZ(inputStream);
                                C0HPT.LIZIZ(zipFile2);
                                return null;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        zipFile = zipFile2;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.mon.uti.jni.SafelyLibraryLoader", "unplib", "java/lang/Throwable", ProfileManager.VERSION);
                            return th.getMessage();
                        } finally {
                            C0HPT.LIZ(fileOutputStream);
                            C0HPT.LIZ(inputStream);
                            C0HPT.LIZIZ(zipFile);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            fileOutputStream = null;
        }
    }
}
