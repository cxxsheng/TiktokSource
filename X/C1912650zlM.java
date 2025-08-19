package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.ss.android.ugc.aweme.poi.model.feed.TagRateFreqLimitActionType;
import com.ss.android.ugc.aweme.poi.model.feed.TagRateSurveyFreqLimitInfo;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0zlM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1912650zlM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List list) {
        Date date = new Date();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TagRateSurveyFreqLimitInfo tagRateSurveyFreqLimitInfo = (TagRateSurveyFreqLimitInfo) it.next();
                String freqActionName = tagRateSurveyFreqLimitInfo.getFreqActionName();
                if (freqActionName != null) {
                    Integer freqActionType = tagRateSurveyFreqLimitInfo.getFreqActionType();
                    int value = TagRateFreqLimitActionType.TAG_RATE_FREQ_LIMIT_ACTION_TYPE_CLOSE.getValue();
                    if (freqActionType != null && freqActionType.intValue() == value) {
                        HostServiceUtilsKt.LJJJJZ().LJ(date.getTime(), "poi_frequency_manager", freqActionName);
                    } else {
                        HostServiceUtilsKt.LJJJJZ().LJ(-1L, "poi_frequency_manager", freqActionName);
                    }
                }
            }
        }
    }
}
