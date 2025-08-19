package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.ForwardingSource;
import okio.InflaterSource;
import okio.Okio;

/* renamed from: X.1A8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178641A8d {
    public final InflaterSource LIZ;
    public int LIZIZ;
    public final BufferedSource LIZJ;

    public C2178641A8d(final BufferedSource bufferedSource) {
        InflaterSource inflaterSource = new InflaterSource(new ForwardingSource(bufferedSource) { // from class: X.1A8c
            @Override // okio.ForwardingSource, okio.Source
            public final long read(Buffer buffer, long j) {
                int i = this.a.LIZIZ;
                if (i == 0) {
                    return -1L;
                }
                long j2 = super.read(buffer, Math.min(j, i));
                if (j2 == -1) {
                    return -1L;
                }
                this.a.LIZIZ = (int) (r3.LIZIZ - j2);
                return j2;
            }
        }, new Inflater() { // from class: X.1A8e
            @Override // java.util.zip.Inflater
            public final int inflate(byte[] bArr, int i, int i2) throws DataFormatException {
                int iInflate = super.inflate(bArr, i, i2);
                if (iInflate == 0 && needsDictionary()) {
                    setDictionary(C1A8N.LIZ);
                    return super.inflate(bArr, i, i2);
                }
                return iInflate;
            }
        });
        this.LIZ = inflaterSource;
        this.LIZJ = Okio.buffer(inflaterSource);
    }

    public final List<C2178371A7c> LIZ(int i) {
        this.LIZIZ += i;
        int i2 = this.LIZJ.readInt();
        if (i2 >= 0) {
            if (i2 <= 1024) {
                ArrayList arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 < i2; i3++) {
                    ByteString asciiLowercase = this.LIZJ.readByteString(this.LIZJ.readInt()).toAsciiLowercase();
                    ByteString byteString = this.LIZJ.readByteString(this.LIZJ.readInt());
                    if (asciiLowercase.size() != 0) {
                        arrayList.add(new C2178371A7c(asciiLowercase, byteString));
                    } else {
                        throw new IOException("name.size == 0");
                    }
                }
                if (this.LIZIZ > 0) {
                    this.LIZ.refill();
                    if (this.LIZIZ != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("compressedLimit > 0: ");
                        sb.append(this.LIZIZ);
                        throw new IOException(StringBuilderCache.release(sb));
                    }
                }
                return arrayList;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("numberOfPairs > 1024: ");
            sb2.append(i2);
            throw new IOException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("numberOfPairs < 0: ");
        sb3.append(i2);
        throw new IOException(StringBuilderCache.release(sb3));
    }
}
