package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bTG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978870bTG {
    public static final /* synthetic */ int LIZJ = 0;
    public final NearbyPageType LIZ;
    public final C978850bTE LIZIZ;

    static {
        new C978890bTI();
    }

    public C978870bTG(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = new C978850bTE(pageType);
    }

    public final Map<String, String> LIZ(Boolean bool, Map<String, String> map) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ.getEnterFrom());
        if (C547560LSt.LIZLLL(bool, false)) {
            eventMapBuilderNewBuilder.appendParam("superscript_type", "dynamic");
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                key.toString();
                String value = entry.getValue();
                value.toString();
                eventMapBuilderNewBuilder.appendParam(key, value);
            }
        }
        NearbyPageType nearbyPageType = this.LIZ;
        if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
            Map mapLIZ = C987290bgq.LIZ(nearbyPageType);
            if (map != null && (str = map.get("life_extra_info")) != null && str.length() > 0) {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if ((objOpt instanceof String) && objOpt != null) {
                        Intrinsics.checkNotNull(next);
                        mapLIZ.put(next, objOpt);
                    }
                }
            }
            eventMapBuilderNewBuilder.appendParam("life_extra_info", C021S.LJIIIIZZ(mapLIZ));
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }
}
