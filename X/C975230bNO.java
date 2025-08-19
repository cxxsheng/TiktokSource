package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bNO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975230bNO {
    public static void LIZ(Map map, NearbyPageType pageType) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(pageType);
        if (c993790brKLJIIL != null && (jSONObject = c993790brKLJIIL.LJJJI) != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if ((objOpt instanceof Object) && objOpt != null) {
                    Intrinsics.checkNotNull(next);
                    if (!map.containsKey(next)) {
                        map.put(next, objOpt.toString());
                    }
                }
            }
        }
    }
}
