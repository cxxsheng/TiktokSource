package X;

import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0jNt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283060jNt {
    public static final C1283060jNt LJ = new C1283060jNt();
    public C1283610jOm LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public C1283670jOs LIZLLL;

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0jOs] */
    public final synchronized void LIZ() {
        if (this.LIZJ) {
            return;
        }
        C1283610jOm c1283610jOm = this.LIZ;
        if (c1283610jOm != null && c1283610jOm.LIZ && c1283610jOm.LJIIL) {
            if (!ApmContext.LJIIIIZZ()) {
                return;
            }
            this.LIZJ = true;
            this.LIZLLL = new AbstractRunnableC1267520iyp() { // from class: X.0jOs
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:113:0x03b3  */
                /* JADX WARN: Removed duplicated region for block: B:117:0x03f3  */
                /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 1037
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1283670jOs.run():void");
                }
            };
            C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT).LJ(this.LIZLLL);
        }
    }

    public final synchronized void LIZIZ(C1283610jOm c1283610jOm) {
        if (c1283610jOm == null) {
            return;
        }
        this.LIZ = c1283610jOm;
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateConfig:");
            sb.append(c1283610jOm);
            C1284320jPv.LIZ("APM-Disk", StringBuilderCache.release(sb));
        }
        if (!this.LIZIZ) {
            return;
        }
        InterfaceC1282620jNB interfaceC1282620jNB = (InterfaceC1282620jNB) C1283360jON.LIZ(InterfaceC1282620jNB.class);
        if (interfaceC1282620jNB != null && !interfaceC1282620jNB.isForeground()) {
            LIZ();
        }
    }
}
