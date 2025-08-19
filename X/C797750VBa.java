package X;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;

@SettingsKey("enable_carrier_prefetch_login")
/* renamed from: X.0VBa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797750VBa {
    public static final int LIZ = CollectionsKt___CollectionsKt.sumOfInt(SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 2, 4}));

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r6) {
        /*
            r5 = 0
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> L52
            java.lang.String r1 = "enable_carrier_prefetch_login"
            r0 = 7
            int r2 = r2.getIntValue(r1, r0)     // Catch: java.lang.Throwable -> L52
            if (r2 == 0) goto L63
            int r0 = X.C797750VBa.LIZ
            r1 = 1
            if (r2 != r0) goto L14
            return r1
        L14:
            if (r6 == 0) goto L1d
            int r0 = r6.hashCode()
            switch(r0) {
                case -1429363305: goto L44;
                case -1068855134: goto L36;
                case -944421142: goto L27;
                case -840542575: goto L1e;
                default: goto L1d;
            }
        L1d:
            return r5
        L1e:
            java.lang.String r0 = "unicom"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L30
            return r5
        L27:
            java.lang.String r0 = "unicom_v2"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L30
            return r5
        L30:
            r1 = 4
            r0 = r2 & 4
            if (r0 != r1) goto L1d
            goto L50
        L36:
            java.lang.String r0 = "mobile"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L1d
            r1 = 2
            r0 = r2 & 2
            if (r0 != r1) goto L1d
            goto L50
        L44:
            java.lang.String r0 = "telecom"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L1d
            r0 = r2 & 1
            if (r0 != r1) goto L1d
        L50:
            r5 = 1
            return r5
        L52:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ac.bu.set1.car43"
            java.lang.String r2 = "isena2"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "aweme-account-throwable"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4, r0)
        L63:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C797750VBa.LIZ(java.lang.String):boolean");
    }
}
