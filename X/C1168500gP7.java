package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.nearby.INearbyDataProvider;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gP7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168500gP7 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(SearchEnterParam searchEnterParam) {
        if (LJFF(searchEnterParam)) {
            return String.valueOf(SearchAdvanceNetRequestPresenter.LJI);
        }
        return String.valueOf(SearchAdvanceNetRequestPresenter.LJFF);
    }

    public static boolean LJFF(SearchEnterParam searchEnterParam) {
        String keyword;
        if (searchEnterParam != null && (keyword = searchEnterParam.getKeyword()) != null && StringUtilsKt.isNonNullOrEmpty(keyword)) {
            return true;
        }
        return false;
    }

    public static String LIZJ(SearchEnterParam enterParam) {
        String str;
        Map<String, String> linkedHashMap;
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        String lifeHomepageFreshType = enterParam.getLifeHomepageFreshType();
        String str2 = "";
        if (TextUtils.isEmpty(lifeHomepageFreshType)) {
            str = "";
        } else {
            INearbyDataProvider nearbyDataProvider = NearbyServiceImpl.LIZIZ().getNearbyDataProvider();
            if (nearbyDataProvider == null || (linkedHashMap = nearbyDataProvider.getDataForSearch(lifeHomepageFreshType)) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            str = linkedHashMap.get("poi_city");
        }
        if (!TextUtils.isEmpty(str)) {
            Map<?, ?> linkedHashMap2 = new LinkedHashMap<>();
            String intermediatePageParams = enterParam.getIntermediatePageParams();
            if (intermediatePageParams.length() > 0) {
                linkedHashMap2 = C02JM.LIZ(intermediatePageParams);
            }
            if (str != null) {
                str2 = str;
            }
            linkedHashMap2.put("poi_city", str2);
            return Json.INSTANCE.map2json(linkedHashMap2);
        }
        return enterParam.getIntermediatePageParams();
    }

    public static JSONObject LIZLLL(FeedModel feedModel) throws JSONException {
        JsonElement jsonElement;
        CopyOnWriteArrayList<RenderInfoItem> renderInfo;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        C1186340grt.LIZJ("qqq#getSettings");
        C1168600gPH c1168600gPH = null;
        if (feedModel != null && (renderInfo = feedModel.getRenderInfo()) != null && (renderInfoItem = renderInfo.get(0)) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null) {
            jsonElement = jsonObjectLIZ.get("meta_data");
        } else {
            jsonElement = null;
        }
        try {
            c1168600gPH = (C1168600gPH) GsonUtil.getGson().fromJson(jsonElement, C1168600gPH.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ly.sea40", "gset1", "java/lang/Exception", ProfileManager.VERSION);
        }
        JSONObject jSONObject = new JSONObject();
        if (c1168600gPH != null) {
            List<String> listLIZ = c1168600gPH.LIZ();
            if (listLIZ != null) {
                for (String str : listLIZ) {
                    Object valueByKey = ConfigCenter.getInstance().getValueByKey(str);
                    if (valueByKey == null) {
                        valueByKey = "";
                    }
                    jSONObject.put(str, valueByKey);
                }
            }
            List<String> listLIZIZ = c1168600gPH.LIZIZ();
            if (listLIZIZ != null) {
                for (String str2 : listLIZIZ) {
                    Object valueByKey2 = ConfigCenter.getInstance().getValueByKey(str2);
                    if (valueByKey2 == null) {
                        valueByKey2 = "";
                    }
                    jSONObject.put(str2, valueByKey2);
                }
            }
        }
        C1186340grt.LIZLLL("qqq#getSettings");
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04e8 A[Catch: Exception -> 0x04f2, TRY_LEAVE, TryCatch #4 {Exception -> 0x04f2, blocks: (B:190:0x04e2, B:192:0x04e8), top: B:205:0x04e2 }] */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v65, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ(androidx.fragment.app.FragmentActivity r26, X.C1168360gOt r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1168500gP7.LIZ(androidx.fragment.app.FragmentActivity, X.0gOt):org.json.JSONObject");
    }

    public static void LJ(JSONObject params, SearchEnterParam searchEnterParam, C1167880gO7 gsData) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(gsData, "gsData");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("clickMagnifyingGlassTime", LIZIZ(searchEnterParam));
        jSONObject.put("requestGSTime", String.valueOf(SearchAdvanceNetRequestPresenter.LIZIZ));
        jSONObject.put("responseGSTime", String.valueOf(SearchAdvanceNetRequestPresenter.LJ));
        jSONObject.put("postDataGSTime", String.valueOf(System.currentTimeMillis()));
        jSONObject.put("placeholderUpdateTime", SearchAdvanceNetRequestPresenter.LJIIIZ);
        params.put("performance", jSONObject);
    }
}
