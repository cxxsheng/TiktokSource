package X;

import com.bytedance.timon.pipeline.TimonEntity;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* renamed from: X.0iQo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246430iQo {
    public static void LIZIZ(TimonEntity timonEntity, boolean z) {
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246420iQn.class);
        if (c0itfLIZLLL != null) {
            C1246420iQn c1246420iQn = (C1246420iQn) c0itfLIZLLL;
            C0ITF c0itfLIZLLL2 = timonEntity.LIZLLL(C1246450iQq.class);
            if (c0itfLIZLLL2 != null) {
                C1246450iQq c1246450iQq = (C1246450iQq) c0itfLIZLLL2;
                c1246450iQq.d.put("IsUrgent", String.valueOf(z));
                c1246450iQq.e.put("IsUrgent", String.valueOf(z));
                LIZ(c1246450iQq.d, c1246420iQn, c1246450iQq);
                LIZ(c1246450iQq.e, c1246420iQn, c1246450iQq);
                CopyOnWriteArrayList<Function0<Unit>> copyOnWriteArrayList = C471510IUg.LIZ;
                C471510IUg.LIZ(new ALambdaS858S0100000_27(c1246450iQq, 118));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon_monitor_api.pipeline.TraceInfo");
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon_monitor_api.pipeline.RuleValidateParams");
    }

    public static void LIZ(Map map, C1246420iQn c1246420iQn, C1246450iQq c1246450iQq) {
        map.put("SDKVersion", "3.1.29");
        map.put("EventSource", "byteX");
        map.put("EventId", String.valueOf(c1246420iQn.b));
        map.put("apiId", String.valueOf(c1246420iQn.b));
        map.put("EventName", c1246450iQq.g);
        map.put("EventType", c1246450iQq.h);
        map.put("EventTriggerScene", "TimonBasicMode");
        map.put("EventStartedExtraInfo", CollectionsKt___CollectionsKt.joinToString$default(c1246450iQq.i, null, null, null, 0, null, null, 63, null));
        map.put("EventWarningTypes", CollectionsKt___CollectionsKt.joinToString$default(c1246450iQq.j, null, null, null, 0, null, null, 63, null));
        String str = c1246420iQn.c;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        map.put("permissionType", str);
        String str3 = c1246420iQn.g;
        if (str3 != null) {
            str2 = str3;
        }
        map.put("certToken", str2);
        map.put("dataTypes", CollectionsKt___CollectionsKt.joinToString$default(c1246420iQn.d, null, null, null, 0, null, null, 63, null));
    }
}
