package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IntArray;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.1AUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184391AUg {
    public final List<Pair<Long, Long>> LIZ = new ArrayList();

    public final boolean LIZ() {
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (SpecActUtilImpl.LIZIZ().LIZ((Long) pair.getFirst(), (Long) pair.getSecond(), "PendantFrequentLimitManager")) {
                return true;
            }
        }
        return false;
    }

    public C2184391AUg(UgAwemeActivitySetting ugAwemeActivitySetting) {
        try {
            if (ugAwemeActivitySetting != null) {
                List<IntArray> exemptPeriod = ugAwemeActivitySetting.getNewFeedPendant().getExemptPeriod();
                if (exemptPeriod != null && !exemptPeriod.isEmpty()) {
                    ((ArrayList) this.LIZ).clear();
                    Iterator<IntArray> it = exemptPeriod.iterator();
                    while (it.hasNext()) {
                        List<Long> number = it.next().getNumber();
                        if (number != null && number.size() == 2) {
                            ((ArrayList) this.LIZ).add(new Pair(number.get(0), number.get(1)));
                        }
                    }
                    return;
                }
            } else {
                CampaignLogger.INSTANCE.w("PendantFrequentLimitManager", "transformFrequentLimitNoClickData: activitySetting is null");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.uga", "tra2fre5limnocld", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("transformFrequentLimitNoClickData: error=");
            sb.append(e);
            campaignLogger.w("PendantFrequentLimitManager", StringBuilderCache.release(sb));
        }
        CampaignLogger.INSTANCE.w("PendantFrequentLimitManager", "transformFrequentLimitNoClickData: exemptPeriodTime: is null or empty");
    }
}
