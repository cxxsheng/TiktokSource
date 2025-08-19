package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.19sP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21718219sP {
    public static void LIZ(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        inputStream.getClass();
        bArr.getClass();
        int i3 = 0;
        if (i2 >= 0) {
            int i4 = i + i2;
            int length = bArr.length;
            if (i >= 0 && i4 >= i && i4 <= length) {
                while (i3 < i2) {
                    int i5 = inputStream.read(bArr, i + i3, i2 - i3);
                    if (i5 == -1) {
                        break;
                    } else {
                        i3 += i5;
                    }
                }
                if (i3 == i2) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reached end of stream after reading ");
                sb.append(i3);
                sb.append(" bytes; ");
                sb.append(i2);
                sb.append(" bytes expected");
                throw new EOFException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(i);
            sb2.append("");
            sb2.append(i4);
            sb2.append("");
            sb2.append(length);
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb2));
        }
        throw new IndexOutOfBoundsException(String.format("len (%s) cannot be negative", Integer.valueOf(i2)));
    }
}
