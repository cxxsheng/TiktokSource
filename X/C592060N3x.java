package X;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592060N3x {
    public static final C592060N3x LIZ = new C592060N3x();
    public static final AtomicInteger LIZIZ = new AtomicInteger(0);
    public static Object LIZJ;
    public static Method LIZLLL;

    public static boolean LIZ(Context context) {
        ConfigurationInfo deviceConfigurationInfo;
        if (context == null) {
            HybridLogger.INSTANCE.e("LynxAnimaXHelper", "isES3Supported fail, message: context is null", null, null);
            return false;
        }
        try {
            Object systemService = context.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            deviceConfigurationInfo = ((ActivityManager) systemService).getDeviceConfigurationInfo();
            Intrinsics.checkNotNullExpressionValue(deviceConfigurationInfo, "am.deviceConfigurationInfo");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.el.lyn22", "ises3sup1", "java/lang/Throwable", ProfileManager.VERSION);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isES3Supported fail, message: ");
            sb.append(th.getMessage());
            hybridLogger.e("LynxAnimaXHelper", StringBuilderCache.release(sb), null, null);
        }
        if (deviceConfigurationInfo.reqGlEsVersion < 196608) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(Context context, LynxViewBuilder builder) {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Intrinsics.checkNotNullParameter(builder, "builder");
        AtomicInteger atomicInteger = LIZIZ;
        if (atomicInteger.get() == 0) {
            synchronized (this) {
                if (atomicInteger.get() != 1 && atomicInteger.get() != 2) {
                    if (!LIZ(context)) {
                        atomicInteger.set(2);
                        HybridLogger.INSTANCE.e("LynxAnimaXHelper", "initAnimaXInstance fail, es version not support", null, null);
                    } else {
                        try {
                            Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.animax.util.LynxAnimaX").getMethod("inst", new Class[0]);
                            Method method2 = null;
                            if (method != null) {
                                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
                            } else {
                                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
                            }
                            LIZJ = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                                method2 = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getMethod("createUI", LynxContext.class);
                            }
                            LIZLLL = method2;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.el.lyn22", "inref9", "java/lang/Exception", ProfileManager.VERSION);
                            HybridLogger hybridLogger = HybridLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("initAnimaXInstance fail, e: ");
                            sb.append(e.getMessage());
                            hybridLogger.e("LynxAnimaXHelper", StringBuilderCache.release(sb), null, null);
                        }
                        if (LIZJ != null && LIZLLL != null) {
                            LIZIZ.set(1);
                            HybridLogger.INSTANCE.i("LynxAnimaXHelper", "initAnimaXInstance success", null, null);
                        } else {
                            LIZIZ.set(2);
                            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("initAnimaXInstance fail, sAnimaXInstance: ");
                            sb2.append(LIZJ);
                            sb2.append(", sCreateUIMethod: ");
                            sb2.append(LIZLLL);
                            hybridLogger2.i("LynxAnimaXHelper", StringBuilderCache.release(sb2), null, null);
                        }
                    }
                }
            }
        }
        if (LIZIZ.get() == 1) {
            try {
                builder.addBehavior(new Behavior() { // from class: X.0N3y
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext context2) {
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2;
                        Method method3;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        LynxUI<?> lynxUI = null;
                        try {
                            Object obj = C592060N3x.LIZJ;
                            if (obj != null && (method3 = obj.getClass().getMethod("init", new Class[0])) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method3, C592060N3x.LIZJ, new Object[0]);
                            }
                            Method method4 = C592060N3x.LIZLLL;
                            if (method4 == null || (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method4, C592060N3x.LIZJ, new Object[]{context2})) == null || !(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 instanceof LynxUI) || (lynxUI = (LynxUI) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2) == null) {
                                HybridLogger.INSTANCE.e("LynxAnimaXHelper", "createAnimaXUI fail. createUI back with null", null, null);
                                return lynxUI;
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ly.el.lyn22", "cani5xui", "java/lang/Exception", ProfileManager.VERSION);
                            HybridLogger hybridLogger3 = HybridLogger.INSTANCE;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("createAnimaXUI fail. e: ");
                            sb3.append(e2.getMessage());
                            hybridLogger3.e("LynxAnimaXHelper", StringBuilderCache.release(sb3), null, null);
                        }
                        return lynxUI;
                    }
                });
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ly.el.lyn22", "malottani5x", "java/lang/Exception", ProfileManager.VERSION);
                HybridLogger hybridLogger3 = HybridLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("mapLottieToAnimaX fail. e: ");
                sb3.append(e2.getMessage());
                hybridLogger3.e("LynxAnimaXHelper", StringBuilderCache.release(sb3), null, null);
                return;
            }
        }
        HybridLogger.INSTANCE.e("LynxAnimaXHelper", "mapLottieToAnimaX fail, init not success", null, null);
    }
}
