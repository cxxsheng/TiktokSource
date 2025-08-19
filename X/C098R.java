package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.098R, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C098R extends C1225190hsY {
    public final void LJJJLL() {
        String authorUid;
        String secUid;
        String aid;
        int enterpriseType;
        String str;
        Aweme aweme;
        User author;
        Aweme aweme2 = LJJIZ().getAweme();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getQContext().context(), "aweme://user/profile/");
        String str2 = "";
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        smartRouteBuildRoute.withParam("uid", authorUid);
        if (aweme2 == null || (author = aweme2.getAuthor()) == null || (secUid = author.getSecUid()) == null) {
            secUid = "";
        }
        smartRouteBuildRoute.withParam("sec_user_id", secUid);
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        smartRouteBuildRoute.withParam("video_id", aid);
        String eventType = LJJIZ().getEventType();
        if (eventType == null) {
            eventType = "";
        }
        smartRouteBuildRoute.withParam("enter_from", eventType);
        int awemeType = 0;
        if (aweme2 != null) {
            enterpriseType = aweme2.getEnterpriseType();
        } else {
            enterpriseType = 0;
        }
        smartRouteBuildRoute.withParam("profile_enterprise_type", enterpriseType);
        if (aweme2 != null) {
            awemeType = aweme2.getAwemeType();
        }
        smartRouteBuildRoute.withParam("extra_aweme_type", awemeType);
        DetailPagePanelParams detailPagePanelParams = this.q;
        if (detailPagePanelParams == null || (str = detailPagePanelParams.c) == null) {
            str = "";
        }
        smartRouteBuildRoute.withParam("enter_method", str);
        String eventType2 = LJJIZ().getEventType();
        if (eventType2 == null) {
            eventType2 = "";
        }
        smartRouteBuildRoute.withParam("last_previous_page", eventType2);
        smartRouteBuildRoute.withParam("original_url", C028G.LIZ(C1073000dv5.LIZIZ(aweme2)));
        Intrinsics.checkNotNull(aweme2);
        if (MusicCardExtKt.LIZIZ(aweme2)) {
            smartRouteBuildRoute.withParam("tab_type", 3);
        }
        if (RelationService.INSTANCE.isAwemeFamiliar(aweme2)) {
            smartRouteBuildRoute.withParam("extra_previous_page_position", "friend_video_mention");
            smartRouteBuildRoute.withParam("extra_follow_from_familiar_path", 3);
        } else {
            smartRouteBuildRoute.withParam("extra_follow_from_familiar_path", 1);
        }
        smartRouteBuildRoute.open();
        DetailPagePanelParams detailPagePanelParams2 = this.q;
        if (detailPagePanelParams2 != null && (aweme = detailPagePanelParams2.getAweme()) != null) {
            EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
            enterPersonalDetailEvent.LJJJJLL(detailPagePanelParams2.getPageType(), aweme);
            String eventType3 = detailPagePanelParams2.getEventType();
            enterPersonalDetailEvent.LIZJ = eventType3;
            enterPersonalDetailEvent.LLIIJI = eventType3;
            enterPersonalDetailEvent.LJJJJIZL(detailPagePanelParams2.c);
            String aid2 = aweme.getAid();
            if (aid2 != null) {
                str2 = aid2;
            }
            enterPersonalDetailEvent.LJJJZ = str2;
            enterPersonalDetailEvent.LJJLI = aweme.getAuthorUid();
            enterPersonalDetailEvent.LJ("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()), InterfaceC1992507kW.LIZ);
            if (MusicCardExtKt.LIZIZ(aweme)) {
                enterPersonalDetailEvent.appendExtraParams(C03BK.LIZ(aweme));
            }
            enterPersonalDetailEvent.post();
        }
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        User author;
        User author2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJJIL(view, qModel);
        Aweme aweme = LJJIZ().getAweme();
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            getQuery().LJJ(new ALambdaS529S0200000_4(this, author2, 39));
        }
        Aweme aweme2 = LJJIZ().getAweme();
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            String strLIZIZ = UserNameUtils.LIZIZ(author, "");
            if (C16ZJ.LIZLLL(LJJIZ().getAweme())) {
                getQuery().LJIIJ(R.id.gg8).LJJIJLIJ(8);
                AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.gg9);
                asyncQueryLJIIJ.LJJIII(strLIZIZ);
                asyncQueryLJIIJ.LJJIIJ(C2369521HiV.LIZJ.LIZ());
                asyncQueryLJIIJ.LJFF(new ACListenerS40S0100000_2(this, 2073));
                getQuery().LJIIJ(R.id.ggm).LJJIJLIJ(0);
                return;
            }
            AsyncQuery asyncQueryLJIIJ2 = getQuery().LJIIJ(R.id.gg8);
            asyncQueryLJIIJ2.LJJIII(strLIZIZ);
            asyncQueryLJIIJ2.LJJIIJ(C2369521HiV.LIZJ.LIZ());
            asyncQueryLJIIJ2.LJFF(new ACListenerS40S0100000_2(this, 2074));
        }
    }
}
