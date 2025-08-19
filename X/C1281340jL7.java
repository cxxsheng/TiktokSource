package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.datacenter.plugin.BaseConfigPlugin;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginInstallLoadExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.plugin.common.prepare.PluginInitiator$installPluginAbmockAsync$1;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0jL7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281340jL7 {
    public static final ConcurrentHashSet<String> LIZ = new ConcurrentHashSet<>();

    @JvmStatic
    public static final void LIZ(int i, long j, String packageName) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (LIZ.contains(packageName)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("plugin ");
            sb.append(packageName);
            sb.append(" already initiated");
            PluginLogger.LIZLLL("plugin/init", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(packageName);
        sb2.append(" mira load success, init framework");
        PluginLogger.LIZLLL("plugin/init", StringBuilderCache.release(sb2));
        LIZJ(50000, i, j, packageName, null);
        try {
            ServiceManager.get().onPluginInstall(packageName);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("install service success in plugin: ");
            sb3.append(packageName);
            PluginLogger.LIZLLL("plugin/init", StringBuilderCache.release(sb3));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.com.prepare.plu15", "ins2pluspi3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("install service failed in plugin: ");
            sb4.append(packageName);
            PluginLogger.LIZ("plugin/init", StringBuilderCache.release(sb4), thM1869exceptionOrNullimpl);
            LIZJ(52001, i, j, packageName, thM1869exceptionOrNullimpl);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            IPluginInstallLoadExperiment.LIZ.getClass();
            if ((C781602uh.LIZ().LIZIZ() || LIZIZ(i, j, packageName)) && ServiceManagerExt.isToolsPluginAndInitBeforeLoad(packageName)) {
                if (C781602uh.LIZ().LIZIZ()) {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PluginInitiator$installPluginAbmockAsync$1(packageName, i, j, null), 3, null);
                }
                LIZJ(51000, i, j, packageName, null);
            }
        }
    }

    @JvmStatic
    public static final boolean LIZIZ(int i, long j, String str) {
        Object objCreateFailure;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(".abmock.ConfigPluginImpl");
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb)).newInstance();
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.ies.abmock.datacenter.plugin.BaseConfigPlugin");
            ((ConcurrentHashMap) C02EI.LIZ().LIZ).put((BaseConfigPlugin) objNewInstance, Boolean.FALSE);
            if (C02EJ.LIZIZ()) {
                C02EJ.LIZ().LIZLLL();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("install abmock success in plugin: ");
            sb2.append(str);
            PluginLogger.LIZLLL("plugin/init", StringBuilderCache.release(sb2));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.com.prepare.plu15", "ins2pluabm", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("install abmock failed in plugin: ");
            sb3.append(str);
            PluginLogger.LIZ("plugin/init", StringBuilderCache.release(sb3), thM1869exceptionOrNullimpl);
            LIZJ(52002, i, j, str, thM1869exceptionOrNullimpl);
        }
        return Result.m1873isSuccessimpl(objCreateFailure);
    }

    @JvmStatic
    public static final void LIZJ(int i, int i2, long j, String str, Throwable th) {
        LIZ.add(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        MiraPluginInternalServiceImpl.LJIIL().LJIIIZ(i, str, i2, jCurrentTimeMillis - j, th, jCurrentTimeMillis);
    }
}
