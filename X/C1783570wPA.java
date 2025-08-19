package X;

import com.coremedia.iso.boxes.mdat.MediaDataBox;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* renamed from: X.0wPA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783570wPA {
    public static final byte[] LIZ = MediaDataBox.TYPE.getBytes(StandardCharsets.US_ASCII);
    public static final byte[] LIZIZ = StandardCharsets.UTF_8.name().getBytes(StandardCharsets.US_ASCII);
    public static final byte[] LIZJ = {0};

    public static void LIZIZ(FileOutputStream fileOutputStream, String str) throws IOException {
        byte[] bytes = "UserComment".getBytes(StandardCharsets.UTF_8);
        byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
        byte[] bArr = LIZ;
        int length = bArr.length + 4;
        byte[] bArr2 = LIZIZ;
        int length2 = length + bArr2.length;
        byte[] bArr3 = LIZJ;
        int length3 = length2 + bArr3.length + bytes.length + bArr3.length + bytes2.length + 4;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length3);
        byteBufferAllocate.asIntBuffer().put(length3);
        byteBufferAllocate.position(4);
        byteBufferAllocate.array();
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.put(bArr2);
        byteBufferAllocate.put(bArr3);
        byteBufferAllocate.put(bytes);
        byteBufferAllocate.put(bArr3);
        byteBufferAllocate.put(bytes2);
        byteBufferAllocate.asIntBuffer().put(length3);
        byteBufferAllocate.position(4);
        byteBufferAllocate.rewind();
        fileOutputStream.write(byteBufferAllocate.array());
    }

    public static String LIZ(RandomAccessFile randomAccessFile, String str) throws IOException {
        long length = randomAccessFile.length();
        if (length > 2147483647L) {
            return null;
        }
        int i = (int) length;
        randomAccessFile.seek(i - 4);
        byte[] bArr = new byte[4];
        randomAccessFile.read(bArr);
        int i2 = ByteBuffer.wrap(bArr).asIntBuffer().get(0);
        if (i2 <= 1) {
            return null;
        }
        int i3 = (i - i2) + 4;
        randomAccessFile.seek(i3);
        byte[] bArr2 = LIZ;
        byte[] bArr3 = new byte[bArr2.length];
        int i4 = i3 + randomAccessFile.read(bArr3);
        if (Arrays.equals(bArr3, bArr2)) {
            byte[] bArr4 = {0};
            byte[] bArr5 = new byte[LIZIZ.length];
            int i5 = i4 + randomAccessFile.read(bArr5) + randomAccessFile.read(bArr4);
            String str2 = new String(bArr5, StandardCharsets.US_ASCII);
            byte[] bytes = str.getBytes(str2);
            byte[] bArr6 = new byte[bytes.length];
            int i6 = i5 + randomAccessFile.read(bArr6) + randomAccessFile.read(bArr4);
            if (Arrays.equals(bArr6, bytes)) {
                byte[] bArr7 = new byte[(i - i6) - 4];
                randomAccessFile.read(bArr7);
                return new String(bArr7, str2);
            }
        }
        return null;
    }
}
