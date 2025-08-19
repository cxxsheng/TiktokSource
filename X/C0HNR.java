package X;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.0HNR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HNR extends Process {
    public static final byte[] LIZIZ = new byte[0];
    public final byte[] LIZ;

    @Override // java.lang.Process
    public final void destroy() {
    }

    @Override // java.lang.Process
    public final int exitValue() {
        return 0;
    }

    @Override // java.lang.Process
    public final int waitFor() {
        return 0;
    }

    @Override // java.lang.Process
    public final InputStream getErrorStream() {
        return new ByteArrayInputStream(LIZIZ);
    }

    @Override // java.lang.Process
    public final OutputStream getOutputStream() {
        return new ByteArrayOutputStream();
    }

    @Override // java.lang.Process
    public final InputStream getInputStream() {
        if (this.LIZ == null) {
            return new ByteArrayInputStream(LIZIZ);
        }
        return new ByteArrayInputStream(this.LIZ);
    }

    public C0HNR(byte[] bArr) {
        this.LIZ = bArr;
    }
}
