package Y;

import X.C19550111Ua;
import X.C19759612Cp;
import android.content.Context;
import com.ss.android.ugc.aweme.live.livehostimpl.BgBroadcastService;

/* loaded from: classes35.dex */
public class ARunnableS375S0100000_39 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$3(ARunnableS375S0100000_39 aRunnableS375S0100000_39) {
        ((BgBroadcastService) aRunnableS375S0100000_39.l0).lambda$onDestroy$0();
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS375S0100000_39 aRunnableS375S0100000_39) {
        C19550111Ua.LIZIZ = new C19550111Ua((Context) aRunnableS375S0100000_39.l0);
    }

    public static final void run$2(ARunnableS375S0100000_39 aRunnableS375S0100000_39) {
        C19759612Cp c19759612Cp = (C19759612Cp) aRunnableS375S0100000_39.l0;
        c19759612Cp.getClass();
        c19759612Cp.sendCustomMessage("信道发送", new AObjectS749S0100000_39(c19759612Cp, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$0(Y.ARunnableS375S0100000_39 r8) {
        /*
            java.lang.Object r6 = r8.l0
            X.12Va r6 = (X.C19807512Va) r6
            java.lang.String r0 = "$nativeAppLinkModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = X.C19810012Vz.LJI
            r5 = 1
            if (r0 != r5) goto L1f
            long r7 = java.lang.System.currentTimeMillis()
            long r3 = X.C19810012Vz.LIZJ
            long r7 = r7 - r3
            r1 = 5000(0x1388, double:2.4703E-320)
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 > 0) goto L38
            long r0 = r6.LJFF
            long r3 = r3 - r0
            goto L3b
        L1f:
            X.11dD r0 = X.C19585611dD.LIZ
            java.lang.Object r0 = r0.get()
            X.12WA r0 = (X.C12WA) r0
            if (r0 == 0) goto L35
            int r0 = r0.LIZLLL()
            if (r0 != r5) goto L35
            boolean r0 = X.C19810012Vz.LJ()
            if (r0 == 0) goto L38
        L35:
            r3 = -1
            goto L3b
        L38:
            r5 = 0
            r3 = 0
        L3b:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L4e
            r2.<init>()     // Catch: java.lang.Throwable -> L4e
            java.lang.String r1 = "duration"
            java.lang.Long r0 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L4e
            org.json.JSONObject r1 = r2.putOpt(r1, r0)     // Catch: java.lang.Throwable -> L4e
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L4e
            goto L61
        L4e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.ad.app65.mon.AppLinkMonitor"
            java.lang.String r2 = "checkAppLinkResult$lambda$7"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L61:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L68
            r1 = 0
        L68:
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            X.C19808612Vl.LJ(r5, r6, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS375S0100000_39.run$0(Y.ARunnableS375S0100000_39):void");
    }

    public ARunnableS375S0100000_39(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
