package com.bytedance.android.ec.core.utils;

import android.graphics.Color;
import android.os.Build;
import android.os.Handler;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class UIUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(162));

    public static Handler LIZIZ() {
        return (Handler) LIZ.getValue();
    }

    public static boolean LIZJ() {
        return Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
    }

    public static void LIZLLL(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (LIZJ()) {
            action.run();
        } else {
            LIZIZ().post(action);
        }
    }

    public static void LJFF(Window window, String str) {
        if (window == null) {
            return;
        }
        try {
            ECColorUtils.INSTANCE.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ(str);
            if (numLIZIZ != null) {
                int iIntValue = numLIZIZ.intValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, iIntValue);
                LIZ(window, iIntValue);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.UIUtils", "setNavigationBarColor", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZ(Window window, int i) {
        Intrinsics.checkNotNullParameter(window, "window");
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        if ((((Color.red(i) * 0.299d) + (Color.green(i) * 0.587d)) + (Color.blue(i) * 0.114d)) / 255 > 0.5d) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) | 16);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) & (-17));
        }
    }

    public static void LJ(ViewGroup viewGroup, boolean z, Function1 function1) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        int i = 12;
        while (true) {
            int i2 = i - 1;
            if (i > 0) {
                viewGroup.setClipChildren(z);
                ViewParent parent = viewGroup.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    if (function1 != null && ((Boolean) function1.invoke(viewGroup)).booleanValue()) {
                        viewGroup.setClipChildren(z);
                        return;
                    }
                    i = i2;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
