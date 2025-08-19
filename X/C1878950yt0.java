package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yt0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878950yt0 {
    public static Map LIZ(C1878960yt1 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module", event.LIZJ);
        linkedHashMap.put("action", event.LIZLLL);
        linkedHashMap.put("action_uuid", event.LJ);
        return linkedHashMap;
    }
}
