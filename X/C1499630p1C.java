package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoWasteRateOpt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.0p1C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1499630p1C {
    public static final String[] LIZ = {"aweme_images"};
    public static final String[] LIZIZ = {"image"};
    public static final Map<String, JSONObject> LIZJ = new LinkedHashMap();

    public static void LIZIZ(JSONObject jSONObject) {
        if (!((Boolean) ABFrescoWasteRateOpt.LIZ.getValue()).booleanValue()) {
            return;
        }
        TerminalMonitor.monitorCommonLog("image_waste_show", jSONObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("image_waste_show", jSONObject, "com.ss.android.ugc.aweme.image.FrescoWasteMonitor", "com.ss.android.ugc.aweme.image.FrescoWasteMonitor", "report", "(Lorg/json/JSONObject;)V", "0");
    }

    public static void LIZ(List imageUrls) {
        Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
        if (!((Boolean) ABFrescoWasteRateOpt.LIZ.getValue()).booleanValue()) {
            return;
        }
        Iterator it = imageUrls.iterator();
        while (it.hasNext()) {
            String path = Uri.parse((String) it.next()).getPath();
            Map<String, JSONObject> map = LIZJ;
            if (map.containsKey(path)) {
                LIZIZ((JSONObject) ((LinkedHashMap) map).get(path));
                TypeIntrinsics.asMutableMap(map).remove(path);
            }
        }
    }
}
