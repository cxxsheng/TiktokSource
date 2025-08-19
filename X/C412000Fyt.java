package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.poi.mob.PoiDynamicParamsConfig;
import com.ss.android.ugc.aweme.poi.mob.SingleParamsConfig;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fyt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412000Fyt {
    public static final HashMap<String, C412000Fyt> LIZLLL = new HashMap<>();
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, SingleParamsConfig> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, SingleParamsConfig> LIZJ = new ConcurrentHashMap<>();

    public C412000Fyt() {
        PoiDynamicParamsConfig poiDynamicParamsConfigLJI;
        PoiSetting poiSettingLIZ = C16KL.LIZ();
        if (poiSettingLIZ != null && (poiDynamicParamsConfigLJI = poiSettingLIZ.LJI()) != null) {
            List<SingleParamsConfig> listLIZJ = poiDynamicParamsConfigLJI.LIZJ();
            if (listLIZJ != null) {
                for (SingleParamsConfig singleParamsConfig : listLIZJ) {
                    String strLIZJ = singleParamsConfig.LIZJ();
                    if (strLIZJ != null && !TextUtils.isEmpty(singleParamsConfig.LIZJ())) {
                        this.LIZJ.put(strLIZJ, singleParamsConfig);
                    }
                }
                return;
            }
            return;
        }
        C1002310c54.LIZJ("poi_fata_error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("scene_type", "poi_dynamic_params_error"), TuplesKt.to("error_description", "poi_dynamic_settings_error")));
    }

    public final void LIZ(HashMap map) {
        CharSequence charSequence;
        for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
            SingleParamsConfig singleParamsConfig = this.LIZIZ.get(entry.getKey());
            if (singleParamsConfig != null && !singleParamsConfig.LIZ()) {
                if (singleParamsConfig.LIZIZ() == 0) {
                    if (!map.containsKey(entry.getKey()) || (charSequence = (CharSequence) map.get(entry.getKey())) == null || charSequence.length() == 0) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                } else {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
    }

    public static void LIZIZ(C412000Fyt c412000Fyt, ConcurrentHashMap concurrentHashMap) {
        if (concurrentHashMap != null) {
            for (Map.Entry<String, String> entry : c412000Fyt.LIZ.entrySet()) {
                SingleParamsConfig singleParamsConfig = c412000Fyt.LIZIZ.get(entry.getKey());
                if (singleParamsConfig != null && !singleParamsConfig.LIZ()) {
                    String str = "";
                    if (singleParamsConfig.LIZLLL() == 0) {
                        if (concurrentHashMap.containsKey(entry.getKey()) && !Intrinsics.areEqual(concurrentHashMap.get(entry.getKey()), "")) {
                            C1002310c54.LIZJ("poi_fata_error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("scene_type", "poi_dynamic_params_error"), TuplesKt.to("error_description", entry.getKey())));
                        } else {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            if (value != null) {
                                str = value;
                            }
                            concurrentHashMap.put(key, str);
                        }
                    } else {
                        String key2 = entry.getKey();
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
}
