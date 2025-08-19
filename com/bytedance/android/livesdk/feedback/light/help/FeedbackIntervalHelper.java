package com.bytedance.android.livesdk.feedback.light.help;

import O.O;
import X.C0ZSJ;
import X.C0ZSK;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class FeedbackIntervalHelper {
    public static final Keva LIZ = Keva.getRepo("live_feedback_ignore_times");
    public static final String LIZIZ = "live_feedback_ignore_times_record";
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(474));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(475));

    public static C0ZSJ LIZ() {
        return (C0ZSJ) LIZLLL.getValue();
    }

    public static void LJFF(C0ZSJ c0zsj) {
        try {
            String jSONString = JsonUtil.toJSONString(c0zsj);
            FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
            monitor.LIZJ(O.C("保存问卷记录:", jSONString));
            monitor.LIZLLL();
            LIZ.storeString(LIZIZ, jSONString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.lig8.hel.fee302", "saigmod", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, "FeedbackIntervalHelper");
        }
    }

    public static void LIZJ(FeedbackCard feedbackCard) {
        if (feedbackCard != null) {
            if (feedbackCard.shouldRecordIgnoreAction()) {
                FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
                monitor.LIZ = "FeedbackIntervalHelper";
                monitor.LIZJ("问卷填答了，重置忽略次数");
                monitor.LIZIZ(TuplesKt.to("feedbackId", feedbackCard.feedbackId));
                monitor.LIZLLL();
                LJ(feedbackCard);
            }
            Long l = feedbackCard.roomId;
            if (l != null) {
                ((HashSet) LIZJ.getValue()).add(Long.valueOf(l.longValue()));
            }
        }
    }

    public static void LJ(FeedbackCard feedbackCard) {
        long jLongValue;
        if (feedbackCard != null && feedbackCard.shouldRecordIgnoreAction()) {
            HashMap<Long, C0ZSK> mapLIZ = LIZ().LIZ();
            Long l = feedbackCard.feedbackId;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            mapLIZ.put(Long.valueOf(jLongValue), new C0ZSK(0L, System.currentTimeMillis()));
            LJFF(LIZ());
            FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
            monitor.LIZ = "FeedbackIntervalHelper";
            monitor.LIZJ("重置问卷的忽略次数");
            monitor.LIZIZ(TuplesKt.to("feedbackId", feedbackCard.feedbackId));
            monitor.LIZLLL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.bytedance.android.live.base.model.feedback.FeedbackCard r13) {
        /*
            java.lang.String r0 = "feedbackCard"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor$Monitor r4 = new com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor$Monitor
            r4.<init>()
            java.lang.String r0 = "FeedbackIntervalHelper"
            r4.LIZ = r0
            boolean r1 = r13.shouldRecordIgnoreAction()
            r0 = 0
            if (r1 == 0) goto L16
            r0 = r13
        L16:
            r5 = 1
            r12 = 0
            if (r0 == 0) goto Ld7
            com.bytedance.android.live.base.model.feedback.Condition r0 = r0.condition
            if (r0 == 0) goto Ld7
            com.bytedance.android.live.base.model.feedback.ClientImpression r1 = r0.clientImpression
            if (r1 == 0) goto Ld7
            java.lang.Long r0 = r1.ignoreCounts
            if (r0 == 0) goto Ld3
            long r10 = r0.longValue()
        L2a:
            java.lang.Long r0 = r1.ignoreInterval
            if (r0 == 0) goto Lcf
            long r8 = r0.longValue()
        L32:
            r0 = 86400000(0x5265c00, double:4.2687272E-316)
            long r8 = r8 * r0
            X.0ZSJ r0 = LIZ()
            java.util.HashMap r1 = r0.LIZ()
            java.lang.Long r0 = r13.feedbackId
            java.lang.Object r3 = r1.get(r0)
            X.0ZSK r3 = (X.C0ZSK) r3
            if (r3 == 0) goto Ld7
            long r6 = java.lang.System.currentTimeMillis()
            long r0 = r3.LIZIZ()
            long r6 = r6 - r0
            r0 = 5
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "ignoreCountsConfig"
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r12] = r0
            java.lang.String r1 = "ignoreIntervalConfig"
            java.lang.Long r0 = java.lang.Long.valueOf(r8)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r5] = r0
            long r0 = r3.LIZ()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "已经忽略的次数"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r2[r0] = r1
            long r0 = r3.LIZIZ()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "上次忽略的时间戳"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r2[r0] = r1
            java.lang.String r1 = "时长间隔"
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 4
            r2[r0] = r1
            r4.LIZIZ(r2)
            long r1 = r3.LIZ()
            int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r0 < 0) goto Ld7
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 > 0) goto Ld7
            r3 = 1
        Lab:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "检查问卷展示是否受忽略频控限制:"
            r1.<init>(r0)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            r4.LIZJ(r0)
            kotlin.Pair[] r2 = new kotlin.Pair[r5]
            java.lang.String r1 = "feedbackId"
            java.lang.Long r0 = r13.feedbackId
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r12] = r0
            r4.LIZIZ(r2)
            r4.LIZLLL()
            return r3
        Lcf:
            r8 = 30
            goto L32
        Ld3:
            r10 = 3
            goto L2a
        Ld7:
            r3 = 0
            goto Lab
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feedback.light.help.FeedbackIntervalHelper.LIZIZ(com.bytedance.android.live.base.model.feedback.FeedbackCard):boolean");
    }

    public static void LIZLLL(FeedbackCard feedbackCard) {
        long jLIZ;
        if (feedbackCard != null && feedbackCard.shouldRecordIgnoreAction()) {
            Long l = feedbackCard.feedbackId;
            C0ZSK c0zsk = LIZ().LIZ().get(l);
            long jLongValue = 0;
            if (c0zsk != null) {
                jLIZ = c0zsk.LIZ();
            } else {
                jLIZ = 0;
            }
            long j = jLIZ + 1;
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap<Long, C0ZSK> mapLIZ = LIZ().LIZ();
            if (l != null) {
                jLongValue = l.longValue();
            }
            mapLIZ.put(Long.valueOf(jLongValue), new C0ZSK(j, jCurrentTimeMillis));
            LJFF(LIZ());
            FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
            monitor.LIZ = "FeedbackIntervalHelper";
            monitor.LIZJ("记录问卷忽略的信息");
            monitor.LIZIZ(TuplesKt.to("已经忽略的次数", Long.valueOf(j)), TuplesKt.to("忽略的时间戳", Long.valueOf(jCurrentTimeMillis)), TuplesKt.to("feedbackId", l));
            monitor.LIZLLL();
        }
    }
}
