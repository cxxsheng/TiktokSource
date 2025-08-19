package X;

import android.app.Activity;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.plugin.core.res.MiraResourcesWrapper;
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

/* renamed from: X.0Hrd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458460Hrd {
    public static final C458460Hrd LIZ = new C458460Hrd();
    public static final TransmitHandler LIZIZ;
    public static final AssetManagerProcessor LIZJ;
    public static final Set<WeakReference<Activity>> LIZLLL;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchMiraResourceManager_<clinit>_mMainHandler");
        LIZIZ = transmitHandler;
        LIZJ = new AssetManagerProcessor();
        LIZLLL = new LinkedHashSet();
    }

    public final void LIZJ(final Activity activity) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZLLL(activity);
        } else {
            LIZIZ.post(new AbstractRunnableC458470Hre<Activity>(activity) { // from class: X.0Hrf
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC458470Hre
                public final void LIZ(Activity activity2) {
                    C458460Hrd.LIZ.LIZLLL(activity2);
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
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("SearchMiraResourceManager");
                        String str = String.format("getField %s#mTheme failed !!!", Arrays.copyOf(new Object[]{activity.getClass()}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        sb.append(str);
                        C1181120gjT.LJFF("mira/activity", StringBuilderCache.release(sb));
                    }
                } else {
                    C02TL.LJ(activity, "mTheme", null);
                }
                C02TL.LJ(activity, "mThemeResource", 0);
                activity.setTheme(iIntValue);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.h.sea19", "uactheimp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                C1181120gjT.LIZJ("SearchMiraResourceManager", "UpdateActivityTheme failed.", e);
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.h.sea19", "ref1repacres8", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    C1181120gjT.LJFF("mira/activity", "SearchMiraResourceManager reflectReplaceActivityResources failed");
                } catch (NoSuchFieldException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.h.sea19", "ref1repacres8", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                }
            }
            Intrinsics.checkNotNull(superclass);
            superclass = superclass.getSuperclass();
        } while (!Intrinsics.areEqual(superclass, Object.class));
    }

    public static void LIZIZ(Resources resources, AssetManager assetManager) throws IllegalAccessException, IllegalArgumentException {
        try {
            C02TL.LIZ(Resources.class, "mAssets").set(resources, assetManager);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.h.sea19", "ref1repimp", "java/lang/Exception", ProfileManager.VERSION);
            try {
                Object obj = C02TL.LIZ(Resources.class, "mResourcesImpl").get(resources);
                C02TL.LIZ(obj.getClass(), "mAssets").set(obj, assetManager);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.h.sea19", "ref1repimp", "java/lang/Exception", ProfileManager.VERSION);
                C1181120gjT.LIZJ("mira/load", "SearchMiraResourceManager reflectReplaceImpl", e2);
            }
        }
    }
}
