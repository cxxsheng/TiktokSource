package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.xiaomi.mipush.sdk.Constants;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1HkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2370651HkK extends InputStream {
    public final int a = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
    public final long b;
    public long c;
    public final AVMDLDataLoader.MDLDownloader.MDLDownloadTask d;
    public final /* synthetic */ RunnableC1891370zD2 e;

    @Override // java.io.InputStream
    public final int available() {
        return 1000;
    }

    @Override // java.io.InputStream
    public final int read() {
        return -1;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return -1L;
    }

    public C2370651HkK(RunnableC1891370zD2 runnableC1891370zD2) {
        this.e = runnableC1891370zD2;
        this.b = runnableC1891370zD2.c;
        this.d = runnableC1891370zD2.d.LIZJ;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        int i;
        String strRelease;
        if (this.e.d.LIZLLL.LIZJ.get()) {
            return -1;
        }
        if (this.e.d.LIZ != 0) {
            i = -1;
        } else {
            long j = this.c;
            if (j >= this.b) {
                i = -1;
            } else {
                i = this.d.read(j, bArr.length, bArr, this.a);
                if (i > 0) {
                    this.c += i;
                    return i;
                }
                if (i < 0) {
                    if (this.c < this.b) {
                    }
                }
                return i;
            }
            if (this.e.d.LIZLLL.LIZJ.compareAndSet(false, true)) {
                C2370591HkE.LIZLLL.execute(new Runnable() { // from class: X.1HkM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.d.stop(0);
                    }
                });
                return i;
            }
            return i;
        }
        if (this.e.d.LIZLLL.LIZJ.compareAndSet(false, true)) {
            C2370641HkJ c2370641HkJ = this.e.d;
            C2370691HkO c2370691HkO = c2370641HkJ.LIZIZ;
            if (c2370691HkO != null) {
                int i2 = c2370641HkJ.LIZ;
                if (i2 == 0) {
                    i2 = -1;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Read error: ");
                if (this.e.d.LIZ != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("errcode=");
                    sb2.append(this.e.d.LIZ);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    strRelease = "read failed";
                }
                sb.append(strRelease);
                c2370691HkO.LIZ(-1, i2, StringBuilderCache.release(sb));
            }
            C2370591HkE.LIZLLL.schedule(new Runnable() { // from class: X.1HkL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d.stop(0);
                }
            }, 50L, TimeUnit.MILLISECONDS);
        }
        return i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (bArr.length >= i2) {
            return this.d.read(i, i2, bArr, this.a);
        }
        return -1;
    }
}
