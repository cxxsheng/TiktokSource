package X;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.1Bq1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221301Bq1 {
    public static final C2221321Bq3 LIZ(int i, InputStream inputStream) throws IOException {
        C2221321Bq3 c2221321Bq3 = new C2221321Bq3(i);
        byte[] bArr = new byte[8192];
        int i2 = inputStream.read(bArr);
        long j = 0;
        while (i2 >= 0) {
            c2221321Bq3.LIZ(0, (int) j, i2, bArr);
            j += i2;
            i2 = inputStream.read(bArr);
        }
        return c2221321Bq3;
    }
}
