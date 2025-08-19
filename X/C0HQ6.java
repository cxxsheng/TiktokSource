package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HQ6, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HQ6 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final byte[] LIZIZ(String str) {
        File file = new File(str);
        if (file.exists()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                int length = (int) file.length();
                byte[] bArr = new byte[length];
                int i = 0;
                while (true) {
                    int i2 = i + 1000;
                    if (i2 >= length) {
                        break;
                    }
                    fileInputStream.read(bArr, i, 1000);
                    i = i2;
                }
                while (i < length) {
                    bArr[i] = (byte) fileInputStream.read();
                    i++;
                }
                fileInputStream.close();
                return bArr;
            } catch (Exception e) {
                try {
                    CatcherTrace.reportThrowable(e, "c.b.a.ad.sec.adlp.ut.io.IOUtils", "getByteArray", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.ad.sec.adlp.ut.io.IOUtils", "getByteArray", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
        return null;
    }

    @JvmStatic
    public static final int LIZ(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 == i) {
                break;
            }
            outputStream.write(bArr, 0, i);
            j += i;
        }
        if (j > 2147483647L) {
            return -1;
        }
        return (int) j;
    }

    @JvmStatic
    public static final void LIZJ(String str, String str2) throws IOException {
        File file = new File(str);
        if (file.isDirectory()) {
            String[] entries = file.list();
            byte[] bArr = new byte[4096];
            new Ref.IntRef();
            ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(str2));
            Intrinsics.checkExpressionValueIsNotNull(entries, "entries");
            for (String str3 : entries) {
                File file2 = new File(file, str3);
                if (!file2.isDirectory()) {
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    String path = file2.getPath();
                    Intrinsics.checkExpressionValueIsNotNull(path, "f.path");
                    zipOutputStream.putNextEntry(new ZipEntry(StringsKt__StringsKt.substringAfterLast$default(path, "/", (String) null, 2, (Object) null)));
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            zipOutputStream.write(bArr, 0, i);
                        }
                    }
                    fileInputStream.close();
                }
            }
            zipOutputStream.close();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Compress: not a directory:  ");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
