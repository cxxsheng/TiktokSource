package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399660Fez {
    @JvmStatic
    public static final void LIZ(Aweme aweme, Aweme aweme2) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme2 == null) {
            return;
        }
        aweme.trendsEventTrack = aweme2.trendsEventTrack;
        List<TrendsInfo> list = aweme2.trendsInfos;
        if (list != null && !list.isEmpty()) {
            List<TrendsInfo> list2 = aweme.trendsInfos;
            if (list2 != null && !list2.isEmpty()) {
                aweme.trendsInfos = list;
                TrendsInfo trendsInfo = list.get(0);
                TrendsInfo trendsInfo2 = list2.get(0);
                Intrinsics.checkNotNull(trendsInfo);
                Intrinsics.checkNotNull(trendsInfo2);
                if (trendsInfo.id == trendsInfo2.id && ((str = trendsInfo.trackPassThrough) == null || str.length() == 0)) {
                    trendsInfo.trackPassThrough = trendsInfo2.trackPassThrough;
                }
                int i = aweme2.flashMobTrends;
                if (i > 0) {
                    aweme.flashMobTrends = i;
                    return;
                }
                return;
            }
            aweme.trendsInfos = list;
            int i2 = aweme2.flashMobTrends;
            if (i2 > 0) {
                aweme.flashMobTrends = i2;
            }
        }
    }
}
