package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Zcp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907920Zcp {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, Object> LIZLLL;
    public final JSONObject LJ;

    public C907920Zcp(String eventType, String roomId, Map map, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = eventType;
        this.LIZIZ = "ttliveplayer_trace_report";
        this.LIZJ = roomId;
        this.LIZLLL = map;
        this.LJ = jSONObject;
    }
}
