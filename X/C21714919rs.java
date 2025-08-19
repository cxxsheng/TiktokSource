package X;

import com.GlobalProxyLancet;
import java.io.File;
import java.io.FileInputStream;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;

/* renamed from: X.19rs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21714919rs {
    public static void LIZ(File file) {
        File[] fileArrListFiles;
        if (file != null && file.exists()) {
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    LIZ(file2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static String LIZIZ(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileChannel channel = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                channel = fileInputStream.getChannel();
                try {
                    String string = Charset.defaultCharset().newDecoder().decode(channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size()).asReadOnlyBuffer()).toString();
                    C444690HPc.LIZ(channel);
                    C444690HPc.LIZ(fileInputStream);
                    return string;
                } catch (Throwable th) {
                    th = th;
                    C444690HPc.LIZ(channel);
                    C444690HPc.LIZ(fileInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    public static File LIZJ(File file, String str) {
        File file2 = new File(str);
        if (file.renameTo(file2)) {
            return file2;
        }
        return null;
    }
}
