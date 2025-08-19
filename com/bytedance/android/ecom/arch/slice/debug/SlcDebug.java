package com.bytedance.android.ecom.arch.slice.debug;

import android.content.Context;
import android.os.Looper;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SlcDebug {
    public static final SlcDebug INSTANCE = new SlcDebug();
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZJ) {
            return LIZLLL;
        }
        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
        if (config != null) {
            LIZJ = true;
            boolean zIsLocalTest = config.isLocalTest();
            LIZLLL = zIsLocalTest;
            return zIsLocalTest;
        }
        return false;
    }

    @JvmStatic
    public static final void assertMainThread() {
        if (isDebug() && (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()))) {
            throw new IllegalStateException("必须执行在主线程");
        }
    }

    @JvmStatic
    public static final boolean isDebug() {
        if (LIZ) {
            return LIZIZ;
        }
        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
        if (config != null) {
            LIZ = true;
            boolean zIsDebug = config.isDebug();
            LIZIZ = zIsDebug;
            return zIsDebug;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZJ(Context context, String str) {
        if (isDebug() && str != null && str.length() != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str, 0));
        }
    }

    @JvmStatic
    public static final void ensureNotReachHere(Throwable th, String str) {
        ISliceRenderConfig config;
        if ((str != null || th != null) && (config = SliceRender.INSTANCE.getConfig()) != null) {
            if (str == null) {
                str = "";
            }
            config.ensureNotReachHere(th, str);
        }
    }

    @JvmStatic
    public static final void assertNotPossible(Throwable th, Function0<String> function0) {
        ISliceRenderConfig config;
        String strInvoke;
        String strInvoke2;
        if (isDebug()) {
            if (function0 != null) {
                strInvoke2 = function0.invoke();
            } else {
                strInvoke2 = null;
            }
            throw new IllegalStateException(strInvoke2, th);
        }
        if ((function0 != null || th != null) && (config = SliceRender.INSTANCE.getConfig()) != null) {
            if (function0 == null || (strInvoke = function0.invoke()) == null) {
                strInvoke = "";
            }
            config.ensureNotReachHere(th, strInvoke);
        }
    }

    @JvmStatic
    public static final void LIZ(boolean z, Throwable th, Function0<String> function0) {
        ISliceRenderConfig config;
        String strInvoke;
        String strInvoke2;
        if (!z) {
            if (isDebug()) {
                if (function0 != null) {
                    strInvoke2 = function0.invoke();
                } else {
                    strInvoke2 = null;
                }
                throw new IllegalStateException(strInvoke2, th);
            }
            if ((function0 != null || th != null) && (config = SliceRender.INSTANCE.getConfig()) != null) {
                if (function0 == null || (strInvoke = function0.invoke()) == null) {
                    strInvoke = "";
                }
                config.ensureNotReachHere(th, strInvoke);
            }
        }
    }
}
