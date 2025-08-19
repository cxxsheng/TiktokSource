package X;

import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0XA6, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XA6 {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(Aweme aweme) {
        Long lValueOf;
        ExtraInfoModel extraInfoModel;
        String aid = null;
        if (aweme != null && (extraInfoModel = aweme.getExtraInfoModel()) != null) {
            lValueOf = Long.valueOf(extraInfoModel.getDanmakuDensity());
        } else {
            lValueOf = null;
        }
        long j = C0XA7.LIZ;
        List listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new Long[]{lValueOf, Long.valueOf(j)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOfNotNull) {
            if (((Number) obj).longValue() >= 0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Long lValueOf2 = Long.valueOf(((Number) it.next()).longValue());
            while (it.hasNext()) {
                Long lValueOf3 = Long.valueOf(((Number) it.next()).longValue());
                if (lValueOf2.compareTo(lValueOf3) > 0) {
                    lValueOf2 = lValueOf3;
                }
            }
            if (lValueOf2 != null) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_fetch_report_limit", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("danmaku_density", String.valueOf(lValueOf2.longValue()))), "com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuSmartClientUtil", "com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuSmartClientUtil", "getLimit", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)J", "0");
                if (lValueOf2.longValue() == 0) {
                    StringBuilder sb = new StringBuilder("danmakuDensity is 0, would skip loading. aid: ");
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                    sb.append(aid);
                    sb.append(" local: ");
                    sb.append(j);
                    sb.append(", remote: ");
                    sb.append(lValueOf);
                    CrashlyticsWrapper.log(5, "danmaku", sb.toString());
                    TerminalMonitor.monitorStatusRate("danmaku_local_zero_density", 0, new JSONObject());
                }
                return lValueOf2.longValue();
            }
            return -1L;
        }
        return -1L;
    }
}
