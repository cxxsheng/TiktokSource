package com.bytedance.android.live.livepullstream;

import O.O;
import X.C04NF;
import X.C04T5;
import X.C0ZP4;
import X.C442650HHg;
import X.C907620ZcL;
import X.C936400aMl;
import X.InterfaceC1525505rO;
import X.InterfaceC2270621DnN;
import X.InterfaceC910710ZhK;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.android.livesdk.config.LIVE_ADAPTIVE_GRADING_CONFIG;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.e;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class PullStreamService implements IPullStreamService {
    @Override // com.bytedance.android.live.livepullstream.api.IPullStreamService
    public C04NF getLivePlayerOptimizer() {
        return C04T5.LIZ;
    }

    @Override // com.bytedance.android.live.livepullstream.api.IPullStreamService
    public InterfaceC910710ZhK getStreamStrategyOptimizer() {
        return C936400aMl.LIZ;
    }

    public PullStreamService() {
        ServiceManager.registerService(IPullStreamService.class, this);
        if (LiveFlavorUtils.isDouyin && !LiveFlavorUtils.isDylite && LiveInitSettingKeys.get_LIVE_ENABLE_PULL_STREAM_SO_PLUGIN()) {
            ALogger.d("pull-stream-plugin-load", "setupLibraryLoader for douyin!");
            e.LIZIZ = new e.a() { // from class: X.0aMq
                @Override // com.ss.videoarch.liveplayer.e.a
                public final boolean LIZ(String str) {
                    try {
                        if (this.LIZ.loadLibrary(str) != 0) {
                            return false;
                        }
                        return true;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.liv42.LibraryLoaderHelper$1", "loadPlayerLibrary", "java/lang/Throwable", ProfileManager.VERSION);
                        ALogger.d("pull-stream-plugin-load", O.C("load ", str, " so failed!"));
                        return false;
                    }
                }
            };
        } else {
            if (!LiveFlavorUtils.isDylite || !LiveInitSettingKeys.get_LIVE_LITE_ENABLE_PLUGIN_ENV_LOAD()) {
                return;
            }
            ALogger.d("pull-stream-plugin-load", "setupLibraryLoader for dylite!");
            e.LIZIZ = new e.a() { // from class: X.0aMt
                @Override // com.ss.videoarch.liveplayer.e.a
                public final boolean LIZ(String str) {
                    return false;
                }
            };
        }
    }

    @Override // com.bytedance.android.live.livepullstream.api.IPullStreamService
    public void tryInstallBMFPlugin() {
        if (!LiveInitSettingKeys.get_LIVE_ENABLE_BMF_PLUGIN() && !LIVE_ADAPTIVE_GRADING_CONFIG.INSTANCE.getValue().LIZ()) {
            ALogger.d("pull-stream-plugin-load", "live_enable_bmf_plugin: false ! tryInstallPullStreamPlugin failed");
            return;
        }
        PluginType pluginType = PluginType.LiveBMFSo;
        if (pluginType.isInstalled()) {
            return;
        }
        ALogger.d("pull-stream-plugin-load", "start install bmf so !");
        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        if (iHostPlugin == null) {
            ALogger.d("pull-stream-plugin-load", "null IHostPlugin");
            return;
        }
        Application applicationLIZ = C442650HHg.LIZ();
        if (applicationLIZ == null) {
            ALogger.d("pull-stream-plugin-load", "null context");
        } else {
            iHostPlugin.check(applicationLIZ, pluginType, "", new InterfaceC2270621DnN() { // from class: X.0aMs
                @Override // X.InterfaceC2270621DnN
                public final void onCancel(String str) throws JSONException {
                    this.LIZ.monitorSoLoad(str, "plugin_install_failed", false);
                    ALogger.d("pull-stream-plugin-load", "bmf so plugin install failed!");
                }

                @Override // X.InterfaceC2270621DnN
                public final void onSuccess(String str) throws JSONException {
                    this.LIZ.monitorSoLoad(str, "plugin_install_success", true);
                    ALogger.d("pull-stream-plugin-load", "bmf so plugin install success!");
                }
            }, false);
        }
    }

    @Override // com.bytedance.android.live.livepullstream.api.IPullStreamService
    public void tryInstallPullStreamPlugin() {
        if (!LiveInitSettingKeys.get_LIVE_ENABLE_PULL_STREAM_SO_PLUGIN()) {
            ALogger.d("pull-stream-plugin-load", "live_enable_pull_stream_so_plugin: false ! tryInstallPullStreamPlugin failed");
            return;
        }
        PluginType pluginType = PluginType.PullSo;
        if (pluginType.isInstalled()) {
            return;
        }
        ALogger.d("pull-stream-plugin-load", "start install pull stream so !");
        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        if (iHostPlugin == null) {
            ALogger.d("pull-stream-plugin-load", "null IHostPlugin");
            return;
        }
        Application applicationLIZ = C442650HHg.LIZ();
        if (applicationLIZ == null) {
            ALogger.d("pull-stream-plugin-load", "null context");
        } else {
            iHostPlugin.check(applicationLIZ, pluginType, "", new InterfaceC2270621DnN() { // from class: X.0aMr
                @Override // X.InterfaceC2270621DnN
                public final void onCancel(String str) throws JSONException {
                    this.LIZ.monitorSoLoad(str, "plugin_install_failed", false);
                    ALogger.d("pull-stream-plugin-load", "pull stream so plugin install failed!");
                }

                @Override // X.InterfaceC2270621DnN
                public final void onSuccess(String str) throws JSONException {
                    this.LIZ.monitorSoLoad(str, "plugin_install_success", true);
                    ALogger.d("pull-stream-plugin-load", "pull stream so plugin install success!");
                }
            }, false);
        }
    }

    @Override // com.bytedance.android.live.livepullstream.api.IPullStreamService, X.InterfaceC908260ZdN
    public int loadLibrary(String str) {
        return loadLibrary(0, str, null);
    }

    @Override // com.bytedance.android.live.livepullstream.api.IPullStreamService
    public InterfaceC1525505rO getLiveStatusErrorView(Context context, C0ZP4 c0zp4) {
        return new C907620ZcL(context, c0zp4);
    }

    @Override // com.bytedance.android.live.livepullstream.api.IPullStreamService, X.InterfaceC910700ZhJ
    public boolean prePullStream(long j, Bundle bundle) {
        return C04T5.LIZ.LIZJ(j, bundle);
    }

    @Override // com.bytedance.android.live.livepullstream.api.IPullStreamService
    public ILivePlayerClient getLivePlayerClient(long j, Bundle bundle) {
        C04T5 c04t5 = C04T5.LIZ;
        return LivePlatformPlayerManager.curRoomPlayer(j, C04T5.LIZLLL(bundle)).player();
    }

    public boolean loadPluginLibrary(String str, String str2) throws JSONException {
        ALogger.d("pull-stream-plugin-load", "loadPluginLibrary!");
        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        if (iHostPlugin == null) {
            monitorSoLoad(str, "null_host_plugin", false);
            ALogger.d("pull-stream-plugin-load", "null IHostPlugin");
            return false;
        }
        Application applicationLIZ = C442650HHg.LIZ();
        if (applicationLIZ == null) {
            monitorSoLoad(str, "null_context", false);
            ALogger.d("pull-stream-plugin-load", "null context");
            return false;
        }
        try {
            if (iHostPlugin.loadLibrary(4, applicationLIZ, str2, str, null)) {
                monitorSoLoad(str, "load_success", true);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load ");
                sb.append(str);
                sb.append(" so success!");
                ALogger.d("pull-stream-plugin-load", StringBuilderCache.release(sb));
                return true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("load ");
            sb2.append(str);
            sb2.append(" so failed!");
            ALogger.d("pull-stream-plugin-load", StringBuilderCache.release(sb2));
            monitorSoLoad(str, "load_failed", false);
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.liv42.pul2", "loplulib", "java/lang/Throwable", ProfileManager.VERSION);
            monitorSoLoad(str, "load_exception", false);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("load ");
            sb3.append(str);
            sb3.append(" so failed! ");
            sb3.append(th.getMessage());
            ALogger.d("pull-stream-plugin-load", StringBuilderCache.release(sb3));
            return false;
        }
    }

    @Override // com.bytedance.android.live.livepullstream.api.IPullStreamService, X.InterfaceC910700ZhJ
    public boolean preCreateSurface(Context context, long j, Bundle bundle) {
        return C04T5.LIZ.LIZIZ(context, j, bundle);
    }

    public void monitorSoLoad(String str, String str2, boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("result", z);
            jSONObject2.put("desc", str2);
            LiveTracingMonitor.LIZLLL("ttlive_pull_stream_so_load", LiveTracingMonitor.EventModule.PULL_STREAM, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, jSONObject, jSONObject2, null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv42.pul2", "mosolo", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report so load log failed ");
            sb.append(e.getMessage());
            ALogger.d("pull-stream-plugin-load", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.live.livepullstream.api.IPullStreamService
    public int loadLibrary(int i, String str, ClassLoader classLoader) throws JSONException {
        if (!LiveInitSettingKeys.get_LIVE_ENABLE_PULL_STREAM_SO_PLUGIN()) {
            ALogger.i("pull-stream-plugin-load", "live_enable_pull_stream_so_plugin: false ! load $soName failed");
            return -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadLibrary ");
        sb.append(str);
        sb.append(" so");
        ALogger.i("pull-stream-plugin-load", StringBuilderCache.release(sb));
        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        if (iHostPlugin == null) {
            monitorSoLoad(str, "null_host_plugin", false);
            ALogger.i("pull-stream-plugin-load", "null IHostPlugin");
            return -1;
        }
        Application applicationLIZ = C442650HHg.LIZ();
        if (applicationLIZ == null) {
            monitorSoLoad(str, "null_context", false);
            ALogger.i("pull-stream-plugin-load", "null context");
            return -1;
        }
        PluginType pluginType = PluginType.PullSo;
        if (pluginType.isInstalled()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start load ");
            sb2.append(str);
            sb2.append(" so , current is full pkg : ");
            sb2.append(iHostPlugin.isFull());
            ALogger.i("pull-stream-plugin-load", StringBuilderCache.release(sb2));
            try {
                if (iHostPlugin.loadLibrary(i, applicationLIZ, pluginType.getPackageName(), str, classLoader)) {
                    monitorSoLoad(str, "load_success", true);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("load ");
                    sb3.append(str);
                    sb3.append(" so success!");
                    ALogger.i("pull-stream-plugin-load", StringBuilderCache.release(sb3));
                    return 0;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("load ");
                sb4.append(str);
                sb4.append(" so failed!");
                ALogger.i("pull-stream-plugin-load", StringBuilderCache.release(sb4));
                monitorSoLoad(str, "load_failed", false);
                return -1;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.liv42.pul2", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                monitorSoLoad(str, "load_exception", false);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("load ");
                sb5.append(str);
                sb5.append(" so failed! ");
                sb5.append(th.getMessage());
                ALogger.i("pull-stream-plugin-load", StringBuilderCache.release(sb5));
                return -1;
            }
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("load ");
        sb6.append(str);
        sb6.append(" failed! plugin not install");
        ALogger.i("pull-stream-plugin-load", StringBuilderCache.release(sb6));
        return -1;
    }
}
