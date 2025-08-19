package X;

import X.C01YG;
import X.C2401111IsM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.collect.util.PollingServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cA2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005390cA2 {
    public static volatile boolean LIZ;

    public static void LIZ() {
        PollingServiceImpl.LIZJ().LIZ("polling_task_id_profile");
        LIZ = false;
    }

    public static void LIZIZ(Long l, final Map requestParam) {
        long pollingInterval;
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        if (LIZ) {
            LIZ();
        }
        if (l != null) {
            pollingInterval = l.longValue();
        } else {
            pollingInterval = C2401111IsM.LIZIZ.getPollingInterval();
        }
        if (pollingInterval > 0) {
            LIZ = true;
            C1005410cA4 c1005410cA4 = new C1005410cA4("polling_task_id_profile", pollingInterval, 1000, true);
            if (requestParam.isEmpty()) {
                CrashlyticsWrapper.log("polling requestParam is empty");
            } else {
                PollingServiceImpl.LIZJ().LIZIZ(new RunnableC1005400cA3(c1005410cA4) { // from class: com.ss.android.ugc.aweme.profile.tab.api.CollectTabBubblePollingApi$createPollingTask$pollingTask$1
                    public CallbackRunnable _d_p;
                    public final Function1<C01YG, Unit> b = new ALambdaS907S0100000_23(this, 454);

                    @Override // X.RunnableC1005400cA3
                    public final void LIZ() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("polling task cancelled ");
                        sb.append(this.a.LIZLLL());
                        sb.append(' ');
                        sb.append("manually cancelled");
                        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                    }

                    @Override // X.RunnableC1005400cA3, java.lang.Runnable
                    public final void run() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("run polling task ");
                        sb.append(this.a.LIZLLL());
                        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                        C2401111IsM.LIZIZ.LJLLJ(requestParam, this.b);
                    }
                }, false);
            }
        }
    }
}
