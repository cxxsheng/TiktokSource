package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.poi.model.feed.TagRateFreqLimitActionType;
import com.ss.android.ugc.aweme.poi.model.feed.TagRateSurveyFreqLimitInfo;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zlL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1912640zlL {
    public static final Keva LIZ;

    static {
        Keva repo = Keva.getRepo("poi_frequency_manager");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
    }

    public static void LIZIZ(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                LIZ.storeLong(((TagRateSurveyFreqLimitInfo) it.next()).getFreqActionName(), -1L);
            }
        }
    }

    public static void LIZJ(List list) {
        Date date = new Date();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TagRateSurveyFreqLimitInfo tagRateSurveyFreqLimitInfo = (TagRateSurveyFreqLimitInfo) it.next();
                Integer freqActionType = tagRateSurveyFreqLimitInfo.getFreqActionType();
                int value = TagRateFreqLimitActionType.TAG_RATE_FREQ_LIMIT_ACTION_TYPE_CLOSE.getValue();
                if (freqActionType != null && freqActionType.intValue() == value) {
                    LIZ.storeLong(tagRateSurveyFreqLimitInfo.getFreqActionName(), date.getTime());
                } else {
                    LIZ.storeLong(tagRateSurveyFreqLimitInfo.getFreqActionName(), -1L);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.util.List r14) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1912640zlL.LIZ(java.util.List):boolean");
    }
}
