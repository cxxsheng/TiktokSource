package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12uA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19945512uA extends C19948612uf {
    public static final C19945512uA b = new C19945512uA();
    public static boolean c;
    public static boolean d;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureTypeConfig fTypeGAction;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeGAction = features.getFTypeGAction()) != null && fTypeGAction.getEnable() && !d) {
            d = true;
            C595102Dq.LIZ().LJIIJ(C19953012vN.a);
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureTypeConfig fTypeGAction;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeGAction = features.getFTypeGAction()) == null || !fTypeGAction.getEnable()) {
            return;
        }
        Map<String, Object> mapLIZLLL = inputData.LIZLLL();
        for (String str : C19953012vN.b) {
            if (C19953012vN.a.LIZJ(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("g_");
                sb.append(str);
                sb.append("_cnt");
                mapLIZLLL.put(StringBuilderCache.release(sb), Float.valueOf(C19948712ug.LIZJ(C19950012ut.LIZIZ, str, 0.0f)));
            }
        }
        Map<String, String> map = C19953012vN.e;
        for (String str2 : map.keySet()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("g_");
            sb2.append(str2);
            sb2.append("_gap_time_ms");
            String strRelease = StringBuilderCache.release(sb2);
            C19950012ut c19950012ut = C19950012ut.LIZIZ;
            String str3 = map.get(str2);
            c19950012ut.getClass();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("latest_");
            sb3.append(str3);
            sb3.append("_time_ms");
            mapLIZLLL.put(strRelease, Long.valueOf(jCurrentTimeMillis - C199926134f.LJ(StringBuilderCache.release(sb3), -1L)));
        }
        int range = fTypeGAction.getRange();
        boolean zContainSubType = fTypeGAction.containSubType("his_page");
        if (range > 0 && zContainSubType) {
            C19950012ut.LIZIZ.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator<C19945612uB> it = C19950012ut.LIZLLL.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            int i = 0;
            do {
                if (it.hasNext()) {
                    arrayList.add(it.next());
                } else {
                    arrayList.add(null);
                }
                i++;
            } while (i < range);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Iterator it2 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            int i2 = 0;
            while (it2.hasNext()) {
                C19945612uB c19945612uB = (C19945612uB) it2.next();
                if (c19945612uB != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("g_his_page_");
                    sb4.append(i2);
                    mapLIZLLL.put(StringBuilderCache.release(sb4), c19945612uB.LIZ);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("g_his_page_gap_");
                    sb5.append(i2);
                    mapLIZLLL.put(StringBuilderCache.release(sb5), Long.valueOf(jCurrentTimeMillis2 - c19945612uB.LIZIZ));
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("g_his_page_");
                    sb6.append(i2);
                    mapLIZLLL.put(StringBuilderCache.release(sb6), "");
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("g_his_page_gap_");
                    sb7.append(i2);
                    mapLIZLLL.put(StringBuilderCache.release(sb7), 0);
                }
                i2++;
            }
        }
    }
}
