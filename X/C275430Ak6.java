package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Ak6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275430Ak6 {
    public final HashMap<String, C275720AkZ> LIZ = new HashMap<>();
    public int LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public final C275720AkZ LIZ(int i, String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C275720AkZ c275720AkZ = this.LIZ.get(roomId);
        C275720AkZ c275720AkZ2 = c275720AkZ;
        if (c275720AkZ == null) {
            Object obj = new Object() { // from class: X.0AkZ
            };
            this.LIZ.put(roomId, obj);
            c275720AkZ2 = obj;
        }
        this.LIZIZ = RangesKt___RangesKt.coerceAtLeast(this.LIZIZ, i);
        return c275720AkZ2;
    }
}
