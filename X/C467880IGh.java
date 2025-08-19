package X;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.ZipException;

/* renamed from: X.0IGh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467880IGh {
    public static final C467900IGj LIZ = new C467900IGj();

    public static byte[] LIZ(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length() - 22;
        randomAccessFile.seek(length);
        byte[] bArr = {(byte) 80, (byte) 75, (byte) 5, (byte) 6};
        int i = randomAccessFile.read();
        while (i != -1) {
            if (i == bArr[0] && randomAccessFile.read() == bArr[1] && randomAccessFile.read() == bArr[2] && randomAccessFile.read() == bArr[3]) {
                randomAccessFile.seek(length + 16 + 4);
                byte[] bArr2 = new byte[2];
                randomAccessFile.readFully(bArr2);
                int i2 = new C467900IGj(bArr2).a;
                if (i2 == 0) {
                    return null;
                }
                byte[] bArr3 = new byte[i2];
                randomAccessFile.read(bArr3);
                return bArr3;
            }
            length--;
            randomAccessFile.seek(length);
            i = randomAccessFile.read();
        }
        throw new ZipException("archive is not a ZIP archive");
    }
}
