package X;

import android.view.View;
import com.bytedance.locallife.biz.mob.EventType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015810cQq {
    public final C1015720cQh LIZ;
    public final Map<String, String> LIZIZ;

    public C1015810cQq(C1015720cQh etKit) {
        Intrinsics.checkNotNullParameter(etKit, "etKit");
        this.LIZ = etKit;
        this.LIZIZ = new LinkedHashMap();
    }

    public final void LIZIZ(EventType eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C1022990ccQ.LIZLLL(this.LIZIZ, "life_event_type", String.valueOf(eventType.getType()));
    }

    public final void LIZJ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        LIZIZ(EventType.CLICK);
        LIZLLL(eventName, map);
    }

    public final void LIZLLL(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(map);
        for (Map.Entry entry : ((LinkedHashMap) this.LIZIZ).entrySet()) {
            C1022990ccQ.LIZLLL(mutableMap, entry.getKey(), entry.getValue());
        }
        this.LIZ.LIZ(eventName, mutableMap);
    }

    public static void LIZ(C1015810cQq c1015810cQq, View view, String abcd, boolean z, boolean z2, int i) {
        int i2 = 0;
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 16) != 0) {
            i2 = -1;
        }
        c1015810cQq.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(abcd, "abcd");
        C1015800cQp c1015800cQp = new C1015800cQp(abcd, Boolean.valueOf(z));
        c1015800cQp.LIZLLL = view;
        c1015800cQp.LIZJ.withView(view);
        c1015800cQp.LIZJ.setAddBtmChain(z2);
        if (z2 && i2 > -1) {
            c1015800cQp.LIZJ.setBtmChainLength(i2);
        }
        JSONObject jSONObjectLIZ = c1015800cQp.LIZ();
        Iterator<String> itKeys = jSONObjectLIZ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "json.keys()");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Map<String, String> map = c1015810cQq.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(key, "key");
            C1022990ccQ.LIZLLL(map, key, jSONObjectLIZ.optString(key));
        }
    }
}
