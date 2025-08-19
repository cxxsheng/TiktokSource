package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* renamed from: X.0HPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444920HPz {
    public static void LIZ(String str, List list) throws Throwable {
        ZipOutputStream zipOutputStream;
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(File.separator);
        sb.append("dump.xzip");
        ZipOutputStream zipOutputStream2 = null;
        try {
            try {
                try {
                    zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(StringBuilderCache.release(sb))));
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.lik1.leakdetector.ut.zip6", "packageFiles", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
            zipOutputStream = zipOutputStream2;
            if (zipOutputStream != null) {
            }
            throw th;
        }
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                File file = new File((String) it.next());
                if (file.exists()) {
                    if (file.isDirectory()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(file.getName());
                        sb2.append(File.separator);
                        LIZIZ(file, zipOutputStream, StringBuilderCache.release(sb2));
                    } else {
                        LIZIZ(file, zipOutputStream, "");
                    }
                }
            }
            zipOutputStream.flush();
            zipOutputStream.closeEntry();
            zipOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            zipOutputStream2 = zipOutputStream;
            CatcherTrace.reportThrowable(e, "c.b.lik1.leakdetector.ut.zip6", "packageFiles", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (zipOutputStream2 != null) {
                zipOutputStream2.closeEntry();
                zipOutputStream2.close();
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                throw th;
            } catch (IOException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.lik1.leakdetector.ut.zip6", "packageFiles", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                throw th;
            }
        }
    }

    public static void LIZIZ(File file, ZipOutputStream zipOutputStream, String str) throws IOException {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                if (file2 != null) {
                    if (file2.isDirectory()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(file.getName());
                        String str2 = File.separator;
                        sb.append(str2);
                        sb.append(file2.getName());
                        sb.append(str2);
                        str = StringBuilderCache.release(sb);
                        LIZIZ(file2, zipOutputStream, str);
                    } else {
                        LIZIZ(file2, zipOutputStream, str);
                    }
                }
            }
            return;
        }
        byte[] bArr = new byte[2048];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(file.getName());
        zipOutputStream.putNextEntry(new ZipEntry(StringBuilderCache.release(sb2)));
        while (true) {
            int i = bufferedInputStream.read(bArr);
            if (i != -1) {
                zipOutputStream.write(bArr, 0, i);
            } else {
                bufferedInputStream.close();
                return;
            }
        }
    }
}
