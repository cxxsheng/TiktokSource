package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.collect.component.DitoLabel;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.162i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207521162i {
    public static final String LJIIIIZZ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Object obj = ditoViewModel.z.get("sort_type");
        if (obj == null) {
            obj = 0;
        }
        if (Intrinsics.areEqual(obj, (Object) 0)) {
            return "by_time";
        }
        if (Intrinsics.areEqual(obj, (Object) 1)) {
            return "by_distance";
        }
        return "auto";
    }

    public static final String LJFF(DitoViewModel ditoViewModel) {
        String str;
        boolean z;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Object obj = ditoViewModel.z.get("selectorType1");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str4 = "by_all";
        if (z || Intrinsics.areEqual(str, "0")) {
            str2 = "by_all";
        } else {
            str2 = "by_area";
        }
        Object obj2 = ditoViewModel.z.get("selectorTypeCode");
        if ((obj2 instanceof String) && (str3 = (String) obj2) != null && str3.length() != 0 && !Intrinsics.areEqual(str3, "0")) {
            str4 = "by_type";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append('_');
        sb.append(str4);
        return StringBuilderCache.release(sb);
    }

    public static final Pair<String, String> LJII(DitoViewModel ditoViewModel) {
        String str;
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Object obj = ditoViewModel.z.get("shortcut_selector_json");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        List<DitoLabel> list = (List) GsonProtectorUtils.fromJson(ditoViewModel.n, str, new TypeToken<List<? extends DitoLabel>>() { // from class: X.0BDm
        }.getType());
        String str2 = "0";
        String str3 = "by_all";
        if (list != null) {
            for (DitoLabel ditoLabel : list) {
                if (ditoLabel.getLabelType() == 1) {
                    str2 = ProfileManager.VERSION;
                }
                if (ditoLabel.getLabelType() == 2) {
                    str3 = "by_l2";
                }
            }
        }
        return TuplesKt.to(str2, str3);
    }

    public static final void LIZ(EventMapBuilder eventMapBuilder, DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        JSONObject jSONObject = new JSONObject();
        C163C.LIZ(jSONObject, ditoViewModel);
        if (jSONObject.length() > 0) {
            eventMapBuilder.appendParam("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    public static final void LIZIZ(EventMapBuilder eventMapBuilder, DitoViewModel ditoViewModel) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Object obj = ((Map) ditoViewModel.b.getValue()).get("page_type");
        if ((obj instanceof String) && (str2 = (String) obj) != null) {
            eventMapBuilder.appendParam("page_type", str2);
        }
        Object obj2 = ((Map) ditoViewModel.b.getValue()).get("life_homepage_fresh_type");
        if ((obj2 instanceof String) && (str = (String) obj2) != null) {
            eventMapBuilder.appendParam("life_homepage_fresh_type", str);
        }
    }

    public static final Map<String, String> LJI(DitoViewModel ditoViewModel, BaseDitoView<?> ditoView, C207527162o c207527162o) {
        String poiId;
        SimplePoiInfoStruct simplePoiInfoStructLJI;
        SimplePoiInfoStruct simplePoiInfoStructLJI2;
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        Object obj = ditoViewModel.z.get("enter_from");
        String poiBackendType = null;
        if (!(obj instanceof String) || obj == null) {
            obj = "";
        }
        Pair<String, String> pairLJII = LJII(ditoViewModel);
        Pair[] pairArr = new Pair[11];
        String str = "collection_poi";
        pairArr[0] = TuplesKt.to("enter_from", "collection_poi");
        pairArr[1] = TuplesKt.to("enter_method", "click_full_list");
        pairArr[2] = TuplesKt.to("rank", String.valueOf(ditoView.getPosition()));
        pairArr[3] = TuplesKt.to("filter_option", LJFF(ditoViewModel));
        pairArr[4] = TuplesKt.to("sort_option", LJIIIIZZ(ditoViewModel));
        pairArr[5] = TuplesKt.to("previous_enter_from", obj);
        pairArr[6] = TuplesKt.to("quick_filter_type_service", pairLJII.getFirst());
        pairArr[7] = TuplesKt.to("quick_filter_type_class", pairLJII.getSecond());
        String str2 = ditoViewModel.y.get("tab_name");
        if (str2 != null) {
            str = str2;
        }
        pairArr[8] = TuplesKt.to("tab_name", str);
        if (c207527162o != null && (simplePoiInfoStructLJI2 = c207527162o.LJI()) != null) {
            poiId = simplePoiInfoStructLJI2.getPoiId();
        } else {
            poiId = null;
        }
        pairArr[9] = TuplesKt.to("poi_id", poiId);
        if (c207527162o != null && (simplePoiInfoStructLJI = c207527162o.LJI()) != null) {
            poiBackendType = simplePoiInfoStructLJI.getPoiBackendType();
        }
        pairArr[10] = TuplesKt.to("poi_backend_type", poiBackendType);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public static final EventMapBuilder LJ(int i, DitoViewModel ditoViewModel, SimplePoiInfoStruct simplePoiInfoStruct, String tabName, Function1<? super EventMapBuilder, Unit>... fillActionList) {
        String str;
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(fillActionList, "fillActionList");
        Object obj = ditoViewModel.z.get("enter_from");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        EventMapBuilder eventMapBuilderLIZLLL = LIZLLL(tabName, "click_full_list", str, i, simplePoiInfoStruct, "collection_poi");
        eventMapBuilderLIZLLL.appendParam("filter_option", LJFF(ditoViewModel));
        eventMapBuilderLIZLLL.appendParam("sort_option", LJIIIIZZ(ditoViewModel));
        for (Function1<? super EventMapBuilder, Unit> function1 : fillActionList) {
            if (function1 != null) {
                function1.invoke(eventMapBuilderLIZLLL);
            }
        }
        return eventMapBuilderLIZLLL;
    }

    public static final EventMapBuilder LIZLLL(String tabName, String str, String str2, int i, SimplePoiInfoStruct simplePoiInfoStruct, String str3) {
        String poiId;
        String poiBackendType;
        String str4;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        String cityCode = null;
        if (simplePoiInfoStruct != null) {
            poiId = simplePoiInfoStruct.getPoiId();
        } else {
            poiId = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
        if (simplePoiInfoStruct != null) {
            poiBackendType = simplePoiInfoStruct.getPoiBackendType();
        } else {
            poiBackendType = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBackendType);
        eventMapBuilderNewBuilder.appendParam("previous_enter_from", str2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("tab_name", tabName);
        eventMapBuilderNewBuilder.appendParam("rank", i);
        if (simplePoiInfoStruct != null) {
            cityCode = simplePoiInfoStruct.getCityCode();
        }
        if (C160M.LIZJ(cityCode)) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str4);
        return eventMapBuilderNewBuilder;
    }

    public static final EventMapBuilder LIZJ(int i, String str, SimplePoiInfoStruct simplePoiInfoStruct, C207526162n c207526162n, String tabName, String enterFrom, Function1<? super EventMapBuilder, Unit>... fillActionList) {
        String spuId;
        PoiSpuStruct poiSpuStructLJFF;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(fillActionList, "fillActionList");
        EventMapBuilder eventMapBuilderLIZLLL = LIZLLL(tabName, null, str, i, simplePoiInfoStruct, enterFrom);
        if (c207526162n != null && (poiSpuStructLJFF = c207526162n.LJFF()) != null) {
            spuId = poiSpuStructLJFF.getSpuId();
        } else {
            spuId = null;
        }
        eventMapBuilderLIZLLL.appendParam("product_id", spuId);
        eventMapBuilderLIZLLL.appendParam("detail_enter_page", enterFrom);
        for (Function1<? super EventMapBuilder, Unit> function1 : fillActionList) {
            if (function1 != null) {
                function1.invoke(eventMapBuilderLIZLLL);
            }
        }
        return eventMapBuilderLIZLLL;
    }
}
