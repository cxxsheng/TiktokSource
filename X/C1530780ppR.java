package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.InternalReporter;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.FreeSpaceBox;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0ppR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530780ppR extends InputStream {
    public int a;
    public boolean b;
    public int c = -1;
    public final Response d;
    public final AbstractC1530860ppZ e;

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (!this.b) {
            byte[] bArr = new byte[1];
            if (read(bArr, 0, 1) == -1) {
                return -1;
            }
            return bArr[0] & 255;
        }
        throw new IOException("input stream closed");
    }

    @Override // java.io.InputStream
    public final int available() throws Throwable {
        if (!this.b) {
            try {
                if (this.e.isCacheProvided$forest_release()) {
                    return this.e.size() - this.a;
                }
                return this.e.size();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.ut.io.ForestInputStream", "ava", "java/lang/Throwable", ProfileManager.VERSION);
                LIZ("available", th);
                throw null;
            }
        }
        throw new IOException("input stream closed");
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        InternalReporter internalReporter = this.e.getContext$forest_release().LIZ;
        Response response = this.d;
        Lazy lazy = InternalReporter.LIZIZ;
        internalReporter.getClass();
        InternalReporter.LIZIZ(response, null);
        this.b = true;
        try {
            this.e.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.ut.io.ForestInputStream", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ("close", th);
            throw null;
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws Throwable {
        int i;
        if (!this.b) {
            if (j <= 0) {
                return 0L;
            }
            try {
                int iCoerceAtMost = (int) RangesKt___RangesKt.coerceAtMost(2048, j);
                byte[] bArr = new byte[iCoerceAtMost];
                long j2 = j;
                while (j2 > 0 && (i = read(bArr, 0, (int) RangesKt___RangesKt.coerceAtMost(iCoerceAtMost, j2))) >= 0) {
                    j2 -= i;
                }
                return j - j2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.ut.io.ForestInputStream", "sk", "java/lang/Throwable", ProfileManager.VERSION);
                LIZ(FreeSpaceBox.TYPE, th);
                throw null;
            }
        }
        throw new IOException("input stream closed");
    }

    public C1530780ppR(AbstractC1530860ppZ abstractC1530860ppZ, Response response) {
        this.d = response;
        this.e = abstractC1530860ppZ;
    }

    public final void LIZ(String str, Throwable th) throws Throwable {
        LogUtils logUtils = LogUtils.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error happens when executing ");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        logUtils.getClass();
        LogUtils.LIZJ("ForestInputStream", strRelease, th, true, null, "", null);
        if (this.e.isCacheClear$forest_release()) {
            this.d.LJIILLIIL.getForest().getMemoryManager$forest_release().LIZLLL(this.d.LJIILLIIL.getCacheKey$forest_release());
            InternalReporter internalReporter = this.e.getContext$forest_release().LIZ;
            Response response = this.d;
            internalReporter.getClass();
            InternalReporter.LIZIZ(response, th);
            throw th;
        }
        throw th;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws Throwable {
        if (!this.b) {
            bArr.getClass();
            try {
                int bytesAtRange$forest_release = this.e.getBytesAtRange$forest_release(this.a, bArr, i, i2, this.d);
                if (this.e.isCacheClear$forest_release()) {
                    this.d.LJIILLIIL.getForest().getMemoryManager$forest_release().LIZLLL(this.d.LJIILLIIL.getCacheKey$forest_release());
                }
                if (bytesAtRange$forest_release == -1) {
                    return -1;
                }
                if (bytesAtRange$forest_release == 0 && this.c == 0) {
                    LogUtils.INSTANCE.getClass();
                    LogUtils.LIZJ("ForestInputStream", "unexpected code reached, repeating read 0 byte", null, true, null, "", null);
                    return -1;
                }
                this.c = bytesAtRange$forest_release;
                this.a += bytesAtRange$forest_release;
                return bytesAtRange$forest_release;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.ut.io.ForestInputStream", "rea", "java/lang/Throwable", ProfileManager.VERSION);
                LIZ("read", th);
                throw null;
            }
        }
        throw new IOException("input stream closed");
    }
}
