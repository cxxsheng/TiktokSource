package com.aweme.storage.autoclean;

import X.C0WG0;
import X.C21320018Ot;
import com.aweme.storage.experiments.PluginAutoCleanExp;
import com.bytedance.ies.ugc.aweme.plugin.monitor.PluginMonitorEntrance;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginTriggerMonitor;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IPluginAutoCleanService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class PluginAutoCleanService implements IPluginAutoCleanService {
    public static volatile PluginAutoCleanService LIZ;

    public static PluginAutoCleanService LJFF() {
        if (LIZ == null) {
            synchronized (PluginAutoCleanService.class) {
                if (LIZ == null) {
                    LIZ = new PluginAutoCleanService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IPluginAutoCleanService
    public final void LIZJ() {
        PluginAutoCleaner.LIZ.LIZIZ();
    }

    public static IPluginAutoCleanService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPluginAutoCleanService.class, false);
        if (serviceFromMap != null) {
            return (IPluginAutoCleanService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.IPluginAutoCleanService
    public final void LIZLLL() {
        PluginAutoCleaner pluginAutoCleaner = PluginAutoCleaner.LIZ;
        if (PluginAutoCleanExp.LIZIZ() && !PluginAutoCleaner.LJIIIIZZ) {
            PluginAutoCleaner.LJIIIIZZ = true;
            if (!PluginAutoCleaner.LJIIIZ) {
                pluginAutoCleaner.LIZIZ();
            }
            C21320018Ot.LIZ("插件清理任务执行======================================:");
            if (((ArrayList) PluginAutoCleaner.LIZLLL).isEmpty()) {
                C21320018Ot.LIZ("没有要标记清理的插件=====================");
                return;
            }
            Iterator it = ((ArrayList) PluginAutoCleaner.LIZLLL).iterator();
            while (it.hasNext()) {
                String pluginName = (String) it.next();
                if (PluginAutoCleanExp.LIZ().getEnableForceClean()) {
                    PluginAutoCleaner pluginAutoCleaner2 = PluginAutoCleaner.LIZ;
                    ((IPluginService) PluginAutoCleaner.LJ.getValue()).uninstallPlugin(pluginName, false);
                }
                C0WG0 c0wg0 = (C0WG0) ((LinkedHashMap) PluginAutoCleaner.LJII).get(pluginName);
                Lazy lazy = PluginMonitorEntrance.LIZ;
                Intrinsics.checkNotNullParameter(pluginName, "pluginName");
                IPluginTriggerMonitor iPluginTriggerMonitor = (IPluginTriggerMonitor) PluginMonitorEntrance.LIZ.getValue();
                if (iPluginTriggerMonitor != null) {
                    iPluginTriggerMonitor.LIZ(pluginName, c0wg0);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.IPluginAutoCleanService
    public final void LIZ(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        PluginAutoCleaner pluginAutoCleaner = PluginAutoCleaner.LIZ;
        ((Keva) PluginAutoCleaner.LIZIZ.getValue()).storeLong(pluginName, System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.IPluginAutoCleanService
    public final boolean LIZIZ(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        PluginAutoCleaner pluginAutoCleaner = PluginAutoCleaner.LIZ;
        if (!PluginAutoCleanExp.LIZIZ()) {
            return false;
        }
        return ((Keva) PluginAutoCleaner.LIZJ.getValue()).getBoolean(pluginName, false);
    }
}
