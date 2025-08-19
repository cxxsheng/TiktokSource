package X;

import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.134j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199930134j {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONArray LIZ(String sensor, JSONObject jSONObject) {
        int iOptInt;
        int iOptInt2;
        Intrinsics.checkNotNullParameter(sensor, "sensor");
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("range");
        } else {
            iOptInt = 1;
        }
        if (jSONObject != null) {
            iOptInt2 = jSONObject.optInt("sample_step");
        } else {
            iOptInt2 = 0;
        }
        SmartHARService.Companion.getClass();
        ArrayList<float[]> lastSensorValue = C135L.LIZ.getLastSensorValue(sensor, iOptInt);
        if (lastSensorValue != null && !lastSensorValue.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            if (iOptInt2 > 0) {
                IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, RangesKt___RangesKt.coerceAtLeast(lastSensorValue.size(), iOptInt)), iOptInt2);
                int first = intProgressionStep.getFirst();
                int last = intProgressionStep.getLast();
                int step = intProgressionStep.getStep();
                if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
                    while (true) {
                        JSONArray jSONArray2 = new JSONArray();
                        float[] fArr = lastSensorValue.get(first);
                        Intrinsics.checkNotNullExpressionValue(fArr, "get(...)");
                        for (float f : fArr) {
                            jSONArray2.put(Float.valueOf(f));
                        }
                        jSONArray.put(jSONArray2);
                        if (first == last) {
                            break;
                        }
                        first += step;
                    }
                }
            } else {
                Iterator<float[]> it = lastSensorValue.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    float[] next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    JSONArray jSONArray3 = new JSONArray();
                    for (float f2 : next) {
                        jSONArray3.put(Float.valueOf(f2));
                    }
                    jSONArray.put(jSONArray3);
                }
            }
            return jSONArray;
        }
        return null;
    }
}
