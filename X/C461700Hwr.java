package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("launch_mem_opt_ab")
/* renamed from: X.0Hwr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461700Hwr {
    public static volatile boolean LIZ;
    public static final int LIZIZ;
    public static Method LIZJ;

    public static void LIZ(Object obj, Method method, Object[] objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (HeliosOptimize.shouldSkip(110000, method)) {
            method.invoke(obj, objArr);
            return;
        }
        Object[] objArr2 = {obj, objArr};
        if (HeliosOptimize.shouldSkip(110000, method, objArr2)) {
            method.invoke(obj, objArr);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(true, "(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;");
        extraInfo.setHashTokenValue(-835512231);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(110000, "java/lang/reflect/Method", "invoke", method, objArr2, "java.lang.Object", extraInfo);
        if (!resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(110000, "java/lang/reflect/Method", "invoke", method, objArr2, method.invoke(obj, objArr), extraInfo, true);
        } else {
            heliosApiHook.postInvoke(110000, "java/lang/reflect/Method", "invoke", method, objArr2, resultPreInvoke.getReturnValue(), extraInfo, false);
            resultPreInvoke.getReturnValue();
        }
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if ((LIZIZ & 8) > 0) {
            return true;
        }
        return false;
    }

    static {
        new C461700Hwr();
        int iLIZJ = 0;
        try {
            iLIZJ = C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "launch_mem_opt_ab", "com/ss/android/ugc/aweme/experiment/LaunchMemOptAB", "default");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.lau9", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZIZ = iLIZJ;
    }

    @JvmStatic
    public static final void LIZLLL() {
        Context applicationContext;
        if (!LIZ) {
            synchronized (C461700Hwr.class) {
                if (!LIZ) {
                    Application application = ApplicationHolder.getApplication();
                    if (application != null && (applicationContext = application.getApplicationContext()) != null) {
                        try {
                            LIZIZ(applicationContext);
                        } finally {
                            try {
                                LIZ = true;
                            } catch (Throwable th) {
                            }
                        }
                        LIZ = true;
                    }
                }
            }
        }
    }

    @JvmStatic
    public static final void LJ(Object instance) {
        Method method;
        Intrinsics.checkNotNullParameter(instance, "instance");
        Method method2 = LIZJ;
        if (method2 != null) {
            try {
                if (!method2.isAccessible() && (method = LIZJ) != null) {
                    method.setAccessible(true);
                }
                Method method3 = LIZJ;
                if (method3 != null) {
                    LIZ(instance, method3, new Object[]{C02EM.LJ.LIZLLL()});
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.lau9", "optSaveForPlugins", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0123  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(android.content.Context r14) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.SecurityException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C461700Hwr.LIZIZ(android.content.Context):void");
    }
}
