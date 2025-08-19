package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pl8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C658270Pl8 {
    static {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.live.revenue.RevenueInitializer");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("ensureInitialized", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("INSTANCE").get(null), new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.l.km.co.uti.KmpHostServiceProvider", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final <T extends C0P7M> T LIZ(Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        ScopeManager scopeManager = ScopeManager.LIZ;
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        scopeManager.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, serviceCls);
        Intrinsics.checkNotNull(objLJFF);
        return (T) objLJFF;
    }
}
