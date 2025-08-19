package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AZR, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AZR {
    public static void LIZIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        CampaignLogger.INSTANCE.i("FeedTabCampaignHelper", info);
    }

    public static Object LIZ(String key) {
        Object settingsByKey;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.xt.con.fee123", "gugset", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ("[FeedTabStable] getUgSetting Exception: " + e);
        }
        if (C1157360g79.LIZ().getSettingsService() != null) {
            settingsByKey = C1157360g79.LIZ().getSettingsService().getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.extra.sjb_client.".concat(key));
            if (settingsByKey == null) {
                settingsByKey = "";
            }
        } else {
            settingsByKey = "";
        }
        LIZIZ("[FeedTabStable] getUgSetting  key:" + key + "  value:" + settingsByKey);
        return settingsByKey;
    }
}
