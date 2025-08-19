package cn.ever.cloud.utils;

import android.database.Cursor;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileChannel;

/* loaded from: classes6.dex */
public final class IOUtils {
    public static void close(FileChannel fileChannel) throws IOException {
        if (fileChannel == null) {
            return;
        }
        try {
            fileChannel.close();
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void close(Cursor cursor) {
        if (cursor == null) {
            return;
        }
        try {
            cursor.close();
        } catch (Throwable th) {
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("close fail ");
            sb.append(th);
            logHelper.w("IOUtils", StringBuilderCache.release(sb));
        }
    }

    public static byte[] toByteArray(InputStream inputStream) {
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (-1 != i) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        return byteArrayOutputStream.toByteArray();
                    }
                }
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                close(inputStream);
                return null;
            }
        } finally {
            close(inputStream);
        }
    }

    public static void close(InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        try {
            inputStream.close();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("close fail ");
            sb.append(th);
            logHelper.w("IOUtils", StringBuilderCache.release(sb));
        }
    }

    public static void close(OutputStream outputStream) {
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.close();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("close fail ");
            sb.append(th);
            logHelper.w("IOUtils", StringBuilderCache.release(sb));
        }
    }

    public static void close(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("close fail ");
            sb.append(th);
            logHelper.w("IOUtils", StringBuilderCache.release(sb));
        }
    }
}
