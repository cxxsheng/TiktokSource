package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Properties;

/* renamed from: X.0IGi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C467890IGi {
    public final Properties LIZ = new Properties();
    public byte[] LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApkExternalInfo [p=");
        sb.append(this.LIZ);
        sb.append(", otherData=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(byte[] bArr) throws IOException {
        if (bArr == null) {
            return;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        C467900IGj c467900IGj = C467880IGh.LIZ;
        byte[] bArr2 = new byte[2];
        byteBufferWrap.get(bArr2);
        if (c467900IGj.equals(new C467900IGj(bArr2))) {
            if (bArr.length - 2 <= 2) {
                return;
            }
            byte[] bArr3 = new byte[2];
            byteBufferWrap.get(bArr3);
            int i = new C467900IGj(bArr3).a;
            if ((bArr.length - 2) - 2 < i) {
                return;
            }
            byte[] bArr4 = new byte[i];
            byteBufferWrap.get(bArr4);
            this.LIZ.load(new ByteArrayInputStream(bArr4));
            int length = ((bArr.length - 2) - i) - 2;
            if (length > 0) {
                byte[] bArr5 = new byte[length];
                this.LIZIZ = bArr5;
                byteBufferWrap.get(bArr5);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknow protocl [");
        sb.append(Arrays.toString(bArr));
        sb.append("]");
        throw new ProtocolException(StringBuilderCache.release(sb));
    }
}
