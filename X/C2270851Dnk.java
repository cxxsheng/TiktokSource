package X;

import O.O;
import android.os.SystemClock;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechengine.SpeechEngineGenerator;
import com.bytedance.speech.speechengine.SpeechEngineLoader;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dnk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270851Dnk {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static Function0<Unit> LIZJ;

    public static void LIZ() {
        if (!LIZ) {
            try {
                IHostContext iHostContextAppContext = C1606010rmm.LIZIZ.appContext();
                String strValueOf = String.valueOf(iHostContextAppContext.appId());
                String serverDeviceId = iHostContextAppContext.getServerDeviceId();
                String versionName = iHostContextAppContext.getVersionName();
                String versionCode = iHostContextAppContext.getVersionCode();
                String channel = iHostContextAppContext.getChannel();
                SpeechEngineGenerator.initMonitor(iHostContextAppContext.context(), serverDeviceId, strValueOf, versionName, versionCode, "https://mon.zijieapi.com/monitor/appmonitor/v2/settings", "https://mon.zijieapi.com/monitor/collect/", channel);
                LIZ = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init SpeechEngineMonitor. versionName=");
                sb.append(versionName);
                sb.append(" versionCode=");
                sb.append(versionCode);
                sb.append(" channel=");
                sb.append(channel);
                C1950207dh.LIZJ(StringBuilderCache.release(sb));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.int.asr.asr4", "inmo", "java/lang/Throwable", ProfileManager.VERSION);
                C1950207dh.LIZIZ("init speech engine monitor failed", th);
                SafetyGuard.ensureNotReachHere("init speech engine monitor failed", null, th);
            }
        }
    }

    public static void LIZIZ() {
        boolean z;
        Function0<Unit> function0;
        SpeechEngineLoader speechEngineLoader = SpeechEngineLoader.getInstance();
        C1950207dh.LIZJ("load plugin. state=" + speechEngineLoader.state);
        final IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        if (iHostPlugin == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zLoad = iHostPlugin.load(PluginType.AsrSo.getPackageName());
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (!zLoad) {
            C1950207dh.LIZ("load plugin failed. cost " + jElapsedRealtime2 + " ms");
            C1592010rQC.LIZLLL(-1, jElapsedRealtime2, "load plugin failed");
            return;
        }
        if (C936570aN2.LIZ.getValue().booleanValue() && !C442650HHg.LIZIZ()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(C2270851Dnk.class.getClassLoader(), "com.bytedance.speech.speechengine.bridge.SpeechPluginBridge");
                C1950207dh.LIZJ("load SpeechPluginBridge success");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.int.asr.asr4", "loplu", "java/lang/Throwable", ProfileManager.VERSION);
                C1950207dh.LIZIZ("load SpeechPluginBridge failed", th);
                C1592010rQC.LIZLLL(-4, SystemClock.elapsedRealtime() - jElapsedRealtime, "load SpeechPluginBridge failed");
                return;
            }
        }
        speechEngineLoader.setAdapter(new SpeechEngineLoader.PluginAdapter() { // from class: X.1Dnc
            @Override // com.bytedance.speech.speechengine.SpeechEngineLoader.PluginAdapter
            public final boolean loadFromHost(String str) {
                if (str == null) {
                    return true;
                }
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                    C1950207dh.LIZJ(O.C("load ", str, " from host success"));
                    return true;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.li.int.asr.AsrPluginLoader$loadPlugin$1", "loadFromHost", "java/lang/Throwable", ProfileManager.VERSION);
                    C1950207dh.LIZIZ(O.C("load ", str, " from host failed"), th2);
                    return false;
                }
            }

            @Override // com.bytedance.speech.speechengine.SpeechEngineLoader.PluginAdapter
            public final boolean loadFromPlugin(String str) {
                if (str == null) {
                    return true;
                }
                Pair<Boolean, String> pairLoadLibraryV2 = iHostPlugin.loadLibraryV2(4, C442650HHg.LIZ(), PluginType.AsrSo.getPackageName(), str, null);
                if (pairLoadLibraryV2 != null) {
                    if (((Boolean) pairLoadLibraryV2.first).booleanValue()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("load ");
                        sb.append(str);
                        sb.append(" from plugin success");
                        C1950207dh.LIZJ(StringBuilderCache.release(sb));
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("load ");
                        sb2.append(str);
                        sb2.append(" from plugin failed. msg=");
                        sb2.append((String) pairLoadLibraryV2.second);
                        C1950207dh.LIZ(StringBuilderCache.release(sb2));
                    }
                    return Intrinsics.areEqual(pairLoadLibraryV2.first, Boolean.TRUE);
                }
                return false;
            }
        });
        SpeechEngineLoader.State stateLoad = speechEngineLoader.load();
        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (stateLoad == SpeechEngineLoader.State.PLUGIN_LOADED) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        C1950207dh.LIZJ("load plugin done. cost=" + jElapsedRealtime3 + " state=" + stateLoad + " loaded=" + LIZIZ);
        if (LIZIZ && (function0 = LIZJ) != null) {
            function0.invoke();
        }
        if (stateLoad != null) {
            int i = C2270861Dnl.LIZ[stateLoad.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        C1592010rQC.LIZLLL(0, jElapsedRealtime3, "plugin loaded");
                        return;
                    }
                } else {
                    C1592010rQC.LIZLLL(-2, jElapsedRealtime3, "plugin not exists");
                    return;
                }
            } else {
                C1592010rQC.LIZLLL(-3, jElapsedRealtime3, "load so failed");
                return;
            }
        }
        throw new NoWhenBranchMatchedException();
    }
}
