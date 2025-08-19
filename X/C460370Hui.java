package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* renamed from: X.0Hui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460370Hui {
    public static int LJ(InputStream inputStream) {
        return (int) LIZLLL(2, inputStream);
    }

    public static byte[] LIZ(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static void LJI(OutputStream outputStream, int i) throws IOException {
        LJFF(outputStream, i, 2);
    }

    public static long LIZLLL(int i, InputStream inputStream) throws IOException {
        byte[] bArrLIZIZ = LIZIZ(i, inputStream);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += (bArrLIZIZ[i2] & 255) << (i2 * 8);
        }
        return j;
    }

    public static byte[] LIZIZ(int i, InputStream inputStream) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 >= 0) {
                i2 += i3;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Not enough bytes to read: ");
                sb.append(i);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
        return bArr;
    }

    public static void LJFF(OutputStream outputStream, long j, int i) throws IOException {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        outputStream.write(bArr);
    }

    public static byte[] LIZJ(InputStream inputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int i4 = inputStream.read(bArr2);
                if (i4 >= 0) {
                    inflater.setInput(bArr2, 0, i4);
                    try {
                        iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                        i3 += i4;
                    } catch (DataFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.op.profileinstall.pr.Encoding", "readCompressed", "java/util/zip/DataFormatException", ProfileManager.VERSION);
                        throw new IllegalStateException(e.getMessage());
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected ");
                    sb.append(i);
                    sb.append(" bytes");
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            }
            if (i3 == i) {
                if (inflater.finished()) {
                    return bArr;
                }
                throw new IllegalStateException("Inflater did not finish");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Didn't read enough bytes during decompression. expected=");
            sb2.append(i);
            sb2.append(" actual=");
            sb2.append(i3);
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        } finally {
            inflater.end();
        }
    }
}
