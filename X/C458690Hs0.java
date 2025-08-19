package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.ZipException;

/* renamed from: X.0Hs0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458690Hs0 {
    public static C458680Hrz LIZ(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length() - 22;
        long j = 0;
        if (length >= 0) {
            long j2 = length - 65536;
            if (j2 >= 0) {
                j = j2;
            }
            int iReverseBytes = Integer.reverseBytes(101010256);
            do {
                randomAccessFile.seek(length);
                if (randomAccessFile.readInt() == iReverseBytes) {
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    C458680Hrz c458680Hrz = new C458680Hrz();
                    c458680Hrz.LIZIZ = Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L;
                    c458680Hrz.LIZ = Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L;
                    return c458680Hrz;
                }
                length--;
            } while (length >= j);
            throw new ZipException("End Of Central Directory signature not found");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("File too short to be a zip file: ");
        sb.append(randomAccessFile.length());
        throw new ZipException(StringBuilderCache.release(sb));
    }
}
