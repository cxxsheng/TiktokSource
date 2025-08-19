package X;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;

/* renamed from: X.0p8N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1504080p8N {
    public static String LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            return Base64.encodeToString(str.getBytes(), 0);
        }
        return "";
    }

    public static void LIZ(String str, EventMapBuilder eventMapBuilder) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        eventMapBuilder.appendParam("poi_city", str);
        if (C160M.LIZJ(str)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilder.appendParam("poi_device_samecity", str2);
    }

    public static void LIZJ(SimplePoiInfoStruct simplePoiInfoStruct, String str, EventMapBuilder eventMapBuilder) {
        if (simplePoiInfoStruct != null) {
            if (!TextUtils.isEmpty(simplePoiInfoStruct.getPoiBackendType())) {
                eventMapBuilder.appendParam("poi_backend_type", simplePoiInfoStruct.getPoiBackendType());
            }
            LIZ(simplePoiInfoStruct.getCityCode(), eventMapBuilder);
        }
        C1002310c54.LIZJ(str, eventMapBuilder.builder());
    }
}
