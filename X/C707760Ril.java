package X;

import android.app.Activity;
import android.app.ActivityOptions;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Ril, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707760Ril {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                activity.setTranslucent(false);
                return;
            }
            Method declaredMethod = Activity.class.getDeclaredMethod("convertFromTranslucent", new Class[0]);
            declaredMethod.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, activity, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv4.se.c.b.a.l.ba.ut.act21", "con1acftra10", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(Activity activity) {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Build.VERSION.SDK_INT >= 30) {
            activity.setTranslucent(true);
        } else {
            try {
                Method declaredMethod = Activity.class.getDeclaredMethod("getActivityOptions", new Class[0]);
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                }
                if (declaredMethod == null) {
                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
                } else {
                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, activity, new Object[0]);
                }
                Class<?>[] declaredClasses = Activity.class.getDeclaredClasses();
                Intrinsics.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
                Class<?> cls = null;
                for (Class<?> cls2 : declaredClasses) {
                    String simpleName = cls2.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) simpleName, (CharSequence) "TranslucentConversionListener", false, 2, (Object) null)) {
                        cls = cls2;
                    }
                }
                Method declaredMethod2 = Activity.class.getDeclaredMethod("convertToTranslucent", cls, ActivityOptions.class);
                if (declaredMethod2 != null) {
                    declaredMethod2.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, activity, new Object[]{null, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke});
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.liv4.se.c.b.a.l.ba.ut.act21", "con1acttra10afl", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        activity.getWindow().setBackgroundDrawable(new ColorDrawable(0));
    }
}
