package X;

import O.O;
import android.app.Application;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechengine.SpeechEngineLoader;

/* renamed from: X.0aN1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936560aN1 {
    public static boolean LIZJ() {
        return PluginType.AsrSo.isInstalled();
    }

    public static void LIZIZ() {
        Application applicationLIZ;
        if (LIZJ() || (applicationLIZ = C442650HHg.LIZ()) == null) {
            return;
        }
        LJ("start install asr_plugin");
        PluginType.AsrSo.checkInstall(applicationLIZ.getApplicationContext(), "", new InterfaceC2270621DnN() { // from class: X.0Ztt
            @Override // X.InterfaceC2270621DnN
            public final void onCancel(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("plugin = ");
                sb.append(str);
                sb.append(" install cancel");
                C936560aN1.LJ(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2270621DnN
            public final void onSuccess(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("plugin = ");
                sb.append(str);
                sb.append(" install success");
                C936560aN1.LJ(StringBuilderCache.release(sb));
                if (C917970Zt2.LJIIIZ.getValue().LIZ()) {
                    C936560aN1.LJ("force load asr so after plugin installed");
                    C936560aN1.LIZ();
                }
            }
        }, false);
    }

    public static void LIZ() {
        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        if (iHostPlugin == null) {
            LJ("IHostPlugin is null");
            return;
        }
        if (!iHostPlugin.load(PluginType.AsrSo.getPackageName())) {
            LJ("load asr_plugin failed");
            return;
        }
        if (C936570aN2.LIZ.getValue().booleanValue() && !C442650HHg.LIZIZ()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(C936560aN1.class.getClassLoader(), "com.bytedance.speech.speechengine.bridge.SpeechPluginBridge");
                LJ("load SpeechPluginBridge success");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.ai.im.rec4.asr.h.spe6", "app1soloa1", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("AsrSo", "load SpeechPluginBridge failed", th);
                return;
            }
        }
        LJ("applySoLoader start. state" + SpeechEngineLoader.getInstance().state);
        SpeechEngineLoader.getInstance().setAdapter(new SpeechEngineLoader.PluginAdapter() { // from class: X.0aN0
            @Override // com.bytedance.speech.speechengine.SpeechEngineLoader.PluginAdapter
            public final boolean loadFromHost(String str) {
                return C936560aN1.LIZLLL(str);
            }

            @Override // com.bytedance.speech.speechengine.SpeechEngineLoader.PluginAdapter
            public final boolean loadFromPlugin(String str) {
                if (C442650HHg.LIZIZ()) {
                    return C936560aN1.LIZLLL(str);
                }
                try {
                    Pair<Boolean, String> pairLoadLibraryV2 = ((IHostPlugin) ServiceManager.getService(IHostPlugin.class)).loadLibraryV2(4, C442650HHg.LIZ(), PluginType.AsrSo.getPackageName(), str, null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load library result = ");
                    sb.append(pairLoadLibraryV2);
                    C936560aN1.LJ(StringBuilderCache.release(sb));
                    return ((Boolean) pairLoadLibraryV2.first).booleanValue();
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.l.ai.im.rec4.asr.h.spe6", "lolibfplu", "java/lang/Throwable", ProfileManager.VERSION);
                    ALogger.e("AsrSo", "load library failed", th2);
                    return false;
                }
            }
        });
        SpeechEngineLoader.getInstance().load();
        LJ("applySoLoader finish. state=" + SpeechEngineLoader.getInstance().state);
    }

    public static void LJ(String str) {
        ALogger.e("AsrSo", str);
    }

    public static boolean LIZLLL(String str) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            LJ(O.C("load library success ", str));
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ai.im.rec4.asr.h.spe6", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("AsrSo", O.C("load library failed ", str), th);
            return false;
        }
    }
}
