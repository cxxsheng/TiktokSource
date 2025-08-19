package X;

import O.O;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2228491C3w extends InputStream {
    public final String a;
    public final long b;
    public final InputStream c;
    public final String d;
    public boolean e;
    public boolean f;
    public long g;
    public byte[] h;
    public String i;

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f = true;
        this.c.close();
    }

    public final void LIZJ() {
        try {
            close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.deb2.rem.rem8", "safclo", "java/lang/Throwable", ProfileManager.VERSION);
            LIZIZ(O.C("close failed ", th.getMessage()));
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.c.read();
        if (i != -1) {
            this.g++;
            return i;
        }
        this.e = true;
        return i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpResponseBody(contentType='");
        sb.append(this.a);
        sb.append("', contentLength=");
        sb.append(this.b);
        sb.append(", finished=");
        sb.append(this.e);
        sb.append(", closed=");
        sb.append(this.f);
        sb.append(", readLength=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0073 A[Catch: all -> 0x0083, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x0009, B:9:0x000e, B:11:0x0013, B:17:0x006c, B:19:0x0073, B:20:0x0077, B:24:0x007f, B:25:0x0082, B:14:0x0032, B:16:0x003a), top: B:29:0x0005, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized byte[] LIZ() {
        /*
            r7 = this;
            java.lang.String r6 = "getRawData fail: "
            java.lang.String r2 = "getRawData fail: close "
            monitor-enter(r7)
            byte[] r0 = r7.h     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto Le
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L83
            monitor-exit(r7)
            return r0
        Le:
            boolean r0 = r7.f     // Catch: java.lang.Throwable -> L83
            r5 = 0
            if (r0 == 0) goto L32
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L83
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L83
            boolean r0 = r7.f     // Catch: java.lang.Throwable -> L83
            r1.append(r0)     // Catch: java.lang.Throwable -> L83
            java.lang.String r0 = ", finish "
            r1.append(r0)     // Catch: java.lang.Throwable -> L83
            boolean r0 = r7.e     // Catch: java.lang.Throwable -> L83
            r1.append(r0)     // Catch: java.lang.Throwable -> L83
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L83
            r7.LIZIZ(r0)     // Catch: java.lang.Throwable -> L83
            byte[] r0 = new byte[r5]     // Catch: java.lang.Throwable -> L83
            monitor-exit(r7)
            return r0
        L32:
            byte[] r0 = com.bytedance.bdp.bdpbase.util.IOUtils.toByteArray(r7)     // Catch: java.lang.Throwable -> L39
            r7.h = r0     // Catch: java.lang.Throwable -> L39
            goto L6c
        L39:
            r4 = move-exception
            java.lang.String r3 = "c.mi.me.m.deb2.rem.rem8"
            java.lang.String r2 = "byt1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L7e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7e
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r0 = r4.getMessage()     // Catch: java.lang.Throwable -> L7e
            r1.append(r0)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r0 = " close "
            r1.append(r0)     // Catch: java.lang.Throwable -> L7e
            boolean r0 = r7.f     // Catch: java.lang.Throwable -> L7e
            r1.append(r0)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r0 = ", finish "
            r1.append(r0)     // Catch: java.lang.Throwable -> L7e
            boolean r0 = r7.e     // Catch: java.lang.Throwable -> L7e
            r1.append(r0)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L7e
            r7.LIZIZ(r0)     // Catch: java.lang.Throwable -> L7e
        L6c:
            r7.LIZJ()     // Catch: java.lang.Throwable -> L83
            byte[] r0 = r7.h     // Catch: java.lang.Throwable -> L83
            if (r0 != 0) goto L77
            byte[] r0 = new byte[r5]     // Catch: java.lang.Throwable -> L83
            r7.h = r0     // Catch: java.lang.Throwable -> L83
        L77:
            byte[] r0 = r7.h     // Catch: java.lang.Throwable -> L83
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L83
            monitor-exit(r7)
            return r0
        L7e:
            r0 = move-exception
            r7.LIZJ()     // Catch: java.lang.Throwable -> L83
            throw r0     // Catch: java.lang.Throwable -> L83
        L83:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2228491C3w.LIZ():byte[]");
    }

    public final void LIZIZ(String str) {
        ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).e(this.d, str);
    }

    public C2228491C3w(String contentType, long j, InputStream real) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = contentType;
        this.b = j;
        this.c = real;
        this.d = "BdpResponseBody";
    }
}
