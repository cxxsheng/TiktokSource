package X;

import android.content.Context;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15zT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20742815zT {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Context context, Aweme aweme, int i, FeedParam param) {
        PoiStruct poiStruct;
        PoiStruct poiStruct2;
        SimplePoiInfoStruct simplePoiInfoStruct;
        Object index;
        Intrinsics.checkNotNullParameter(param, "param");
        C207643167a c207643167a = new C207643167a();
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    c207643167a.LJJIIJZLJL = "slide_left";
                }
            } else {
                c207643167a.LJJIIJZLJL = "click_check_more";
            }
        } else {
            c207643167a.LJJIIJZLJL = "click_poi_picture";
        }
        String str = "";
        if (param.isShowVideoRank()) {
            if (aweme != null && (simplePoiInfoStruct = aweme.getSimplePoiInfoStruct()) != null) {
                c207643167a.LJII = simplePoiInfoStruct.getPoiId();
                c207643167a.LJIIJ = simplePoiInfoStruct.getPoiName();
                c207643167a.LIZ(aweme);
                c207643167a.LJII(simplePoiInfoStruct);
                c207643167a.LJIILIIL = param.getEventType();
                c207643167a.LJJLIIIJ = param.getEventType();
                c207643167a.LJJJJI = param.getBackendType();
                c207643167a.LJJJLL = param.getCityCode();
                c207643167a.LJJJJZI = param.getDistrictCode();
                c207643167a.LJJJJZ = param.getSubClass();
                SimplePoiInfoStruct simplePoiInfoStruct2 = aweme.getSimplePoiInfoStruct();
                if (simplePoiInfoStruct2 == null || (index = simplePoiInfoStruct2.getIndex()) == null) {
                    index = 1;
                }
                c207643167a.LJJJJLL = index.toString();
            }
        } else if (param.isShowFlippedRestaurant()) {
            if (aweme != null && (poiStruct2 = aweme.getPoiStruct()) != null) {
                c207643167a.LJ(poiStruct2);
                c207643167a.LIZ(aweme);
                c207643167a.LJIILIIL = param.getEventType();
                c207643167a.LJJLIIIJ = param.getEventType();
            }
        } else if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null) {
            c207643167a.LJ(poiStruct);
            c207643167a.LIZ(aweme);
            String str2 = param.getPoiFeedParam().getTrackerData().get("query_type");
            if (str2 == null) {
                str2 = "";
            }
            c207643167a.LJIILIIL = param.getEventType();
            c207643167a.LJJLIIIJ = param.getEventType();
            c207643167a.LJJLL = str2;
        }
        String searchParams = param.getSearchParams();
        if (searchParams != null && StringUtilKt.isNotNullOrEmpty(searchParams)) {
            String searchParams2 = param.getSearchParams();
            if (searchParams2 != null) {
                String aid = null;
                if (StringUtilKt.isNotNullOrEmpty(searchParams2)) {
                    JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), searchParams2).getAsJsonObject();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                    asJsonObject.addProperty("list_item_id", aid);
                    String string = asJsonObject.toString();
                    if (string != null) {
                        str = string;
                    }
                }
            }
            c207643167a.LJJZ = str;
        }
        if (context != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://poi/detail/");
            smartRouteBuildRoute.withParam("poi_bundle", c207643167a.LJI());
            smartRouteBuildRoute.open();
        }
    }
}
