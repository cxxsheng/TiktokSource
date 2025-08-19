package X;

import androidx.core.util.Pools;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zbt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907340Zbt {
    public final Pools.SimplePool LIZ = new Pools.SimplePool(3);

    public final SurfaceControlCompat.Transaction LIZ() {
        try {
            SurfaceControlCompat.Transaction transaction = (SurfaceControlCompat.Transaction) this.LIZ.acquire();
            if (transaction == null) {
                try {
                    return new SurfaceControlCompat.Transaction();
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.a.li.pl.sur1.sur4", "acq", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return new SurfaceControlCompat.Transaction();
                }
            }
            return transaction;
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final void LIZIZ(SurfaceControlCompat.Transaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.sur1.sur4", "rel", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!this.LIZ.release(transaction)) {
            transaction.LIZ.close();
        }
    }
}
