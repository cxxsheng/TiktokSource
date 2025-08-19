package X;

import com.bytedance.android.ug.Log;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.exp.PlayletFeedInsertAdExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.playlet.FeedAdPlayletExtraInfo;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697690uAe {
    public static final Map<String, C1697700uAf> LIZ = new LinkedHashMap();
    public static final IAwemeService LIZIZ = AwemeService.LJIJI();

    public static Aweme LIZ(Aweme currentAweme) {
        String nextAid;
        Intrinsics.checkNotNullParameter(currentAweme, "currentAweme");
        if (!currentAweme.isSeriesContinueAdAweme()) {
            return null;
        }
        IAwemeService iAwemeService = LIZIZ;
        FeedAdPlayletExtraInfo feedAdPlayletExtraInfo = currentAweme.getFeedAdPlayletExtraInfo();
        if (feedAdPlayletExtraInfo != null) {
            nextAid = feedAdPlayletExtraInfo.getNextAid();
        } else {
            nextAid = null;
        }
        Aweme awemeById = iAwemeService.getAwemeById(nextAid);
        if (awemeById == null) {
            return null;
        }
        return awemeById;
    }

    public static Aweme LIZIZ(Aweme currentAweme) {
        String prevAid;
        Intrinsics.checkNotNullParameter(currentAweme, "currentAweme");
        if (!currentAweme.isSeriesContinueAdAweme()) {
            return null;
        }
        IAwemeService iAwemeService = LIZIZ;
        FeedAdPlayletExtraInfo feedAdPlayletExtraInfo = currentAweme.getFeedAdPlayletExtraInfo();
        if (feedAdPlayletExtraInfo != null) {
            prevAid = feedAdPlayletExtraInfo.getPrevAid();
        } else {
            prevAid = null;
        }
        Aweme awemeById = iAwemeService.getAwemeById(prevAid);
        if (awemeById == null) {
            return null;
        }
        return awemeById;
    }

    public static void LIZJ(String eventType, Aweme aweme, int i) {
        C1697700uAf c1697700uAf;
        Map<String, List<C1697720uAh>> map;
        String seriesId;
        int iLIZ;
        boolean z;
        Object next;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Log.i("PlayletFeedInsertAdUtil", "justBeforeReplace");
        if (aweme != null && PlayletFeedInsertAdExp.LIZIZ().LIZ() != 1 && (c1697700uAf = (C1697700uAf) ((LinkedHashMap) LIZ).get(eventType)) != null && (map = c1697700uAf.LIZ) != null) {
            Object obj = null;
            if (aweme.isSeriesAweme()) {
                SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
                if (seriesStructV2 != null && (seriesId = seriesStructV2.seriesId) != null && seriesId.length() > 0) {
                    iLIZ = PlayletFeedInsertAdExp.LIZIZ().LIZ() - 1;
                    z = false;
                } else {
                    return;
                }
            } else if (aweme.isSeriesContinueAdAweme()) {
                FeedAdPlayletExtraInfo feedAdPlayletExtraInfo = aweme.getFeedAdPlayletExtraInfo();
                if (feedAdPlayletExtraInfo != null && (seriesId = feedAdPlayletExtraInfo.getSeriesId()) != null && seriesId.length() > 0) {
                    iLIZ = PlayletFeedInsertAdExp.LIZIZ().LIZ();
                    z = true;
                } else {
                    return;
                }
            } else {
                Log.i("PlayletFeedInsertAdUtil", "justBeforeReplace, next is not series or ad");
                return;
            }
            List<C1697720uAh> list = map.get(seriesId);
            if (list == null) {
                Log.i("PlayletFeedInsertAdUtil", "justBeforeReplace, no seriesId record, init record");
                map.put(seriesId, CollectionsKt__CollectionsKt.mutableListOf(new C1697720uAh(i, iLIZ)));
                return;
            }
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C1697720uAh) next).LIZ == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1697720uAh c1697720uAh = (C1697720uAh) next;
            if (c1697720uAh != null) {
                if (z) {
                    c1697720uAh.LIZIZ = iLIZ;
                } else {
                    c1697720uAh.LIZIZ--;
                }
                Log.i("PlayletFeedInsertAdUtil", "justBeforeReplace, remain to ad modified to: " + c1697720uAh.LIZIZ);
                return;
            }
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((C1697720uAh) next2).LIZ == i + 1) {
                    obj = next2;
                    break;
                }
            }
            C1697720uAh c1697720uAh2 = (C1697720uAh) obj;
            if (c1697720uAh2 != null) {
                if (z) {
                    c1697720uAh2.LIZIZ = iLIZ;
                } else {
                    c1697720uAh2.LIZIZ--;
                }
                Log.i("PlayletFeedInsertAdUtil", "justBeforeReplace, index-1 record, remain to ad modified to: " + c1697720uAh2.LIZIZ);
                return;
            }
            Log.i("PlayletFeedInsertAdUtil", "justBeforeReplace, target pos no record, init record");
            list.add(new C1697720uAh(i, iLIZ));
        }
    }
}
