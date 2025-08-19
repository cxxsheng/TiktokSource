package X;

import android.text.TextUtils;
import com.bytedance.locallife.poi.settings.IPoiSetting;
import com.ss.android.ugc.aweme.poi.mob.PoiDynamicParamsConfig;
import com.ss.android.ugc.aweme.poi.mob.SingleParamsConfig;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fyv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412020Fyv {
    public static final HashMap<String, C412020Fyv> LJ = new HashMap<>();
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, SingleParamsConfig> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, SingleParamsConfig> LIZJ = new ConcurrentHashMap<>();
    public final PoiDynamicParamsConfig LIZLLL;

    public C412020Fyv() {
        PoiDynamicParamsConfig poiDynamicParamsConfigLJI;
        PoiSetting poiSettingLIZ = IPoiSetting.LIZ();
        if (poiSettingLIZ != null) {
            poiDynamicParamsConfigLJI = poiSettingLIZ.LJI();
        } else {
            poiDynamicParamsConfigLJI = null;
        }
        this.LIZLLL = poiDynamicParamsConfigLJI;
        if (poiDynamicParamsConfigLJI == null) {
            C1015280cPz.LIZJ("poi_fata_error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("scene_type", "poi_dynamic_params_error"), TuplesKt.to("error_description", "poi_dynamic_settings_error")));
            return;
        }
        List<SingleParamsConfig> listLIZJ = poiDynamicParamsConfigLJI.LIZJ();
        if (listLIZJ == null) {
            return;
        }
        for (SingleParamsConfig singleParamsConfig : listLIZJ) {
            String strLIZJ = singleParamsConfig.LIZJ();
            if (strLIZJ != null && !TextUtils.isEmpty(singleParamsConfig.LIZJ())) {
                this.LIZJ.put(strLIZJ, singleParamsConfig);
            }
        }
    }

    public final void LIZLLL(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        PoiDynamicParamsConfig poiDynamicParamsConfig = this.LIZLLL;
        if (poiDynamicParamsConfig != null && poiDynamicParamsConfig.LIZ()) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            LIZJ(entry.getKey(), entry.getValue());
        }
    }

    public final void LIZJ(String str, String str2) {
        if (str2 == null) {
            return;
        }
        this.LIZ.put(str, str2);
        if (!this.LIZIZ.containsKey(str)) {
            if (this.LIZJ.containsKey(str)) {
                SingleParamsConfig singleParamsConfig = this.LIZJ.get(str);
                if (singleParamsConfig != null) {
                    this.LIZIZ.put(str, singleParamsConfig);
                    return;
                }
                return;
            }
            this.LIZIZ.put(str, new SingleParamsConfig(str, false, 0, 0));
        }
    }

    public final void LIZ(HashMap<String, String> map, HashMap<String, String> map2) {
        String str;
        AbstractMap abstractMap = map;
        if (map == null) {
            abstractMap = this.LIZ;
        }
        for (Map.Entry<String, String> entry : abstractMap.entrySet()) {
            SingleParamsConfig singleParamsConfig = this.LIZIZ.get(entry.getKey());
            if (singleParamsConfig != null && !singleParamsConfig.LIZ()) {
                if (singleParamsConfig.LIZIZ() == 0) {
                    if (!map2.containsKey(entry.getKey()) || (str = map2.get(entry.getKey())) == null || str.length() == 0) {
                        String key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "paramEntry.key");
                        String value = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "paramEntry.value");
                        map2.put(key, value);
                    }
                } else {
                    String key2 = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key2, "paramEntry.key");
                    String value2 = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "paramEntry.value");
                    map2.put(key2, value2);
                }
            }
        }
    }

    public final void LIZIZ(HashMap<String, String> map, ConcurrentHashMap<String, String> concurrentHashMap) {
        AbstractMap abstractMap = map;
        if (concurrentHashMap == null) {
            return;
        }
        if (map == null) {
            abstractMap = this.LIZ;
        }
        for (Map.Entry<String, String> entry : abstractMap.entrySet()) {
            SingleParamsConfig singleParamsConfig = this.LIZIZ.get(entry.getKey());
            if (singleParamsConfig != null && !singleParamsConfig.LIZ()) {
                String str = "";
                if (singleParamsConfig.LIZLLL() == 0) {
                    if (concurrentHashMap.containsKey(entry.getKey()) && !Intrinsics.areEqual(concurrentHashMap.get(entry.getKey()), "")) {
                        C1015280cPz.LIZJ("poi_fata_error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("scene_type", "poi_dynamic_params_error"), TuplesKt.to("error_description", entry.getKey())));
                    } else {
                        String key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "paramEntry.key");
                        String value = entry.getValue();
                        if (value != null) {
                            str = value;
                        }
                        concurrentHashMap.put(key, str);
                    }
                } else {
                    String key2 = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key2, "paramEntry.key");
                    String value2 = entry.getValue();
                    if (value2 != null) {
                        str = value2;
                    }
                    concurrentHashMap.put(key2, str);
                }
            }
        }
    }
}
