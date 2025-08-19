package X;

import android.text.TextUtils;
import androidx.collection.RenamedArrayMap;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.generalabstract.mob.SearchGeneralAbstractEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h0L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191580h0L {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(RenamedArrayMap mobParams, VideoItemParams videoItemParams, String str) {
        String authorUid;
        String eventType;
        String aid;
        FeedParam feedParamLJJ;
        Aweme aweme;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        SearchGeneralAbstractEvent searchGeneralAbstractEvent = new SearchGeneralAbstractEvent("abstract_inner_panel_show");
        String searchParams = null;
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchGeneralAbstractEvent.LJ("author_id", authorUid, c8398039t);
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        searchGeneralAbstractEvent.LJ("enter_from", eventType, c8398039t);
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        searchGeneralAbstractEvent.LJ("group_id", aid, c8398039t);
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            searchParams = feedParamLJJ.getSearchParams();
        }
        searchGeneralAbstractEvent.LJ("search_params", searchParams, c8398039t);
        searchGeneralAbstractEvent.appendExtraParams(mobParams);
        searchGeneralAbstractEvent.LJFF("request_id", str);
        searchGeneralAbstractEvent.post();
    }

    public static void LIZJ(long j, RenamedArrayMap mobParams, VideoItemParams videoItemParams, String str) {
        String searchParams;
        String authorUid;
        Aweme aweme;
        Aweme aweme2;
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        SearchGeneralAbstractEvent searchGeneralAbstractEvent = new SearchGeneralAbstractEvent("abstract_inner_panel_tab_exit");
        searchGeneralAbstractEvent.appendCustomParams("duration", String.valueOf(j));
        Intrinsics.checkNotNull(searchGeneralAbstractEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent");
        String aid = null;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            searchParams = feedParamLJJ.getSearchParams();
        } else {
            searchParams = null;
        }
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchGeneralAbstractEvent.LJ("search_params", searchParams, c8398039t);
        searchGeneralAbstractEvent.appendExtraParams(mobParams);
        searchGeneralAbstractEvent.LJFF("request_id", str);
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        searchGeneralAbstractEvent.LJ("author_id", authorUid, c8398039t);
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        }
        searchGeneralAbstractEvent.LJ("group_id", aid, c8398039t);
        searchGeneralAbstractEvent.post();
    }

    public static void LIZ(long j, RenamedArrayMap mobParams, VideoItemParams videoItemParams, String str, String str2) {
        String searchParams;
        String authorUid;
        Aweme aweme;
        Aweme aweme2;
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        SearchGeneralAbstractEvent searchGeneralAbstractEvent = new SearchGeneralAbstractEvent("abstract_inner_panel_exit");
        searchGeneralAbstractEvent.appendCustomParams("duration", String.valueOf(j));
        Intrinsics.checkNotNull(searchGeneralAbstractEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent");
        String aid = null;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            searchParams = feedParamLJJ.getSearchParams();
        } else {
            searchParams = null;
        }
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchGeneralAbstractEvent.LJ("search_params", searchParams, c8398039t);
        searchGeneralAbstractEvent.appendExtraParams(mobParams);
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        searchGeneralAbstractEvent.getClass();
        searchGeneralAbstractEvent.LJ("author_id", authorUid, c8398039t);
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        }
        searchGeneralAbstractEvent.LJ("group_id", aid, c8398039t);
        searchGeneralAbstractEvent.LJFF("request_id", str2);
        if (!TextUtils.isEmpty(str)) {
            searchGeneralAbstractEvent.LIZLLL("exit_method", str);
        }
        searchGeneralAbstractEvent.post();
    }
}
