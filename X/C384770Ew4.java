package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ew4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384770Ew4 {
    public static final C384770Ew4 LIZ = new C384770Ew4();

    public final void LIZ(String event, C384740Ew1 liveLogParam) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(liveLogParam, "liveLogParam");
        HashMap map = new HashMap();
        map.put("enter_from_merge", String.valueOf(liveLogParam.LIZ));
        map.put("enter_method", String.valueOf(liveLogParam.LIZIZ));
        map.put("action_type", String.valueOf(liveLogParam.LJ));
        map.put("request_id", String.valueOf(liveLogParam.LJFF));
        map.put("room_id", String.valueOf(liveLogParam.LIZJ));
        map.put("anchor_id", String.valueOf(liveLogParam.LIZLLL));
        map.put("launch_method", "");
        map.putAll(liveLogParam.LJI);
        C384760Ew3.LIZIZ.onEvent(event, map);
    }
}
