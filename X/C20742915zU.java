package X;

import android.text.TextUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15zU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20742915zU {
    public VideoItemParams LIZ;

    public final EventMapBuilder LIZIZ() {
        Aweme aweme;
        String eventType;
        String aid;
        String authorUid;
        String distanceMeter;
        PoiStruct poiStruct;
        String str;
        PoiStruct poiStruct2;
        VideoItemParams videoItemParams = this.LIZ;
        PoiExtJsonStruct poiExtJsonStruct = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
            if (aweme != null && (poiStruct2 = aweme.getPoiStruct()) != null) {
                poiExtJsonStruct = poiStruct2.poiJsonStruct;
            }
        } else {
            aweme = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        VideoItemParams videoItemParams2 = this.LIZ;
        String str2 = "";
        if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_feed_button");
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null && (str = poiStruct.poiId) != null) {
            str2 = str;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str2);
        if (poiExtJsonStruct == null || (distanceMeter = poiExtJsonStruct.getDistanceMeter()) == null) {
            distanceMeter = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_distance_m", distanceMeter);
        IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
        if (iPoiMobServiceLJJIJIL != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            iPoiMobServiceLJJIJIL.LJIJJ(eventMapBuilderNewBuilder, aweme);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public static void LIZ(String key, String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!TextUtils.isEmpty(str)) {
            eventMapBuilder.appendParam(key, str);
        }
    }
}
