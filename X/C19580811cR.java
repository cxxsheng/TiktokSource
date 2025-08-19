package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.model.OpenAppResult;
import com.ss.android.downloadlib.utils.OpenAppUtils;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.ugc.campaign.log.CampaignLogger;

/* renamed from: X.11cR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19580811cR {
    public static boolean LIZ(Context context, String str) {
        boolean z = false;
        try {
            String marketPackageName = RomUtils.getMarketPackageName();
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            campaignLogger.i("MarketUtil", "jumpToAppStore, packageName: " + str + ", marketPkg: " + marketPackageName);
            if (ToolUtils.isInstalledApp(context, marketPackageName)) {
                OpenAppResult openAppResultTryOpenMarket = OpenAppUtils.tryOpenMarket(context, str);
                campaignLogger.i("MarketUtil", "jumpToAppStore, result type: " + openAppResultTryOpenMarket.getType());
                if (openAppResultTryOpenMarket.getType() == 5) {
                    z = true;
                }
            }
            campaignLogger.i("MarketUtil", "jumpToAppStore, do not install app: " + str);
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.ut.cam4", "jutappsto1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            CampaignLogger.INSTANCE.e("MarketUtil", "jumpToAppStore error: " + str, e);
            return z;
        }
    }
}
