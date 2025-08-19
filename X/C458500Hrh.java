package X;

import android.app.Activity;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.core.res.AssetManagerProcessor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hrh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458500Hrh {
    public static final C458500Hrh LIZ = new C458500Hrh();
    public static final TransmitHandler LIZIZ;
    public static final AssetManagerProcessor LIZJ;
    public static final Set<WeakReference<Activity>> LIZLLL;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AICreationMiraResourceManager_<clinit>_mMainHandler");
        LIZIZ = transmitHandler;
        LIZJ = new AssetManagerProcessor();
        LIZLLL = new LinkedHashSet();
    }

    public final void LIZJ(final Activity activity) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZLLL(activity);
        } else {
            LIZIZ.post(new AbstractRunnableC458520Hrj<Activity>(activity) { // from class: X.0Hrk
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC458520Hrj
                public final void LIZ(Activity activity2) {
                    C458500Hrh.LIZ.LIZLLL(activity2);
                }
            });
        }
    }

    public final synchronized void LIZLLL(Activity activity) {
        int iIntValue;
        if (activity == null) {
            return;
        }
        synchronized (activity) {
            try {
                Object objLIZIZ = C02TL.LIZIZ(activity.getBaseContext(), "mThemeResource");
                Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue2 = ((Integer) objLIZIZ).intValue();
                C02TL.LJ(activity.getBaseContext(), "mTheme", null);
                C02TL.LJ(activity.getBaseContext(), "mThemeResource", 0);
                activity.getBaseContext().setTheme(iIntValue2);
                Object objLIZIZ2 = C02TL.LIZIZ(activity, "mThemeId");
                if (objLIZIZ2 != null) {
                    iIntValue = ((Integer) objLIZIZ2).intValue();
                } else {
                    Object objLIZIZ3 = C02TL.LIZIZ(activity, "mThemeResource");
                    Intrinsics.checkNotNull(objLIZIZ3, "null cannot be cast to non-null type kotlin.Int");
                    iIntValue = ((Integer) objLIZIZ3).intValue();
                }
                if (C457930Hqm.LIZJ()) {
                    Field fieldLIZIZ = C02TM.LIZIZ(activity.getClass(), "mTheme");
                    if (fieldLIZIZ != null) {
                        C02TL.LJFF(fieldLIZIZ, activity, null);
                    } else {
                        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                        String str = String.format("getField %s#mTheme failed !!!", Arrays.copyOf(new Object[]{activity.getClass()}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        C1G59.LJIJI(c1339120kqJ, "AICreationMiraResourceManager", str);
                    }
                } else {
                    C02TL.LJ(activity, "mTheme", null);
                }
                C02TL.LJ(activity, "mThemeResource", 0);
                activity.setTheme(iIntValue);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.aic3", "uactheimp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UpdateActivityTheme failed.\n");
                sb.append(e.getStackTrace());
                C1G59.LJII(c1339120kqJ2, "AICreationMiraResourceManager", StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(androidx.appcompat.app.AppCompatActivity r7, com.bytedance.frameworks.plugin.core.res.MiraResourcesWrapper r8) throws java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            java.lang.Class r4 = r7.getClass()
        L4:
            java.lang.String r6 = "1"
            java.lang.String r5 = "ref1repacres8"
            java.lang.String r2 = "c.s.a.u.aw.ser1.aic.aic3"
            r3 = 0
            if (r4 == 0) goto L21
            java.lang.String r0 = "mResources"
            java.lang.reflect.Field r0 = r4.getDeclaredField(r0)     // Catch: java.lang.NoSuchFieldException -> L1a java.lang.IllegalAccessException -> L23
            if (r0 == 0) goto L33
            X.C02TL.LJFF(r0, r7, r8)     // Catch: java.lang.NoSuchFieldException -> L1a java.lang.IllegalAccessException -> L23
            goto L33
        L1a:
            r1 = move-exception
            java.lang.String r0 = "java/lang/NoSuchFieldException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r5, r0, r6)
            goto L33
        L21:
            r4 = r3
            goto L39
        L23:
            r1 = move-exception
            java.lang.String r0 = "java/lang/IllegalAccessException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r5, r0, r6)
            X.0kqJ r2 = X.C1339120kqJ.LIZIZ
            java.lang.String r1 = "AICreationMiraResourceManager"
            java.lang.String r0 = "reflectReplaceActivityResources failed"
            X.C1G59.LJIJI(r2, r1, r0)
        L33:
            if (r4 == 0) goto L21
            java.lang.Class r4 = r4.getSuperclass()
        L39:
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C458500Hrh.LIZ(androidx.appcompat.app.AppCompatActivity, com.bytedance.frameworks.plugin.core.res.MiraResourcesWrapper):void");
    }

    public static void LIZIZ(Resources resources, AssetManager assetManager) throws IllegalAccessException, IllegalArgumentException {
        try {
            C02TL.LIZ(Resources.class, "mAssets").set(resources, assetManager);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.aic3", "ref1repimp", "java/lang/Exception", ProfileManager.VERSION);
            try {
                Object obj = C02TL.LIZ(Resources.class, "mResourcesImpl").get(resources);
                C02TL.LIZ(obj.getClass(), "mAssets").set(obj, assetManager);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser1.aic.aic3", "ref1repimp", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJII(C1339120kqJ.LIZIZ, "AICreationMiraResourceManager", "reflectReplaceImpl\n" + e2.getStackTrace());
            }
        }
    }
}
