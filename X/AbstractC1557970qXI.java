package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qXI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1557970qXI implements InterfaceC1558140qXZ {
    public Context LIZ;
    public C1558000qXL LIZIZ;

    public void LIZLLL(boolean z, C1558000qXL params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public final Context LIZIZ() {
        Context context = this.LIZ;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final C1558000qXL LIZJ() {
        C1558000qXL c1558000qXL = this.LIZIZ;
        if (c1558000qXL != null) {
            return c1558000qXL;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    public static boolean LJ(Context context, Intent intent) {
        if (context == null) {
            return false;
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.ba.ru.ro.ha.AbsAdRouterHandler", "stacsaf1", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
