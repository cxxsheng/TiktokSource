package X;

import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.model.CommerceActivityStruct;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.AdTrackUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.track.IAdTrackUtilsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07iC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1978107iC {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.19A7] */
    @JvmStatic
    public static final void LIZ(final Aweme aweme, final String trackLabel) {
        IAdTrackUtilsService iAdTrackUtilsServiceLIZIZ;
        UrlModel trackUrlList;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdTrackUtilsService.class, false);
        if (serviceFromMap != null) {
            iAdTrackUtilsServiceLIZIZ = (IAdTrackUtilsService) serviceFromMap;
        } else {
            iAdTrackUtilsServiceLIZIZ = AdTrackUtilsServiceImpl.LIZIZ();
        }
        if (iAdTrackUtilsServiceLIZIZ != 0) {
            ?? r1 = new AnonymousClass0846() { // from class: X.19A7
                @Override // X.AnonymousClass0846
                public final void LIZ(long j, String trackUrl, String status) {
                    C19818112Zc c19818112ZcLJ;
                    Intrinsics.checkNotNullParameter(trackUrl, "trackUrl");
                    Intrinsics.checkNotNullParameter(status, "status");
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    if (iAdLogServiceLJI != null && (c19818112ZcLJ = iAdLogServiceLJI.LJ("track_ad", AwemeRawAdExtensions.LIZIZ(aweme), "track_url", null)) != null) {
                        c19818112ZcLJ.LIZLLL(trackLabel, "track_label");
                        c19818112ZcLJ.LIZLLL("10", "ad_event_priority");
                        c19818112ZcLJ.LIZLLL("monitor", "ad_event_type");
                        c19818112ZcLJ.LIZLLL(trackUrl, "track_url_list");
                        c19818112ZcLJ.LIZLLL(status, "track_status");
                        c19818112ZcLJ.LIZLLL(Long.valueOf(j), "ts");
                        String userAgent = C1295400jhn.LIZIZ.getUserAgent();
                        if (StringUtilsKt.isNonNullOrEmpty(userAgent)) {
                            c19818112ZcLJ.LIZLLL(userAgent, "user_agent");
                        }
                    }
                }
            };
            CommerceActivityStruct activityPendant = aweme.getActivityPendant();
            if (activityPendant != null) {
                trackUrlList = activityPendant.getTrackUrlList();
            } else {
                trackUrlList = null;
            }
            iAdTrackUtilsServiceLIZIZ.LIZ(r1, trackUrlList);
        }
    }

    @JvmStatic
    public static final void onEvent(String eventName, String str, Aweme aweme, Map<String, String> map) {
        String aid;
        String uid;
        User author;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme == null || (author = aweme.getAuthor()) == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map(eventName, eventMapBuilderNewBuilder.builder());
        }
    }
}
