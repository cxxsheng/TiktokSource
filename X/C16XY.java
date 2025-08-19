package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.anchor.PoiAnchorType;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import com.ss.android.ugc.aweme.poi.model.PoiActivityStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.utils.PoiMobConstants;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.MobParam;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.16XY, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16XY {
    public final PoiPublishExtension LIZ;
    public final C16XT LIZIZ;
    public PoiStruct LIZJ;
    public String LIZLLL;
    public String LJ;
    public PoiActivityStruct LJFF;
    public boolean LJI;
    public boolean LJII;
    public MobParam LJIIIIZZ;
    public Map<String, String> LJIIIZ;

    public final void LIZJ() {
        String source;
        String activityId;
        PoiPublishExtension poiPublishExtension = this.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        PoiActivityStruct poiActivityStruct = this.LJFF;
        String source2 = null;
        if (poiActivityStruct != null) {
            source = poiActivityStruct.getSource();
        } else {
            source = null;
        }
        eventMapBuilderNewBuilder.appendParam("tag_related_type", source);
        PoiActivityStruct poiActivityStruct2 = this.LJFF;
        if (poiActivityStruct2 != null) {
            activityId = poiActivityStruct2.getActivityId();
        } else {
            activityId = null;
        }
        eventMapBuilderNewBuilder.appendParam("banner_id", activityId);
        PoiActivityStruct poiActivityStruct3 = this.LJFF;
        if (poiActivityStruct3 != null) {
            source2 = poiActivityStruct3.getSource();
        }
        if (TextUtils.equals("challenge", source2)) {
            eventMapBuilderNewBuilder.appendParam("tag_id", poiPublishExtension.a.p);
        }
        PoiActivityStruct poiActivityStruct4 = this.LJFF;
        if (poiActivityStruct4 != null && poiActivityStruct4.getActivityType() == 1) {
            eventMapBuilderNewBuilder.appendParam("fence_type", "travel");
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("click_poi_event", mapBuilder);
    }

    public final String LIZ(PoiStruct poiStruct) {
        String str;
        String backendTypeCode;
        PoiPublishExtension poiPublishExtension = this.LIZ;
        if (poiPublishExtension.a.fl1()) {
            str = "poi_rate";
        } else {
            str = poiPublishExtension.n.LJIIJJI;
        }
        if (Intrinsics.areEqual(str, "default_search_poi")) {
            if (poiStruct != null) {
                backendTypeCode = poiStruct.getBackendTypeCode();
            } else {
                backendTypeCode = null;
            }
            if (Intrinsics.areEqual("130206", backendTypeCode)) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return "0";
    }

    public C16XY(PoiPublishExtension extension, C16XT viewModel) {
        Intrinsics.checkNotNullParameter(extension, "extension");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = extension;
        this.LIZIZ = viewModel;
        this.LJIIIZ = new HashMap();
        AVPublishContentType aVPublishContentType = AVPublishContentType.Video;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(PoiStruct poiStruct, String region, String str, String enterFrom, boolean z, String userType, PoiAnchorType publishType, Map<String, String> map, PoiStruct poiStruct2) {
        String str2;
        int iEquals;
        String str3;
        String str4;
        int i;
        int i2;
        int i3;
        String creationId;
        String shootWay;
        String contentSource;
        String str5;
        Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(publishType, "publishType");
        String strLIZ = C1903760zX1.LIZ("logpb", poiStruct);
        String contentType = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        String strLIZ2 = C1903760zX1.LIZ("order", poiStruct);
        if (strLIZ2 == null) {
            strLIZ2 = "";
        }
        String strLIZ3 = C1903760zX1.LIZ("keyword", poiStruct);
        if (strLIZ3 == null) {
            strLIZ3 = "";
        }
        int i4 = C20831716Wy.LIZ[publishType.ordinal()];
        if (i4 != 1) {
            if (i4 != 2) {
                str2 = "";
            } else {
                str2 = "poi";
            }
        } else {
            str2 = "promotion";
        }
        if (poiStruct2 != null && (str5 = poiStruct2.poiId) != null) {
            iEquals = StringsKt__StringsJVMKt.equals(str5, poiStruct.poiId, true);
        } else {
            iEquals = 0;
        }
        PoiPublishExtension poiPublishExtension = this.LIZ;
        if (poiPublishExtension.a.fl1()) {
            str3 = "poi_rate";
        } else {
            str3 = poiPublishExtension.n.LJIIJJI;
        }
        if (TextUtils.isEmpty(strLIZ2)) {
            strLIZ2 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        PoiPublishExtension poiPublishExtension2 = this.LIZ;
        if (poiPublishExtension2.f != null) {
            contentType = poiPublishExtension2.LJIIL().getContentType();
        }
        boolean zEl1 = this.LIZIZ.el1(poiStruct);
        String isDistrictPoiValueFromSearch = LIZ(poiStruct);
        MobParam mobParam = this.LJIIIIZZ;
        boolean zGl1 = this.LIZIZ.gl1();
        Intrinsics.checkNotNullParameter(isDistrictPoiValueFromSearch, "isDistrictPoiValueFromSearch");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("poi_type", String.valueOf(poiStruct.iconType));
        eventMapBuilderNewBuilder.appendParam("poi_id", poiStruct.poiId);
        eventMapBuilderNewBuilder.appendParam("enter_method", str3);
        eventMapBuilderNewBuilder.appendParam("content_type", contentType);
        eventMapBuilderNewBuilder.appendParam("log_pb", strLIZ);
        eventMapBuilderNewBuilder.appendParam("order", strLIZ2);
        eventMapBuilderNewBuilder.appendParam("is_media_location", poiStruct.isCandidate());
        eventMapBuilderNewBuilder.appendParam("distance_info", poiStruct.getDistance());
        eventMapBuilderNewBuilder.appendParam("search_region_type", region);
        eventMapBuilderNewBuilder.appendParam("publish_poi_type", str2);
        eventMapBuilderNewBuilder.appendParam("user_type", userType);
        boolean z2 = poiStruct.isTopRecommend;
        String str6 = ProfileManager.VERSION;
        if (!z2) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_recommend", str4);
        if (poiStruct.getHasGuessExpect() != 1 && poiStruct.getHasGuessExpect() != 3 && poiStruct.getHasGuessExpect() != 4) {
            i = 0;
        } else {
            i = 1;
        }
        eventMapBuilderNewBuilder.appendParam("recommend_by_source", i);
        if (poiStruct.getHasGuessExpect() == 4) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_location_based_poi", i2);
        if (poiStruct.getHasGuessExpect() == 2) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_nlp_poi", i3);
        eventMapBuilderNewBuilder.appendParam("is_default_poi", iEquals);
        eventMapBuilderNewBuilder.appendParam("is_important_poi", PoiMobConstants.LIZIZ(poiStruct.getBackendTypeCode()));
        eventMapBuilderNewBuilder.appendParam("is_sticker_poi", zEl1 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_district_poi", isDistrictPoiValueFromSearch);
        if (mobParam != null) {
            creationId = mobParam.getCreationId();
        } else {
            creationId = null;
        }
        eventMapBuilderNewBuilder.appendParam("creation_id", creationId);
        if (mobParam != null) {
            shootWay = mobParam.getShootWay();
        } else {
            shootWay = null;
        }
        eventMapBuilderNewBuilder.appendParam("shoot_way", shootWay);
        if (mobParam != null) {
            contentSource = mobParam.getContentSource();
        } else {
            contentSource = null;
        }
        eventMapBuilderNewBuilder.appendParam("content_source", contentSource);
        if (poiStruct.getWithRecommendTag() != 1) {
            str6 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_guess_poi", str6);
        if (!z) {
            eventMapBuilderNewBuilder.appendParam("is_gps_recommend", zGl1 ? 1 : 0);
        }
        if (!C1020003s3.LIZIZ(str)) {
            eventMapBuilderNewBuilder.appendParam("publish_type", str);
        }
        if (strLIZ3.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("key_word", strLIZ3);
        }
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key.length() <= 0) {
                    key = null;
                }
                String str7 = key;
                if (str7 != null) {
                    eventMapBuilderNewBuilder.appendParam(str7, entry.getValue());
                }
            }
        }
        C207613165w.LJ(poiStruct, "choose_poi", eventMapBuilderNewBuilder);
    }
}
