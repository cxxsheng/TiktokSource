package X;

import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;

/* renamed from: X.0sg9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640340sg9 implements C07VH {
    public final Map<String, Map<Integer, Long>> a = new LinkedHashMap();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        ((LinkedHashMap) this.a).clear();
    }

    public final void LIZ(int i, long j, String logId) throws JSONException {
        Object key;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        Intrinsics.checkNotNullParameter(logId, "logId");
        Map mapEmptyMap = (Map) ((LinkedHashMap) this.a).get(logId);
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(mapEmptyMap);
        linkedHashMap.put(Integer.valueOf(i), Long.valueOf(j));
        if (linkedHashMap.size() == 3) {
            boolean z = C1641790siU.LIZ;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Long l = (Long) linkedHashMap.get(1);
            long jLongValue4 = 0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            Long l2 = (Long) linkedHashMap.get(0);
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            } else {
                jLongValue2 = 0;
            }
            linkedHashMap2.put("send_to_response_duration", Long.valueOf(jLongValue - jLongValue2));
            Long l3 = (Long) linkedHashMap.get(2);
            if (l3 != null) {
                jLongValue3 = l3.longValue();
            } else {
                jLongValue3 = 0;
            }
            Long l4 = (Long) linkedHashMap.get(0);
            if (l4 != null) {
                jLongValue4 = l4.longValue();
            }
            linkedHashMap2.put("send_to_mock_message_duration", Long.valueOf(jLongValue3 - jLongValue4));
            C1640980shB c1640980shB = new C1640980shB();
            c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
            new C406200FpX(c1640980shB.LIZIZ).LIZIZ(linkedHashMap2);
            InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
            C1641780siT c1641780siT = c1640980shB.LIZLLL;
            interfaceC1639920sfT.vi("ttlive_gift_message_send_to_receive_time", c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
        } else {
            this.a.put(logId, linkedHashMap);
        }
        while (this.a.size() > 20) {
            Map<String, Map<Integer, Long>> map = this.a;
            Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(map);
            if (entryLIZIZ != null) {
                key = entryLIZIZ.getKey();
            } else {
                key = null;
            }
            TypeIntrinsics.asMutableMap(map).remove(key);
        }
    }
}
