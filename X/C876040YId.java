package X;

import android.app.Activity;
import android.content.res.Resources;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.discover.adapter.SearchSquareAdapter;
import com.ss.android.ugc.aweme.discover.mob.SearchResultStatistics;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestUser;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.EnterPersonalDetailMobEvent;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C876040YId extends AbstractC878390YRe implements C0YIW {
    public Activity LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C876040YId(SearchSquareAdapter<?> adapter) {
        super(adapter);
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // X.AbstractC878390YRe
    public final RecyclerView.ViewHolder LJI(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZIZ = ViewUtils.getActivity(parent);
        int i = C0YII.y;
        return new C0YII(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d30c3, parent), this);
    }

    @Override // X.C0YIW
    public final void LIZLLL(User user) {
        String str;
        Intrinsics.checkNotNullParameter(user, "user");
        if (user.getFollowStatus() == 0) {
            FollowUserEvent followUserEvent = new FollowUserEvent("follow");
            followUserEvent.LIZJ = "search_for_you_list";
            String uid = user.getUid();
            followUserEvent.LJJJLL = uid;
            followUserEvent.LLFII = uid;
            followUserEvent.post();
        } else {
            FollowUserEvent followUserEvent2 = new FollowUserEvent("follow_cancel");
            followUserEvent2.LIZJ = "search_for_you_list";
            String uid2 = user.getUid();
            followUserEvent2.LJJJLL = uid2;
            followUserEvent2.LLFII = uid2;
            followUserEvent2.post();
        }
        if (user.getFollowStatus() == 0) {
            str = "search_follow";
        } else {
            str = "search_follow_cancel";
        }
        SearchResultStatistics searchResultStatistics = SearchResultStatistics.INSTANCE;
        String uid3 = user.getUid();
        if (uid3 == null) {
            uid3 = "";
        }
        searchResultStatistics.sendFollowEvent(new C1191630h0Q(str, uid3, "search_for_you_list", null, false, 120));
    }

    @Override // X.C0YIW
    public final void LIZIZ(int i, User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (this.LIZIZ == null) {
            return;
        }
        EnterPersonalDetailMobEvent enterPersonalDetailMobEvent = new EnterPersonalDetailMobEvent(null);
        enterPersonalDetailMobEvent.LJJIJIIJI("search_for_you_list");
        enterPersonalDetailMobEvent.LJJI("to_user_id", user.getUid());
        enterPersonalDetailMobEvent.LJJI("relation_tag", String.valueOf(user.getFollowStatus()));
        enterPersonalDetailMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(user.getRequestId()));
        enterPersonalDetailMobEvent.LJJLIIIJLJLI(Integer.valueOf(LJ(user)));
        enterPersonalDetailMobEvent.post();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZIZ, "//user/profile");
        smartRouteBuildRoute.withParam("uid", user.getUid());
        smartRouteBuildRoute.withParam("sec_user_id", user.getSecUid());
        smartRouteBuildRoute.withParam("enter_from", "search_for_you_list");
        smartRouteBuildRoute.withParam("profile_enterprise_type", user.getCommerceUserLevel());
        smartRouteBuildRoute.withParam("extra_previous_page_position", "main_head");
        smartRouteBuildRoute.open();
    }

    @Override // X.AbstractC878390YRe
    public final void LJFF(List<? extends Object> items, int i, RecyclerView.ViewHolder holder, List<Object> payloads) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Object obj = items.get(i);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.suggest.SuggestUser");
        SuggestUser suggestUser = (SuggestUser) obj;
        C0YII c0yii = (C0YII) holder;
        c0yii.getClass();
        if (suggestUser != null && suggestUser.LIZ() != null) {
            SearchUser searchUser = new SearchUser();
            searchUser.setUser(suggestUser.LIZ());
            c0yii.s2(searchUser);
        }
    }
}
