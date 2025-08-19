package X;

import android.content.pm.PackageParser;
import com.GlobalProxyLancet;
import com.bytedance.mira.log.MiraLogger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* renamed from: X.0Hr3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458100Hr3 {
    public static PackageParser.Package LIZ(String str) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (C457930Hqm.LIZ()) {
            boolean z = C458160Hr9.LIZ;
            try {
                File file = new File(str);
                if (file.exists()) {
                    try {
                        fileInputStream2 = new FileInputStream(file);
                        try {
                            byte[] bArr = new byte[fileInputStream2.available()];
                            fileInputStream2.read(bArr);
                            PackageParser.Package packageLIZIZ = C458160Hr9.LIZIZ(bArr);
                            fileInputStream2.close();
                            return packageLIZIZ;
                        } catch (Throwable th) {
                            th = th;
                            if (fileInputStream2 != null) {
                                fileInputStream2.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream2 = null;
                    }
                }
            } catch (Throwable unused) {
            }
            return null;
        }
        boolean z2 = C458150Hr8.LIZ;
        try {
            File file2 = new File(str);
            if (!file2.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(file2);
                try {
                    byte[] bArr2 = new byte[fileInputStream.available()];
                    fileInputStream.read(bArr2);
                    PackageParser.Package packageLJI = C458150Hr8.LJI(bArr2);
                    fileInputStream.close();
                    return packageLJI;
                } catch (Throwable th3) {
                    th = th3;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
            }
        } catch (Throwable th5) {
            MiraLogger.LIZIZ("mira/resolve", "PackageParserComponentUtils readPackageWithFile error", th5);
            return null;
        }
    }

    public static void LIZIZ(PackageParser.Package r3, String str) {
        if (C457930Hqm.LIZ()) {
            boolean z = C458160Hr9.LIZ;
            try {
                File file = new File(str);
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                file.createNewFile();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(C458160Hr9.LIZLLL(r3));
                        fileOutputStream.close();
                        return;
                    } catch (Throwable th) {
                        fileOutputStream.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (Throwable unused) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str));
                return;
            }
        }
        boolean z2 = C458150Hr8.LIZ;
        try {
            File file2 = new File(str);
            if (file2.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
            file2.createNewFile();
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    fileOutputStream2.write(C458150Hr8.LJIIJJI(r3));
                    fileOutputStream2.close();
                } catch (Throwable th3) {
                    fileOutputStream2.close();
                    throw th3;
                }
            } catch (Throwable th4) {
            }
        } catch (Throwable th5) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str));
            MiraLogger.LIZIZ("mira/resolve", "PackageParserComponentUtils writePackageWithFile error", th5);
        }
    }
}
