package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.InternalReporter;
import com.bytedance.forest.model.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;

/* renamed from: X.0ppQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1530770ppQ extends InputStream {
    public int c;
    public final AbstractC1530860ppZ e;
    public final Response f;
    public final int g = 1024;
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final AtomicInteger d = new AtomicInteger(-1);

    @Override // java.io.InputStream
    public final int read() {
        return read(new byte[1], 0, 1);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (!this.b.get()) {
            try {
                if (this.e.isCacheProvided$forest_release()) {
                    return this.e.size() - this.c;
                }
                return this.e.size();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.ut.io.ForestBatchInputStream", "ava", "java/lang/Throwable", ProfileManager.VERSION);
                LIZ("available", th);
                throw th;
            }
        }
        throw new IOException("InputStream has been closed!");
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InternalReporter internalReporter = this.e.getContext$forest_release().LIZ;
        Response response = this.f;
        Lazy lazy = InternalReporter.LIZIZ;
        internalReporter.getClass();
        InternalReporter.LIZIZ(response, null);
        this.b.set(true);
        try {
            this.e.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.ut.io.ForestBatchInputStream", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ("close", th);
            throw th;
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return super.skip(j);
    }

    public C1530770ppQ(AbstractC1530860ppZ abstractC1530860ppZ, Response response) {
        this.e = abstractC1530860ppZ;
        this.f = response;
    }

    public final void LIZ(String str, Throwable th) {
        C1530670ppG c1530670ppG = this.e.getContext$forest_release().LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error happens when executing ");
        sb.append(str);
        C1530670ppG.LIZ(c1530670ppG, 6, "Streaming", StringBuilderCache.release(sb), true, th, null, 32);
        if (this.e.isCacheClear$forest_release()) {
            this.f.LJIILLIIL.getForest().getMemoryManager$forest_release().LIZLLL(this.f.LJIILLIIL.getCacheKey$forest_release());
            InternalReporter internalReporter = this.e.getContext$forest_release().LIZ;
            Response response = this.f;
            internalReporter.getClass();
            InternalReporter.LIZIZ(response, th);
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int bytesAtRange$forest_release;
        if (!this.b.get()) {
            if (this.a.get()) {
                return -1;
            }
            int iIncrementAndGet = this.d.incrementAndGet();
            if (bArr != null) {
                int iHashCode = hashCode();
                int iMin = Math.min(bArr.length - i, i2);
                if (iMin == 0) {
                    return 0;
                }
                int size = this.e.size();
                int i4 = this.c;
                if (iMin <= size - i4) {
                    bytesAtRange$forest_release = this.e.getBytesAtRange$forest_release(i4, bArr, i, iMin, this.f);
                } else {
                    int i5 = this.g;
                    int i6 = iMin / i5;
                    if (iMin % i5 != 0) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    int i7 = (i6 + i3) * i5;
                    byte[] bArr2 = new byte[i7];
                    bytesAtRange$forest_release = this.e.getBytesAtRange$forest_release(i4, bArr2, 0, i7, this.f);
                    if (bytesAtRange$forest_release > 0) {
                        bytesAtRange$forest_release = Math.min(bytesAtRange$forest_release, iMin);
                        System.arraycopy(bArr2, 0, bArr, i, bytesAtRange$forest_release);
                    }
                }
                if (bytesAtRange$forest_release == -1) {
                    C1530670ppG.LIZ(this.e.getContext$forest_release().LJI, 4, "Streaming", "[" + iIncrementAndGet + '-' + iHashCode + "] read finished， cursor:" + this.c, false, null, null, 56);
                    this.a.set(true);
                    this.c = this.e.size();
                    return bytesAtRange$forest_release;
                }
                this.c += bytesAtRange$forest_release;
                return bytesAtRange$forest_release;
            }
            throw new NullPointerException("Input ByteArray is NULL!");
        }
        throw new IOException("InputStream has been closed!");
    }
}
