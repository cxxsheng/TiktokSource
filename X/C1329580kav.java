package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailViewModel;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kav, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329580kav {
    public final View LIZ;
    public final boolean LIZIZ;
    public final ChallengeDetailParam LIZJ;
    public boolean LIZLLL;

    public C1329580kav(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LIZIZ = true;
        Context context = itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.LIZJ = ((TopicDetailViewModel) ViewModelProviders.of((FragmentActivity) context).get(TopicDetailViewModel.class)).Zk1().getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0498  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final com.ss.android.ugc.aweme.topic.container.card.data.TopicHeaderDetailCardStruct r22) {
        /*
            Method dump skipped, instructions count: 1181
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1329580kav.LIZIZ(com.ss.android.ugc.aweme.topic.container.card.data.TopicHeaderDetailCardStruct):void");
    }

    public final void LIZJ(Challenge challenge, boolean z) {
        String str;
        String str2;
        String queryParameter = Uri.parse(Uri.parse(challenge.getBaikeSchema()).getQueryParameter("url")).getQueryParameter("doc_id");
        String str3 = null;
        if (z) {
            str = "challenge_baike_show";
        } else {
            str = "challenge_baike_click";
        }
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("enter_from", "challenge");
        pairArr[1] = TuplesKt.to("tag_id", challenge.getCid());
        pairArr[2] = TuplesKt.to("doc_id", queryParameter);
        pairArr[3] = TuplesKt.to("hashtag", challenge.getChallengeName());
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ItemMobParam itemMobParamLIZ = C873730Y9g.LIZ(context, null);
        if (itemMobParamLIZ != null) {
            str2 = itemMobParamLIZ.LJJJJZI;
        } else {
            str2 = null;
        }
        pairArr[4] = TuplesKt.to("challenge_session_id", str2);
        Context context2 = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ItemMobParam itemMobParamLIZ2 = C873730Y9g.LIZ(context2, null);
        if (itemMobParamLIZ2 != null) {
            str3 = itemMobParamLIZ2.LJIJJ;
        }
        pairArr[5] = TuplesKt.to("previous_page", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.topic.ui.viewholder.TopicDetailDescViewHolder", "com.ss.android.ugc.aweme.topic.ui.viewholder.TopicDetailDescViewHolder", "sendShowOrClickMob", "(Lcom/ss/android/ugc/aweme/discover/model/Challenge;Z)V", "0");
    }

    public final void LIZ(User user, Challenge challenge, boolean z) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "challenge");
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
        if (z) {
            str = "click_challenge_name";
        } else {
            str = "click_name";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("tag_id", challenge.getCid());
        eventMapBuilderNewBuilder.appendStagingFlag();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.topic.ui.viewholder.TopicDetailDescViewHolder", "com.ss.android.ugc.aweme.topic.ui.viewholder.TopicDetailDescViewHolder", "attrClick", "(Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/discover/model/Challenge;Z)V", "0");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.getContext(), "aweme://user/profile/");
        smartRouteBuildRoute.withParam("uid", user.getUid());
        smartRouteBuildRoute.withParam("sec_user_id", user.getSecUid());
        smartRouteBuildRoute.open();
    }
}
