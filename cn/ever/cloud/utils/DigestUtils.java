package cn.ever.cloud.utils;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.zip.CRC32;

/* loaded from: classes6.dex */
public final class DigestUtils {
    public static HashResult calcHashResult(FileDescriptor fileDescriptor) throws Throwable {
        BufferedInputStream bufferedInputStream = null;
        try {
            byte[] bArr = new byte[4096];
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(fileDescriptor));
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                CRC32 crc32 = new CRC32();
                while (true) {
                    int i = bufferedInputStream2.read(bArr);
                    if (i > 0) {
                        messageDigest.update(bArr, 0, i);
                        crc32.update(bArr, 0, i);
                    } else {
                        HashResult hashResult = new HashResult(HexUtils.fromBytes(messageDigest.digest()), Long.valueOf(crc32.getValue()));
                        IOUtils.close((InputStream) bufferedInputStream2);
                        return hashResult;
                    }
                }
            } catch (Throwable th) {
                th = th;
                bufferedInputStream = bufferedInputStream2;
                IOUtils.close((InputStream) bufferedInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static class HashResult {
        public final Long crc;
        public final String md5;

        public HashResult(String str, Long l) {
            this.md5 = str;
            this.crc = l;
        }
    }

    public static ParcelFileDescriptor getPfd(Context context, Uri uri) {
        return context.getContentResolver().openFileDescriptor(uri, "r");
    }

    public static HashResult calcHashResult(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                try {
                    Uri uriFromFile = Uri.fromFile(new File(str));
                    ParcelFileDescriptor pfd = getPfd(context, uriFromFile);
                    if (pfd != null) {
                        HashResult hashResultCalcHashResult = calcHashResult(pfd.getFileDescriptor());
                        IOUtils.close(pfd);
                        return hashResultCalcHashResult;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get pfd return null. uri: ");
                    sb.append(uriFromFile);
                    throw new NullPointerException(StringBuilderCache.release(sb));
                } catch (IOException e) {
                    LogHelper logHelper = LogHelper.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("calc hash result error: path=");
                    sb2.append(str);
                    sb2.append(", error=");
                    sb2.append(e);
                    logHelper.e("DigestUtils", StringBuilderCache.release(sb2));
                    throw e;
                }
            } catch (Throwable th) {
                IOUtils.close((Closeable) null);
                throw th;
            }
        }
        throw new IllegalArgumentException("file path cannot be empty");
    }
}
