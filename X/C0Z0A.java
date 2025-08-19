package X;

import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.mob.SearchFeedbackClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchFeedbackShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchNoResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchNoResultShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickCartMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowCartMobEvent;
import com.ss.android.ugc.aweme.utils.GsonUtil;

/* renamed from: X.0Z0A, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z0A {
    public static final void LIZ(String str, String str2, String str3) {
        String str4;
        SearchResultClickCartMobEvent searchResultClickCartMobEvent = new SearchResultClickCartMobEvent();
        searchResultClickCartMobEvent.LJJI("token_type", "cart");
        searchResultClickCartMobEvent.LJJI("is_aladdin", "0");
        searchResultClickCartMobEvent.LJJZ(str3);
        searchResultClickCartMobEvent.LJJLL(str2);
        searchResultClickCartMobEvent.LJJIJIIJI(str);
        LogPbBean logPbBean = new LogPbBean();
        if (str2 == null) {
            str4 = "";
        } else {
            str4 = str2;
        }
        logPbBean.setImprId(str4);
        searchResultClickCartMobEvent.LJJI("log_pb", GsonUtil.toJson(logPbBean));
        searchResultClickCartMobEvent.LJJI("impr_id", str2);
        searchResultClickCartMobEvent.post();
    }

    public static final void LJ(String str, String str2, String str3) {
        String str4;
        SearchResultShowCartMobEvent searchResultShowCartMobEvent = new SearchResultShowCartMobEvent();
        searchResultShowCartMobEvent.LJJI("token_type", "cart");
        searchResultShowCartMobEvent.LJJI("is_aladdin", "0");
        searchResultShowCartMobEvent.LJJZ(str3);
        searchResultShowCartMobEvent.LJJLL(str2);
        searchResultShowCartMobEvent.LJJIJIIJI(str);
        LogPbBean logPbBean = new LogPbBean();
        if (str2 == null) {
            str4 = "";
        } else {
            str4 = str2;
        }
        logPbBean.setImprId(str4);
        searchResultShowCartMobEvent.LJJI("log_pb", GsonUtil.toJson(logPbBean));
        searchResultShowCartMobEvent.LJJI("impr_id", str2);
        searchResultShowCartMobEvent.post();
    }

    public static final void LIZIZ(String str, String str2, String str3, String str4) {
        SearchFeedbackClickMobEvent searchFeedbackClickMobEvent = new SearchFeedbackClickMobEvent();
        searchFeedbackClickMobEvent.LJJZ(str3);
        searchFeedbackClickMobEvent.LJJLL(str2);
        searchFeedbackClickMobEvent.LJJLIIIJ(str2);
        searchFeedbackClickMobEvent.LJJIJIIJI(str);
        searchFeedbackClickMobEvent.LJJI("task_id", str4);
        searchFeedbackClickMobEvent.post();
    }

    public static final void LIZJ(String str, String str2, String str3, String str4) {
        SearchNoResultClickMobEvent searchNoResultClickMobEvent = new SearchNoResultClickMobEvent();
        searchNoResultClickMobEvent.LJJIJIIJI(str);
        searchNoResultClickMobEvent.LJJZ(str3);
        searchNoResultClickMobEvent.LJJLL(str2);
        searchNoResultClickMobEvent.LJJLIIIJ(str2);
        searchNoResultClickMobEvent.LJJI("result_type", str4);
        searchNoResultClickMobEvent.post();
    }

    public static final void LIZLLL(String str, String str2, String str3, String str4) {
        SearchNoResultShowMobEvent searchNoResultShowMobEvent = new SearchNoResultShowMobEvent();
        searchNoResultShowMobEvent.LJJIJIIJI(str);
        searchNoResultShowMobEvent.LJJZ(str3);
        searchNoResultShowMobEvent.LJJLL(str2);
        searchNoResultShowMobEvent.LJJLIIIJ(str2);
        searchNoResultShowMobEvent.LJJI("result_type", str4);
        searchNoResultShowMobEvent.post();
    }

    public static final void LJFF(String str, String str2, String str3, String str4) {
        SearchFeedbackShowMobEvent searchFeedbackShowMobEvent = new SearchFeedbackShowMobEvent();
        searchFeedbackShowMobEvent.LJJZ(str3);
        searchFeedbackShowMobEvent.LJJLL(str2);
        searchFeedbackShowMobEvent.LJJLIIIJ(str2);
        searchFeedbackShowMobEvent.LJJIJIIJI(str);
        searchFeedbackShowMobEvent.LJJI("task_id", str4);
        searchFeedbackShowMobEvent.post();
    }
}
