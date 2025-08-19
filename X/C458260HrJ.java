package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.helper.NativeLibHelper;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: X.0HrJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458260HrJ {
    public static final List<InterfaceC458270HrK> LIZ = new ArrayList();
    public static final List<String> LIZIZ = new ArrayList();
    public static final Pattern LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("lib\\w+\\.so");

    public static synchronized boolean LIZ(String str, String str2) {
        String strMapLibraryName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(", pkg=");
        sb.append(str);
        sb.append(", libName=");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (((ArrayList) LIZIZ).contains(str2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SafelyLibraryLoader loadLibrary, already loaded");
            sb2.append(strRelease);
            MiraLogger.LJ("mira/so", StringBuilderCache.release(sb2));
            return true;
        }
        if (!TextUtils.isEmpty(str) && C457880Hqh.LIZ(str)) {
            if (!LIZJ.matcher(str2).matches()) {
                strMapLibraryName = System.mapLibraryName(str2);
            } else {
                strMapLibraryName = str2;
            }
            int iLJFF = C457880Hqh.LJFF(str);
            File file = new File(C458640Hrv.LJII(str, iLJFF), strMapLibraryName);
            try {
                Iterator it = ((ArrayList) LIZ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC458270HrK) it.next()).onLoad();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(file.getPath());
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("SafelyLibraryLoader loadLibrary, System.load() success");
                sb3.append(strRelease);
                MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb3));
                ((ArrayList) LIZIZ).add(str2);
                return true;
            } catch (UnsatisfiedLinkError e) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("SafelyLibraryLoader loadLibrary failed retry unzip .so from apk, cause=");
                sb4.append(e.getMessage());
                MiraLogger.LIZIZ("mira/so", StringBuilderCache.release(sb4), null);
                Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(str);
                C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
                if (c458800HsB != null && c458800HsB.LJIIIZ && pluginLIZJ != null && pluginLIZJ.s) {
                    return false;
                }
                if (!LIZIZ(new File(C458640Hrv.LJIIL(iLJFF, str)), strMapLibraryName, file, strRelease)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("SafelyLibraryLoader loadLibrary unpackLibrary result=false");
                    sb5.append(strRelease);
                    MiraLogger.LJ("mira/so", StringBuilderCache.release(sb5));
                    return false;
                }
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(file.getPath());
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("SafelyLibraryLoader loadLibrary retry System.load() success");
                    sb6.append(strRelease);
                    MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb6));
                    ((ArrayList) LIZIZ).add(str2);
                    return true;
                } catch (Throwable unused) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("SafelyLibraryLoader loadLibrary retry System.load() error, cause=");
                    sb7.append(e.getMessage());
                    MiraLogger.LIZIZ("mira/so", StringBuilderCache.release(sb7), null);
                    return false;
                }
            } catch (Throwable unused2) {
                return false;
            }
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("SafelyLibraryLoader loadLibrary, plugin unInstalled");
        sb8.append(strRelease);
        MiraLogger.LJ("mira/so", StringBuilderCache.release(sb8));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZIZ(File file, String str, File file2, String str2) throws IOException {
        ZipFile zipFile;
        InputStream inputStream;
        ZipFile zipFile2 = null;
        try {
            ZipFile zipFile3 = new ZipFile(file, 1);
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lib/");
                sb.append(NativeLibHelper.getHostAbi());
                sb.append("/");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                ZipEntry entry = zipFile3.getEntry(strRelease);
                if (entry == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SafelyLibraryLoader unpackLibrary zipEntry[");
                    sb2.append(strRelease);
                    sb2.append("] null, apk=");
                    sb2.append(file);
                    sb2.append(str2);
                    MiraLogger.LJ("mira/so", StringBuilderCache.release(sb2));
                    try {
                        zipFile3.close();
                    } catch (Exception unused) {
                    }
                    return false;
                }
                if (file2.exists()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("SafelyLibraryLoader unpackLibrary delete exist soFile");
                    sb3.append(file2.getAbsolutePath());
                    sb3.append(str2);
                    MiraLogger.LJ("mira/so", StringBuilderCache.release(sb3));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
                file2.createNewFile();
                inputStream = zipFile3.getInputStream(entry);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bArr = new byte[16384];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i <= 0) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i);
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("SafelyLibraryLoader unpackLibrary success apk=");
                        sb4.append(file);
                        sb4.append(str2);
                        MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb4));
                        C444690HPc.LIZ(inputStream);
                        C444690HPc.LIZ(fileOutputStream);
                        try {
                            zipFile3.close();
                        } catch (Exception unused2) {
                        }
                        return true;
                    } catch (Throwable unused3) {
                        zipFile2 = fileOutputStream;
                        zipFile = zipFile2;
                        zipFile2 = zipFile3;
                        try {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("SafelyLibraryLoader unpackLibrary throwable, apk=");
                            sb5.append(file);
                            sb5.append(str2);
                            MiraLogger.LJ("mira/so", StringBuilderCache.release(sb5));
                            if (zipFile2 != null) {
                                try {
                                    zipFile2.close();
                                } catch (Exception unused4) {
                                }
                            }
                            return false;
                        } finally {
                            if (inputStream != null) {
                                C444690HPc.LIZ(inputStream);
                            }
                            if (zipFile != null) {
                                C444690HPc.LIZ(zipFile);
                            }
                            if (zipFile2 != null) {
                                try {
                                    zipFile2.close();
                                } catch (Exception unused5) {
                                }
                            }
                        }
                    }
                } catch (Throwable unused6) {
                }
            } catch (Throwable unused7) {
                inputStream = null;
            }
        } catch (Throwable unused8) {
            zipFile = null;
            inputStream = null;
        }
    }
}
