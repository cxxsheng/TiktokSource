package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.option.share.ShareInfoModel;
import java.util.ArrayList;

/* renamed from: X.0JGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C493410JGm {
    public static long LIZ;

    public static boolean LIZ(ShareInfoModel shareInfoModel) {
        if (shareInfoModel.getAppInfo().isGame() && UGCMonitor.TYPE_VIDEO.equals(shareInfoModel.innerChannel) && shareInfoModel.isExtraContainVideoPath()) {
            if (Boolean.TRUE.equals(shareInfoModel.shareExtra.getData("isCloudShare"))) {
                BdpLogger.d("AutoShareInterceptor", "cloud mini game share video, is not auto share");
            } else {
                HostAppInfoUtil.getHostApplication();
                if (System.currentTimeMillis() - LIZ > C485420Iu1.LIZIZ(800, GameSettings.BDP_CLOSE_AUTO_SHARE, GameSettings.BdpCloseAutoShare.MAX_CLICK_INTERVAL)) {
                    IAppInfo appInfo = shareInfoModel.getAppInfo();
                    if (!TextUtils.equals(appInfo.getTechType(), String.valueOf(7))) {
                        HostAppInfoUtil.getHostApplication();
                        if (!((ArrayList) C485420Iu1.LJFF(GameSettings.BDP_CLOSE_AUTO_SHARE, GameSettings.BdpCloseAutoShare.APPID_WHITELIST)).contains(appInfo.getAppId())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
