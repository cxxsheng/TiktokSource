package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.164S, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C164S {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(PoiBundle poiBundle, EventMapBuilder eventMapBuilder) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (poiBundle != null && poiBundle.enterBy75Page) {
            str = "75";
        } else {
            str = "full";
        }
        eventMapBuilder.appendParam("enter_from", "poi_page");
        eventMapBuilder.appendParam("75_full_flag", str);
        String str8 = null;
        if (poiBundle != null) {
            str2 = poiBundle.backendType;
        } else {
            str2 = null;
        }
        eventMapBuilder.appendParam("poi_backend_type", str2);
        if (poiBundle != null) {
            str3 = poiBundle.poiId;
        } else {
            str3 = null;
        }
        eventMapBuilder.appendParam("poi_id", str3);
        if (poiBundle != null) {
            str4 = poiBundle.cityCode;
        } else {
            str4 = null;
        }
        if (!C160M.LIZJ(str4)) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("poi_device_samecity", str5);
        if (poiBundle != null) {
            str6 = poiBundle.enterId;
        } else {
            str6 = null;
        }
        eventMapBuilder.appendParam("poi_enter_id", str6);
        if (poiBundle != null) {
            str7 = poiBundle.from;
        } else {
            str7 = null;
        }
        eventMapBuilder.appendParam("poi_enter_page", str7);
        if (poiBundle != null) {
            str8 = poiBundle.enterMethod;
        }
        eventMapBuilder.appendParam("poi_enter_method", str8);
        eventMapBuilder.appendParam("poi_pic_mode", "2");
        eventMapBuilder.appendParam("is_check_in_video", "0");
    }

    public static void LIZJ(PoiBundle poiBundle, String str, String str2, String str3, String str4, String str5) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("top_pic_status", str);
        eventMapBuilderNewBuilder.appendParam("section_type", str2);
        eventMapBuilderNewBuilder.appendParam("is_video", str5);
        if (str3 != null) {
            eventMapBuilderNewBuilder.appendParam("module_name", str3);
        }
        if (str4 != null) {
            eventMapBuilderNewBuilder.appendParam("tab_name", str4);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(poiBundle, eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("show_poi_pic_operation", mapBuilder);
    }

    public static void LIZIZ(PoiBundle poiBundle, String str, String str2, String str3, String str4, String str5, String str6) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("top_pic_status", str2);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("section_type", str3);
        eventMapBuilderNewBuilder.appendParam("is_video", str6);
        if (str4 != null) {
            eventMapBuilderNewBuilder.appendParam("module_name", str4);
        }
        if (str5 != null) {
            eventMapBuilderNewBuilder.appendParam("tab_name", str5);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(poiBundle, eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("poi_pic_operation", mapBuilder);
    }
}
