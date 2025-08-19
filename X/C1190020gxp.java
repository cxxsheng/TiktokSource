package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.bottombar.provider.VideoDeconstructSearchExtra;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.SearchServiceDelegate;
import com.ss.android.ugc.aweme.search.api.ISearchMobEventService;
import com.ss.android.ugc.aweme.search.visualsearch.model.DeconstructEntity;
import com.ss.android.ugc.aweme.search.visualsearch.model.LaunchOption;
import com.ss.android.ugc.aweme.search.visualsearch.model.MobParams;
import com.ss.android.ugc.aweme.search.visualsearch.model.MobType;
import com.ss.android.ugc.aweme.search.visualsearch.model.ResultPageConfig;
import com.ss.android.ugc.aweme.search.visualsearch.model.SearchType;
import com.ss.android.ugc.aweme.search.visualsearch.model.SugPageConfig;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextPageState;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextSearchEnterParams;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190020gxp {
    public static VideoDeconstructSearchExtra LJ(BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        try {
            VideoDeconstructSearchExtra videoDeconstructSearchExtra = (VideoDeconstructSearchExtra) GsonUtil.fromJson(barInfo.extra, VideoDeconstructSearchExtra.class);
            List<DeconstructEntity> gsEntities = videoDeconstructSearchExtra.getGsEntities();
            if (gsEntities != null) {
                if (!gsEntities.isEmpty()) {
                    return videoDeconstructSearchExtra;
                }
            }
            return null;
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.pro4.dec16", "padec21ex", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZJ(DeconstructEntity deconstructEntity, String str, String str2, String deconstructType, Integer num) {
        String str3 = str2;
        String str4 = str;
        Intrinsics.checkNotNullParameter(deconstructType, "deconstructType");
        if (deconstructEntity == null) {
            return;
        }
        ISearchMobEventService iSearchMobEventServiceLLLII = SearchServiceDelegate.LIZIZ.LLLII();
        String suggestQuery = deconstructEntity.getSuggestQuery();
        String str5 = "";
        if (suggestQuery == null) {
            suggestQuery = "";
        }
        String queryId = deconstructEntity.getQueryId();
        if (queryId == null) {
            queryId = "";
        }
        if (str4 == null) {
            str4 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("words_position", "0");
        String entity = deconstructEntity.getEntity();
        if (entity == null) {
            entity = "";
        }
        pairArr[1] = TuplesKt.to("words_entity", entity);
        String reason = deconstructEntity.getReason();
        if (reason == null) {
            reason = "";
        }
        pairArr[2] = TuplesKt.to("words_reason", reason);
        pairArr[3] = TuplesKt.to("video_deconstruct_type", deconstructType);
        String queryType = deconstructEntity.getQueryType();
        if (queryType != null) {
            str5 = queryType;
        }
        pairArr[4] = TuplesKt.to("recall_reason", str5);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (num != null) {
            mapMutableMapOf.put("click_trans_video_time", String.valueOf(num));
        }
        iSearchMobEventServiceLLLII.mobTrendingWordsClick("video_deconstruct_search", suggestQuery, queryId, str4, str3, null, null, null, null, mapMutableMapOf, null, null, null, null);
    }

    public static void LIZLLL(VideoDeconstructSearchExtra videoDeconstructSearchExtra, String str, String str2, String str3, String deconstructType, Integer num) {
        List<DeconstructEntity> gsEntities;
        DeconstructEntity deconstructEntity;
        int size;
        String str4;
        String str5;
        String str6 = str3;
        String str7 = str2;
        String str8 = str;
        Intrinsics.checkNotNullParameter(deconstructType, "deconstructType");
        if (videoDeconstructSearchExtra != null && (gsEntities = videoDeconstructSearchExtra.getGsEntities()) != null && (deconstructEntity = gsEntities.get(0)) != null) {
            SearchServiceDelegate searchServiceDelegate = SearchServiceDelegate.LIZIZ;
            ISearchMobEventService iSearchMobEventServiceLLLII = searchServiceDelegate.LLLII();
            List<DeconstructEntity> gsEntities2 = videoDeconstructSearchExtra.getGsEntities();
            if (gsEntities2 != null) {
                size = gsEntities2.size();
            } else {
                size = 0;
            }
            String str9 = "";
            if (str8 == null) {
                str4 = "";
            } else {
                str4 = str8;
            }
            if (str7 == null) {
                str5 = "";
            } else {
                str5 = str7;
            }
            iSearchMobEventServiceLLLII.mobTrendingShow(size, "video_deconstruct_search", str4, str5, null, null, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("video_deconstruct_type", deconstructType)), null);
            ISearchMobEventService iSearchMobEventServiceLLLII2 = searchServiceDelegate.LLLII();
            String suggestQuery = deconstructEntity.getSuggestQuery();
            if (suggestQuery == null) {
                suggestQuery = "";
            }
            String queryId = deconstructEntity.getQueryId();
            if (queryId == null) {
                queryId = "";
            }
            if (str8 == null) {
                str8 = "";
            }
            if (str7 == null) {
                str7 = "";
            }
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("words_position", "0");
            String entity = deconstructEntity.getEntity();
            if (entity == null) {
                entity = "";
            }
            pairArr[1] = TuplesKt.to("words_entity", entity);
            if (str6 == null) {
                str6 = "";
            }
            pairArr[2] = TuplesKt.to("words_reason", str6);
            pairArr[3] = TuplesKt.to("video_deconstruct_type", deconstructType);
            String queryType = deconstructEntity.getQueryType();
            if (queryType != null) {
                str9 = queryType;
            }
            pairArr[4] = TuplesKt.to("recall_reason", str9);
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (num != null) {
                mapMutableMapOf.put("click_trans_video_time", String.valueOf(num));
            }
            iSearchMobEventServiceLLLII2.mobTrendingWordsShow("video_deconstruct_search", suggestQuery, queryId, str8, str7, null, null, null, null, mapMutableMapOf, null, null, null, null);
        }
    }

    public static final void LIZIZ(Context context, Aweme aweme, List<DeconstructEntity> list, Integer num, String str, String str2, String str3) {
        UrlModel resetCover;
        String uid;
        String aid;
        User author;
        Video video;
        SearchServiceDelegate searchServiceDelegate = SearchServiceDelegate.LIZIZ;
        SearchType searchType = SearchType.NEW_PAGE;
        VisualTextPageState visualTextPageState = VisualTextPageState.RESULT;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            resetCover = video.getResetCover();
            if (resetCover == null && (resetCover = video.getIntelligentCover()) == null) {
                resetCover = video.getOriginCover();
            }
        } else {
            resetCover = null;
        }
        LaunchOption launchOption = new LaunchOption(null, "追加视频的提问", null, searchType, visualTextPageState, false, resetCover, false, true, false);
        SugPageConfig sugPageConfig = new SugPageConfig(null, true, true, true);
        ResultPageConfig resultPageConfig = new ResultPageConfig(true, list, null, num);
        MobType mobType = MobType.DECONSTRUCT;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
            if (aweme == null) {
                aid = null;
            }
            searchServiceDelegate.LLIZ(context, new VisualTextSearchEnterParams(launchOption, sugPageConfig, resultPageConfig, new MobParams(mobType, str, str2, null, null, null, aid, uid, "", "", null, null, str3)), null);
        }
        aid = aweme.getAid();
        searchServiceDelegate.LLIZ(context, new VisualTextSearchEnterParams(launchOption, sugPageConfig, resultPageConfig, new MobParams(mobType, str, str2, null, null, null, aid, uid, "", "", null, null, str3)), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Context activity, Aweme aweme, List list, String eventType, String enterFromSecond, String searchFrom, Function1 function1, int i) {
        Function1 function12 = function1;
        T t2 = 0;
        if ((i & 128) != 0) {
            function12 = null;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterFromSecond, "enterFromSecond");
        Intrinsics.checkNotNullParameter(searchFrom, "searchFrom");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LIZIZ(activity, aweme, list, null, eventType, enterFromSecond, searchFrom);
            if (function12 != null) {
                function12.invoke(Boolean.TRUE);
                t2 = Unit.INSTANCE;
            }
            callResult.value = t2;
        }
        callScope.getCallResult();
    }
}
