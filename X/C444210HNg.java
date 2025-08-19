package X;

import android.content.Context;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;

/* renamed from: X.0HNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444210HNg {
    public static String LIZ(String str, StringBuilder sb, Context context) {
        FileInputStream fileInputStream;
        File file = new File(str);
        if (!file.exists()) {
            sb.append("file not exist.path:");
            sb.append(str);
            sb.append("\r\n");
            return null;
        }
        if (file.length() == 0) {
            sb.append("file size is zore.");
            sb.append("\r\n");
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Exception e) {
            e = e;
            fileInputStream = null;
        }
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            byte[] bArr = new byte[10240];
            while (true) {
                int i = fileInputStream.read(bArr, 0, 10240);
                if (i != -1) {
                    gZIPOutputStream.write(bArr, 0, i);
                } else {
                    gZIPOutputStream.flush();
                    gZIPOutputStream.finish();
                    gZIPOutputStream.close();
                    fileInputStream.close();
                    String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                    byteArrayOutputStream.close();
                    return strEncodeToString;
                }
            }
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.TTCrashUtil", "getCrashFileContext", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.ttm2.pl.TTCrashUtil", "getCrashFileContext", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.ttm2.pl.TTCrashUtil", "getCrashFileContext", "java/io/IOException", ProfileManager.VERSION);
            }
            sb.append("gzip file is error.error:");
            sb.append(e.getMessage());
            return null;
        }
    }
}
