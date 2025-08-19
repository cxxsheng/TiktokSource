package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.bottombar.FeedCommonBottomBarModule;
import com.ss.android.ugc.aweme.feed.bottombar.FeedCommonBottomBarPresenter;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0uCJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1698720uCJ {
    public static final boolean LIZJ(String str) {
        if (!TextUtils.equals(str, "homepage_hot") && !TextUtils.equals(str, "homepage_playlet_stream") && !TextUtils.equals(str, "playlet_center_page_stream")) {
            return false;
        }
        return true;
    }

    public static final Map<String, String> LIZ(VideoItemParams videoItemParams) {
        String string;
        String simpleName;
        String simpleName2;
        FeedCommonBottomBarPresenter feedCommonBottomBarPresenter;
        IBottomBarProvider iBottomBarProviderLJJLIIIJILLIZJL;
        C19L7 c19l7LIZ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z = videoItemParams.isBarRootVisible;
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        Boolean boolValueOf = null;
        if (c1025120cfr != null && (c19l7LIZ = C783420UhV.LIZ(c1025120cfr)) != null) {
            boolValueOf = Boolean.valueOf(c19l7LIZ.b);
        }
        String strValueOf = String.valueOf(z);
        String str = "";
        if (strValueOf == null) {
            strValueOf = "";
        }
        linkedHashMap.put("native_bar_real_show", strValueOf);
        if (boolValueOf == null || (string = boolValueOf.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("shown_native_bar_is_avoid", string);
        C1679350th4 c1679350th4LJJIJ = videoItemParams.LJJIJ();
        if (c1679350th4LJJIJ != null) {
            FeedEntryModule feedEntryModule = c1679350th4LJJIJ.LIZIZ;
            if (feedEntryModule instanceof FeedCommonBottomBarModule) {
                Intrinsics.checkNotNull(feedEntryModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.bottombar.FeedCommonBottomBarModule");
                FeedCommonBottomBarModule feedCommonBottomBarModule = (FeedCommonBottomBarModule) feedEntryModule;
                if (feedCommonBottomBarModule == null || (feedCommonBottomBarPresenter = feedCommonBottomBarModule.b) == null || (iBottomBarProviderLJJLIIIJILLIZJL = feedCommonBottomBarPresenter.LJJLIIIJILLIZJL()) == null) {
                    simpleName2 = "";
                } else {
                    simpleName2 = iBottomBarProviderLJJLIIIJILLIZJL.getClass().getSimpleName();
                }
                linkedHashMap.put("shown_bar_name", simpleName2);
            } else {
                if (feedEntryModule == null) {
                    simpleName = "";
                } else {
                    simpleName = feedEntryModule.getClass().getSimpleName();
                }
                linkedHashMap.put("shown_bar_name", simpleName);
            }
            String strValueOf2 = String.valueOf(c1679350th4LJJIJ.LIZJ);
            if (strValueOf2 != null) {
                str = strValueOf2;
            }
            linkedHashMap.put("shown_bar_priority", str);
        }
        return linkedHashMap;
    }

    public static final Map<String, String> LIZIZ(Aweme aweme, String str) {
        String uid;
        Unit unit;
        String compassId;
        if (aweme == null) {
            return new LinkedHashMap();
        }
        if (!LIZJ(str)) {
            return new LinkedHashMap();
        }
        if (aweme.getPlayletSourceExtraMob() != null && (!r0.isEmpty())) {
            Map<String, String> playletSourceExtraMob = aweme.getPlayletSourceExtraMob();
            Intrinsics.checkNotNullExpressionValue(playletSourceExtraMob, "getPlayletSourceExtraMob(...)");
            return playletSourceExtraMob;
        }
        Pair[] pairArr = new Pair[4];
        String requestId = aweme.getRequestId();
        String str2 = "";
        if (requestId == null) {
            requestId = "";
        }
        pairArr[0] = TuplesKt.to("recommend_video_request_id", requestId);
        pairArr[1] = TuplesKt.to("playlet_id", aweme.getSeriesId());
        User author = aweme.getAuthor();
        if (author == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        pairArr[2] = TuplesKt.to("playlet_auth_ies_user_id", uid);
        SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
        if (seriesStructV2 != null && (compassId = seriesStructV2.getCompassId()) != null) {
            str2 = compassId;
        }
        pairArr[3] = TuplesKt.to("ysz_compass_id", str2);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (StringExtKt.isNotNullOrEmpty(aweme.getRecommendCreativeId())) {
            mapMutableMapOf.put("recommend_playlet_trigger_cid", aweme.getRecommendCreativeId());
        }
        try {
            JSONObject jSONObject = aweme.itemPitayaParamJson;
            if (jSONObject != null) {
                mapMutableMapOf.put("native_playlet_trigger_cid", String.valueOf(jSONObject.optLong("cid")));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            return mapMutableMapOf;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.mob.mob14", "getPlayletSourceExtraMap", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return mapMutableMapOf;
        }
    }
}
