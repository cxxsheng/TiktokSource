package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.zip.ZipFile;

/* renamed from: X.0HPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444690HPc {
    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void LIZIZ(ZipFile zipFile) throws IOException {
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void LIZJ(String str, String str2) throws IOException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(str);
            File file2 = new File(str2);
            if (file.exists() && file.isFile() && file.canRead()) {
                if (file2.getParentFile() != null && !file2.getParentFile().exists()) {
                    file2.getParentFile().mkdirs();
                }
                FileInputStream fileInputStream = new FileInputStream(str);
                FileOutputStream fileOutputStream = new FileOutputStream(str2);
                FileLock fileLockLock = null;
                try {
                    try {
                        fileLockLock = new RandomAccessFile(file, "rw").getChannel().lock();
                        LJ(fileInputStream, fileOutputStream, file.length());
                    } catch (IOException e) {
                        if (file2.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                        throw e;
                    } catch (Exception e2) {
                        throw e2;
                    }
                } finally {
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                }
            }
        }
    }

    public static void LIZLLL(String str, String str2) throws Exception {
        File file = new File(str);
        File file2 = new File(str2);
        if (file.exists()) {
            if (file.isDirectory()) {
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (file2.isDirectory()) {
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                        for (File file3 : fileArrListFiles) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(file2);
                            sb.append(File.separator);
                            sb.append(file3.getName());
                            String strRelease = StringBuilderCache.release(sb);
                            if (file3.isDirectory()) {
                                LIZLLL(file3.getAbsolutePath(), strRelease);
                            } else if (!new File(strRelease).exists()) {
                                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file3));
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(strRelease));
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = bufferedInputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        bufferedOutputStream.write(bArr, 0, i);
                                    }
                                }
                                bufferedOutputStream.close();
                                bufferedInputStream.close();
                            }
                        }
                        return;
                    }
                    return;
                }
                throw new Exception("目标文件夹不是目录");
            }
            throw new Exception("源文件夹不是目录");
        }
        throw new Exception("文件夹不存在");
    }

    public static void LJ(InputStream inputStream, OutputStream outputStream, long j) {
        if (inputStream != null) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
            try {
                byte[] bArr = new byte[4096];
                int i = 0;
                while (true) {
                    int i2 = bufferedInputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    bufferedOutputStream.write(bArr, 0, i2);
                    i += i2;
                }
                bufferedOutputStream.flush();
                if (j > 0 && i != j) {
                    throw new IOException("copy is not completed");
                }
            } finally {
                bufferedInputStream.close();
                bufferedOutputStream.close();
            }
        }
    }
}
