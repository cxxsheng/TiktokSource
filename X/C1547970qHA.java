package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qHA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1547970qHA extends KryptonService {
    @Override // com.lynx.canvas.KryptonService
    public final void onBootstrap(KryptonApp kryptonApp) throws IllegalAccessException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(kryptonApp, "kryptonApp");
        super.onBootstrap(kryptonApp);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhysicsKryptonRuntimeServiceImpl onBootstrap run");
        sb.append(kryptonApp.getJsEnv());
        hybridLogger.i("XMotion", StringBuilderCache.release(sb), null, null);
        Long lValueOf = Long.valueOf(kryptonApp.getJsEnv());
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            hybridLogger.i("XMotion", "callBindMotion call", null, null);
            try {
                if (C1547980qHB.LIZ == null) {
                    Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.interaction.game.ext.motion.MotionSdk");
                    Intrinsics.checkNotNullExpressionValue(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "forName(MOTION_PACKAGE)");
                    C1547980qHB.LIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                }
                Class<?> cls = C1547980qHB.LIZ;
                Class<?> cls2 = null;
                if (cls == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("motionClass");
                    cls = null;
                }
                Object obj = cls.getDeclaredField("INSTANCE").get(null);
                Class<?> cls3 = C1547980qHB.LIZ;
                if (cls3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("motionClass");
                } else {
                    cls2 = cls3;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls2.getDeclaredMethod("nativeBindMotion", Long.TYPE), obj, new Object[]{Long.valueOf(jLongValue)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.uti.gol5", "calbimot", "java/lang/Exception", ProfileManager.VERSION);
                HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("motion bind error:");
                sb2.append(e.getMessage());
                hybridLogger2.e("XMotion", StringBuilderCache.release(sb2), null, null);
            }
        }
    }
}
