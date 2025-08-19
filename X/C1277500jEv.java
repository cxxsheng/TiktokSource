package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.infra.FeatureSpeedTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277500jEv extends C19948612uf {
    public static final C1277500jEv b = new C1277500jEv();
    public static boolean c;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureSpeedTypeConfig fTypeSpeed;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeSpeed = features.getFTypeSpeed()) != null && fTypeSpeed.getEnable()) {
            c = true;
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureSpeedTypeConfig fTypeSpeed;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeSpeed = features.getFTypeSpeed()) != null && fTypeSpeed.getEnable() && fTypeSpeed.getRange() > 0) {
            Map<String, Object> mapLIZLLL = inputData.LIZLLL();
            int range = fTypeSpeed.getRange();
            LinkedList<C1277510jEw> linkedList = C1277510jEw.LJFF;
            C1277510jEw first = null;
            if (linkedList.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                C1277510jEw.LJ.readLock().lock();
                try {
                    int iMin = Math.min(range, linkedList.size());
                    for (int i = 0; i < iMin; i++) {
                        arrayList.add(C1277510jEw.LJFF.get(i));
                    }
                } finally {
                    C1277510jEw.LJ.readLock().unlock();
                }
            }
            LinkedList<C1277510jEw> linkedList2 = C1277510jEw.LJFF;
            if (!linkedList2.isEmpty()) {
                first = linkedList2.getFirst();
            }
            int range2 = fTypeSpeed.getRange();
            for (int i2 = 0; i2 < range2; i2++) {
                if (first != null && arrayList != null && i2 < arrayList.size()) {
                    Object obj = arrayList.get(i2);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    C1277510jEw c1277510jEw = (C1277510jEw) obj;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('f');
                    int i3 = i2 + 1;
                    sb.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb), Float.valueOf((float) c1277510jEw.LIZIZ));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('s');
                    sb2.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb2), Float.valueOf((float) (c1277510jEw.LIZ / 8000)));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('i');
                    sb3.append(i3);
                    mapLIZLLL.put(StringBuilderCache.release(sb3), Float.valueOf(first.LIZLLL - c1277510jEw.LIZLLL));
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append('f');
                    int i4 = i2 + 1;
                    sb4.append(i4);
                    mapLIZLLL.put(StringBuilderCache.release(sb4), Float.valueOf(0.0f));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append('s');
                    sb5.append(i4);
                    mapLIZLLL.put(StringBuilderCache.release(sb5), Float.valueOf(0.0f));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append('i');
                    sb6.append(i4);
                    mapLIZLLL.put(StringBuilderCache.release(sb6), Float.valueOf(0.0f));
                }
            }
        }
    }
}
