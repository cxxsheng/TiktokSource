package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.Buffer;
import okio.BufferedSource;
import okio.Source;
import okio.Timeout;

/* renamed from: X.1A8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178691A8i implements Source {
    public final BufferedSource a;
    public int b;
    public byte c;
    public int d;
    public int e;
    public short f;

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // okio.Source
    public final Timeout timeout() {
        return this.a.timeout();
    }

    public C2178691A8i(BufferedSource bufferedSource) {
        this.a = bufferedSource;
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) throws IOException {
        int i;
        int i2;
        do {
            int i3 = this.e;
            if (i3 == 0) {
                this.a.skip(this.f);
                this.f = (short) 0;
                if ((this.c & 4) != 0) {
                    return -1L;
                }
                i = this.d;
                BufferedSource bufferedSource = this.a;
                Logger logger = C2178701A8j.LIZ;
                int i4 = (bufferedSource.readByte() & 255) | ((bufferedSource.readByte() & 255) << 16) | ((bufferedSource.readByte() & 255) << 8);
                this.e = i4;
                this.b = i4;
                byte b = (byte) (this.a.readByte() & 255);
                this.c = (byte) (this.a.readByte() & 255);
                Logger logger2 = C2178701A8j.LIZ;
                if (logger2.isLoggable(Level.FINE)) {
                    logger2.fine(C2385201IIp.LIZ(true, this.d, this.b, b, this.c));
                }
                i2 = this.a.readInt() & UserPublishActiveness.INVALID_VALUE;
                this.d = i2;
                if (b != 9) {
                    C2178701A8j.LIZJ("%s != TYPE_CONTINUATION", Byte.valueOf(b));
                    throw null;
                }
            } else {
                long j2 = this.a.read(buffer, Math.min(j, i3));
                if (j2 == -1) {
                    return -1L;
                }
                this.e = (int) (this.e - j2);
                return j2;
            }
        } while (i2 == i);
        C2178701A8j.LIZJ("TYPE_CONTINUATION streamId changed", new Object[0]);
        throw null;
    }
}
