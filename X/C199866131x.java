package X;

import com.ss.android.ugc.aweme.ml.infra.TriggerConfig;
import com.ss.android.ugc.aweme.ml.infra.TriggerEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.131x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199866131x {
    public final TriggerConfig LIZ;
    public final InterfaceC19961212wh LIZIZ;
    public boolean LIZJ;
    public final List<TriggerEvent> LIZLLL;

    public C199866131x(TriggerConfig trigger, InterfaceC19961212wh callback) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = trigger;
        this.LIZIZ = callback;
        this.LIZLLL = trigger.buildTriggerEvents();
    }

    public final void LIZ(final TriggerEvent event, final C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.setRunTimes(event.getRunTimes() + 1);
        TriggerConfig triggerConfig = this.LIZ;
        triggerConfig.setTriggerTimes(triggerConfig.getTriggerTimes() + 1);
        if (c19948512ue == null) {
            c19948512ue = new C19948512ue();
        }
        C19946012uF.LIZ(new Runnable() { // from class: X.12wl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C199866131x c199866131x = this.a;
                c199866131x.LIZIZ.LIZ(c199866131x.LIZ, event, c19948512ue);
            }
        });
        this.LIZ.setLastTriggerTime(System.currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.ss.android.ugc.aweme.ml.infra.TriggerEvent r9, X.C19948512ue r10) {
        /*
            r8 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.ml.infra.TriggerConfig r0 = r8.LIZ
            int r0 = r0.getSkipCount()
            r7 = 1
            r2 = 0
            if (r0 <= 0) goto L2a
            com.ss.android.ugc.aweme.ml.infra.TriggerConfig r0 = r8.LIZ
            int r1 = r0.getSkipTimes()
            com.ss.android.ugc.aweme.ml.infra.TriggerConfig r0 = r8.LIZ
            int r0 = r0.getSkipCount()
            if (r1 >= r0) goto L2a
            com.ss.android.ugc.aweme.ml.infra.TriggerConfig r1 = r8.LIZ
            int r0 = r1.getSkipTimes()
            int r0 = r0 + 1
            r1.setSkipTimes(r0)
        L28:
            r7 = 0
        L29:
            return r7
        L2a:
            com.ss.android.ugc.aweme.ml.infra.TriggerConfig r0 = r8.LIZ
            int r0 = r0.getMinInterval()
            if (r0 <= 0) goto L49
            long r5 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.ml.infra.TriggerConfig r0 = r8.LIZ
            long r0 = r0.getLastTriggerTime()
            long r5 = r5 - r0
            com.ss.android.ugc.aweme.ml.infra.TriggerConfig r0 = r8.LIZ
            int r0 = r0.getMinInterval()
            long r3 = (long) r0
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 >= 0) goto L49
            goto L28
        L49:
            com.ss.android.ugc.aweme.ml.infra.TriggerConfig r0 = r8.LIZ
            int r0 = r0.getMinColdLaunchInterval()
            if (r0 <= 0) goto L64
            long r5 = java.lang.System.currentTimeMillis()
            long r0 = com.ss.android.ugc.aweme.ml.common.MLConstants.LIZ
            long r5 = r5 - r0
            com.ss.android.ugc.aweme.ml.infra.TriggerConfig r0 = r8.LIZ
            int r0 = r0.getMinColdLaunchInterval()
            long r3 = (long) r0
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 >= 0) goto L64
            goto L28
        L64:
            boolean r0 = r9.getOnlyRunInFront()
            if (r0 == 0) goto L73
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            boolean r0 = r0.isAppBackground()
            if (r0 == 0) goto L73
            goto L28
        L73:
            int r1 = r9.getRunTimes()
            int r0 = r9.getRepeatCnt()
            if (r1 > r0) goto L28
            java.lang.String r0 = r9.getFilter()
            if (r0 == 0) goto L90
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.13Es> r0 = X.C20019713Eq.LIZ
            java.lang.String r0 = r9.getFilter()
            boolean r0 = X.C20019713Eq.LIZJ(r0, r10)
            if (r0 != 0) goto L90
            goto L28
        L90:
            int r0 = r9.getGapCnt()
            if (r0 <= 0) goto L29
            int r1 = r9.getGapTimes()
            int r0 = r9.getGapCnt()
            if (r1 >= r0) goto Lab
            int r0 = r9.getGapTimes()
            int r0 = r0 + 1
            r9.setGapTimes(r0)
            goto L28
        Lab:
            r9.setGapTimes(r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199866131x.LIZIZ(com.ss.android.ugc.aweme.ml.infra.TriggerEvent, X.12ue):boolean");
    }
}
