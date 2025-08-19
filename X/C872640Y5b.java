package X;

import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.EnterPersonalDetailMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C872640Y5b implements InterfaceC868510XvS {
    public AbstractC1023460cdB<?, ?> a;
    public String b;
    public ItemMobParam c;
    public Function0<String> d;

    @Override // X.InterfaceC868510XvS
    public final void LIZIZ(Aweme aweme, List<String> list) {
    }

    @Override // X.InterfaceC868510XvS
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LIZLLL(Aweme aweme, List<User> list, Comment comment, String str, Map<String, Object> map) {
    }

    @Override // X.InterfaceC868510XvS
    public final void LJIIL(Aweme aweme, View view, View view2) {
    }

    @Override // X.InterfaceC868510XvS
    public final void LJIILIIL(View view, View view2, Aweme aweme, User user) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final /* synthetic */ void LJIILJJIL() {
    }

    @Override // X.InterfaceC868510XvS
    public final /* synthetic */ void LJIILL(View view, View view2, Aweme aweme, TextExtraStruct textExtraStruct, Map map) {
    }

    @Override // X.InterfaceC868510XvS
    public final void LJJIFFI(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIIJ(View view, Aweme aweme, boolean z, String str, Map map) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIIJZLJL(Aweme aweme, Comment comment, int i) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIIZI(Aweme aweme) {
    }

    @Override // X.InterfaceC868510XvS
    public final void LJJIJ(Aweme aweme, View view) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final /* synthetic */ void LJJIJIIJI(Aweme aweme, User user, Comment comment, Map map) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final /* synthetic */ void LJJIJL(Aweme aweme, Comment comment, String str, Map map, View view) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJJJI(String str, String str2) {
    }

    @Override // X.InterfaceC868510XvS
    public final AbstractC1023460cdB LJJIJIIJIL() {
        return this.a;
    }

    @Override // X.InterfaceC868510XvS
    public final AbstractC1023460cdB<?, ?> getModel() {
        return this.a;
    }

    @Override // X.InterfaceC868510XvS
    public final void LJI(View view, View view2, Aweme aweme, User user) {
        String str;
        String uid;
        String uid2;
        String str2;
        Integer numValueOf;
        String str3;
        String str4;
        String strInvoke;
        String uid3;
        String uid4;
        int i;
        String secUid;
        if (aweme == null || view2 == null) {
            return;
        }
        EnterPersonalDetailMobEvent enterPersonalDetailMobEvent = new EnterPersonalDetailMobEvent(this.c);
        ItemMobParam itemMobParam = this.c;
        String strInvoke2 = null;
        if (itemMobParam != null) {
            str = itemMobParam.LJII;
        } else {
            str = null;
        }
        enterPersonalDetailMobEvent.LJJIJIIJI(str);
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        enterPersonalDetailMobEvent.LJJI("to_user_id", uid);
        enterPersonalDetailMobEvent.LJJIJIL(aweme.getAid());
        if (user != null) {
            uid2 = user.getUid();
        } else {
            uid2 = null;
        }
        enterPersonalDetailMobEvent.LJJIFFI(uid2);
        ItemMobParam itemMobParam2 = this.c;
        if (itemMobParam2 != null) {
            str2 = itemMobParam2.LJIILLIIL;
        } else {
            str2 = null;
        }
        enterPersonalDetailMobEvent.LJJLIIIJL(str2);
        ItemMobParam itemMobParam3 = this.c;
        if (itemMobParam3 != null) {
            numValueOf = Integer.valueOf(itemMobParam3.LJIIZILJ);
        } else {
            numValueOf = null;
        }
        enterPersonalDetailMobEvent.LJJLIIJ(numValueOf);
        ItemMobParam itemMobParam4 = this.c;
        if (itemMobParam4 != null) {
            str3 = itemMobParam4.LJIIL;
        } else {
            str3 = null;
        }
        enterPersonalDetailMobEvent.LJJLL(str3);
        ItemMobParam itemMobParam5 = this.c;
        if (itemMobParam5 != null) {
            str4 = itemMobParam5.LJIILJJIL;
        } else {
            str4 = null;
        }
        enterPersonalDetailMobEvent.LJJLIIIJ(str4);
        enterPersonalDetailMobEvent.LJLI(aweme.getAid());
        enterPersonalDetailMobEvent.LJJIIZI("dual");
        Function0<String> function0 = this.d;
        if (function0 != null) {
            strInvoke = function0.invoke();
        } else {
            strInvoke = null;
        }
        enterPersonalDetailMobEvent.LJJIIJZLJL(strInvoke);
        boolean z = false;
        enterPersonalDetailMobEvent.LJJIJ(aweme.getDcmInfo(), false);
        enterPersonalDetailMobEvent.post();
        if (user != null && (uid3 = user.getUid()) != null && uid3.length() != 0) {
            Context context = view2.getContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://user/profile/");
            String str5 = "";
            if (user == null || (uid4 = user.getUid()) == null) {
                uid4 = "";
            }
            sb.append(uid4);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, StringBuilderCache.release(sb));
            smartRouteBuildRoute.withParam("enter_from", this.b);
            if (user != null && (secUid = user.getSecUid()) != null) {
                str5 = secUid;
            }
            smartRouteBuildRoute.withParam("sec_user_id", str5);
            smartRouteBuildRoute.withParam("enter_from_request_id", aweme.getRequestId());
            smartRouteBuildRoute.withParam("event_map_json", ProfileMobEvent.LIZIZ(aweme, this.b));
            User author = aweme.getAuthor();
            if (author != null) {
                Boolean isMixUser = author.getIsMixUser();
                Intrinsics.checkNotNullExpressionValue(isMixUser, "getIsMixUser(...)");
                if (isMixUser.booleanValue()) {
                    i = 1;
                } else {
                    i = 2;
                }
                smartRouteBuildRoute.withParam("is_mix_user", i);
            }
            User author2 = aweme.getAuthor();
            if (author2 != null && author2.getFollowStatus() == 0) {
                z = true;
            }
            if (z && Intrinsics.areEqual("homepage_follow", this.b)) {
                smartRouteBuildRoute.withParam("extra_previous_page_position", "content_card_button");
            } else {
                smartRouteBuildRoute.withParam("extra_previous_page_position", "main_head");
            }
            smartRouteBuildRoute.withParam("previous_page", this.b);
            Function0<String> function02 = this.d;
            if (function02 != null) {
                strInvoke2 = function02.invoke();
            }
            EventTrackingUtils.willJumpToNextPage(strInvoke2, view2);
            smartRouteBuildRoute.open();
        }
    }
}
