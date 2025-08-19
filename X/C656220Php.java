package X;

import android.util.Log;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytedance.ies.audiorecord.api.ILibraryLoader;
import com.ss.bytedance.ies.audiorecord.api.LoaderProxy;
import com.ss.bytedance.ies.videoclip.logapi.ILogMonitorService;
import com.ss.bytedance.ies.videoclip.logapi.IMonitor;
import com.ss.bytedance.ies.videoclip.logapi.StreamMonitorConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0Php, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656220Php {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        ILogMonitorService iLogMonitorService;
        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        if (iHostPlugin != null && (iLogMonitorService = (ILogMonitorService) iHostPlugin.getOrNull(ILogMonitorService.class)) != null) {
            iLogMonitorService.injectLogImpl(C647900PMr.LIZ);
        }
    }

    public static void LIZIZ() {
        ILogMonitorService iLogMonitorService;
        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        if (iHostPlugin != null && (iLogMonitorService = (ILogMonitorService) iHostPlugin.getOrNull(ILogMonitorService.class)) != null) {
            iLogMonitorService.injectMonitorImpl(new IMonitor() { // from class: X.0PMq
                public static String LIZIZ = "";

                @Override // com.ss.bytedance.ies.videoclip.logapi.IMonitor
                public final StreamMonitorConfig streamMonitorConfig() {
                    StreamMonitorConfig streamMonitorConfig = new StreamMonitorConfig();
                    ReadOnlyProperty readOnlyProperty = C0Q6W.J0;
                    KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
                    streamMonitorConfig.setEnableStreamMonitor(((Boolean) readOnlyProperty.getValue(null, kPropertyArr[319])).booleanValue());
                    streamMonitorConfig.setStreamMonitorInterval(((Number) C0Q6W.K0.getValue(null, kPropertyArr[320])).longValue());
                    return streamMonitorConfig;
                }

                /* JADX WARN: Code restructure failed: missing block: B:11:0x0061, code lost:
                
                    r1 = kotlin.text.StringsKt__StringsKt.trim((java.lang.CharSequence) r10.get(1)).toString();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
                
                    r7.close();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:26:0x009a, code lost:
                
                    r0 = move-exception;
                 */
                @Override // com.ss.bytedance.ies.videoclip.logapi.IMonitor
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onLogMonitor(java.lang.String r19, org.json.JSONObject r20) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 369
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C647890PMq.onLogMonitor(java.lang.String, org.json.JSONObject):void");
                }
            });
        }
    }

    public static void LIZJ() {
        ILibraryLoader iLibraryLoader;
        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        if (iHostPlugin != null && (iLibraryLoader = (ILibraryLoader) iHostPlugin.getOrNull(ILibraryLoader.class)) != null) {
            iLibraryLoader.setLoaderProxy(new LoaderProxy() { // from class: X.0Phr
                @Override // com.ss.bytedance.ies.audiorecord.api.LoaderProxy
                public final void loadHostLibrary(String str) {
                    String hostPackageName;
                    IHostPlugin iHostPlugin2 = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
                    if (iHostPlugin2 != null) {
                        hostPackageName = iHostPlugin2.getHostPackageName();
                    } else {
                        hostPackageName = null;
                    }
                    try {
                        Intrinsics.checkNotNull(iHostPlugin2);
                        if (((Boolean) iHostPlugin2.loadLibraryV2(1, C442650HHg.LIZ(), hostPackageName, str, null).first).booleanValue()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("loadlibarary ");
                            sb.append(str);
                            sb.append(" success");
                            ALogger.i("IESVideClipLibPluginManager", StringBuilderCache.release(sb));
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("loadlibarary ");
                        sb2.append(str);
                        sb2.append(" fail");
                        ALogger.e("IESVideClipLibPluginManager", StringBuilderCache.release(sb2));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.sol.plu.IESVideClipLibPluginManager$setLibraryLoader$1", "lohoslib", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("loadLibaray fail : ");
                        sb3.append(Log.getStackTraceString(e));
                        ALogger.e("IESVideClipLibPluginManager", StringBuilderCache.release(sb3));
                    }
                }
            });
        } else {
            ALogger.e("IESVideClipLibPluginManager", "loadLibaray fail : libraryLoader is null");
        }
    }
}
