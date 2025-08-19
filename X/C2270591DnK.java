package X;

import O.O;
import android.content.Context;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.foundation.depend.IPluginType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.tools.SafelyLibraryLoader;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.exoplayer_api.IExoPlayer;
import com.ss.android.ugc.aweme.exoplayer_api.IExoPlayerProvider;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.1DnK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270591DnK extends C2270631DnO {
    public static final Set<String> a;

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final String getNativeLibraryDir(String str) {
        return str;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final int getPluginAttributeMinVersion(String str) {
        return -1;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final boolean enableMiraClassLoaderOpt() {
        return LiveHostOuterService.LJ().enableMiraClassLoaderOpt();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final String getHostPackageName() {
        return AppContextManager.INSTANCE.getApplicationContext().getPackageName();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final boolean isFull() {
        return LiveHostOuterService.LJ().isFull();
    }

    static {
        HashSet hashSet = new HashSet();
        a = hashSet;
        hashSet.add("com.ss.android.ugc.aweme.minigamelite");
        hashSet.add("com.ss.bytedance.ies.videoclip.plugin");
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final boolean exoPlayerPluginReady() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.exoplayer.ExoPlayerProvider");
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv28", "exoplaplurea2", "java/lang/Exception", ProfileManager.VERSION);
            ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).i("live_plugin", O.C("exoPlayerPlugin is not ready, exception: ", e.toString()));
            return false;
        }
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final <T> T getOrNull(Class<T> cls) {
        return (T) ServiceManagerExt.getOrNull(cls);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final boolean load(String str) {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin == null) {
            return false;
        }
        return iPluginServiceCreateIPluginServicebyMonsterPlugin.load(str);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final void preload(String str) {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null) {
            iPluginServiceCreateIPluginServicebyMonsterPlugin.preload(str);
        }
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final boolean checkPluginLoaded(String str) {
        if (isFull() && !((HashSet) a).contains(str)) {
            return true;
        }
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin == null) {
            return false;
        }
        return iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded(str);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final boolean checkPluginInstalled(String str) {
        if (isFull() && !((HashSet) a).contains(str)) {
            return true;
        }
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin == null) {
            return false;
        }
        boolean zCheckPluginInstalled = iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled(str);
        if (zCheckPluginInstalled && iPluginServiceCreateIPluginServicebyMonsterPlugin.needUpgradePlugin(str)) {
            C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
            c2219431Bn0.LIZIZ = str;
            iPluginServiceCreateIPluginServicebyMonsterPlugin.install(c2219431Bn0.LIZ());
        }
        return zCheckPluginInstalled;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final C0WAF createExoPlayerWrapper(Context context, C0WAG c0wag) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        IExoPlayerProvider iExoPlayerProvider;
        IExoPlayer.PlayerListener playerListener = new IExoPlayer.PlayerListener() { // from class: X.1DnP
            @Override // com.ss.android.ugc.aweme.exoplayer_api.IExoPlayer.PlayerListener
            public final void onCompletion() {
            }

            @Override // com.ss.android.ugc.aweme.exoplayer_api.IExoPlayer.PlayerListener
            public final void onError(String str) {
            }

            @Override // com.ss.android.ugc.aweme.exoplayer_api.IExoPlayer.PlayerListener
            public final void onFirstFrame() {
            }

            @Override // com.ss.android.ugc.aweme.exoplayer_api.IExoPlayer.PlayerListener
            public final void onPrepared() {
            }
        };
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.exoplayer.ExoPlayerProvider").getConstructor(new Class[0]).newInstance(new Object[0]);
            if ((objNewInstance instanceof IExoPlayerProvider) && (iExoPlayerProvider = (IExoPlayerProvider) objNewInstance) != null) {
                final IExoPlayer iExoPlayerCreateExoPlayer = iExoPlayerProvider.createExoPlayer(context, playerListener);
                if (iExoPlayerCreateExoPlayer != null) {
                    return new C0WAF() { // from class: X.1DnM
                    };
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv28", "cexoplawra1", "java/lang/Exception", ProfileManager.VERSION);
            ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).i("live_plugin", O.C("createExoPlayer failure, exception: ", e.toString()));
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final void check(Context context, IPluginType iPluginType, String str, InterfaceC2270621DnN interfaceC2270621DnN) {
        check(context, iPluginType, str, interfaceC2270621DnN, true);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final void check(Context context, IPluginType iPluginType, String str, final InterfaceC2270621DnN interfaceC2270621DnN, boolean z) {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null) {
            C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
            c2219431Bn0.LIZ = context;
            c2219431Bn0.LIZIZ = iPluginType.getPackageName();
            c2219431Bn0.LIZJ = !z;
            c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.1DnL
                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onFailed(String str2, boolean z2, int i) {
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onFailedInMainThread(String str2, boolean z2, int i) {
                    C789140Uqj.LIZ(this, str2, z2, i);
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onSuccessInMainThread(String str2, boolean z2) {
                    C789140Uqj.LIZIZ(this, str2, z2);
                }

                @Override // X.InterfaceC789150Uqk
                public final void onFailed(String str2, boolean z2) {
                    interfaceC2270621DnN.onCancel(str2);
                }

                @Override // X.InterfaceC789150Uqk
                public final void onSuccess(String str2, boolean z2) {
                    interfaceC2270621DnN.onSuccess(str2);
                }
            };
            iPluginServiceCreateIPluginServicebyMonsterPlugin.install(new C2219421Bmz(c2219431Bn0));
        }
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final boolean loadLibrary(int i, Context context, String str, String str2, ClassLoader classLoader) {
        try {
            ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).i("LiveHostPlugin", "loadLibrary type: " + i + ", packageName: " + str + ", library: " + str2 + ", classLoader:" + classLoader);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv3.liv28", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(Constants.PACKAGE_NAME, str);
                jSONObject.put("library_name", str2);
                jSONObject.put(MiPushCommandMessage.KEY_REASON, th.getMessage());
                jSONObject.put("event_belong", "live");
                jSONObject.put("event_type", "plugin_load_library_failed");
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.liv3.liv28", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
            MonitorUtils.monitorStatusRate("plugin_bug_track", 1, jSONObject);
        }
        if (isFull() && !((HashSet) a).contains(str)) {
            return SafelyLibraryLoader.loadLibrary(context, str2);
        }
        if (i == 1) {
            return SafelyLibraryLoader.loadLibrary(context, str2);
        }
        if (i == 4) {
            return SafelyLibraryLoader.loadLibrary(context, str2);
        }
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null) {
            return iPluginServiceCreateIPluginServicebyMonsterPlugin.loadLibrary(str, str2);
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin
    public final Pair<Boolean, String> loadLibraryV2(int i, Context context, String str, String str2, ClassLoader classLoader) {
        try {
            ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).i("LiveHostPlugin", "loadLibraryV2 type: " + i + ", packageName: " + str + ", library: " + str2 + "，classLoader:" + classLoader);
            if (isFull() && !((HashSet) a).contains(str)) {
                return new Pair<>(Boolean.valueOf(SafelyLibraryLoader.loadLibrary(context, str2)), "build full");
            }
            if (i == 1) {
                return new Pair<>(Boolean.valueOf(SafelyLibraryLoader.loadLibrary(context, str2)), "load in host");
            }
            if (i == 4) {
                return new Pair<>(Boolean.valueOf(SafelyLibraryLoader.loadLibrary(context, str2)), "load in plugin env");
            }
            IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
            if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null) {
                return new Pair<>(Boolean.valueOf(iPluginServiceCreateIPluginServicebyMonsterPlugin.loadLibrary(str, str2)), "load in plugin");
            }
            return new Pair<>(Boolean.FALSE, "null plugin service");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv3.liv28", "lolibv2", "java/lang/Throwable", ProfileManager.VERSION);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(Constants.PACKAGE_NAME, str);
                jSONObject.put("library_name", str2);
                jSONObject.put(MiPushCommandMessage.KEY_REASON, th.getMessage());
                jSONObject.put("event_belong", "live");
                jSONObject.put("event_type", "plugin_load_library_failed");
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.liv3.liv28", "lolibv2", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
            MonitorUtils.monitorStatusRate("plugin_bug_track", 1, jSONObject);
            return new Pair<>(Boolean.FALSE, th.getMessage());
        }
    }
}
