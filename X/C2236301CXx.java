package X;

import com.bytedance.android.shopping.api.ligo.strategy.decision.dsl.LigoDecisionSchedulerDsl;
import com.bytedance.android.shopping.ligo.strategy.decision.scheduler.LigoDecisionSchedulerDefault;
import com.bytedance.android.shopping.ligo.strategy.decision.scheduler.LigoDecisionSchedulerDelayRun;
import com.bytedance.android.shopping.ligo.strategy.decision.scheduler.LigoDecisionSchedulerInterval;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CXx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236301CXx {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC624390OUg LIZ(LigoDecisionSchedulerDsl ligoDecisionSchedulerDsl, boolean z, InterfaceC2236281CXv interfaceC2236281CXv) {
        if (ligoDecisionSchedulerDsl == null) {
            return new LigoDecisionSchedulerDefault(interfaceC2236281CXv);
        }
        int type = ligoDecisionSchedulerDsl.getType();
        if (type != 0) {
            if (type != 1) {
                if (type != 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("create scheduler fail, pls check type or params: ");
                    sb.append(ligoDecisionSchedulerDsl);
                    C1880990ywI.LIZJ(StringBuilderCache.release(sb));
                    return null;
                }
                return new LigoDecisionSchedulerInterval(ligoDecisionSchedulerDsl.getStartDelay(), ligoDecisionSchedulerDsl.getInterval(), ligoDecisionSchedulerDsl.getRepeatTimes(), z, interfaceC2236281CXv);
            }
            return new LigoDecisionSchedulerDelayRun(ligoDecisionSchedulerDsl.getStartDelay(), interfaceC2236281CXv);
        }
        return new LigoDecisionSchedulerDefault(interfaceC2236281CXv);
    }
}
