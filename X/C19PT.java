package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.model.AdDislikeModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;

/* renamed from: X.19PT, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19PT {
    public static final void LIZIZ(SmartRoute smartRoute, Aweme aweme) {
        String strAppendClientEngineExtra = C1IUN.LIZJ.LLLLLL().appendClientEngineExtra(null, aweme);
        if (strAppendClientEngineExtra != null) {
            smartRoute.withParam("client_engine_extra", strAppendClientEngineExtra);
        }
    }

    public static final void LJ(VideoItemParams videoItemParams, TextExtraStruct textExtraStruct) {
        String str;
        if (textExtraStruct.getType() == 15 && textExtraStruct.getSubtype() == 7) {
            str = "douyin_ai_sextant_search";
        } else if (textExtraStruct.getType() == 15 && textExtraStruct.getSubtype() == 8) {
            str = "douyin_ai_sextant_screen";
        } else {
            str = "douyin_ai_sextant_search_else";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("words_content", textExtraStruct.getSearchText());
        eventMapBuilder.appendParam("entity_id", textExtraStruct.getSearchEntityId());
        String aid = videoItemParams.getAweme().getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("enter_group_id", aid);
        eventMapBuilder.appendParam("words_source", "aweme_manuscript_baike");
        eventMapBuilder.appendParam("search_position", videoItemParams.getEventType());
        eventMapBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.desc.DescLegacySpanClickHelperKt", "com.ss.android.ugc.aweme.feed.desc.DescLegacySpanClickHelperKt", "mobClickEvent", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Lcom/ss/android/ugc/aweme/model/TextExtraStruct;)V", ProfileManager.VERSION);
    }

    public static void LIZLLL(VideoItemParams videoItemParams, Aweme aweme, Context context) {
        Fragment fragment;
        if (videoItemParams != null) {
            fragment = videoItemParams.fragment;
        } else {
            fragment = null;
        }
        LIZJ(context, fragment, aweme, false);
    }

    public static final void LIZ(Context context, SmartRoute smartRoute, Aweme aweme) {
        FragmentActivity fragmentActivity;
        long jCurrentTimeMillis;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            String aid = aweme.getAid();
            if (aid != null) {
                boolean z = C1167410gNM.LIZ;
                jCurrentTimeMillis = C1167410gNM.LIZ(((C1167420gNN) ViewModelProviders.of(fragmentActivity).get(C1167420gNN.class)).Zk1(aid));
            } else {
                boolean z2 = C1167410gNM.LIZ;
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            smartRoute.withParam("feed_play_duration_for_total", jCurrentTimeMillis);
        }
    }

    public static final Map<String, String> LJFF(Aweme aweme, String str, TextExtraStruct textExtraStruct, int i) {
        String str2;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (C21629519e6.LJJJIL(aweme)) {
            str2 = "aweme_image";
        } else {
            str2 = "aweme_video";
        }
        eventMapBuilder.appendParam("enter_group_type", str2);
        eventMapBuilder.appendParam("words_source", "title_named_entity");
        eventMapBuilder.appendParam("search_position", str);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("enter_group_id", aid);
        String searchQueryId = textExtraStruct.getSearchQueryId();
        if (searchQueryId == null) {
            searchQueryId = "";
        }
        eventMapBuilder.appendParam("group_id", searchQueryId);
        String searchText = textExtraStruct.getSearchText();
        if (searchText == null) {
            searchText = "";
        }
        eventMapBuilder.appendParam("words_content", searchText);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(i);
        eventMapBuilder.appendParam("words_position", StringBuilderCache.release(sb));
        eventMapBuilder.appendParam("impr_id", aweme.getRequestId());
        return eventMapBuilder.builder();
    }

    public static final void LIZJ(Context context, Fragment fragment, Aweme aweme, boolean z) {
        AwemeTextLabelModel label;
        String webUrl;
        AwemeTextLabelModel label2;
        AdDislikeModel adDislikeModel;
        if (C14BS.LIZIZ.LJIIJJI().LJFF(fragment)) {
            C1237520iCR.LIZ();
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getAdLabelStyle() == 1) {
            EventBusWrapper.post(new C1351460lAD(true, 1, context.hashCode()));
            C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
            c19810812WhLIZ.LIZIZ = "otherclick";
            c19810812WhLIZ.LJ(aweme);
            c19810812WhLIZ.LIZ = "draw_ad";
            c19810812WhLIZ.LJIIIZ("adtag");
            c19810812WhLIZ.LJIIJ(context);
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        String webUrl2 = null;
        if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.getAdDislikeModel() != null) {
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null && (adDislikeModel = awemeRawAdLIZIZ3.getAdDislikeModel()) != null) {
                webUrl2 = adDislikeModel.getDislikeUrl(0);
            }
            if (TextUtils.isEmpty(webUrl2)) {
                return;
            }
            if (z) {
                C1349370l6q.LIZIZ().LJII(47, context, webUrl2);
                return;
            } else {
                C433270Gs6.LIZ(context, fragment, webUrl2);
                return;
            }
        }
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ4 == null || (label = awemeRawAdLIZIZ4.getLabel()) == null || (webUrl = label.getWebUrl()) == null || webUrl.length() == 0) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ5 != null && (label2 = awemeRawAdLIZIZ5.getLabel()) != null) {
            webUrl2 = label2.getWebUrl();
        }
        SmartRouter.buildRoute(context, webUrl2).open();
    }
}
