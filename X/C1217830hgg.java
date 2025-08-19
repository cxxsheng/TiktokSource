package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.entrance.detailpage.DetailPageFromCommoditySettings;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hgg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217830hgg {
    @JvmStatic
    public static final boolean LIZIZ(String str) {
        List list;
        if (!LIZ(str) && ((list = (List) DetailPageFromCommoditySettings.LIZJ.getValue()) == null || !CollectionsKt___CollectionsKt.contains(list, str))) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final String LIZLLL(FeedParam feedParam) {
        String eventType;
        String str;
        if (feedParam != null) {
            eventType = feedParam.getEventType();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual(eventType, "life_dual_idpt")) {
            str = "life_dual_idpt_video_detail";
        } else {
            str = "homepage_fresh_video_detail";
        }
        if (Intrinsics.areEqual(eventType, "homepage_life")) {
            return "homepage_life_video_detail";
        }
        return str;
    }

    @JvmStatic
    public static final boolean LIZ(String str) {
        if (!Intrinsics.areEqual(str, "search_order_center") && !Intrinsics.areEqual(str, "search_good_things") && !Intrinsics.areEqual(str, "xtab_homepage_video") && !Intrinsics.areEqual(str, "order_center_video") && !Intrinsics.areEqual(str, "search_hybrid_product_channel") && !Intrinsics.areEqual(str, "search_ecommerce")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final String LJ(FeedParam feedParam) {
        String str;
        String eventType = null;
        if (feedParam != null) {
            eventType = feedParam.getEventType();
        }
        if ((!Intrinsics.areEqual(eventType, "life_dual_idpt") && !Intrinsics.areEqual(eventType, "homepage_life")) || (str = feedParam.getLogExtra().get("previous_enter_from")) == null || TextUtils.isEmpty(str)) {
            return "video_detail";
        }
        return str;
    }

    @JvmStatic
    public static final boolean LIZJ(FeedParam feedParam) {
        String eventType;
        String enterMethodValue = null;
        if (feedParam != null) {
            eventType = feedParam.getEventType();
            enterMethodValue = feedParam.getEnterMethodValue();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual(eventType, "general_search") || Intrinsics.areEqual(eventType, "search_result") || Intrinsics.areEqual(eventType, "search_result_live")) {
            if (Intrinsics.areEqual(enterMethodValue, "live_cell_cover") || Intrinsics.areEqual(enterMethodValue, "live_cover") || Intrinsics.areEqual(enterMethodValue, "live_cell")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
