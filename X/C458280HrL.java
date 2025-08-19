package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;

/* renamed from: X.0HrL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C458280HrL {
    public static Resources LIZ;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.res.Resources LIZ(android.content.res.Resources r5) {
        /*
            android.content.res.Resources r0 = X.C458280HrL.LIZ
            if (r0 == 0) goto L19
            android.content.res.AssetManager r1 = r0.getAssets()
            com.bytedance.mira.core.MiraResourcesManager r0 = com.bytedance.mira.core.MiraResourcesManager.LJ()
            r0.getClass()
            android.content.res.Resources r0 = com.bytedance.mira.core.MiraResourcesManager.LIZJ()
            android.content.res.AssetManager r0 = r0.getAssets()
            if (r1 == r0) goto L51
        L19:
            java.lang.String r0 = "mContextRef"
            java.lang.Object r0 = X.C02TL.LIZIZ(r5, r0)     // Catch: java.lang.Exception -> L54
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch: java.lang.Exception -> L54
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Exception -> L54
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Exception -> L54
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Exception -> L54
            r1 = 2
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L54
            r3 = 0
            r4[r3] = r0     // Catch: java.lang.Exception -> L54
            com.bytedance.mira.core.MiraResourcesManager r0 = com.bytedance.mira.core.MiraResourcesManager.LJ()     // Catch: java.lang.Exception -> L54
            r0.getClass()     // Catch: java.lang.Exception -> L54
            android.content.res.Resources r0 = com.bytedance.mira.core.MiraResourcesManager.LIZJ()     // Catch: java.lang.Exception -> L54
            r2 = 1
            r4[r2] = r0     // Catch: java.lang.Exception -> L54
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L54
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r1[r3] = r0     // Catch: java.lang.Exception -> L54
            java.lang.Class<android.content.res.Resources> r0 = android.content.res.Resources.class
            r1[r2] = r0     // Catch: java.lang.Exception -> L54
            java.lang.Object r0 = X.C02TI.LIZJ(r5, r4, r1)     // Catch: java.lang.Exception -> L54
            android.content.res.Resources r0 = (android.content.res.Resources) r0     // Catch: java.lang.Exception -> L54
            X.C458280HrL.LIZ = r0     // Catch: java.lang.Exception -> L54
        L51:
            android.content.res.Resources r0 = X.C458280HrL.LIZ
            return r0
        L54:
            r4 = move-exception
            java.lang.String r3 = "c.b.fr.plu.co.res28.MiraResourcesWrapper$VectorTintResourcesCompat"
            java.lang.String r2 = "getBackupResources"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "VectorTintResourcesCompat#Construct VectorEnabledTintResources failed."
            r1.<init>(r0, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C458280HrL.LIZ(android.content.res.Resources):android.content.res.Resources");
    }

    public static Drawable LIZIZ(Resources resources, int i) {
        try {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.support.v7.widget.AppCompatDrawableManager");
                Field fieldLIZ = C02TL.LIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "INSTANCE");
                if (fieldLIZ != null) {
                    C02TL.LJFF(fieldLIZ, null, null);
                }
                C02TI.LJFF(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, FetchV3Method.METHOD_GET, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper$VectorTintResourcesCompat", "resetAppCompatDrawableManager", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return LIZ(resources).getDrawable(i);
        } catch (RuntimeException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fr.plu.co.res28.MiraResourcesWrapper$VectorTintResourcesCompat", "gdra1", "java/lang/RuntimeException", ProfileManager.VERSION);
            if ((e2.toString().contains("android.content.res.Resources") || e2.toString().contains("Error inflating class") || e2.toString().contains("java.lang.ArrayIndexOutOfBoundsException")) && !e2.toString().contains("OutOfMemoryError")) {
                String strRelease = "BackupVectorResources#Assets: ";
                if (LIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("BackupVectorResources#Assets: ");
                    sb.append(C458540Hrl.LIZIZ(LIZ.getAssets()));
                    strRelease = StringBuilderCache.release(sb);
                }
                if (e2 instanceof Resources.NotFoundException) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(e2.getMessage());
                    throw new Resources.NotFoundException(StringBuilderCache.release(sb2));
                }
                throw new RuntimeException(strRelease, e2);
            }
            throw e2;
        }
    }
}
