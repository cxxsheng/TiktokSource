package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.19wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21744619wf {
    public static File LIZ;

    public static File LIZLLL() {
        File file = LIZ;
        if (file == null) {
            String property = System.getProperty("java.io.tmpdir", ".");
            if (C19586911dQ.LIZ(property)) {
                return null;
            }
            File file2 = new File(property);
            file2.mkdirs();
            return file2;
        }
        if (!file.exists()) {
            LIZ.mkdirs();
        }
        return LIZ;
    }

    public static File LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttapkdiffpatch");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        LIZLLL();
        return LIZIZ(strRelease, "tmp");
    }

    public static boolean LIZJ(File file) {
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                        return false;
                    }
                } else if (file2.isDirectory() && !LIZJ(file2)) {
                    return false;
                }
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static File LIZIZ(String str, String str2) throws IOException {
        File fileCreateTempFile = File.createTempFile(str, str2, LIZLLL());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_deleteOnExit(fileCreateTempFile);
        if (fileCreateTempFile != null && !fileCreateTempFile.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tmpFile isn't exist after create");
            sb.append(fileCreateTempFile.getPath());
            StringBuilderCache.release(sb);
        }
        return fileCreateTempFile;
    }

    public static void LJ(File file, OutputStream outputStream) throws Throwable {
        BufferedInputStream bufferedInputStream;
        long length;
        byte[] bArr;
        try {
            length = file.length();
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        } catch (Throwable th) {
            th = th;
            bufferedInputStream = null;
        }
        try {
            if (32768 < length) {
                bArr = new byte[32768];
            } else {
                bArr = new byte[(int) length];
            }
            while (length > 0) {
                int i = bufferedInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                outputStream.write(bArr, 0, i);
                length -= i;
                if (length <= 32768 && length > 0) {
                    bArr = new byte[(int) length];
                }
            }
            outputStream.flush();
            C1791980wcj.LIZ(bufferedInputStream);
        } catch (Throwable th2) {
            th = th2;
            outputStream.flush();
            C1791980wcj.LIZ(bufferedInputStream);
            throw th;
        }
    }
}
