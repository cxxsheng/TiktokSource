package X;

import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.logger.ILogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;

/* renamed from: X.1GZ4, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GZ4 implements ILogger {
    public final ILogger LIZ;
    public final ExecutorService LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    public C1GZ4(C684702f4 c684702f4) {
        this.LIZ = c684702f4;
    }

    @Override // com.bytedance.android.monitorV2.logger.ILogger
    public final void d(final String str, final String str2) {
        this.LIZIZ.submit(new Runnable() { // from class: X.1GZ5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.c.LIZ.d(str, str2);
            }
        });
    }

    @Override // com.bytedance.android.monitorV2.logger.ILogger
    public final void e(final String str, final String str2) {
        this.LIZIZ.submit(new Runnable() { // from class: X.1GZ8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.c.LIZ.e(str, str2);
            }
        });
    }

    @Override // com.bytedance.android.monitorV2.logger.ILogger
    public final void i(final String str, final String str2) {
        this.LIZIZ.submit(new Runnable() { // from class: X.1GZ6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.c.LIZ.i(str, str2);
            }
        });
    }

    @Override // com.bytedance.android.monitorV2.logger.ILogger
    public final void v(final String str, final String str2) {
        this.LIZIZ.submit(new Runnable() { // from class: X.1GZ3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.c.LIZ.v(str, str2);
            }
        });
    }

    @Override // com.bytedance.android.monitorV2.logger.ILogger
    public final void w(final String str, final String str2) {
        this.LIZIZ.submit(new Runnable() { // from class: X.1GZ7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.c.LIZ.w(str, str2);
            }
        });
    }

    @Override // com.bytedance.android.monitorV2.logger.ILogger
    public final void e(final String str, final String str2, final Throwable th) {
        this.LIZIZ.submit(new Runnable() { // from class: X.1GZ2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.d.LIZ.e(str, str2, th);
            }
        });
    }
}
