package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.relax.TimingTracker;
import com.relax.embedding.LLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* renamed from: X.1I03, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1I03 implements TimingTracker {
    public final /* synthetic */ AbstractC950900ak9 LIZ;
    public final /* synthetic */ C1I00 LIZIZ;

    @Override // com.relax.TimingTracker
    public final void onFirstFMP() {
        AbstractC950900ak9 abstractC950900ak9 = this.LIZ;
        if (abstractC950900ak9 != null) {
            abstractC950900ak9.getClass();
        }
    }

    @Override // com.relax.TimingTracker
    public final void onReportTimingSetup(ByteBuffer byteBuffer) {
        final Object objLIZ = C1780420wK5.LIZ(byteBuffer);
        Runnable runnable = new Runnable() { // from class: X.1I04
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.b.LIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onReportTimingSetup: ");
                    sb.append(objLIZ);
                    LLog.i(StringBuilderCache.release(sb));
                    C1I03 c1i03 = this.b;
                    c1i03.LIZ.LJ(c1i03.LIZIZ.LIZIZ, (HashMap) objLIZ);
                }
            }
        };
        C1I00 c1i00 = this.LIZIZ;
        c1i00.getClass();
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            runnable.run();
        } else {
            c1i00.LIZJ.post(runnable);
        }
    }

    public C1I03(C1I00 c1i00, AbstractC950900ak9 abstractC950900ak9) {
        this.LIZIZ = c1i00;
        this.LIZ = abstractC950900ak9;
    }

    @Override // com.relax.TimingTracker
    public final void onReportTimingUpdate(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, final String str) {
        final Object objLIZ = C1780420wK5.LIZ(byteBuffer);
        final Object objLIZ2 = C1780420wK5.LIZ(byteBuffer2);
        Runnable runnable = new Runnable() { // from class: X.1I07
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1I03 c1i03 = this.d;
                AbstractC950900ak9 abstractC950900ak9 = c1i03.LIZ;
                if (abstractC950900ak9 != null) {
                    abstractC950900ak9.LJFF(c1i03.LIZIZ.LIZIZ, (HashMap) objLIZ, (HashMap) objLIZ2, str);
                }
            }
        };
        C1I00 c1i00 = this.LIZIZ;
        c1i00.getClass();
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            runnable.run();
        } else {
            c1i00.LIZJ.post(runnable);
        }
    }
}
