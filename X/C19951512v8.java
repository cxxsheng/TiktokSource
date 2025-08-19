package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.infra.FeatureTimeSeriesDayTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12v8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19951512v8 extends C19948612uf {
    public static final C19951512v8 b = new C19951512v8();

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureTimeSeriesDayTypeConfig fTypeTimeSeriesDay;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeTimeSeriesDay = features.getFTypeTimeSeriesDay()) != null && fTypeTimeSeriesDay.getEnable()) {
            C19951612v9.LIZ = true;
            C19951612v9.LIZJ = Math.max(C19951612v9.LIZIZ, fTypeTimeSeriesDay.getRange());
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureTimeSeriesDayTypeConfig fTypeTimeSeriesDay;
        C0ISC c0isc;
        Object objLIZLLL;
        JSONObject jSONObject;
        C967350bAg c967350bAgLIZJ;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeTimeSeriesDay = features.getFTypeTimeSeriesDay()) == null || !fTypeTimeSeriesDay.getEnable()) {
            return;
        }
        Map<String, Object> mapLIZLLL = inputData.LIZLLL();
        int range = fTypeTimeSeriesDay.getRange();
        boolean useObjMode = fTypeTimeSeriesDay.getUseObjMode();
        List<Integer> filter = fTypeTimeSeriesDay.getFilter();
        List<String> subTypeList = fTypeTimeSeriesDay.getSubTypeList();
        if (subTypeList == null) {
            subTypeList = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean zContains = subTypeList.contains("all");
        if (range > 0) {
            Intrinsics.checkNotNullParameter(C967350bAg.LIZIZ, "<this>");
            Intrinsics.checkNotNullParameter(filter, "filter");
            C19951812vB c19951812vB = C19951712vA.LIZ;
            c19951812vB.getClass();
            if (C19951612v9.LIZ) {
                ArrayList arrayList = new ArrayList();
                Iterator<ConcurrentLinkedDeque<String>> it = c19951812vB.LIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                int i = 0;
                while (it.hasNext()) {
                    Iterator<String> it2 = it.next().iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        String next = it2.next();
                        C967340bAf c967340bAf = C967350bAg.LIZIZ;
                        Intrinsics.checkNotNull(next);
                        if (C967340bAf.LIZ(next, filter) && (c967350bAgLIZJ = c19951812vB.LIZJ(next)) != null) {
                            arrayList.add(c967350bAgLIZJ);
                        }
                    }
                    i++;
                    if (i > range) {
                        break;
                    }
                }
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (arrayList != null) {
                        c0isc = (C0ISC) CollectionsKt___CollectionsKt.getOrNull(arrayList, i2);
                    } else {
                        c0isc = null;
                    }
                    if (zContains) {
                        if (c0isc != null) {
                            for (Map.Entry<String, Object> entry : c0isc.LIZ.entrySet()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("ts_d_");
                                sb.append(entry.getKey());
                                sb.append('_');
                                sb.append(i2);
                                mapLIZLLL.put(StringBuilderCache.release(sb), entry.getValue());
                            }
                        }
                    } else {
                        for (String str : subTypeList) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("ts_d_");
                            sb2.append(str);
                            sb2.append('_');
                            sb2.append(i2);
                            String strRelease = StringBuilderCache.release(sb2);
                            if (c0isc != null) {
                                objLIZLLL = c0isc.LIZLLL(str);
                            } else {
                                objLIZLLL = null;
                            }
                            mapLIZLLL.put(strRelease, objLIZLLL);
                        }
                    }
                    if (useObjMode) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ts_d_obj_");
                        sb3.append(i2);
                        String strRelease2 = StringBuilderCache.release(sb3);
                        if (c0isc == null || (jSONObject = c0isc.LJIIIIZZ().optJSONObject("map")) == null) {
                            jSONObject = new JSONObject();
                        }
                        mapLIZLLL.put(strRelease2, jSONObject);
                    }
                }
            }
        }
    }
}
