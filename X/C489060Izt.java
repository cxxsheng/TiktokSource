package X;

import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpEnsureService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.language.LanguageUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.entity.DisableStateEntity;

/* renamed from: X.0Izt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489060Izt {
    public static C489060Izt LIZ;

    public static C489060Izt LIZIZ() {
        if (LIZ == null) {
            LIZ = new C489060Izt();
        }
        return LIZ;
    }

    public static boolean LIZJ(int i) {
        if (HostAppInfoUtil.getHostApplication() == null) {
            return false;
        }
        GameSettings gameSettings = GameSettings.TT_TMA_BLOCKLIST;
        GameSettings.TmaBlockList tmaBlockList = GameSettings.TmaBlockList.DEVICE;
        int iLIZIZ = C485420Iu1.LIZIZ(0, gameSettings, tmaBlockList, GameSettings.TmaBlockList.DeviceBlockList.TMA);
        int iLIZIZ2 = C485420Iu1.LIZIZ(0, gameSettings, tmaBlockList, GameSettings.TmaBlockList.DeviceBlockList.TMG);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (iLIZIZ2 == 1 && iLIZIZ == 1) {
                        return false;
                    }
                    return true;
                }
                if (iLIZIZ2 == 1 || iLIZIZ == 1) {
                    return false;
                }
                return true;
            }
            if (iLIZIZ2 == 1) {
                return false;
            }
            return true;
        }
        if (iLIZIZ == 1) {
            return false;
        }
        return true;
    }

    public static DisableStateEntity LIZ(int i) {
        if (i == 1) {
            if (HostAppInfoUtil.getHostApplication() == null || C485420Iu1.LIZIZ(0, GameSettings.BDP_SWITCH, GameSettings.BdpSwitch.DISABLE_TMA) != 0) {
                String strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f1159c7);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C483410Iqm.LIZ().LIZIZ());
                sb.append("?");
                sb.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
                return new DisableStateEntity(strLJIIJJI, StringBuilderCache.release(sb));
            }
        } else if (i == 2) {
            if (HostAppInfoUtil.getHostApplication() == null || C485420Iu1.LIZIZ(0, GameSettings.BDP_SWITCH, GameSettings.BdpSwitch.DISABLE_TMG) != 0) {
                String strLJIIJJI2 = C496360JRv.LJIIJJI(R.string.__res_0x7f1159c0);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C483410Iqm.LIZ().LIZIZ());
                sb2.append("?");
                sb2.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
                return new DisableStateEntity(strLJIIJJI2, StringBuilderCache.release(sb2));
            }
        } else if (i == 7 && (HostAppInfoUtil.getHostApplication() == null || C485420Iu1.LIZIZ(0, GameSettings.BDP_SWITCH, GameSettings.BdpSwitch.DISABLE_SC) != 0)) {
            String strLJIIJJI3 = C496360JRv.LJIIJJI(R.string.__res_0x7f115aa9);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(C483410Iqm.LIZ().LIZIZ());
            sb3.append("?");
            sb3.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
            return new DisableStateEntity(strLJIIJJI3, StringBuilderCache.release(sb3));
        }
        try {
            if (!LIZJ(i)) {
                String strLJIIJJI4 = C496360JRv.LJIIJJI(R.string.__res_0x7f115986);
                StringBuilder sb4 = StringBuilderCache.get();
                C483410Iqm c483410IqmLIZ = C483410Iqm.LIZ();
                c483410IqmLIZ.getClass();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(c483410IqmLIZ.LIZ);
                sb5.append("/unsupported?type=model_unsupported");
                sb4.append(StringBuilderCache.release(sb5));
                sb4.append("&");
                sb4.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
                return new DisableStateEntity(strLJIIJJI4, StringBuilderCache.release(sb4));
            }
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.bun2", "chmiappdis4sta1", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            ((BdpEnsureService) BdpManager.getInst().getService(BdpEnsureService.class)).ensureNotReachHere(e, "MglThrowable_OOM");
        }
        return ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).checkExtraAppbrandDisableState(i);
    }
}
