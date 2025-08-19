package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.LogUtils;
import java.lang.reflect.Method;

/* renamed from: X.0ICM, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0ICM implements InterfaceC467160IDn {
    public static final Object LIZ;
    public static final Class<?> LIZIZ;
    public static final Method LIZJ;

    static {
        try {
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.id.impl.IdProviderImpl");
            LIZIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            LIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            LIZJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getOAID", Context.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.XiaomiOppoImpl", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            String str = LogUtils.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Api#static reflect exception! ");
            sb.append(e.getMessage());
            LogUtils.e(str, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC467160IDn
    public final boolean LIZIZ(Context context) {
        if (LIZIZ != null && LIZ != null && LIZJ != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    @Override // X.InterfaceC467160IDn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0IDP LIZ(android.content.Context r16) {
        /*
            r15 = this;
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "c.s.a.dev4.ba.XiaomiOppoImpl"
            r1 = 9000001(0x895441, float:1.2611688E-38)
            r11 = r15
            boolean r5 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r11)
            r0 = 1
            java.lang.Object[] r12 = new java.lang.Object[r0]
            r6 = 0
            r12[r6] = r16
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r11, r12)
            r1 = r1 | r5
            if (r1 != 0) goto L49
            com.bytedance.helios.statichook.api.HeliosApiHook r7 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r7.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r14 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r1 = "(Landroid/content/Context;)Lcom/ss/android/deviceregister/base/OaidApi$Result;"
            r14.<init>(r6, r1)
            r1 = 602443726(0x23e88fce, float:2.5214394E-17)
            r14.setHashTokenValue(r1)
            r14.psm = r6
            r8 = 9000001(0x895441, float:1.2611688E-38)
            java.lang.String r9 = "com/ss/android/deviceregister/base/XiaomiOppoImpl"
            java.lang.String r10 = "getOaid"
            java.lang.String r13 = "com.ss.android.deviceregister.base.OaidApi$Result"
            com.bytedance.helios.statichook.api.Result r5 = r7.preInvoke(r8, r9, r10, r11, r12, r13, r14)
            boolean r1 = r5.isIntercept()
            if (r1 == 0) goto L49
            java.lang.Object r0 = r5.getReturnValue()
            X.0IDP r0 = (X.C0IDP) r0
            return r0
        L49:
            r8 = 0
            X.0IDP r7 = new X.0IDP     // Catch: java.lang.Exception -> L6e
            r7.<init>()     // Catch: java.lang.Exception -> L6e
            java.lang.reflect.Method r5 = X.C0ICM.LIZJ     // Catch: java.lang.Exception -> L6e
            java.lang.Object r1 = X.C0ICM.LIZ     // Catch: java.lang.Exception -> L6e
            if (r1 == 0) goto L6a
            if (r5 == 0) goto L6a
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L64
            r0[r6] = r16     // Catch: java.lang.Exception -> L64
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r5, r1, r0)     // Catch: java.lang.Exception -> L64
            if (r0 == 0) goto L6a
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L64
            goto L6b
        L64:
            r1 = move-exception
            java.lang.String r0 = "inv1met"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r0, r3, r4)     // Catch: java.lang.Exception -> L6e
        L6a:
            r0 = r8
        L6b:
            r7.LIZ = r0     // Catch: java.lang.Exception -> L6e
            return r7
        L6e:
            r1 = move-exception
            java.lang.String r0 = "goa"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r0, r3, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ICM.LIZ(android.content.Context):X.0IDP");
    }
}
