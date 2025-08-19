package X;

import com.bytedance.compression.zstd.ZstdCompress;
import com.bytedance.compression.zstd.ZstdDictCompress;
import com.bytedance.services.apm.api.IZstdCompress;
import java.util.Arrays;

/* renamed from: X.0jUC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286970jUC implements IZstdCompress {
    public byte[] LIZ;
    public ZstdDictCompress LIZIZ;

    @Override // com.bytedance.services.apm.api.IZstdCompress
    public final byte[] compress(byte[] bArr, int i) {
        return ZstdCompress.compress(bArr, i);
    }

    @Override // com.bytedance.services.apm.api.IZstdCompress
    public final byte[] compress(byte[] bArr, byte[] bArr2, int i) {
        if (bArr2 == null) {
            return null;
        }
        if (this.LIZIZ == null || !Arrays.equals(bArr2, this.LIZ)) {
            if (C1284350jPy.LIZ()) {
                C1284320jPv.LIZ("ZstdCompress", "new dict");
            }
            this.LIZIZ = new ZstdDictCompress(bArr2, i);
            this.LIZ = bArr2;
        }
        return ZstdCompress.compress(bArr, this.LIZIZ);
    }
}
