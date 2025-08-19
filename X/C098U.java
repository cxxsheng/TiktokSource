package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.098U, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C098U {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(int i, FragmentActivity fragmentActivity, Aweme aweme, String eventType, String enterMethod) {
        String uid;
        String secUid;
        String vsResultId;
        int type;
        String repostFromGroupId;
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (fragmentActivity == null) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "aweme://user/profile/");
        User author = aweme.getAuthor();
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        smartRouteBuildRoute.withParam("uid", uid);
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            secUid = author2.getSecUid();
        } else {
            secUid = null;
        }
        smartRouteBuildRoute.withParam("sec_user_id", secUid);
        smartRouteBuildRoute.withParam("video_id", aweme.getAid());
        smartRouteBuildRoute.withParam("enter_from", eventType);
        smartRouteBuildRoute.withParam("extra_aweme_type", Integer.valueOf(aweme.getAwemeType()));
        smartRouteBuildRoute.withParam("last_previous_page", eventType);
        smartRouteBuildRoute.withParam("original_url", C028G.LIZ(C1073000dv5.LIZIZ(aweme)));
        smartRouteBuildRoute.open();
        INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
        C1994307ko.b.getClass();
        if (TextUtils.isEmpty(C562730LvQ.LIZ(fragmentActivity).getVsResultId())) {
            vsResultId = C16EO.LIZIZ(aweme);
        } else {
            vsResultId = C562730LvQ.LIZ(fragmentActivity).getVsResultId();
        }
        if (aweme.fromNearbyBar != null && C2401111IsM.LIZIZ.LLILII(aweme)) {
            type = 31;
        } else if (aweme.getRelationLabel() == null) {
            type = -1;
        } else {
            RelationDynamicLabel relationLabel = aweme.getRelationLabel();
            Intrinsics.checkNotNull(relationLabel);
            type = relationLabel.getType();
        }
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        enterPersonalDetailEvent.LJJJJLL(i, aweme);
        enterPersonalDetailEvent.LIZJ = eventType;
        enterPersonalDetailEvent.LLIIJI = eventType;
        enterPersonalDetailEvent.LLII = "click_head";
        enterPersonalDetailEvent.LJJJJI = C562730LvQ.LIZ(fragmentActivity).getScene();
        enterPersonalDetailEvent.LJJLIIIJLLLLLLLZ = C562730LvQ.LIZ(fragmentActivity).getPreviousPage();
        enterPersonalDetailEvent.LJJLJLI = aweme.isForwardAweme() ? 1 : 0;
        String repostFromUserId = "";
        if (!aweme.isForwardAweme()) {
            repostFromGroupId = "";
        } else {
            repostFromGroupId = aweme.getRepostFromGroupId();
        }
        enterPersonalDetailEvent.LJJLL = repostFromGroupId;
        if (aweme.isForwardAweme()) {
            repostFromUserId = aweme.getRepostFromUserId();
        }
        enterPersonalDetailEvent.LJJZ = repostFromUserId;
        boolean zLIZ = iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(aweme);
        String str2 = ProfileManager.VERSION;
        if (!zLIZ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        enterPersonalDetailEvent.LJJJJLI = str;
        enterPersonalDetailEvent.LJJJJJL = iNearbyServiceLIZIZ.LLLLLILLIL().LIZLLL(aweme, TokenCert.Companion.with("bpea-nearby_feed_avatar_turn_enter_personal_get_mob_distance_from_cache"));
        enterPersonalDetailEvent.LJJJJL = iNearbyServiceLIZIZ.getCurrentCityCode();
        C21629519e6.LJJJJLI(aweme);
        enterPersonalDetailEvent.LJJJJLI(fragmentActivity);
        AnonymousClass1087 anonymousClass1087 = IAvatarDecorationViewService.LIZ;
        User author3 = aweme.getAuthor();
        anonymousClass1087.getClass();
        if (!AnonymousClass1087.LIZIZ(author3)) {
            str2 = "0";
        }
        enterPersonalDetailEvent.LJLLLL = str2;
        enterPersonalDetailEvent.LJJJZ = aweme.getAid();
        enterPersonalDetailEvent.LJJIL = C562730LvQ.LIZ(fragmentActivity).getSearchId();
        enterPersonalDetailEvent.LJJIZ = C562730LvQ.LIZ(fragmentActivity).getVsEnterFrom();
        enterPersonalDetailEvent.LJJJ = C562730LvQ.LIZ(fragmentActivity).getVsEntranceType();
        enterPersonalDetailEvent.LJJJI = C562730LvQ.LIZ(fragmentActivity).getVsSessionId();
        enterPersonalDetailEvent.LJJJIL = vsResultId;
        enterPersonalDetailEvent.LJZI = type;
        enterPersonalDetailEvent.LJLJLJ = C562730LvQ.LIZ(fragmentActivity).getFromGroupId();
        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
        InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(fragmentActivity, eventType, aweme.getAid());
        c1067490dmC.getClass();
        enterPersonalDetailEvent.LJIJJ(C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ), new String[0]);
        enterPersonalDetailEvent.LIZLLL("aweme_type", String.valueOf(aweme.getAwemeType()));
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration() > 0) {
            enterPersonalDetailEvent.LIZLLL("interact_video_progress", String.valueOf((((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 1.0f) / ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration()));
        }
        if (C16EO.LJJJJ(eventType) || C16EO.LJJJJ(C562730LvQ.LIZ(fragmentActivity).getPreviousPage())) {
            Map<String, String> mapLIZLLL = C0YR2.LIZLLL(aweme, "enter_personal_detail", eventType);
            enterPersonalDetailEvent.LJ("search_params", GsonUtil.toJson(mapLIZLLL), InterfaceC1992507kW.LIZ);
            enterPersonalDetailEvent.appendExtraParams(mapLIZLLL);
        }
        if (Intrinsics.areEqual("homepage_follow_ecom", eventType) || Intrinsics.areEqual("homepage_ecom_follow", eventType)) {
            enterPersonalDetailEvent.LJJLIIIJILLIZJL = aweme.getRequestId();
        }
        if (C1693080u3D.LJIIJJI(aweme)) {
            ILongVideoPlusService.LIZ.getClass();
            enterPersonalDetailEvent.appendExtraParams(ILongVideoPlusService.Companion.LIZ().LJIJJ(null, aweme, eventType));
        }
        enterPersonalDetailEvent.appendExtraParams(CoCreatorUtils.LIZ(aweme));
        if (MusicCardExtKt.LIZIZ(aweme)) {
            enterPersonalDetailEvent.appendExtraParams(C03BK.LIZ(aweme));
        }
        enterPersonalDetailEvent.appendExtraParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_method", enterMethod)));
        enterPersonalDetailEvent.post();
    }
}
