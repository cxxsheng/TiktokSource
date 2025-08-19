package X;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.plugin.core.res.MiraResourcesWrapper;
import com.bytedance.mira.core.res.AssetManagerProcessor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Field;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458430Hra {
    public static final C458430Hra LIZ = new C458430Hra();
    public static final TransmitHandler LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchMiraResourceManager_<clinit>_mMainHandler");
        LIZIZ = transmitHandler;
        new AssetManagerProcessor();
        new LinkedHashSet();
    }

    public final synchronized void LIZIZ(Activity activity) {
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
                    }
                } else {
                    C02TL.LJ(activity, "mTheme", null);
                }
                C02TL.LJ(activity, "mThemeResource", 0);
                activity.setTheme(iIntValue);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.sea19", "uactheimp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LIZ(AppCompatActivity appCompatActivity, MiraResourcesWrapper miraResourcesWrapper) throws NoSuchFieldException, SecurityException, IllegalArgumentException {
        Class<?> superclass = appCompatActivity.getClass();
        do {
            if (superclass != null) {
                try {
                    Field declaredField = superclass.getDeclaredField("mResources");
                    if (declaredField != null) {
                        C02TL.LJFF(declaredField, appCompatActivity, miraResourcesWrapper);
                    }
                } catch (IllegalAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.sea19", "ref1repacres8", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                } catch (NoSuchFieldException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.hos2.sea19", "ref1repacres8", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                }
            }
            Intrinsics.checkNotNull(superclass);
            superclass = superclass.getSuperclass();
        } while (!Intrinsics.areEqual(superclass, Object.class));
    }
}
