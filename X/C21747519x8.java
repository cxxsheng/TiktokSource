package X;

import com.GlobalProxyLancet;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: X.19x8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21747519x8 implements InterfaceC21748419xH<Object> {
    public final /* synthetic */ AbstractRunnableC21747419x7 LIZ;

    @Override // X.InterfaceC21748419xH
    public final Object getMetaData() {
        return this.LIZ.e;
    }

    @Override // X.InterfaceC21748419xH
    public final void destroy() {
        File file = this.LIZ.d;
        if (file != null && file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.LIZ.d);
        }
    }

    @Override // X.InterfaceC21748419xH
    public final AbstractC21746619wz LIZ() throws InterruptedException {
        try {
            this.LIZ.f.await();
        } catch (InterruptedException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        File file = this.LIZ.d;
        if (file != null && file.exists()) {
            return new C21746319ww(this.LIZ.d, 0);
        }
        final byte[] bArr = this.LIZ.g;
        if (bArr != null) {
            return new AbstractC21746619wz(bArr) { // from class: X.19xJ
                public final byte[] a;

                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                }

                @Override // X.AbstractC21746619wz
                public final long LIZIZ() {
                    return this.a.length;
                }

                @Override // X.AbstractC21746619wz
                public final ByteBuffer LIZ() {
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.a.length);
                    byteBufferAllocateDirect.put(this.a);
                    byteBufferAllocateDirect.flip();
                    return byteBufferAllocateDirect;
                }

                {
                    this.a = bArr;
                }

                @Override // X.AbstractC21746619wz
                public final InputStream LIZLLL(long j, long j2) {
                    return new ByteArrayInputStream(this.a, (int) j, (int) j2);
                }
            };
        }
        return null;
    }

    @Override // X.InterfaceC21748419xH
    public final long getLength() throws InterruptedException {
        try {
            this.LIZ.f.await();
        } catch (InterruptedException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        File file = this.LIZ.d;
        if (file != null && file.exists()) {
            return this.LIZ.d.length();
        }
        if (this.LIZ.g != null) {
            return r0.length;
        }
        return 0L;
    }

    @Override // X.InterfaceC21748419xH
    public final InputStream openStream() throws InterruptedException, IOException {
        InputStream byteArrayInputStream;
        try {
            this.LIZ.f.await();
        } catch (InterruptedException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AbstractRunnableC21747419x7 abstractRunnableC21747419x7 = this.LIZ;
        if (abstractRunnableC21747419x7.h == null) {
            File file = abstractRunnableC21747419x7.d;
            if (file != null) {
                if (file.exists()) {
                    byteArrayInputStream = new FileInputStream(this.LIZ.d);
                } else {
                    throw new IOException("no cache data for file deleted");
                }
            } else if (abstractRunnableC21747419x7.g != null) {
                byteArrayInputStream = new ByteArrayInputStream(this.LIZ.g);
            } else {
                byteArrayInputStream = null;
            }
            if (byteArrayInputStream == null) {
                if (this.LIZ.h != null) {
                    throw new IOException("no cache data", this.LIZ.h);
                }
                throw new IOException("no cache data for unknown reason");
            }
            return new BufferedInputStream(byteArrayInputStream);
        }
        throw new IOException("exception on exec", this.LIZ.h);
    }

    public C21747519x8(AbstractRunnableC21747419x7 abstractRunnableC21747419x7) {
        this.LIZ = abstractRunnableC21747419x7;
    }
}
