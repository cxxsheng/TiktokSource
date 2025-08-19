package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0RSe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700290RSe {
    @JvmStatic
    public static final void LIZIZ(String str) {
        CrashlyticsWrapper.log(4, "FamiliarTabHotChange", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String r2 = "FamiliarTabLanding-"
            com.ss.android.ugc.aweme.main.manager.FamiliarLandingLogSwitch r0 = com.ss.android.ugc.aweme.main.manager.FamiliarLandingLogSwitch.INSTANCE
            boolean r0 = r0.isEnable()
            if (r0 == 0) goto L4c
            if (r6 == 0) goto L4c
            r5 = 4
            if (r7 == 0) goto L27
            int r0 = r7.length()     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L27
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2d
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L2d
            r1.append(r7)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r0 = ": "
            r1.append(r0)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L2d
            goto L29
        L27:
            java.lang.String r0 = "FamiliarTabLanding: "
        L29:
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r5, r0, r6)     // Catch: java.lang.Throwable -> L2d
            return
        L2d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.mai.man.fam30"
            java.lang.String r0 = "l"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "unexcepted exception = "
            r1.<init>(r0)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "FamiliarTabLanding"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r5, r0, r1)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C700290RSe.LIZ(java.lang.String, java.lang.String):void");
    }
}
