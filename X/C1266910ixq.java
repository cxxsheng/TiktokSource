package X;

import com.bytedance.bdp.serviceapi.defaults.monitor.BdpCrashCallback;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.crash.monitor.MonitorManager;
import java.util.Map;

/* renamed from: X.0ixq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266910ixq implements BdpNpthService {
    @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService
    public final void addTags(Map<? extends String, ? extends String> map) {
        Npth.addTags(map);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService
    public final void addCrashCallback(final BdpCrashCallback bdpCrashCallback) {
        Npth.registerCrashCallback(new ICrashCallback() { // from class: X.0ixr
            @Override // com.bytedance.crash.ICrashCallback
            public final void onCrash(CrashType crashType, String str, Thread thread) {
                BdpCrashCallback bdpCrashCallback2 = bdpCrashCallback;
                if (bdpCrashCallback2 != null) {
                    bdpCrashCallback2.onCrash(crashType.toString(), str, thread);
                }
            }
        }, CrashType.ALL);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService
    public final void updateParams(Map<String, Object> map) {
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor != null) {
            appMonitor.setMPParams(map);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService
    public final void addAttachUserData(final Map<? extends String, ? extends String> map) {
        if (map != null && !map.isEmpty()) {
            Npth.addAttachUserData(new AttachUserData() { // from class: X.0LyO
                @Override // com.bytedance.crash.AttachUserData
                public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                    return map;
                }
            }, CrashType.ALL);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService
    public final void registerSdk(int i, String str) {
        Npth.registerSdk(i, str);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService
    public final void reportGameException(String str, String str2, String str3) {
        Npth.reportGameException(str, str2, str3);
    }
}
