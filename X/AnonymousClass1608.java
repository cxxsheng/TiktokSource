package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedane.aweme.map.api.data.RoutePlan;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.ui.map.PoiMapConstants$DistanceType;
import com.ss.android.ugc.aweme.poi.viewmodel.PoiMapParams;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1608, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1608 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, String str2) {
        JSONObject jSONObjectLJ;
        String strOptString;
        if (str == null || (jSONObjectLJ = C167H.LJ(str)) == null || (strOptString = jSONObjectLJ.optString(str2)) == null) {
            return "";
        }
        return strOptString;
    }

    public static void LIZIZ(C160F c160f, RoutePlan curRoutePlan) {
        PoiStruct poiStruct;
        String poiId;
        String backendType;
        String previousPage;
        String str;
        String str2;
        Double dValueOf;
        PoiMapConstants$DistanceType poiMapConstants$DistanceType;
        PoiBundle poiBundle;
        PoiBundle poiBundle2;
        PoiBundle poiBundle3;
        String str3;
        PoiMapParams poiMapParams;
        MutableLiveData<PoiDetail> mutableLiveData;
        PoiDetail value;
        MutableLiveData<PoiDetail> mutableLiveData2;
        PoiDetail value2;
        MutableLiveData<PoiDetail> mutableLiveData3;
        PoiDetail value3;
        Intrinsics.checkNotNullParameter(curRoutePlan, "curRoutePlan");
        String value4 = null;
        if (c160f != null && (mutableLiveData3 = c160f.f) != null && (value3 = mutableLiveData3.getValue()) != null) {
            poiStruct = value3.poiStruct;
        } else {
            poiStruct = null;
        }
        boolean zLIZIZ = C160M.LIZIZ(poiStruct);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_map");
        String str4 = "";
        if (c160f == null || (mutableLiveData2 = c160f.f) == null || (value2 = mutableLiveData2.getValue()) == null || (poiId = value2.getPoiId()) == null) {
            poiId = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
        if (c160f != null && (mutableLiveData = c160f.f) != null && (value = mutableLiveData.getValue()) != null) {
            backendType = value.getBackendType();
        } else {
            backendType = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", backendType);
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", zLIZIZ ? 1 : 0);
        if (c160f != null && (poiMapParams = c160f.c) != null) {
            previousPage = poiMapParams.getPreviousPage();
        } else {
            previousPage = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", previousPage);
        if (c160f != null && (poiBundle3 = c160f.g) != null && (str3 = poiBundle3.sessionId) != null) {
            str4 = str3;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str4);
        if (c160f != null && (poiBundle2 = c160f.g) != null) {
            str = poiBundle2.authorId;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        if (c160f != null && (poiBundle = c160f.g) != null) {
            str2 = poiBundle.awemeid;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("mode", curRoutePlan.getValue());
        if (c160f != null) {
            dValueOf = Double.valueOf(c160f.l);
        } else {
            dValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_distance_m", C160J.LIZJ(dValueOf));
        if (c160f != null && (poiMapConstants$DistanceType = c160f.f4221m) != null) {
            value4 = poiMapConstants$DistanceType.getValue();
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_distance_type", value4);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("poi_map_trans_mode_show", mapBuilder);
    }

    public static void LIZLLL(C160F c160f, String mobName) {
        PoiStruct poiStruct;
        String poiId;
        String backendType;
        String previousPage;
        PoiMapParams poiMapParams;
        PoiBundle poiBundle;
        String str;
        PoiMapParams poiMapParams2;
        MutableLiveData<PoiDetail> mutableLiveData;
        PoiDetail value;
        MutableLiveData<PoiDetail> mutableLiveData2;
        PoiDetail value2;
        MutableLiveData<PoiDetail> mutableLiveData3;
        PoiDetail value3;
        Intrinsics.checkNotNullParameter(mobName, "mobName");
        String previousPageEnterMethod = null;
        if (c160f != null && (mutableLiveData3 = c160f.f) != null && (value3 = mutableLiveData3.getValue()) != null) {
            poiStruct = value3.poiStruct;
        } else {
            poiStruct = null;
        }
        boolean zLIZIZ = C160M.LIZIZ(poiStruct);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str2 = "";
        if (c160f == null || (mutableLiveData2 = c160f.f) == null || (value2 = mutableLiveData2.getValue()) == null || (poiId = value2.getPoiId()) == null) {
            poiId = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
        if (c160f != null && (mutableLiveData = c160f.f) != null && (value = mutableLiveData.getValue()) != null) {
            backendType = value.getBackendType();
        } else {
            backendType = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", backendType);
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", zLIZIZ ? 1 : 0);
        if (c160f != null && (poiMapParams2 = c160f.c) != null) {
            previousPage = poiMapParams2.getPreviousPage();
        } else {
            previousPage = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", previousPage);
        if (c160f != null && (poiBundle = c160f.g) != null && (str = poiBundle.sessionId) != null) {
            str2 = str;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str2);
        if (c160f != null && (poiMapParams = c160f.c) != null) {
            previousPageEnterMethod = poiMapParams.getPreviousPageEnterMethod();
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_method", previousPageEnterMethod);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(mobName, mapBuilder);
    }

    public static void LIZJ(C160F c160f, RoutePlan curRoutePlan, RoutePlan targetMode) {
        PoiStruct poiStruct;
        String strRelease;
        String poiId;
        String backendType;
        String previousPage;
        String str;
        String str2;
        Double dValueOf;
        PoiMapConstants$DistanceType poiMapConstants$DistanceType;
        PoiBundle poiBundle;
        PoiBundle poiBundle2;
        PoiBundle poiBundle3;
        String str3;
        PoiMapParams poiMapParams;
        MutableLiveData<PoiDetail> mutableLiveData;
        PoiDetail value;
        MutableLiveData<PoiDetail> mutableLiveData2;
        PoiDetail value2;
        MutableLiveData<C160D> mutableLiveData3;
        C160D value3;
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZIZ3;
        MutableLiveData<PoiDetail> mutableLiveData4;
        PoiDetail value4;
        Intrinsics.checkNotNullParameter(curRoutePlan, "curRoutePlan");
        Intrinsics.checkNotNullParameter(targetMode, "targetMode");
        if (targetMode == curRoutePlan) {
            return;
        }
        String value5 = null;
        if (c160f != null && (mutableLiveData4 = c160f.f) != null && (value4 = mutableLiveData4.getValue()) != null) {
            poiStruct = value4.poiStruct;
        } else {
            poiStruct = null;
        }
        boolean zLIZIZ = C160M.LIZIZ(poiStruct);
        String str4 = "";
        if (c160f == null || (mutableLiveData3 = c160f.q) == null || (value3 = mutableLiveData3.getValue()) == null) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            int i = value3.LIZLLL;
            String strLIZIZ4 = GeckoXAdapter.INVALID_BUCKET_ID;
            if (i < 0) {
                strLIZIZ = GeckoXAdapter.INVALID_BUCKET_ID;
            } else {
                strLIZIZ = AnonymousClass1607.LIZIZ(i);
            }
            sb.append(strLIZIZ);
            sb.append(',');
            String strRelease2 = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease2);
            int i2 = value3.LIZJ;
            if (i2 < 0) {
                strLIZIZ2 = GeckoXAdapter.INVALID_BUCKET_ID;
            } else {
                strLIZIZ2 = AnonymousClass1607.LIZIZ(i2);
            }
            sb2.append(strLIZIZ2);
            sb2.append(',');
            String strRelease3 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease3);
            int i3 = value3.LIZIZ;
            if (i3 < 0) {
                strLIZIZ3 = GeckoXAdapter.INVALID_BUCKET_ID;
            } else {
                strLIZIZ3 = AnonymousClass1607.LIZIZ(i3);
            }
            sb3.append(strLIZIZ3);
            sb3.append(',');
            String strRelease4 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease4);
            int i4 = value3.LIZ;
            if (i4 >= 0) {
                strLIZIZ4 = AnonymousClass1607.LIZIZ(i4);
            }
            sb4.append(strLIZIZ4);
            strRelease = StringBuilderCache.release(sb4);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_map");
        if (c160f == null || (mutableLiveData2 = c160f.f) == null || (value2 = mutableLiveData2.getValue()) == null || (poiId = value2.getPoiId()) == null) {
            poiId = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
        if (c160f != null && (mutableLiveData = c160f.f) != null && (value = mutableLiveData.getValue()) != null) {
            backendType = value.getBackendType();
        } else {
            backendType = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", backendType);
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", zLIZIZ ? 1 : 0);
        if (c160f != null && (poiMapParams = c160f.c) != null) {
            previousPage = poiMapParams.getPreviousPage();
        } else {
            previousPage = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", previousPage);
        if (c160f != null && (poiBundle3 = c160f.g) != null && (str3 = poiBundle3.sessionId) != null) {
            str4 = str3;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str4);
        if (c160f != null && (poiBundle2 = c160f.g) != null) {
            str = poiBundle2.authorId;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        if (c160f != null && (poiBundle = c160f.g) != null) {
            str2 = poiBundle.awemeid;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("to_mode", targetMode.getValue());
        eventMapBuilderNewBuilder.appendParam("all_mode_time_min", strRelease);
        if (c160f != null) {
            dValueOf = Double.valueOf(c160f.l);
        } else {
            dValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_distance_m", C160J.LIZJ(dValueOf));
        if (c160f != null && (poiMapConstants$DistanceType = c160f.f4221m) != null) {
            value5 = poiMapConstants$DistanceType.getValue();
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_distance_type", value5);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("poi_map_trans_mode_switch", mapBuilder);
    }
}
