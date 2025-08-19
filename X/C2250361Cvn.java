package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.interaction.mention.feed.model.MentionFeedDataExtension;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.MentionFeedComponentExtension;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.MentionFeedUIExtension;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250361Cvn {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "" : "online_board_cell" : "mention_feed_list" : "notification_message";
    }

    public static void LIZ(int i, Bundle bundle) {
        bundle.putInt("page_type", 32000);
        bundle.putBoolean("hide_top_bar", true);
        bundle.putInt("mention_feed_entrance_type", i);
        bundle.putString("mention_play_method", LIZIZ(i));
        bundle.putString("enter_from", "message");
    }

    public static void LIZJ(Context context, Bundle bundle, String str, User fromUser, String str2, int i) {
        String str3;
        List<String> insertAidList;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(fromUser, "fromUser");
        LIZ(i, bundle);
        String str4 = "";
        if (TextUtils.isEmpty(str)) {
            insertAidList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            insertAidList = CollectionsKt__CollectionsJVMKt.listOf(str3);
        }
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        String uid = fromUser.getUid();
        if (uid == null) {
            uid = "";
        }
        String secUid = fromUser.getSecUid();
        if (secUid != null) {
            str4 = secUid;
        }
        Intrinsics.checkNotNullParameter(insertAidList, "insertAidList");
        C413050G1k c413050G1k = new C413050G1k();
        c413050G1k.a = true;
        c413050G1k.b = insertAidList;
        c413050G1k.c = uid;
        c413050G1k.d = str4;
        c413050G1k.e = str2;
        c413050G1k.f = i;
        detailFeedRouterBuildRoute.dataExtension(MentionFeedDataExtension.class, c413050G1k);
        detailFeedRouterBuildRoute.uiExtension(MentionFeedUIExtension.class);
        detailFeedRouterBuildRoute.componentExtension(MentionFeedComponentExtension.class);
        DetailFeedParam detailFeedParam = new DetailFeedParam();
        detailFeedParam.setAid(str);
        detailFeedParam.setCid(str2);
        HashMap<String, String> logExtra = detailFeedParam.logExtra;
        Intrinsics.checkNotNullExpressionValue(logExtra, "logExtra");
        logExtra.put("account_type", "at");
        detailFeedParam.setMyProfile(false);
        detailFeedParam.setEventType("message");
        detailFeedParam.setEventRefer("message");
        detailFeedParam.setAccountType("at");
        detailFeedParam.setPageType(32000);
        detailFeedParam.setMentionPlayMethod(LIZIZ(i));
        detailFeedParam.setIsInMentionFeed(true);
        detailFeedRouterBuildRoute.feedParam(detailFeedParam);
        detailFeedRouterBuildRoute.withParam(bundle);
        detailFeedRouterBuildRoute.open();
    }
}
