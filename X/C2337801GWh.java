package X;

import com.bytedance.android.monitorV2.DataReporter;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.hybridSetting.Switches;
import com.bytedance.android.monitorV2.listener.EventWatchTools;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.news.common.settings.IndividualManager;

/* renamed from: X.1GWh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337801GWh {
    public static void LIZIZ() {
        DataReporter.LIZ.LIZLLL();
        if (Switches.appSettings.isEnabled()) {
            if (C2337811GWi.LIZIZ != null) {
                IndividualManager.obtainManager("hybrid_monitor").updateSettings(true);
                MonitorLog.i("SettingsParseManager", "update app settings...");
            } else {
                C2337811GWi.LIZIZ = new C1554950qSQ();
            }
        }
        MonitorLog.d("SettingsParseManager", "lowPriorityTaskDone");
    }

    public static void LIZ() {
        if (!EventWatchTools.LJIIJ && HybridMultiMonitor.getInstance().getHybridSettingManager().getSwitch().isEnableCheckSelf()) {
            HybridMultiMonitor.getInstance().registerHybridEventListener(new EventWatchTools());
            EventWatchTools.LJIIJ = true;
        }
        if (!C2337941GWv.LIZIZ && Switches.teaReport.isEnabled()) {
            HybridMultiMonitor.getInstance().registerBusinessEventListener(new C2337941GWv());
            C2337941GWv.LIZIZ = true;
        }
        MonitorLog.d("SettingsParseManager", "highPriorityTaskDone");
    }
}
