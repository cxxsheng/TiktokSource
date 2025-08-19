package X;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: X.19oU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21693919oU extends AbstractC21694119oW {
    public final RandomAccessFile LIZ;

    public final long LIZJ() {
        return this.LIZ.length();
    }

    public C21693919oU(RandomAccessFile randomAccessFile) {
        this.LIZ = randomAccessFile;
    }

    public final byte[] LIZ(int i) throws IOException {
        byte[] bArr = new byte[i];
        this.LIZ.read(bArr);
        return bArr;
    }

    public final void LIZIZ(long j) throws IOException {
        this.LIZ.seek(j);
    }

    public C21693919oU(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        this.LIZ = new RandomAccessFile(file, "r");
    }
}
