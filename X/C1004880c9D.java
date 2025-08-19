package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basic.experiment.setting.GrouponBubbleCommonFrequencySetting;
import com.ss.android.ugc.aweme.basic.experiment.setting.GrouponDotCommonFrequencySetting;
import com.ss.android.ugc.aweme.basic.experiment.setting.NearbyBubbleCommonFrequencySetting;
import com.ss.android.ugc.aweme.basic.experiment.setting.NearbyDotCommonFrequencySetting;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleFrequencyBean;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c9D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004880c9D {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (pageType == NearbyPageType.TAB_GROUP_BUY) {
            Object obj = C983070ba2.LIZ;
            C983070ba2.LIZ(ArraysKt___ArraysKt.toList((Object[]) GrouponBubbleCommonFrequencySetting.LIZIZ.getValue()));
        } else {
            Object obj2 = C983070ba2.LIZ;
            C983070ba2.LIZ(ArraysKt___ArraysKt.toList((Object[]) NearbyBubbleCommonFrequencySetting.LIZIZ.getValue()));
        }
    }

    public static void LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (pageType == NearbyPageType.TAB_GROUP_BUY) {
            Object obj = C983070ba2.LIZ;
            C983070ba2.LIZ(ArraysKt___ArraysKt.toList((Object[]) GrouponDotCommonFrequencySetting.LIZIZ.getValue()));
        } else {
            Object obj2 = C983070ba2.LIZ;
            C983070ba2.LIZ(ArraysKt___ArraysKt.toList((Object[]) NearbyDotCommonFrequencySetting.LIZIZ.getValue()));
        }
    }

    public static boolean LIZJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Keva keva = C1003980c7l.LIZ;
        if (pageType == NearbyPageType.TAB_GROUP_BUY) {
            for (NearbyGeneralBubbleFrequencyBean nearbyGeneralBubbleFrequencyBean : (NearbyGeneralBubbleFrequencyBean[]) GrouponBubbleCommonFrequencySetting.LIZIZ.getValue()) {
                if (!C983070ba2.LJ(nearbyGeneralBubbleFrequencyBean)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkShowByBubbleCommonFrequency false: ");
                    sb.append(nearbyGeneralBubbleFrequencyBean);
                    CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb));
                    return false;
                }
            }
            CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "checkShowByBubbleCommonFrequency true:");
            return true;
        }
        for (NearbyGeneralBubbleFrequencyBean nearbyGeneralBubbleFrequencyBean2 : (NearbyGeneralBubbleFrequencyBean[]) NearbyBubbleCommonFrequencySetting.LIZIZ.getValue()) {
            if (!C983070ba2.LJ(nearbyGeneralBubbleFrequencyBean2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkShowByBubbleCommonFrequency false: ");
                sb2.append(nearbyGeneralBubbleFrequencyBean2);
                CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb2));
                return false;
            }
        }
        CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "checkShowByBubbleCommonFrequency true:");
        return true;
    }

    public static boolean LIZLLL(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Keva keva = C1003980c7l.LIZ;
        if (pageType == NearbyPageType.TAB_GROUP_BUY) {
            for (NearbyGeneralBubbleFrequencyBean nearbyGeneralBubbleFrequencyBean : (NearbyGeneralBubbleFrequencyBean[]) GrouponDotCommonFrequencySetting.LIZIZ.getValue()) {
                if (!C983070ba2.LJ(nearbyGeneralBubbleFrequencyBean)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkShowByDotCommonFrequency false: ");
                    sb.append(nearbyGeneralBubbleFrequencyBean);
                    CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb));
                    return false;
                }
            }
            CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "checkShowByDotCommonFrequency true:");
            return true;
        }
        for (NearbyGeneralBubbleFrequencyBean nearbyGeneralBubbleFrequencyBean2 : (NearbyGeneralBubbleFrequencyBean[]) NearbyDotCommonFrequencySetting.LIZIZ.getValue()) {
            if (!C983070ba2.LJ(nearbyGeneralBubbleFrequencyBean2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkShowByDotCommonFrequency false: ");
                sb2.append(nearbyGeneralBubbleFrequencyBean2);
                CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb2));
                return false;
            }
        }
        CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "checkShowByDotCommonFrequency true:");
        return true;
    }
}
