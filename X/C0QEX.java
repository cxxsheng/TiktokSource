package X;

import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0QEX, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QEX {
    @JvmStatic
    public static Object LIZ(ClientABTestKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZIZ(key, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZJ(com.bytedance.android.live.base.abtest.ClientABTestKey r9) {
        /*
            java.lang.String r6 = r9.LIZ
            r3 = 0
            r1 = 1
            if (r6 == 0) goto L70
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)
            if (r0 != 0) goto L70
            r0 = 0
        Ld:
            r8 = 0
            if (r0 != 0) goto L9e
            X.0QEZ r7 = r9.LJ
            if (r7 == 0) goto L6e
            int r0 = r7.LIZ
            if (r0 != r1) goto L6e
            r0 = 1
        L19:
            if (r0 == 0) goto L9e
            if (r7 == 0) goto L93
            kotlin.Lazy r0 = com.bytedance.android.live.base.abtest.ABTestConfigMapper.LIZ
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Class r2 = java.lang.Boolean.TYPE
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            com.google.gson.Gson r0 = X.C937190aO2.LIZ
            java.lang.String r0 = "live_ab_host_config_v2"
            java.lang.Object r0 = X.C937180aO1.LJ(r0, r2, r1, r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L80
            kotlin.Lazy r1 = com.bytedance.android.live.base.abtest.ABTestConfigMapper.LIZIZ
            java.lang.Object r0 = r1.getValue()
            java.util.Map r0 = (java.util.Map) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L80
            java.lang.Object r0 = r1.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r2 = r0.get(r6)
            java.lang.String r2 = (java.lang.String) r2
            kotlin.Lazy r1 = com.bytedance.android.live.base.abtest.ABTestConfigMapper.LIZ
            java.lang.Object r0 = r1.getValue()
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r5 = r0.get(r6)
            java.lang.Class r5 = (java.lang.Class) r5
            if (r5 != 0) goto L91
            if (r2 == 0) goto L6a
            boolean r0 = kotlin.text.StringsKt.isBlank(r2)
            if (r0 == 0) goto L6b
        L6a:
            r3 = 1
        L6b:
            if (r3 != 0) goto L91
            goto L72
        L6e:
            r0 = 0
            goto L19
        L70:
            r0 = 1
            goto Ld
        L72:
            java.lang.Class r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r2)     // Catch: java.lang.Exception -> L82
            java.lang.Object r0 = r1.getValue()     // Catch: java.lang.Exception -> L82
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Exception -> L82
            r0.put(r6, r5)     // Catch: java.lang.Exception -> L82
            goto L91
        L80:
            r5 = r8
            goto L91
        L82:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.ba.ab.abt2"
            java.lang.String r0 = "tcla"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L91:
            r7.LIZIZ = r5
        L93:
            java.util.Map<java.lang.String, java.lang.Object> r0 = X.C0QEY.LIZ
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r0 = r0.get(r6)
            if (r0 == 0) goto L9e
            return r0
        L9e:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QEX.LIZJ(com.bytedance.android.live.base.abtest.ClientABTestKey):java.lang.Object");
    }

    @JvmStatic
    public static Object LIZIZ(ClientABTestKey key, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(key, "key");
        boolean z3 = false;
        Object clientABTestValue = null;
        try {
            String str = key.LIZ;
            Type type = key.LIZIZ;
            Gson gson = C937190aO2.LIZ;
            clientABTestValue = C937180aO1.LJ(str, type, null, false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ba.ab.liv272", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (clientABTestValue == null) {
            try {
                Object objLIZJ = LIZJ(key);
                if (objLIZJ != null) {
                    clientABTestValue = objLIZJ;
                } else {
                    clientABTestValue = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getClientABTestValue(key, z);
                    String str2 = key.LIZ;
                    if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        C0QEZ c0qez = key.LJ;
                        if (c0qez != null && c0qez.LIZ == 1) {
                            z3 = true;
                        }
                        if (z3) {
                            ((ConcurrentHashMap) C0QEY.LIZ).put(str2, clientABTestValue);
                        }
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.l.ba.ab.liv272", "gva", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("LiveClientABUtils", th2);
            }
        }
        if (clientABTestValue == null) {
            return key.LIZJ;
        }
        return clientABTestValue;
    }
}
