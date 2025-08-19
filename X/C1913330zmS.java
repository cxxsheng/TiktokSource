package X;

import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913330zmS {
    public final boolean LIZ;
    public final Map<String, Map<String, Boolean>> LIZIZ = new LinkedHashMap();

    public C1913330zmS() {
        boolean zBooleanValue;
        Boolean bool;
        boolean zBooleanValue2;
        Boolean bool2;
        Boolean bool3;
        this.LIZ = true;
        Map<String, Object> nestedScrollV2EnableByScene = DitoCommonSettings.LIZ().getNestedScrollV2EnableByScene();
        if (nestedScrollV2EnableByScene != null) {
            for (Map.Entry<String, Object> entry : nestedScrollV2EnableByScene.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (Intrinsics.areEqual(key, "default")) {
                    Object value2 = entry.getValue();
                    if ((value2 instanceof Boolean) && (bool = (Boolean) value2) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    this.LIZ = zBooleanValue;
                } else if (value instanceof Map) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry2 : ((Map) value).entrySet()) {
                        Object key2 = entry2.getKey();
                        Object value3 = entry2.getValue();
                        if (Intrinsics.areEqual(key2, "default")) {
                            if ((value3 instanceof Boolean) && (bool2 = (Boolean) value3) != null) {
                                zBooleanValue2 = bool2.booleanValue();
                            } else {
                                zBooleanValue2 = this.LIZ;
                            }
                            linkedHashMap.put("default", Boolean.valueOf(zBooleanValue2));
                        } else if ((key2 instanceof String) && (value3 instanceof Boolean) && (bool3 = (Boolean) value3) != null) {
                            linkedHashMap.put(key2, Boolean.valueOf(bool3.booleanValue()));
                        }
                    }
                    this.LIZIZ.put(key, linkedHashMap);
                }
            }
        }
    }

    public static boolean LIZ(C1913330zmS c1913330zmS, DitoViewModel ditoViewModel, Map config, int i) {
        boolean z;
        String strLJIILL;
        boolean zBooleanValue;
        if ((i & 2) != 0) {
            z = c1913330zmS.LIZ;
        } else {
            z = false;
        }
        if ((i & 4) != 0) {
            config = c1913330zmS.LIZIZ;
        }
        c1913330zmS.getClass();
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(ditoViewModel.LJIILL(), "poi_detail_ng")) {
            strLJIILL = "poi_detail";
        } else {
            strLJIILL = ditoViewModel.LJIILL();
        }
        String strLIZLLL = C1912220zkf.LIZLLL(ditoViewModel);
        Map map = (Map) config.get(strLJIILL);
        if (map != null && strLIZLLL != null) {
            Boolean bool = (Boolean) map.get(strLIZLLL);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                Boolean bool2 = (Boolean) map.get("default");
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                } else {
                    zBooleanValue = z;
                }
            }
        } else {
            zBooleanValue = c1913330zmS.LIZ;
        }
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("useBodyRecycleView scene:");
        sb.append(strLJIILL);
        sb.append(",use:");
        sb.append(zBooleanValue);
        sb.append(",bizCode:");
        sb.append(C1912220zkf.LIZLLL(ditoViewModel));
        sb.append(",defaultVal:");
        sb.append(z);
        sb.append(",sceneConfig:");
        sb.append(c1913330zmS.LIZIZ);
        c1916390zrO.i("Dito", StringBuilderCache.release(sb));
        return zBooleanValue;
    }
}
