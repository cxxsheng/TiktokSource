package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12t5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19938812t5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String name, SmartOutputData smartOutputData, String str, int i, int i2) throws JSONException {
        String string;
        Object objWrap;
        Intrinsics.checkNotNullParameter(name, "name");
        if (smartOutputData != null && smartOutputData.success()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Float value = smartOutputData.getValue();
            if (value != null) {
                float fFloatValue = value.floatValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name);
                sb.append(".value");
                LIZ(i, i2, jCurrentTimeMillis, Float.valueOf(fFloatValue), StringBuilderCache.release(sb), str);
                Object extData = smartOutputData.getExtData("threshold");
                if (extData != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(name);
                    sb2.append(".threshold");
                    LIZ(i, i2, jCurrentTimeMillis, extData, StringBuilderCache.release(sb2), str);
                }
            }
            String label = smartOutputData.getLabel();
            if (label != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(name);
                sb3.append(".label");
                LIZ(i, i2, jCurrentTimeMillis, label, StringBuilderCache.release(sb3), str);
                Float fLIZ = smartOutputData.LIZ();
                if (fLIZ != null) {
                    float fFloatValue2 = fLIZ.floatValue();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(name);
                    sb4.append(".label_score");
                    LIZ(i, i2, jCurrentTimeMillis, Float.valueOf(fFloatValue2), StringBuilderCache.release(sb4), str);
                }
                Map<String, Float> map = smartOutputData.LIZIZ;
                if (map != null && (objWrap = JSONObject.wrap(map)) != null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(name);
                    sb5.append(".scoreMap");
                    LIZ(i, i2, jCurrentTimeMillis, objWrap, StringBuilderCache.release(sb5), str);
                }
                Object extData2 = smartOutputData.getExtData("block_label");
                if (extData2 != null) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(name);
                    sb6.append(".block_label");
                    LIZ(i, i2, jCurrentTimeMillis, extData2, StringBuilderCache.release(sb6), str);
                }
            }
            Map<String, Object> map2 = smartOutputData.LIZLLL;
            if (map2 != null) {
                for (Map.Entry<String, Object> entry : map2.entrySet()) {
                    Object value2 = entry.getValue();
                    if (value2 instanceof SmartOutputData) {
                        SmartOutputData smartOutputData2 = (SmartOutputData) value2;
                        Object extData3 = smartOutputData2.getExtData("target");
                        if (extData3 != null) {
                            string = extData3.toString();
                        } else {
                            string = null;
                        }
                        if (string != null && AbstractC19939512tC.LJIILIIL.containsKey(string)) {
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append(name);
                            sb7.append('.');
                            sb7.append(entry.getKey());
                            LIZIZ(StringBuilderCache.release(sb7), smartOutputData2, string, i, i2);
                        } else {
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append(name);
                            sb8.append('.');
                            sb8.append(entry.getKey());
                            LIZIZ(StringBuilderCache.release(sb8), smartOutputData2, str, i, i2);
                        }
                    }
                }
            }
        }
    }

    public static void LIZ(int i, int i2, long j, Object value, String key, String str) throws JSONException {
        AbstractC19939512tC abstractC19939512tCLJ;
        boolean z = true;
        if (i >= 1 && (abstractC19939512tCLJ = C19939612tD.LJ(str)) != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            ConcurrentHashMap<String, Object> concurrentHashMap = abstractC19939512tCLJ.LJIIJJI;
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap<>();
                abstractC19939512tCLJ.LJIIJJI = concurrentHashMap;
            }
            concurrentHashMap.put(key, value);
        }
        if (i2 >= 1) {
            C19908612oD c19908612oD = C19908712oE.LIZ;
            if (i2 < 2) {
                z = false;
            }
            c19908612oD.LJII(j, value, key, z);
        }
    }
}
