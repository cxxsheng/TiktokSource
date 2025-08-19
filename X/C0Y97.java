package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.NewFaceSticker;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y97, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y97 extends AbstractC873540Y8n implements C0YIS, C0YEE {
    public SearchUser d;
    public SearchUser e;
    public final C0YEC f;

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
        Integer numValueOf;
        SearchUser searchUser = this.d;
        Intrinsics.checkNotNull(searchUser);
        if (searchUser.getUser() != null) {
            SearchUser searchUser2 = this.d;
            Intrinsics.checkNotNull(searchUser2);
            User user = searchUser2.getUser();
            String requestId = null;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (!TextUtils.isEmpty(uid)) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.a.itemView.getContext(), "//user/profile");
                SearchUser searchUser3 = this.d;
                Intrinsics.checkNotNull(searchUser3);
                User user2 = searchUser3.getUser();
                if (user2 != null) {
                    uid2 = user2.getUid();
                } else {
                    uid2 = null;
                }
                smartRouteBuildRoute.withParam("uid", uid2);
                SearchUser searchUser4 = this.d;
                Intrinsics.checkNotNull(searchUser4);
                User user3 = searchUser4.getUser();
                if (user3 != null) {
                    secUid = user3.getSecUid();
                } else {
                    secUid = null;
                }
                smartRouteBuildRoute.withParam("sec_user_id", secUid);
                smartRouteBuildRoute.withParam("enter_from", "general_search");
                SearchUser searchUser5 = this.d;
                Intrinsics.checkNotNull(searchUser5);
                User user4 = searchUser5.getUser();
                if (user4 != null) {
                    numValueOf = Integer.valueOf(user4.getCommerceUserLevel());
                } else {
                    numValueOf = null;
                }
                smartRouteBuildRoute.withParam("profile_enterprise_type", numValueOf);
                SearchUser searchUser6 = this.d;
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

    @Override // X.C0YIS
    public final boolean LLLIIIL(SearchUser searchUser) {
        Intrinsics.checkNotNullParameter(searchUser, "searchUser");
        if (searchUser.cardType() == 3) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y97(C885400Yhb viewHolder) {
        super(viewHolder);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Context context = viewHolder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.f = new C0YEC(context, this);
    }

    @Override // X.C0YIS
    public final void H0(SearchUser card, SearchAdData searchAdData, ItemMobParam itemMobParam) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.d = card;
        Intrinsics.checkNotNull(card);
        List<NewFaceSticker> effectCards = card.getEffectCards();
        if (effectCards == null) {
            effectCards = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(effectCards, "emptyList(...)");
        }
        LJIIJ(effectCards, this.f, itemMobParam);
        C0YEC c0yec = this.f;
        c0yec.getClass();
        c0yec.c = C0G0D.LIZ(card.getEffectCards());
        c0yec.notifyDataSetChanged();
        this.f.getClass();
        this.e = card;
    }

    @Override // X.C0YEE
    public final void LIZIZ(int i, View view, NewFaceSticker newFaceSticker) {
        String name;
        String uid;
        User user;
        if (view == null) {
            return;
        }
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(C1184410gom.LIZ(view));
        searchResultClickMobEventLIZIZ.LJZ("artist");
        searchResultClickMobEventLIZIZ.LJLLJ("art");
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", "click_art");
        String effectId = null;
        if (newFaceSticker != null) {
            name = newFaceSticker.getName();
        } else {
            name = null;
        }
        searchResultClickMobEventLIZIZ.LJLJLJ(name);
        searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(this.c.LJIIZILJ));
        searchResultClickMobEventLIZIZ.LJLJL(Integer.valueOf(i));
        if (newFaceSticker != null) {
            effectId = newFaceSticker.getEffectId();
        }
        searchResultClickMobEventLIZIZ.LJLLILLLL(String.valueOf(effectId));
        SearchUser searchUser = this.e;
        if (searchUser == null || (user = searchUser.getUser()) == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        searchResultClickMobEventLIZIZ.LJLI(uid);
        searchResultClickMobEventLIZIZ.post();
    }

    @Override // X.C0YEE
    public final void LJ(int i, View view, NewFaceSticker newFaceSticker) {
        String uid;
        User user;
        if (view == null) {
            return;
        }
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(C1184410gom.LIZ(view));
        searchResultShowMobEventLIZJ.LJZ("artist");
        searchResultShowMobEventLIZJ.LJLLJ("art");
        searchResultShowMobEventLIZJ.LJLJLJ(newFaceSticker.getName());
        searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(this.c.LJIIZILJ));
        searchResultShowMobEventLIZJ.LJLJL(Integer.valueOf(i));
        searchResultShowMobEventLIZJ.LJLLILLLL(String.valueOf(newFaceSticker.getEffectId()));
        SearchUser searchUser = this.e;
        if (searchUser == null || (user = searchUser.getUser()) == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        searchResultShowMobEventLIZJ.LJLI(uid);
        searchResultShowMobEventLIZJ.post();
    }
}
