package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.aweme.FallCardStruct;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0i3O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231910i3O {
    public final long LIZ = System.currentTimeMillis();
    public long LIZIZ;
    public long LIZJ;
    public FeedItemList LIZLLL;
    public FeedItemList LJ;
    public Throwable LJFF;
    public Map<String, String> LJI;

    public final Map<String, String> LIZ() {
        LogPbBean logPb;
        String imprId;
        String string;
        List<Aweme> items;
        Boolean boolValueOf;
        List<Aweme> items2;
        boolean z;
        FallCardStruct fallCardStruct;
        Integer numValueOf;
        String string2;
        List<Aweme> items3;
        HashMap map = new HashMap();
        if (this.LJFF == null) {
            map.put("action", "outer_chunk_success");
        } else {
            map.put("action", "outer_chunk_fail");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error:");
            Throwable th = this.LJFF;
            Intrinsics.checkNotNull(th);
            sb.append(Reflection.getOrCreateKotlinClass(th.getClass()).getSimpleName());
            sb.append(", sub_status: ");
            sb.append(C2178211A6m.LIZ(this.LJFF));
            map.put("error_msg", StringBuilderCache.release(sb));
        }
        long j = this.LIZIZ;
        String str = "";
        Integer numValueOf2 = null;
        if (j > 0) {
            map.put("tidy_cost_time", String.valueOf(j - this.LIZ));
            FeedItemList feedItemList = this.LIZLLL;
            if (feedItemList != null && (items3 = feedItemList.getItems()) != null) {
                numValueOf = Integer.valueOf(items3.size());
            } else {
                numValueOf = null;
            }
            map.put("need_update_count", String.valueOf(numValueOf));
            FeedItemList feedItemList2 = this.LIZLLL;
            if (feedItemList2 == null || (string2 = Integer.valueOf(feedItemList2.getStatusCode()).toString()) == null) {
                string2 = "";
            }
            map.put("tidy_status_code", string2);
        }
        long j2 = this.LIZJ;
        if (j2 > 0) {
            map.put("cost_time", String.valueOf(j2 - this.LIZ));
            map.put("gap_time", String.valueOf(this.LIZJ - this.LIZIZ));
            FeedItemList feedItemList3 = this.LIZLLL;
            if (feedItemList3 != null && (items = feedItemList3.getItems()) != null) {
                int i = 0;
                for (Aweme aweme : items) {
                    FeedItemList feedItemList4 = this.LJ;
                    if (feedItemList4 != null && (items2 = feedItemList4.getItems()) != null) {
                        if ((items2 instanceof Collection) && items2.isEmpty()) {
                            z = false;
                            boolValueOf = Boolean.valueOf(z);
                        } else {
                            for (Aweme aweme2 : items2) {
                                z = true;
                                if (Intrinsics.areEqual(aweme2.getAid(), aweme.getAid()) && ((fallCardStruct = aweme2.fallCardStruct) == null || !fallCardStruct.isTidy)) {
                                    break;
                                }
                            }
                            z = false;
                            boolValueOf = Boolean.valueOf(z);
                        }
                    } else {
                        boolValueOf = null;
                    }
                    i += Intrinsics.areEqual(boolValueOf, Boolean.TRUE) ? 1 : 0;
                }
                numValueOf2 = Integer.valueOf(i);
            }
            map.put("updated_count", String.valueOf(numValueOf2));
            FeedItemList feedItemList5 = this.LJ;
            if (feedItemList5 == null || (string = Integer.valueOf(feedItemList5.getStatusCode()).toString()) == null) {
                string = "";
            }
            map.put("full_status_code", string);
        }
        FeedItemList feedItemList6 = this.LIZLLL;
        if (feedItemList6 != null && (logPb = feedItemList6.getLogPb()) != null && (imprId = logPb.getImprId()) != null) {
            str = imprId;
        }
        map.put("impr_id", str);
        Map<String, String> map2 = this.LJI;
        if (map2 != null) {
            map.putAll(map2);
        }
        return map;
    }
}
