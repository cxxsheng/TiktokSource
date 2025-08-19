package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.agent.instrumentation.io.StreamCompleteEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0jYj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289780jYj extends AbstractC1289790jYk {
    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.e.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte b;
        if (this.d) {
            synchronized (this.c) {
                if (this.c.remaining() >= 1) {
                    if (!this.c.hasRemaining()) {
                        b = -1;
                    } else {
                        b = this.c.get();
                        if (b >= 0) {
                            this.a++;
                        }
                    }
                    return b;
                }
            }
        }
        try {
            int i = this.e.read();
            if (i >= 0) {
                this.a++;
                return i;
            }
            if (!this.b.LIZIZ()) {
                this.b.LIZJ(new StreamCompleteEvent(this, this.a));
            }
            return i;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.io.CountingInputStream", "rea", "java/io/IOException", ProfileManager.VERSION);
            if (!this.b.LIZIZ()) {
                this.b.LIZLLL(new StreamCompleteEvent(this, this.a, e));
            }
            throw e;
        }
    }

    public C1289780jYj(InputStream inputStream) {
        super(inputStream, false);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        boolean z;
        int length = bArr.length;
        int i = 0;
        if (this.d) {
            synchronized (this.c) {
                if (this.c.remaining() >= length) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int length2 = bArr.length;
                    if (!(!this.c.hasRemaining())) {
                        int iRemaining = this.c.remaining();
                        this.c.get(bArr, 0, length2);
                        int iRemaining2 = iRemaining - this.c.remaining();
                        if (iRemaining2 >= 0) {
                            this.a += iRemaining2;
                            return iRemaining2;
                        }
                    }
                    throw new IOException("readBufferBytes failed");
                }
                int iRemaining3 = this.c.remaining();
                if (iRemaining3 > 0) {
                    if (!(true ^ this.c.hasRemaining())) {
                        int iRemaining4 = this.c.remaining();
                        this.c.get(bArr, 0, iRemaining3);
                        int iRemaining5 = iRemaining4 - this.c.remaining();
                        if (iRemaining5 >= 0) {
                            length -= iRemaining5;
                            this.a += iRemaining5;
                            i = iRemaining5;
                        }
                    }
                    throw new IOException("partial read from buffer failed");
                }
            }
        }
        try {
            int i2 = this.e.read(bArr, i, length);
            if (i2 >= 0) {
                this.a += i2;
                return i2 + i;
            }
            if (i <= 0) {
                if (!this.b.LIZIZ()) {
                    this.b.LIZJ(new StreamCompleteEvent(this, this.a));
                }
                return i2;
            }
            return i;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.io.CountingInputStream", "rea", "java/io/IOException", ProfileManager.VERSION);
            C1289770jYi c1289770jYi = AbstractC1289790jYk.f;
            e.toString();
            c1289770jYi.LIZ();
            if (ApmContext.isDebugMode()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NOTIFY STREAM ERROR: ");
                sb.append(e);
                C1284320jPv.LIZLLL("APM-Counting", StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (!this.b.LIZIZ()) {
                this.b.LIZLLL(new StreamCompleteEvent(this, this.a, e));
            }
            throw e;
        }
    }

    public C1289780jYj(InputStream inputStream, int i) {
        super(inputStream, true);
    }
}
