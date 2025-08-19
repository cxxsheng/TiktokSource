package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zgS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909610zgS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, PoiBundle poiBundle, String str, Integer num, Integer num2, Integer num3, Long l, String str2, int i) {
        String str3;
        String str4;
        String str5;
        HashMap<String, String> map;
        HashMap<String, String> map2 = null;
        if ((i & 2) != 0) {
            poiBundle = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            num2 = null;
        }
        if ((i & 32) != 0) {
            num3 = null;
        }
        if ((i & 64) != 0) {
            l = null;
        }
        if ((i & 128) != 0) {
            str2 = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Uri.Builder builderBuildUpon = Uri.parse("//poi/ugc/rate/list").buildUpon();
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("scene_type", String.valueOf(UgcSceneType.POI_UGC_LIST.getValue()));
        if (poiBundle != null) {
            str3 = poiBundle.poiId;
        } else {
            str3 = null;
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("poi_id", str3);
        if (poiBundle != null) {
            str4 = poiBundle.authorId;
        } else {
            str4 = null;
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("author_id", str4);
        if (poiBundle != null) {
            str5 = poiBundle.cityCode;
        } else {
            str5 = null;
        }
        builderAppendQueryParameter3.appendQueryParameter("city_info", str5);
        if (poiBundle != null && (map = poiBundle.ugcMobParams) != null) {
            map.put("click_method", str2);
        }
        Gson gson = GsonUtil.getGson();
        if (poiBundle != null) {
            map2 = poiBundle.ugcMobParams;
        }
        builderBuildUpon.appendQueryParameter("ugc_mob_params", GsonProtectorUtils.toJson(gson, map2));
        if (str != null) {
            builderBuildUpon.appendQueryParameter("locate_rate_id", str);
        }
        if (num != null) {
            builderBuildUpon.appendQueryParameter("option_type", num.toString());
        }
        if (num2 != null) {
            builderBuildUpon.appendQueryParameter("sort_by", num2.toString());
        }
        if (num3 != null) {
            builderBuildUpon.appendQueryParameter("filter_by", num3.toString());
        }
        if (l != null) {
            builderBuildUpon.appendQueryParameter("impression_id", l.toString());
        }
        SmartRouter.buildRoute(context, builderBuildUpon.build().toString()).open();
    }
}
