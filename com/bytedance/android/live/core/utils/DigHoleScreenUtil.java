package com.bytedance.android.live.core.utils;

import X.C1503405np;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.screen.DigHoleScreenCheckerManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes26.dex */
public class DigHoleScreenUtil {
    public static boolean LIZ(Context context) {
        String string;
        if (isAllScreenForAndroidP(context) || new DigHoleScreenCheckerManager(context).LIZ) {
            return true;
        }
        try {
            Resources resources = context.getResources();
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "config_mainBuiltInDisplayCutout", "string", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0 && (string = resources.getString(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier)) != null) {
                if (!TextUtils.isEmpty(string)) {
                    return true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.dig4", "iscutou", "java/lang/Exception", ProfileManager.VERSION);
        }
        return false;
    }

    public static boolean isAllScreenForAndroidP(Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!(context instanceof Activity) || Build.VERSION.SDK_INT < 28) {
            return false;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
        try {
            Object objInvoke = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getClass().getMethod("getRootWindowInsets", new Class[0]).invoke(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Object[0]);
            Object objInvoke2 = objInvoke.getClass().getDeclaredMethod("getDisplayCutout", new Class[0]).invoke(objInvoke, new Object[0]);
            List list = (List) objInvoke2.getClass().getMethod("getBoundingRects", new Class[0]).invoke(objInvoke2, new Object[0]);
            if (list == null) {
                return false;
            }
            if (list.size() <= 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.dig4", "isalscrfoanp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean LIZIZ(Context context, boolean z, boolean z2) {
        if (C1503405np.LIZIZ && C1503405np.LIZJ) {
            if (z && !z2) {
                return true;
            }
            return LIZ(context);
        }
        return LIZ(context);
    }
}
