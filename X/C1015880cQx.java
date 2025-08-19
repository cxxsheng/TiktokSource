package X;

import android.view.View;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.EventType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015880cQx {
    public final C1001060c33 LIZ;
    public final Map<String, String> LIZIZ;

    public C1015880cQx(C1001060c33 etKit) {
        Intrinsics.checkNotNullParameter(etKit, "etKit");
        this.LIZ = etKit;
        this.LIZIZ = new LinkedHashMap();
    }

    public final void LIZIZ(EventType eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C1002370c5A.LIZJ(this.LIZIZ, "life_event_type", String.valueOf(eventType.getType()));
    }

    public final void LIZJ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        LIZIZ(EventType.CLICK);
        LIZLLL(eventName, map);
    }

    public final void LJ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        LIZIZ(EventType.VIEW);
        LIZLLL(eventName, map);
    }

    public final void LIZLLL(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(map);
        for (Map.Entry entry : ((LinkedHashMap) this.LIZIZ).entrySet()) {
            C1002370c5A.LIZJ(mutableMap, entry.getKey(), entry.getValue());
        }
        this.LIZ.LIZ(eventName, mutableMap);
    }

    public static void LIZ(C1015880cQx c1015880cQx, View view, String abcd, boolean z, boolean z2, int i) {
        int i2 = 0;
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 16) != 0) {
            i2 = -1;
        }
        c1015880cQx.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(abcd, "abcd");
        C1015900cQz c1015900cQz = new C1015900cQz(abcd, Boolean.valueOf(z));
        c1015900cQz.LIZIZ(view);
        c1015900cQz.LIZJ.setAddBtmChain(z2);
        if (z2 && i2 > -1) {
            c1015900cQz.LIZJ.setBtmChainLength(i2);
        }
        JSONObject jSONObjectLIZ = c1015900cQz.LIZ();
        Iterator<String> itKeys = jSONObjectLIZ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            C1002370c5A.LIZJ(c1015880cQx.LIZIZ, next, jSONObjectLIZ.optString(next));
        }
    }
}
