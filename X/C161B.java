package X;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.router.RouteIntent;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailBizType;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.161B, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C161B {
    public static final NearbyHotRankPoiStruct LIZIZ(Aweme aweme) {
        PoiBizStruct poiBizStruct;
        if (aweme != null && (poiBizStruct = aweme.getPoiBizStruct()) != null) {
            return poiBizStruct.getNearbyHotRankInfo();
        }
        return null;
    }

    public static final NearbyUgcDetailBizType LIZLLL(FeedParam feedParam) {
        NearbyUgcDetailFeedParam nearbyUgcDetailFeedParam;
        NearbyUgcDetailBizType bizType;
        Intrinsics.checkNotNullParameter(feedParam, "<this>");
        if (!(feedParam instanceof NearbyUgcDetailFeedParam) || (nearbyUgcDetailFeedParam = (NearbyUgcDetailFeedParam) feedParam) == null || (bizType = nearbyUgcDetailFeedParam.getBizType()) == null) {
            return NearbyUgcDetailBizType.COMMON;
        }
        return bizType;
    }

    public static final String LIZJ(RouteIntent routeIntent, String key) {
        Bundle extras;
        String stringExtra;
        Intrinsics.checkNotNullParameter(routeIntent, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intent extra = routeIntent.getExtra();
        if (extra == null || (stringExtra = extra.getStringExtra(key)) == null) {
            Intent extra2 = routeIntent.getExtra();
            if (extra2 != null && (extras = extra2.getExtras()) != null) {
                return extras.getString(key);
            }
            return null;
        }
        return stringExtra;
    }

    public static final void LIZ(List<Aweme> list, List<Aweme> resList) {
        Integer totalIndex;
        Object next;
        Integer currentIndex;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(resList, "resList");
        for (Aweme newAweme : resList) {
            Iterator<T> it = list.iterator();
            while (true) {
                totalIndex = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Aweme) next).getAid(), newAweme.getAid())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Aweme aweme = (Aweme) next;
            if (aweme == null) {
                list.add(newAweme);
            } else {
                Intrinsics.checkNotNullParameter(newAweme, "newAweme");
                NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ = LIZIZ(aweme);
                if (nearbyHotRankPoiStructLIZIZ != null) {
                    NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ2 = LIZIZ(newAweme);
                    if (nearbyHotRankPoiStructLIZIZ2 != null) {
                        currentIndex = nearbyHotRankPoiStructLIZIZ2.getCurrentIndex();
                    } else {
                        currentIndex = null;
                    }
                    nearbyHotRankPoiStructLIZIZ.setCurrentIndex(currentIndex);
                }
                NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ3 = LIZIZ(aweme);
                if (nearbyHotRankPoiStructLIZIZ3 != null) {
                    NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ4 = LIZIZ(newAweme);
                    if (nearbyHotRankPoiStructLIZIZ4 != null) {
                        totalIndex = nearbyHotRankPoiStructLIZIZ4.getTotalIndex();
                    }
                    nearbyHotRankPoiStructLIZIZ3.setTotalIndex(totalIndex);
                }
            }
        }
    }
}
