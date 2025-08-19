package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.strategy.C2UnRegisterConfigHelper;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.strategy.C2UnRegisterConfigOpt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01oi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C489701oi {
    public static final Object LIZ(Class targetClass, String eventType, String strategyTag) {
        boolean z;
        Object objLJ;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(strategyTag, "strategyTag");
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        try {
            String key = strategyTag + '#' + eventType;
            Lazy lazy = C2UnRegisterConfigHelper.LIZ;
            Intrinsics.checkNotNullParameter(key, "key");
            boolean z2 = false;
            if (((Number) C2UnRegisterConfigOpt.LIZ.getValue()).intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z && !C2UnRegisterConfigHelper.LIZIZ) {
                String string = ((Keva) C2UnRegisterConfigHelper.LIZ.getValue()).getString(key, null);
                if (string == null || string.length() == 0) {
                    z2 = true;
                }
                if (!z2) {
                    objLJ = GsonUtil.fromJson(string, (Class<Object>) targetClass);
                } else {
                    objLJ = null;
                }
            } else {
                objLJ = C02EM.LJ.LJ(key);
            }
            if (objLJ == null) {
                return null;
            }
            if (targetClass.isInstance(objLJ)) {
                return objLJ;
            }
            if (objLJ instanceof JsonElement) {
                return GsonUtil.getGson().fromJson((JsonElement) objLJ, targetClass);
            }
            return GsonUtil.fromJson(GsonUtil.toJson(objLJ), targetClass);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.com.new8.str.str21", "gbizstr3vabab", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(java.lang.String r6, java.lang.Class r7, java.lang.String r8, java.lang.Object r9) {
        /*
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "strategyTag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "targetClass"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = 0
            java.util.HashMap r2 = com.ss.android.ugc.aweme.c2page.common.newarchitecture.strategy.setting.C2FeedStrategyConfigSettings.LIZ(r6)     // Catch: java.lang.Throwable -> L49
            java.lang.Object r1 = r2.get(r8)     // Catch: java.lang.Throwable -> L49
            if (r1 == 0) goto L47
            boolean r0 = r7.isInstance(r1)     // Catch: java.lang.Throwable -> L49
            if (r0 != 0) goto L35
            boolean r0 = r1 instanceof com.google.gson.JsonElement     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L39
            com.google.gson.Gson r0 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Throwable -> L49
            com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1     // Catch: java.lang.Throwable -> L49
            java.lang.Object r1 = r0.fromJson(r1, r7)     // Catch: java.lang.Throwable -> L49
            if (r1 == 0) goto L47
            r2.put(r8, r1)     // Catch: java.lang.Throwable -> L49
        L35:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L49
            goto L5c
        L39:
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r1)     // Catch: java.lang.Throwable -> L49
            java.lang.Object r1 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r0, r7)     // Catch: java.lang.Throwable -> L49
            if (r1 == 0) goto L47
            r2.put(r8, r1)     // Catch: java.lang.Throwable -> L49
            goto L35
        L47:
            r1 = r5
            goto L35
        L49:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.c2p.com.new8.str.str21"
            java.lang.String r0 = "gdcstr3vabset"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L5c:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L63
            r5 = r1
        L63:
            if (r5 != 0) goto L71
            java.lang.Object r5 = LIZ(r7, r6, r8)
            if (r5 != 0) goto L71
            java.lang.String r0 = "global"
            java.lang.Object r5 = LIZ(r7, r0, r8)
        L71:
            if (r5 == 0) goto L74
            return r5
        L74:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C489701oi.LIZIZ(java.lang.String, java.lang.Class, java.lang.String, java.lang.Object):java.lang.Object");
    }
}
