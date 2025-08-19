package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* renamed from: X.0wKH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780540wKH {
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0wKJ, java.io.ByteArrayOutputStream, java.io.OutputStream] */
    public static byte[] LIZ(InputStream inputStream, long j) throws IOException {
        if (j <= 2147483647L) {
            if (j == 0) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                C1780550wKI.LIZ(inputStream, byteArrayOutputStream);
                return byteArrayOutputStream.toByteArray();
            }
            int i = (int) j;
            byte[] bArr = new byte[i];
            int i2 = i;
            while (i2 > 0) {
                int i3 = i - i2;
                int i4 = inputStream.read(bArr, i3, i2);
                if (i4 == -1) {
                    return Arrays.copyOf(bArr, i3);
                }
                i2 -= i4;
            }
            int i5 = inputStream.read();
            if (i5 == -1) {
                return bArr;
            }
            ?? r1 = new ByteArrayOutputStream() { // from class: X.0wKJ
                public final void LIZ(int i6, byte[] bArr2) {
                    System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArr2, i6, ((ByteArrayOutputStream) this).count);
                }
            };
            r1.write(i5);
            C1780550wKI.LIZ(inputStream, r1);
            byte[] bArr2 = new byte[r1.size() + i];
            System.arraycopy(bArr, 0, bArr2, 0, i);
            r1.LIZ(i, bArr2);
            return bArr2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file is too large to fit in a byte array: ");
        sb.append(j);
        sb.append(" bytes");
        throw new OutOfMemoryError(StringBuilderCache.release(sb));
    }
}
