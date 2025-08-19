package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Pi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20302314Pi {
    public static final ConcurrentHashMap<String, C20301814Pd> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(final C20302214Ph c20302214Ph) {
        final long mDrawCost = c20302214Ph.LIZIZ.getMDrawCost();
        final long mMesureCost = c20302214Ph.LIZIZ.getMMesureCost();
        final long mLayoutCost = c20302214Ph.LIZIZ.getMLayoutCost();
        final int drawCount = c20302214Ph.LIZIZ.getDrawCount();
        final int measureCount = c20302214Ph.LIZIZ.getMeasureCount();
        final int layoutCount = c20302214Ph.LIZIZ.getLayoutCount();
        C20302514Pk c20302514Pk = C20302514Pk.LIZIZ;
        Runnable runnable = new Runnable() { // from class: X.14Pf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Collection<C20301814Pd> collectionValues = C20302314Pi.LIZ.values();
                Intrinsics.checkExpressionValueIsNotNull(collectionValues, "mPointMap.values");
                for (C20301814Pd it : collectionValues) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    synchronized (it) {
                        if (!it.LIZ.contains(c20302214Ph)) {
                            c20302214Ph.LIZ.put(it.LIZIZ, new C20300414Op(measureCount, mMesureCost, drawCount, mDrawCost, layoutCount, mLayoutCost));
                            it.LIZ.add(c20302214Ph);
                        }
                    }
                }
            }
        };
        c20302514Pk.getClass();
        if (C20302514Pk.LIZ == null) {
            C20302514Pk.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1);
        }
        ScheduledExecutorService scheduledExecutorService = C20302514Pk.LIZ;
        if (scheduledExecutorService == null) {
            Intrinsics.throwNpe();
        }
        scheduledExecutorService.submit(runnable);
    }
}
