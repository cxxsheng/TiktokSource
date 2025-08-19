package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;

/* renamed from: X.19uP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21730619uP {
    public final byte[] LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final short LIZLLL;
    public final short LJ;
    public final short LJFF;
    public final short LJI;
    public final short LJII;

    public C21730619uP(FileChannel fileChannel) throws IOException {
        int i;
        ByteOrder byteOrder;
        byte[] bArr = new byte[16];
        this.LIZ = bArr;
        fileChannel.position(0L);
        fileChannel.read(ByteBuffer.wrap(bArr));
        if (bArr[0] == Byte.MAX_VALUE && bArr[1] == 69 && bArr[2] == 76 && bArr[3] == 70) {
            byte b = bArr[4];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bad elf class: ");
            sb.append((int) bArr[4]);
            String strRelease = StringBuilderCache.release(sb);
            if (b >= 1 && b <= 2) {
                byte b2 = bArr[5];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("bad elf data encoding: ");
                sb2.append((int) bArr[5]);
                String strRelease2 = StringBuilderCache.release(sb2);
                if (b2 >= 1 && b2 <= 2) {
                    if (bArr[4] == 1) {
                        i = 36;
                    } else {
                        i = 48;
                    }
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
                    if (bArr[5] == 1) {
                        byteOrder = ByteOrder.LITTLE_ENDIAN;
                    } else {
                        byteOrder = ByteOrder.BIG_ENDIAN;
                    }
                    byteBufferAllocate.order(byteOrder);
                    C21730519uO.LIZ(fileChannel, byteBufferAllocate, "failed to read rest part of ehdr.");
                    byteBufferAllocate.getShort();
                    byteBufferAllocate.getShort();
                    int i2 = byteBufferAllocate.getInt();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("bad elf version: ");
                    sb3.append(i2);
                    String strRelease3 = StringBuilderCache.release(sb3);
                    if (i2 >= 1 && i2 <= 1) {
                        byte b3 = bArr[4];
                        if (b3 != 1) {
                            if (b3 == 2) {
                                byteBufferAllocate.getLong();
                                this.LIZIZ = byteBufferAllocate.getLong();
                                this.LIZJ = byteBufferAllocate.getLong();
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("Unexpected elf class: ");
                                sb4.append((int) bArr[4]);
                                throw new IOException(StringBuilderCache.release(sb4));
                            }
                        } else {
                            byteBufferAllocate.getInt();
                            this.LIZIZ = byteBufferAllocate.getInt();
                            this.LIZJ = byteBufferAllocate.getInt();
                        }
                        byteBufferAllocate.getInt();
                        byteBufferAllocate.getShort();
                        this.LIZLLL = byteBufferAllocate.getShort();
                        this.LJ = byteBufferAllocate.getShort();
                        this.LJFF = byteBufferAllocate.getShort();
                        this.LJI = byteBufferAllocate.getShort();
                        this.LJII = byteBufferAllocate.getShort();
                        return;
                    }
                    throw new IOException(strRelease3);
                }
                throw new IOException(strRelease2);
            }
            throw new IOException(strRelease);
        }
        throw new IOException(String.format("bad elf magic: %x %x %x %x.", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3])));
    }
}
