package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0HrM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C458290HrM {
    public static Resources LIZ;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0019 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.res.Resources LIZ(android.content.res.Resources r7) {
        /*
            android.content.res.Resources r0 = X.C458290HrM.LIZ
            if (r0 == 0) goto L19
            android.content.res.AssetManager r1 = r0.getAssets()
            com.bytedance.mira.core.MiraResourcesManager r0 = com.bytedance.mira.core.MiraResourcesManager.LJ()
            r0.getClass()
            android.content.res.Resources r0 = com.bytedance.mira.core.MiraResourcesManager.LIZJ()
            android.content.res.AssetManager r0 = r0.getAssets()
            if (r1 == r0) goto L5b
        L19:
            com.bytedance.mira.core.MiraResourcesManager r0 = com.bytedance.mira.core.MiraResourcesManager.LJ()     // Catch: java.lang.Exception -> L5e
            r0.getClass()     // Catch: java.lang.Exception -> L5e
            android.content.res.Resources r6 = com.bytedance.mira.core.MiraResourcesManager.LIZJ()     // Catch: java.lang.Exception -> L5e
            boolean r0 = r6 instanceof com.bytedance.frameworks.plugin.core.res.MiraResourcesWrapper     // Catch: java.lang.Exception -> L5e
            if (r0 == 0) goto L2e
            com.bytedance.frameworks.plugin.core.res.MiraResourcesWrapper r6 = (com.bytedance.frameworks.plugin.core.res.MiraResourcesWrapper) r6     // Catch: java.lang.Exception -> L5e
            android.content.res.Resources r6 = r6.getResources()     // Catch: java.lang.Exception -> L5e
        L2e:
            java.lang.String r0 = "mContextRef"
            java.lang.Object r0 = X.C02TL.LIZIZ(r7, r0)     // Catch: java.lang.Exception -> L5e
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch: java.lang.Exception -> L5e
            java.lang.Object r1 = r0.get()     // Catch: java.lang.Exception -> L5e
            android.content.Context r1 = (android.content.Context) r1     // Catch: java.lang.Exception -> L5e
            java.lang.Class r5 = r7.getClass()     // Catch: java.lang.Exception -> L5e
            r0 = 2
            java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L5e
            r3 = 0
            r4[r3] = r1     // Catch: java.lang.Exception -> L5e
            r2 = 1
            r4[r2] = r6     // Catch: java.lang.Exception -> L5e
            java.lang.Class[] r1 = new java.lang.Class[r0]     // Catch: java.lang.Exception -> L5e
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r1[r3] = r0     // Catch: java.lang.Exception -> L5e
            java.lang.Class<android.content.res.Resources> r0 = android.content.res.Resources.class
            r1[r2] = r0     // Catch: java.lang.Exception -> L5e
            java.lang.Object r0 = X.C02TI.LIZJ(r5, r4, r1)     // Catch: java.lang.Exception -> L5e
            android.content.res.Resources r0 = (android.content.res.Resources) r0     // Catch: java.lang.Exception -> L5e
            X.C458290HrM.LIZ = r0     // Catch: java.lang.Exception -> L5e
        L5b:
            android.content.res.Resources r0 = X.C458290HrM.LIZ
            return r0
        L5e:
            r4 = move-exception
            java.lang.String r3 = "c.b.fr.plu.co.res28.MiraResourcesWrapper$TintResourcesCompat"
            java.lang.String r2 = "getBackupResources"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "TintResourcesCompat#Construct TintResources failed."
            r1.<init>(r0, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C458290HrM.LIZ(android.content.res.Resources):android.content.res.Resources");
    }

    public static Drawable LIZIZ(Resources resources, int i) {
        try {
            return LIZ(resources).getDrawable(i);
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.plu.co.res28.MiraResourcesWrapper$TintResourcesCompat", "gdra1", "java/lang/RuntimeException", ProfileManager.VERSION);
            if ((e.toString().contains("android.content.res.Resources") || e.toString().contains("Error inflating class") || e.toString().contains("java.lang.ArrayIndexOutOfBoundsException")) && !e.toString().contains("OutOfMemoryError")) {
                String strRelease = "BackupTintResources#Assets: ";
                if (LIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("BackupTintResources#Assets: ");
                    sb.append(C458540Hrl.LIZIZ(LIZ.getAssets()));
                    strRelease = StringBuilderCache.release(sb);
                }
                if (e instanceof Resources.NotFoundException) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(e.getMessage());
                    throw new Resources.NotFoundException(StringBuilderCache.release(sb2));
                }
                throw new RuntimeException(strRelease, e);
            }
            throw e;
        }
    }
}
