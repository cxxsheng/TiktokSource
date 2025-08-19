package X;

import Y.AObjectS337S0100000_50;
import Y.AObjectS736S0100000_11;
import android.app.Application;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpPluginConfig;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginFreeSettings;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils.m;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* renamed from: X.1Flk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320571Flk extends C2320581Fll {
    public Boolean a;
    public final ConcurrentHashMap<String, Boolean> b = new ConcurrentHashMap<>();

    @Override // com.bytedance.bdp.bdpbase.core.BdpPluginService
    public final Application getHostApplication() {
        return (Application) AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpPluginService
    public final String getMiniAppPluginName() {
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizType = BizType.COMMON;
        miniAppPluginSelector.getClass();
        return MiniAppPluginSelector.LIZ(bizType).LIZJ();
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpPluginService
    public final Boolean isMiniAppPluginFreeLaunch() {
        return Boolean.valueOf(((Boolean) MiniAppPluginFreeSettings.LIZ.getValue()).booleanValue());
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpPluginAdapterService
    public final boolean isPluginInstalled(String str) {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled(str);
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpPluginAdapterService
    public final boolean isPluginReady(String str) {
        Hive.INSTANCE.getClass();
        return Hive.LIZJ(str);
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpPluginService
    public final void install(final BdpPluginConfig bdpPluginConfig) {
        bdpPluginConfig.getContext();
        m.LIZ(bdpPluginConfig.getPackageName(), bdpPluginConfig.isShowDialog(), new PluginInstallCallback() { // from class: X.0IrK
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
            public final void onSuccess(String str, boolean z) {
                if (bdpPluginConfig.getListener() != null) {
                    bdpPluginConfig.getListener().onSuccess(str, z);
                }
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
            public final void onCancel(String str, boolean z, int i) {
                if (bdpPluginConfig.getListener() != null) {
                    bdpPluginConfig.getListener().onFailed(str, z, i);
                }
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
            public final void onFailed(String str, boolean z, int i) {
                if (bdpPluginConfig.getListener() != null) {
                    bdpPluginConfig.getListener().onFailed(str, z, i);
                }
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.PluginInstallCallback
            public final void onFailedWithMessage(String str, boolean z, int i, Throwable th) {
                if (bdpPluginConfig.getListener() != null) {
                    bdpPluginConfig.getListener().onFailedWithMessage(str, z, i, th);
                }
            }
        });
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpPluginService
    public final Class loadClass(String str, String str2) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str2);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.plu.bdp38", "locla", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpPluginAdapterService
    public final Class loadPluginClass(String str, String str2) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str2);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.plu.bdp38", "loplucla", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpPluginService
    public final void ensurePluginReady(Runnable runnable, final Runnable runnable2) {
        if (isPluginReady(getMiniAppPluginName())) {
            runnable.run();
            return;
        }
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizType = BizType.MINI_APP;
        miniAppPluginSelector.getClass();
        MiniAppPluginSelector.LIZ(bizType).LIZLLL(true, new AObjectS337S0100000_50(runnable, 4), new AObjectS736S0100000_11(runnable2, 3), new Function3() { // from class: X.0IVZ
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Runnable runnable3 = runnable2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Miniapp plugin env load failed: ");
                sb.append(obj2);
                BdpLogger.w("BdpCustomPluginServiceImpl", StringBuilderCache.release(sb));
                runnable3.run();
                return null;
            }
        });
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpPluginService
    public final void ensureSonicPlugin(SchemaInfo schemaInfo, String str) {
        boolean zBooleanValue;
        if (schemaInfo == null) {
            BdpLogger.i("BdpCustomPluginServiceImpl", "preloadPlugin schemaInfo is null");
            return;
        }
        if (schemaInfo.getTechType() != 16) {
            BdpLogger.i("BdpCustomPluginServiceImpl", "preloadPlugin only support techType 16 yet");
            return;
        }
        Boolean bool = this.a;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_sonic_config");
            if (settingJson == null) {
                zBooleanValue = false;
            } else {
                zBooleanValue = !settingJson.optBoolean("preloadPlugin", true);
            }
            this.a = Boolean.valueOf(zBooleanValue);
        }
        if (zBooleanValue) {
            BdpLogger.i("BdpCustomPluginServiceImpl", "preloadPlugin switch has been closed");
            return;
        }
        if (!isPluginInstalled(str)) {
            BdpLogger.i("BdpCustomPluginServiceImpl", "preloadPlugin must make sure plugin is ready name:", str);
            return;
        }
        Boolean bool2 = this.b.get(str);
        if (bool2 != null && bool2.booleanValue()) {
            BdpLogger.i("BdpCustomPluginServiceImpl", "preloadPlugin plugin has been preload name:", str);
            return;
        }
        BdpLogger.i("BdpCustomPluginServiceImpl", "start preloadPlugin plugin name:", str);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            OldPluginService.createIPluginServicebyMonsterPlugin(false).preload(str);
            BdpManager.getInst().addPluginBdpRuntimeProvider(str);
            this.b.put(str, Boolean.TRUE);
            BdpLogger.i("BdpCustomPluginServiceImpl", "finish preloadPlugin plugin name:", str, "cost time:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.plu.bdp38", "ensson2plu", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BdpCustomPluginServiceImpl", "preload plugin error:", e);
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpPluginAdapterService
    public final boolean isPluginInstalled(String str, String str2, String str3) {
        return isPluginInstalled(str);
    }
}
