package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C551901yk {
    public final Map<String, String> LIZ;

    public C551901yk(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_id", requestId));
    }
}
