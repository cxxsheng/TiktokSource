package X;

import android.os.Handler;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.pad_impl.performance.base.ExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Umc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786590Umc implements InterfaceC789930Us0<Long> {
    public final long LIZIZ;

    @Override // X.InterfaceC789930Us0
    public final void LIZ() {
        QmiHandler.removeCallbacksAndMessages2((Handler) ExtensionsKt.LIZIZ.getValue(), ExtensionsKt.LIZ("pad_block_gc").LIZ);
        JatoXL.stopBlockGc("pad_block_gc");
    }

    @Override // X.InterfaceC789930Us0
    public final void invoke() {
        JatoXL.startBlockGc("pad_block_gc");
        ExtensionsKt.LIZ("pad_block_gc").postDelayed(new Runnable() { // from class: X.0Umd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        }, Math.min(Long.valueOf(this.LIZIZ).longValue(), 5000L));
    }

    public C786590Umc(long j) {
        this.LIZIZ = j;
    }
}
