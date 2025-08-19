package X;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0aUI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941070aUI {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme) {
        String openUrl;
        if (aweme == null) {
            return null;
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null) {
            openUrl = anchorInfo.getOpenUrl();
        } else {
            openUrl = null;
        }
        if (TextUtils.isEmpty(openUrl)) {
            return null;
        }
        return Uri.parse(openUrl).getQueryParameter("real_doc_id");
    }

    public static boolean LIZIZ(Aweme aweme) {
        String openUrl;
        if (aweme == null) {
            return false;
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo == null || (openUrl = anchorInfo.getOpenUrl()) == null) {
            openUrl = "";
        }
        if (TextUtils.isEmpty(openUrl) || !TextUtils.equals(Uri.parse(openUrl).getQueryParameter(Constants.APP_ID), "tt11ae67138e958492")) {
            return false;
        }
        return true;
    }

    public static void LIZJ(Activity activity, Aweme aweme, String str) {
        String word;
        if (aweme == null || activity == null || !LIZIZ(aweme)) {
            return;
        }
        C1994307ko.b.getClass();
        FeedParam feedParamLIZ = C562730LvQ.LIZ(activity);
        HotSearchItem hotSearchItemLIZJ = C1320190kLm.LIZJ((FragmentActivity) activity);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String uid = null;
        if (hotSearchItemLIZJ != null) {
            word = hotSearchItemLIZJ.getWord();
        } else {
            word = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic", word);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getGroupIdForMob());
        eventMapBuilderNewBuilder.appendParam("enter_method", "anchor");
        User author = aweme.getAuthor();
        if (author != null) {
            uid = author.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        IHotSpotFeedService.Companion.getClass();
        eventMapBuilderNewBuilder.appendParam("is_rising_page", C1331610keC.LIZIZ.isTrendingNew(hotSearchItemLIZJ) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("previous_page", feedParamLIZ.getPreviousPage());
        eventMapBuilderNewBuilder.appendParam("doc_id", LIZ(aweme));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_baike_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.utils.HotSpotWikiUtils", "com.ss.android.ugc.aweme.hotspot.utils.HotSpotWikiUtils", "reportWikiAnchorClickEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/app/Activity;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(Activity activity, Aweme aweme, String str) {
        String word;
        if (aweme == null || activity == null || !LIZIZ(aweme)) {
            return;
        }
        C1994307ko.b.getClass();
        FeedParam feedParamLIZ = C562730LvQ.LIZ(activity);
        HotSearchItem hotSearchItemLIZJ = C1320190kLm.LIZJ((FragmentActivity) activity);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String uid = null;
        if (hotSearchItemLIZJ != null) {
            word = hotSearchItemLIZJ.getWord();
        } else {
            word = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic", word);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getGroupIdForMob());
        eventMapBuilderNewBuilder.appendParam("enter_method", "anchor");
        User author = aweme.getAuthor();
        if (author != null) {
            uid = author.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        IHotSpotFeedService.Companion.getClass();
        eventMapBuilderNewBuilder.appendParam("is_rising_page", C1331610keC.LIZIZ.isTrendingNew(hotSearchItemLIZJ) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("previous_page", feedParamLIZ.getPreviousPage());
        eventMapBuilderNewBuilder.appendParam("doc_id", LIZ(aweme));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_baike_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.utils.HotSpotWikiUtils", "com.ss.android.ugc.aweme.hotspot.utils.HotSpotWikiUtils", "reportWikiAnchorShowEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/app/Activity;Ljava/lang/String;)V", "0");
    }
}
