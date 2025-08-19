package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfigKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchEasterEggConfig;
import com.ss.android.ugc.aweme.discover.model.SearchFilterBarStruct;
import com.ss.android.ugc.aweme.discover.model.SearchFilterStruct;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0Z4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898070Z4w {
    public static final Gson LIZ;

    static {
        Gson gson = GsonHolder.LIZIZ().getGson();
        Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
        LIZ = gson;
    }

    public static final GlobalDoodleConfig LJFF(C898510Z6o c898510Z6o) {
        Intrinsics.checkNotNullParameter(c898510Z6o, "<this>");
        BusinessConfig businessConfig = c898510Z6o.c;
        if (businessConfig != null) {
            return businessConfig.getGlobalDoodleConfig();
        }
        return null;
    }

    public static final boolean LJIIJ(FeedModel feedModel) {
        Intrinsics.checkNotNullParameter(feedModel, "<this>");
        if (feedModel.getBusinessData() != null) {
            CopyOnWriteArrayList<BusinessDataItem> businessData = feedModel.getBusinessData();
            Intrinsics.checkNotNull(businessData);
            if (businessData.size() != 0) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final SearchBackgroundConfig LIZ(FeedModel feedModel) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(feedModel, "<this>");
        try {
            JsonObject businessConfigJson = feedModel.getBusinessConfigJson();
            if (businessConfigJson == null || (jsonElement = businessConfigJson.get("search_background_config")) == null) {
                return null;
            }
            return (SearchBackgroundConfig) LIZ.fromJson(jsonElement, SearchBackgroundConfig.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.fee10", "bacon", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final BottomBarConfig LIZIZ(FeedModel feedModel) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(feedModel, "<this>");
        try {
            JsonObject businessConfigJson = feedModel.getBusinessConfigJson();
            if (businessConfigJson == null || (jsonElement = businessConfigJson.get("bottom_bar_config")) == null) {
                return null;
            }
            return (BottomBarConfig) LIZ.fromJson(jsonElement, BottomBarConfig.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.fee10", "botbarcon", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Integer LIZJ(C898510Z6o c898510Z6o) {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(c898510Z6o, "<this>");
        try {
            JsonObject businessConfigJson = c898510Z6o.getBusinessConfigJson();
            if (businessConfigJson == null || (asJsonObject = businessConfigJson.getAsJsonObject("life_service_global")) == null || (jsonElement = asJsonObject.get("clear_city_info")) == null) {
                return null;
            }
            return (Integer) LIZ.fromJson(jsonElement, Integer.TYPE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.fee10", "clecii", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final int LIZLLL(FeedModel feedModel) {
        String str;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(feedModel, "<this>");
        Map<String, String> mapLJIILIIL = LJIILIIL(feedModel);
        if (mapLJIILIIL != null && (str = mapLJIILIIL.get("cursor")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    public static final SearchEasterEggConfig LJ(C898510Z6o c898510Z6o) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(c898510Z6o, "<this>");
        try {
            JsonObject businessConfigJson = c898510Z6o.getBusinessConfigJson();
            if (businessConfigJson == null || (jsonElement = businessConfigJson.get("search_easter_egg_config")) == null) {
                return null;
            }
            return (SearchEasterEggConfig) LIZ.fromJson(jsonElement, SearchEasterEggConfig.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.fee10", "easegd", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Map LJII(C898510Z6o c898510Z6o) {
        Object objCreateFailure;
        GlobalDoodleConfig globalDoodleConfigLJI;
        String hotspotAdditionalInfo;
        Intrinsics.checkNotNullParameter(c898510Z6o, "<this>");
        Object obj = null;
        try {
            globalDoodleConfigLJI = LJI(c898510Z6o);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.fee10", "getHotSpotAdditionalInfo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (globalDoodleConfigLJI == null || (hotspotAdditionalInfo = globalDoodleConfigLJI.getHotspotAdditionalInfo()) == null) {
            return null;
        }
        objCreateFailure = PrefetchConfigKt.toStringMap(new JSONObject(hotspotAdditionalInfo));
        Result.m1866constructorimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Map) obj;
    }

    public static final SearchImmersiveConfig LJIIIZ(C898510Z6o c898510Z6o) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(c898510Z6o, "<this>");
        try {
            JsonObject businessConfigJson = c898510Z6o.getBusinessConfigJson();
            if (businessConfigJson == null || (jsonElement = businessConfigJson.get("search_immersive_config")) == null) {
                return null;
            }
            return (SearchImmersiveConfig) LIZ.fromJson(jsonElement, SearchImmersiveConfig.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.fee10", "imm1con", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final String LJIIL(FeedModel feedModel) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(feedModel, "<this>");
        String asString = null;
        try {
            JsonObject businessConfigJson = feedModel.getBusinessConfigJson();
            if (businessConfigJson != null && (jsonElement = businessConfigJson.get("keyword")) != null) {
                asString = jsonElement.getAsString();
                return asString;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.fee10", "key2", "java/lang/Exception", ProfileManager.VERSION);
        }
        return asString;
    }

    public static final Map<String, String> LJIILIIL(FeedModel feedModel) {
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(feedModel, "<this>");
        GlobalDoodleConfig globalDoodleConfigLJIIIIZZ = LJIIIIZZ(feedModel);
        if (globalDoodleConfigLJIIIIZZ != null && (map = globalDoodleConfigLJIIIIZZ.nextPageBundle) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }
        return null;
    }

    public static final String LJIILJJIL(C898510Z6o c898510Z6o) {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(c898510Z6o, "<this>");
        try {
            JsonObject businessConfigJson = c898510Z6o.getBusinessConfigJson();
            if (businessConfigJson == null || (asJsonObject = businessConfigJson.getAsJsonObject("life_service_global")) == null || (jsonElement = asJsonObject.get("normal_poi_empty")) == null) {
                return null;
            }
            return (String) LIZ.fromJson(jsonElement, String.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.fee10", "norpoiemp", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final String LJIILL(C898510Z6o c898510Z6o) {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(c898510Z6o, "<this>");
        try {
            JsonObject businessConfigJson = c898510Z6o.getBusinessConfigJson();
            if (businessConfigJson == null || (asJsonObject = businessConfigJson.getAsJsonObject("life_service_global")) == null || (jsonElement = asJsonObject.get("update_mall_city_code")) == null) {
                return null;
            }
            return (String) LIZ.fromJson(jsonElement, String.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.fee10", "umalcicod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final GlobalDoodleConfig LJI(FeedModel feedModel) {
        JsonElement jsonElement;
        List<PoiClassFilterOptionStruct> filterSettings;
        Intrinsics.checkNotNullParameter(feedModel, "<this>");
        JsonObject businessConfigJson = feedModel.getBusinessConfigJson();
        if (businessConfigJson != null && (jsonElement = businessConfigJson.get("general_search_config")) != null) {
            Gson gson = LIZ;
            SearchFilterStruct searchFilterStruct = (SearchFilterStruct) GsonProtectorUtils.fromJson(gson, jsonElement, SearchFilterStruct.class);
            try {
                Object objFromJson = GsonProtectorUtils.fromJson(gson, jsonElement, (Class<Object>) GlobalDoodleConfig.class);
                GlobalDoodleConfig globalDoodleConfig = (GlobalDoodleConfig) objFromJson;
                if (globalDoodleConfig != null) {
                    SearchFilterBarStruct filterBar = searchFilterStruct.getFilterBar();
                    if (filterBar != null) {
                        filterSettings = filterBar.getFilterSettings();
                    } else {
                        filterSettings = null;
                    }
                    globalDoodleConfig.filterSettings = filterSettings;
                }
                return (GlobalDoodleConfig) objFromJson;
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.fee10", "genseacon", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static final GlobalDoodleConfig LJIIIIZZ(FeedModel feedModel) {
        List<PoiClassFilterOptionStruct> filterSettings;
        GlobalDoodleConfig globalDoodleConfig;
        Intrinsics.checkNotNullParameter(feedModel, "<this>");
        JsonObject businessConfigJson = feedModel.getBusinessConfigJson();
        if (businessConfigJson == null) {
            return null;
        }
        Object globalDoodleConfigCache = feedModel.getGlobalDoodleConfigCache();
        if ((globalDoodleConfigCache instanceof GlobalDoodleConfig) && (globalDoodleConfig = (GlobalDoodleConfig) globalDoodleConfigCache) != null) {
            return globalDoodleConfig;
        }
        try {
            Gson gson = LIZ;
            Object objFromJson = GsonProtectorUtils.fromJson(gson, (JsonElement) businessConfigJson, (Class<Object>) GlobalDoodleConfig.class);
            GlobalDoodleConfig globalDoodleConfig2 = (GlobalDoodleConfig) objFromJson;
            if (globalDoodleConfig2 != null) {
                SearchFilterBarStruct filterBar = ((SearchFilterStruct) GsonProtectorUtils.fromJson(gson, (JsonElement) businessConfigJson, SearchFilterStruct.class)).getFilterBar();
                if (filterBar != null) {
                    filterSettings = filterBar.getFilterSettings();
                } else {
                    filterSettings = null;
                }
                globalDoodleConfig2.filterSettings = filterSettings;
                feedModel.setGlobalDoodleConfigCache(globalDoodleConfig2);
            }
            return (GlobalDoodleConfig) objFromJson;
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.fee10", "gldoo1con", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return null;
        }
    }

    public static final boolean LJIIJJI(C898510Z6o c898510Z6o) {
        JsonElement jsonElement;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(c898510Z6o, "<this>");
        JsonObject businessConfigJson = c898510Z6o.getBusinessConfigJson();
        if (businessConfigJson == null || (jsonElement = businessConfigJson.get("is_trending_page")) == null || jsonElement.isJsonNull()) {
            return false;
        }
        try {
            boolean z = true;
            if (jsonElement.getAsInt() != 1) {
                z = false;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.fee10", "isTrendingPage", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
