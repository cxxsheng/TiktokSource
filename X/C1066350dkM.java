package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dkM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066350dkM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, Aweme aweme, String enterFrom, InterfaceC1067450dm8 interfaceC1067450dm8, Map map) {
        String aid;
        User author;
        Integer numValueOf;
        String authorUid;
        String str;
        Integer numValueOf2;
        int length;
        String desc;
        List<ImageUrlStruct> list;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "search_result");
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        Integer numValueOf3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("impr_id", C16EO.LJJIJ(aweme));
        if (aweme != null) {
            author = aweme.getAuthor();
        } else {
            author = null;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", C1035290cwG.LIZ(author));
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("g_duration", C16EO.LJ(aweme));
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        InterfaceC1067480dmB.h1.getClass();
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, C1067490dmC.LIZJ(interfaceC1067450dm8), CollectionsKt__CollectionsKt.emptyList());
        String str2 = "favourite_video";
        if (z) {
            str = "favourite_video";
        } else {
            str = "cancel_favourite_video";
        }
        C1028470clG.LIZ(eventMapBuilderNewBuilder, aweme, str, enterFrom, true);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        if (C21629519e6.LJJJIL(aweme)) {
            if (aweme != null && (list = aweme.images) != null) {
                numValueOf2 = Integer.valueOf(list.size());
            } else {
                numValueOf2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("pic_cnt", numValueOf2);
            if (aweme != null && (desc = aweme.getDesc()) != null) {
                length = desc.length();
            } else {
                length = 0;
            }
            eventMapBuilderNewBuilder.appendParam("text_length", length);
            if (aweme != null) {
                numValueOf3 = Integer.valueOf(aweme.mediaType);
            }
            eventMapBuilderNewBuilder.appendParam("media_type", String.valueOf(numValueOf3));
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
        if (iPoiMobServiceLJJIJIL != null) {
            Intrinsics.checkNotNull(mapBuilder);
            iPoiMobServiceLJJIJIL.LJJII(aweme, mapBuilder);
        }
        if (!z) {
            str2 = "cancel_favourite_video";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, mapBuilder, "com.ss.android.ugc.aweme.flowfeed.statistics.CollectEvent", "com.ss.android.ugc.aweme.flowfeed.statistics.CollectEvent", "sendCollectEvent", "(ZLcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/ies/ugc/aweme/track/chain/ITrackNode;Ljava/util/Map;)V", "0");
    }
}
