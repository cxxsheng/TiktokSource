package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mYJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404840mYJ {
    public static final boolean LIZJ(Aweme aweme) {
        long createTime;
        CloseFriendsRelationService closeFriendsRelationService = CloseFriendsRelationService.LIZIZ;
        if (closeFriendsRelationService.LIZ()) {
            if (aweme != null) {
                createTime = aweme.getCreateTime();
            } else {
                createTime = 0;
            }
            if (createTime > closeFriendsRelationService.getOnboardingTimeStamp()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZLLL(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return EzPermission.isAllGranted(AppContextManager.INSTANCE.getApplicationContext(), permission);
    }

    public static final boolean LIZ(View view, C1402430mUQ c1402430mUQ) {
        Aweme aweme;
        if (NoDoubleClickUtils.LIZ(view, 500L)) {
            return false;
        }
        String aid = null;
        if (c1402430mUQ != null) {
            if (c1402430mUQ.LIZJ == null) {
                if (c1402430mUQ != null && (aweme = c1402430mUQ.LIZ) != null) {
                    aid = aweme.getAid();
                }
            } else {
                return true;
            }
        }
        if (TextUtils.isEmpty(aid)) {
            return false;
        }
        return true;
    }

    public static final void LIZIZ(Aweme aweme, Boolean bool, String str) {
        InterfaceC1404030mX0 interfaceC1404030mX0;
        Integer numValueOf;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return;
        }
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            LJ(topActivity, aweme, str);
        } else {
            InterfaceC1403940mWr interfaceC1403940mWrLJJIZ = MomentService.INSTANCE.LJJIZ();
            if (interfaceC1403940mWrLJJIZ != null && (interfaceC1404030mX0 = (InterfaceC1404030mX0) interfaceC1403940mWrLJJIZ.LJLLLL(InterfaceC1404030mX0.class)) != null) {
                interfaceC1404030mX0.LJIJJLI();
            }
            topActivity.finish();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "moment_feed_page");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        User author = aweme.getAuthor();
        String uid = null;
        if (author != null) {
            numValueOf = Integer.valueOf(author.getFollowStatus());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf);
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            uid = author2.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("aweme_type", Integer.valueOf(aweme.getAwemeType()));
        eventMapBuilderNewBuilder.appendParam("is_author", C21629519e6.LJJJJLL(aweme) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("close_friends_relation_tag", C1402410mUO.LIZ(aweme.getAuthorUid()));
        eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilderNewBuilder.appendParam("moment_privacy_status", C1402410mUO.LIZJ(aweme));
        eventMapBuilderNewBuilder.appendParam("tab_name", "moment");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendEnterPersonalPage", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public static final void LJ(Context context, Aweme aweme, String str) {
        String uid;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://user/profile/");
        User author = aweme.getAuthor();
        String secUid = null;
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        smartRouteBuildRoute.withParam("uid", uid);
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            secUid = author2.getSecUid();
        }
        smartRouteBuildRoute.withParam("sec_user_id", secUid);
        smartRouteBuildRoute.withParam("extra_previous_page", "moment_feed_page");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to(ProfileSchemaKey.PREVIOUS_PAGE.getKeyStr(), "moment_feed_page");
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("enter_method", str);
        if (C21629519e6.LJJJZ(aweme)) {
            str2 = "story_social";
        } else {
            str2 = "moment_feed";
        }
        pairArr[2] = TuplesKt.to("tpsa_biz_scene", str2);
        smartRouteBuildRoute.withParam("original_url", C028G.LIZ(MapsKt__MapsKt.mapOf(pairArr)));
        if (C21629519e6.LJJJZ(aweme)) {
            smartRouteBuildRoute.withParam(ProfileSchemaKey.TARGET_LANDING_TAB.getKeyStr(), "38");
        }
        smartRouteBuildRoute.open();
    }
}
