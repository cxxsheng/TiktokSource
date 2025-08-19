package X;

import com.bytedance.ies.abmock.ABManager;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.video.simkit.picker.exp.curve.DimensionBitrateCurveConfigCollector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.01SH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01SH {
    public static final JsonArray LIZ;
    public static JsonArray LIZIZ;

    static {
        if (LIZIZ == null) {
            JsonArray jsonArray = (JsonArray) ABManager.getInstance().getValueSafely(true, "multidimensional_bitrate_curve_config_global", 31744, JsonArray.class, null);
            if (jsonArray == null) {
                jsonArray = new JsonArray();
            }
            List list = (List) DimensionBitrateCurveConfigCollector.LIZ.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                JsonElement jsonElementLJ = C02EM.LJ.LJ((String) it.next());
                if ((jsonElementLJ instanceof JsonElement) && jsonElementLJ != null) {
                    arrayList.add(jsonElementLJ);
                }
            }
            Iterator it2 = CollectionsKt___CollectionsKt.toList(arrayList).iterator();
            while (it2.hasNext()) {
                jsonArray.add((JsonElement) it2.next());
            }
            LIZIZ = jsonArray;
        }
        LIZ = LIZIZ;
        LIZIZ = null;
    }
}
