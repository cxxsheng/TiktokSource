package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y96, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y96 extends AbstractC873540Y8n implements C0YIS, InterfaceC878570YRw {
    public SearchUser d;
    public final C878540YRt e;
    public SearchUser f;

    @Override // X.AbstractC873540Y8n
    public final CharSequence LJIIL() {
        if (C0Y95.LIZIZ(this.d)) {
            return "";
        }
        return "发布作品";
    }

    @Override // X.InterfaceC1220630hlC
    public final void LJII() {
        String uid;
        String uid2;
        String secUid;
        User user;
        String requestId;
        SearchUser searchUser = this.d;
        Intrinsics.checkNotNull(searchUser);
        if (searchUser.getUser() != null) {
            SearchUser searchUser2 = this.d;
            Intrinsics.checkNotNull(searchUser2);
            User user2 = searchUser2.getUser();
            Integer numValueOf = null;
            if (user2 != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            if (!TextUtils.isEmpty(uid)) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.a.itemView.getContext(), "//user/profile");
                SearchUser searchUser3 = this.d;
                Intrinsics.checkNotNull(searchUser3);
                User user3 = searchUser3.getUser();
                if (user3 != null) {
                    uid2 = user3.getUid();
                } else {
                    uid2 = null;
                }
                smartRouteBuildRoute.withParam("uid", uid2);
                SearchUser searchUser4 = this.d;
                Intrinsics.checkNotNull(searchUser4);
                User user4 = searchUser4.getUser();
                String str = "";
                if (user4 == null || (secUid = user4.getSecUid()) == null) {
                    secUid = "";
                }
                smartRouteBuildRoute.withParam("sec_user_id", secUid);
                smartRouteBuildRoute.withParam("enter_from", "general_search");
                SearchUser searchUser5 = this.d;
                Intrinsics.checkNotNull(searchUser5);
                User user5 = searchUser5.getUser();
                if (user5 != null) {
                    numValueOf = Integer.valueOf(user5.getCommerceUserLevel());
                }
                smartRouteBuildRoute.withParam("profile_enterprise_type", numValueOf);
                SearchUser searchUser6 = this.d;
                if (searchUser6 != null && (user = searchUser6.getUser()) != null && (requestId = user.getRequestId()) != null) {
                    str = requestId;
                }
                smartRouteBuildRoute.withParam("enter_from_request_id", str);
                smartRouteBuildRoute.withParam("extra_previous_page_position", "main_head");
                smartRouteBuildRoute.open();
            }
        }
    }

    @Override // X.C0YIS
    public final boolean LLLIIIL(SearchUser searchUser) {
        Intrinsics.checkNotNullParameter(searchUser, "searchUser");
        if (searchUser.cardType() == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y96(C885400Yhb viewHolder) {
        super(viewHolder);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Context context = viewHolder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.e = new C878540YRt(context, this);
    }

    @Override // X.InterfaceC878570YRw
    public final void LIZLLL(int i, Music music) {
        String uid;
        User user;
        View itemView = this.a.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(C1184410gom.LIZ(itemView));
        searchResultShowMobEventLIZJ.LJZ("musician");
        searchResultShowMobEventLIZJ.LJLLJ("music");
        searchResultShowMobEventLIZJ.LJLJLJ(music.getMusicName());
        searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(this.c.LJIIZILJ));
        searchResultShowMobEventLIZJ.LJLJL(Integer.valueOf(i));
        searchResultShowMobEventLIZJ.LJLLILLLL(String.valueOf(Long.valueOf(music.getId())));
        SearchUser searchUser = this.f;
        if (searchUser == null || (user = searchUser.getUser()) == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        searchResultShowMobEventLIZJ.LJLI(uid);
        searchResultShowMobEventLIZJ.post();
    }

    @Override // X.C0YIS
    public final void H0(SearchUser card, SearchAdData searchAdData, ItemMobParam itemMobParam) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.d = card;
        Intrinsics.checkNotNull(card);
        List<Music> musicCards = card.getMusicCards();
        if (musicCards == null) {
            musicCards = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(musicCards, "emptyList(...)");
        }
        LJIIJ(musicCards, this.e, itemMobParam);
        C878540YRt c878540YRt = this.e;
        c878540YRt.getClass();
        c878540YRt.c = C0G0D.LIZ(card.getMusicCards());
        c878540YRt.notifyDataSetChanged();
        this.e.getClass();
        this.f = card;
    }

    @Override // X.InterfaceC878570YRw
    public final void LJFF(int i, Music music, String aladdinButtonType) {
        String musicName;
        String uid;
        User user;
        Intrinsics.checkNotNullParameter(aladdinButtonType, "aladdinButtonType");
        View itemView = this.a.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(C1184410gom.LIZ(itemView));
        searchResultClickMobEventLIZIZ.LJZ("musician");
        searchResultClickMobEventLIZIZ.LJLLJ("music");
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", aladdinButtonType);
        Long lValueOf = null;
        if (music != null) {
            musicName = music.getMusicName();
        } else {
            musicName = null;
        }
        searchResultClickMobEventLIZIZ.LJLJLJ(musicName);
        searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(this.c.LJIIZILJ));
        searchResultClickMobEventLIZIZ.LJLJL(Integer.valueOf(i));
        if (music != null) {
            lValueOf = Long.valueOf(music.getId());
        }
        searchResultClickMobEventLIZIZ.LJLLILLLL(String.valueOf(lValueOf));
        SearchUser searchUser = this.f;
        if (searchUser == null || (user = searchUser.getUser()) == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        searchResultClickMobEventLIZIZ.LJLI(uid);
        searchResultClickMobEventLIZIZ.post();
    }
}
