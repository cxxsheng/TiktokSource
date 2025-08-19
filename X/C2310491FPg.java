package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgNewFeedPendant;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.PendantCloseCheck;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.ArrayList;

/* renamed from: X.1FPg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2310491FPg {
    public static boolean LIZ(String str, UgAwemeActivitySetting ugAwemeActivitySetting) {
        UgNewFeedPendant newFeedPendant;
        String str2;
        if (((Number) PendantCloseCheck.LIZ.getValue()).intValue() != 1 || !StringExtKt.isNotNullOrEmpty(str) || ugAwemeActivitySetting == null || (newFeedPendant = ugAwemeActivitySetting.getNewFeedPendant()) == null || !newFeedPendant.isFrequentAndMobMaterial()) {
            return true;
        }
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        boolean z = !((ArrayList) UniversalPendantManager.L).contains(str2);
        if (!z) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("closeCheck，未通过关闭检查！ materialId = ");
            sb.append(str);
            campaignLogger.i("selector", StringBuilderCache.release(sb));
        }
        return z;
    }
}
