package X;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lzC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383070lzC {
    public static final int LIZIZ(InputStream inputStream) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        int i = inputStream.read();
        int i2 = inputStream.read();
        int i3 = inputStream.read();
        int i4 = inputStream.read();
        if ((i | i2 | i3 | i4) >= 0) {
            return (i4 << 24) + (i3 << 16) + (i2 << 8) + (i << 0);
        }
        throw new EOFException();
    }

    public static final void LIZJ(OutputStream outputStream, int i) throws IOException {
        Intrinsics.checkNotNullParameter(outputStream, "<this>");
        outputStream.write((i >>> 0) & 255);
        outputStream.write((i >>> 8) & 255);
        outputStream.write((i >>> 16) & 255);
        outputStream.write((i >>> 24) & 255);
    }

    public static final void LIZ(InputStream inputStream, byte[] b, int i, int i2) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Intrinsics.checkNotNullParameter(b, "b");
        if (i2 >= 0) {
            int i3 = 0;
            while (i3 < i2) {
                int i4 = inputStream.read(b, i + i3, i2 - i3);
                if (i4 >= 0) {
                    i3 += i4;
                } else {
                    throw new EOFException();
                }
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
