package X;

import android.text.TextUtils;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y94, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y94 extends SearchAwemeCardViewHolder implements C0YIS {
    public SearchUser g;

    @Override // com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder
    public final String LJIILL() {
        return UGCMonitor.TYPE_VIDEO;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder
    public final boolean LJIJJ() {
        return true;
    }

    @Override // X.AbstractC873540Y8n
    public final CharSequence LJIIL() {
        if (C0Y95.LIZIZ(this.g)) {
            return "";
        }
        return "发布作品";
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder
    public final int getRank() {
        SearchUser searchUser = this.g;
        if (searchUser != null) {
            return searchUser.rank;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder
    public final String LJIILLIIL() {
        User user;
        String uid;
        SearchUser searchUser = this.g;
        if (searchUser == null || (user = searchUser.getUser()) == null || (uid = user.getUid()) == null) {
            return "";
        }
        return uid;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder, X.InterfaceC1220630hlC
    public final void LJII() {
        String uid;
        String uid2;
        String secUid;
        Integer numValueOf;
        SearchUser searchUser = this.g;
        Intrinsics.checkNotNull(searchUser);
        if (searchUser.getUser() != null) {
            SearchUser searchUser2 = this.g;
            Intrinsics.checkNotNull(searchUser2);
            User user = searchUser2.getUser();
            String requestId = null;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (!TextUtils.isEmpty(uid)) {
                SearchAdData searchAdData = this.e;
                if (searchAdData != null) {
                    C19818112Zc c19818112ZcLIZ = C21400218iD.LIZIZ().LIZ("result_ad", "otherclick", String.valueOf(searchAdData.id), searchAdData.logExtra, null, null);
                    c19818112ZcLIZ.LIZLLL("slide", "refer");
                    c19818112ZcLIZ.LJIIIZ();
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.a.itemView.getContext(), "//user/profile");
                SearchUser searchUser3 = this.g;
                Intrinsics.checkNotNull(searchUser3);
                User user2 = searchUser3.getUser();
                if (user2 != null) {
                    uid2 = user2.getUid();
                } else {
                    uid2 = null;
                }
                smartRouteBuildRoute.withParam("uid", uid2);
                SearchUser searchUser4 = this.g;
                Intrinsics.checkNotNull(searchUser4);
                User user3 = searchUser4.getUser();
                if (user3 != null) {
                    secUid = user3.getSecUid();
                } else {
                    secUid = null;
                }
                smartRouteBuildRoute.withParam("sec_user_id", secUid);
                smartRouteBuildRoute.withParam("enter_from", "general_search");
                SearchUser searchUser5 = this.g;
                Intrinsics.checkNotNull(searchUser5);
                User user4 = searchUser5.getUser();
                if (user4 != null) {
                    numValueOf = Integer.valueOf(user4.getCommerceUserLevel());
                } else {
                    numValueOf = null;
                }
                smartRouteBuildRoute.withParam("profile_enterprise_type", numValueOf);
                SearchUser searchUser6 = this.g;
                Intrinsics.checkNotNull(searchUser6);
                User user5 = searchUser6.getUser();
                if (user5 != null) {
                    requestId = user5.getRequestId();
                }
                smartRouteBuildRoute.withParam("enter_from_request_id", requestId);
                smartRouteBuildRoute.withParam("extra_previous_page_position", "main_head");
                smartRouteBuildRoute.open();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y94(C885400Yhb viewHolder) {
        super(viewHolder);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    @Override // X.C0YIS
    public final boolean LLLIIIL(SearchUser searchUser) {
        Intrinsics.checkNotNullParameter(searchUser, "searchUser");
        if (searchUser.cardType() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C0YIS
    public final void H0(SearchUser card, SearchAdData searchAdData, ItemMobParam itemMobParam) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.g = card;
        List<Aweme> awemeCards = card.getAwemeCards();
        if (awemeCards == null) {
            awemeCards = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(awemeCards, "emptyList(...)");
        }
        LJIILJJIL(awemeCards, searchAdData, itemMobParam);
    }
}
