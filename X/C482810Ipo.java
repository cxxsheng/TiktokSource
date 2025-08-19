package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0Ipo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482810Ipo {
    @JvmStatic
    public static boolean LIZ() {
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("mgl_init_async_ab");
        if (jSONObjectLIZ == null || !jSONObjectLIZ.optBoolean("async_ad", false)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        JSONObject settingJson;
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        if (bdpHostSettingService == null || (settingJson = bdpHostSettingService.getSettingJson("bdp_game_cache_user_info")) == null) {
            return false;
        }
        return settingJson.optBoolean("value", false);
    }

    @JvmStatic
    public static int LIZJ() {
        JSONObject settingJson;
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        if (bdpHostSettingService == null || (settingJson = bdpHostSettingService.getSettingJson("bdp_minigame_poll_meta")) == null) {
            return 0;
        }
        return settingJson.optInt("type", 0);
    }

    @JvmStatic
    public static boolean LJFF() {
        JSONObject settingJson;
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        if (bdpHostSettingService == null || (settingJson = bdpHostSettingService.getSettingJson("bdp_unity_game_preload_env")) == null) {
            return true;
        }
        return settingJson.optBoolean("enable", true);
    }

    public static boolean LJI() {
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("mgl_new_launch_experiment");
        if (jSONObjectLIZ == null || !jSONObjectLIZ.optBoolean("enable", false)) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL() {
        boolean zOpenScGameUseMerge = false;
        if (ProcessUtil.isMainProcess(HostAppInfoUtil.getHostApplication())) {
            IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
            if (iBdpScGameService == null) {
                return false;
            }
            return iBdpScGameService.useScMerge();
        }
        try {
            zOpenScGameUseMerge = C485620IuL.LIZLLL().openScGameUseMerge();
            return zOpenScGameUseMerge;
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.hos6", "opscgausemer", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            return zOpenScGameUseMerge;
        }
    }

    public static boolean LJ() {
        boolean zOptBoolean;
        JSONObject settingJson;
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        if (bdpHostSettingService != null && (settingJson = bdpHostSettingService.getSettingJson("bdp_unity_opt_meta_ready")) != null) {
            zOptBoolean = settingJson.optBoolean("enable", true);
        } else {
            zOptBoolean = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("optimizeMetaReady:");
        sb.append(zOptBoolean);
        BdpLogger.d("MiniGameABUtil", StringBuilderCache.release(sb));
        return zOptBoolean;
    }
}
