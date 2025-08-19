package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.19uO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21730519uO implements Closeable {
    public final FileInputStream a;
    public final C21730619uP b;
    public C21730319uM[] c;
    public C21730419uN[] d;
    public final Map<String, C21730419uN> e = new HashMap();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
        ((HashMap) this.e).clear();
        this.c = null;
        this.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21730519uO(File file) throws IOException {
        ByteOrder byteOrder;
        C21730419uN[] c21730419uNArr;
        FileInputStream fileInputStream = new FileInputStream(file);
        this.a = fileInputStream;
        FileChannel channel = fileInputStream.getChannel();
        C21730619uP c21730619uP = new C21730619uP(channel);
        this.b = c21730619uP;
        final ByteBuffer byteBufferAllocate = ByteBuffer.allocate(128);
        byteBufferAllocate.limit(c21730619uP.LIZLLL);
        if (c21730619uP.LIZ[5] == 1) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        channel.position(c21730619uP.LIZIZ);
        this.c = new C21730319uM[c21730619uP.LJ];
        for (int i = 0; i < this.c.length; i++) {
            LIZ(channel, byteBufferAllocate, "failed to read phdr.");
            C21730319uM[] c21730319uMArr = this.c;
            final byte b = this.b.LIZ[4];
            c21730319uMArr[i] = new Object(byteBufferAllocate, b) { // from class: X.19uM
                {
                    if (b != 1) {
                        if (b == 2) {
                            byteBufferAllocate.getInt();
                            byteBufferAllocate.getInt();
                            byteBufferAllocate.getLong();
                            byteBufferAllocate.getLong();
                            byteBufferAllocate.getLong();
                            byteBufferAllocate.getLong();
                            byteBufferAllocate.getLong();
                            byteBufferAllocate.getLong();
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unexpected elf class: ");
                        sb.append(b);
                        throw new IOException(StringBuilderCache.release(sb));
                    }
                    byteBufferAllocate.getInt();
                    byteBufferAllocate.getInt();
                    byteBufferAllocate.getInt();
                    byteBufferAllocate.getInt();
                    byteBufferAllocate.getInt();
                    byteBufferAllocate.getInt();
                    byteBufferAllocate.getInt();
                    byteBufferAllocate.getInt();
                }
            };
        }
        channel.position(this.b.LIZJ);
        byteBufferAllocate.limit(this.b.LJFF);
        this.d = new C21730419uN[this.b.LJI];
        int i2 = 0;
        while (true) {
            c21730419uNArr = this.d;
            if (i2 >= c21730419uNArr.length) {
                break;
            }
            LIZ(channel, byteBufferAllocate, "failed to read shdr.");
            this.d[i2] = new C21730419uN(byteBufferAllocate, this.b.LIZ[4]);
            i2++;
        }
        short s = this.b.LJII;
        if (s > 0) {
            C21730419uN c21730419uN = c21730419uNArr[s];
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate((int) c21730419uN.LIZJ);
            this.a.getChannel().position(c21730419uN.LIZIZ);
            FileChannel channel2 = this.a.getChannel();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed to read section: ");
            sb.append(c21730419uN.LIZLLL);
            LIZ(channel2, byteBufferAllocate2, StringBuilderCache.release(sb));
            for (C21730419uN c21730419uN2 : this.d) {
                byteBufferAllocate2.position(c21730419uN2.LIZ);
                byte[] bArrArray = byteBufferAllocate2.array();
                int iPosition = byteBufferAllocate2.position();
                while (byteBufferAllocate2.hasRemaining() && bArrArray[byteBufferAllocate2.position()] != 0) {
                    byteBufferAllocate2.position(byteBufferAllocate2.position() + 1);
                }
                byteBufferAllocate2.position(byteBufferAllocate2.position() + 1);
                String str = new String(bArrArray, iPosition, (byteBufferAllocate2.position() - iPosition) - 1, Charset.forName("ASCII"));
                c21730419uN2.LIZLLL = str;
                ((HashMap) this.e).put(str, c21730419uN2);
            }
        }
    }

    public static void LIZ(FileChannel fileChannel, ByteBuffer byteBuffer, String str) throws IOException {
        byteBuffer.rewind();
        int i = fileChannel.read(byteBuffer);
        if (i == byteBuffer.limit()) {
            byteBuffer.flip();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" Rest bytes insufficient, expect to read ");
        sb.append(byteBuffer.limit());
        sb.append(" bytes but only ");
        sb.append(i);
        sb.append(" bytes were read.");
        throw new IOException(StringBuilderCache.release(sb));
    }
}
