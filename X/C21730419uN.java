package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: X.19uN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21730419uN {
    public final int LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public String LIZLLL;

    public C21730419uN(ByteBuffer byteBuffer, int i) throws IOException {
        if (i != 1) {
            if (i == 2) {
                this.LIZ = byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getLong();
                byteBuffer.getLong();
                this.LIZIZ = byteBuffer.getLong();
                this.LIZJ = byteBuffer.getLong();
                byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getLong();
                byteBuffer.getLong();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unexpected elf class: ");
                sb.append(i);
                throw new IOException(StringBuilderCache.release(sb));
            }
        } else {
            this.LIZ = byteBuffer.getInt();
            byteBuffer.getInt();
            byteBuffer.getInt();
            byteBuffer.getInt();
            this.LIZIZ = byteBuffer.getInt();
            this.LIZJ = byteBuffer.getInt();
            byteBuffer.getInt();
            byteBuffer.getInt();
            byteBuffer.getInt();
            byteBuffer.getInt();
        }
        this.LIZLLL = null;
    }
}
