package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.1HDA, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HDA implements InterfaceC460390Huk {
    public int LIZ;
    public final ByteBuffer LIZIZ;
    public final MessageDigest LIZJ;
    public final byte[] LIZLLL = new byte[32];
    public final byte[] LJ;

    public final void LIZIZ() {
        if (this.LIZ == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Buffer is not empty: ");
        sb.append(this.LIZ);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC460390Huk
    public final void LIZ(ByteBuffer byteBuffer) throws DigestException {
        byteBuffer.position();
        int iRemaining = byteBuffer.remaining();
        while (iRemaining > 0) {
            int iMin = Math.min(iRemaining, 4096 - this.LIZ);
            byteBuffer.limit(byteBuffer.position() + iMin);
            this.LIZJ.update(byteBuffer);
            iRemaining -= iMin;
            int i = this.LIZ + iMin;
            this.LIZ = i;
            if (i == 4096) {
                MessageDigest messageDigest = this.LIZJ;
                byte[] bArr = this.LIZLLL;
                messageDigest.digest(bArr, 0, bArr.length);
                this.LIZIZ.put(this.LIZLLL);
                this.LIZJ.update(this.LJ);
                this.LIZ = 0;
            }
        }
    }

    public C1HDA(byte[] bArr, ByteBuffer byteBuffer) throws NoSuchAlgorithmException {
        this.LJ = bArr;
        this.LIZIZ = byteBuffer.slice();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        this.LIZJ = messageDigest;
        messageDigest.update(bArr);
        this.LIZ = 0;
    }
}
