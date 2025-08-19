package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ogG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486650ogG {
    public static volatile boolean LIZ;

    public static void LIZIZ() {
        if (LIZ) {
            return;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.live.revenue.RevenueInitializer");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("ensureInitialized", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("INSTANCE").get(null), new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.co.uti.RevenueServiceProvider", "ensini2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = true;
    }

    public static InterfaceC1610706Cg LIZJ(Class serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        LIZIZ();
        ScopeManager scopeManager = ScopeManager.LIZ;
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        scopeManager.getClass();
        InterfaceC1610706Cg interfaceC1610706Cg = (InterfaceC1610706Cg) ScopeManager.LJFF(companion, serviceCls);
        if (interfaceC1610706Cg != null) {
            return interfaceC1610706Cg;
        }
        C1486660ogH.LIZ(serviceCls);
        throw null;
    }

    public static InterfaceC1610706Cg LIZLLL(Class serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        LIZIZ();
        ScopeManager scopeManager = ScopeManager.LIZ;
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        scopeManager.getClass();
        return (InterfaceC1610706Cg) ScopeManager.LJFF(companion, serviceCls);
    }

    public static InterfaceC1458510nws LIZ(InterfaceC1936107bQ interfaceC1936107bQ, Class serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        LIZIZ();
        if (interfaceC1936107bQ != null) {
            return interfaceC1936107bQ.getService(serviceCls);
        }
        return null;
    }
}
