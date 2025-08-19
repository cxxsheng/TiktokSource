package X;

import com.bytedance.android.ad.bridges.event.BridgeEventCenter;
import com.bytedance.android.ad.bridges.event.EventType;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513130pMy {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(C1548490qI0 c1548490qI0, String schema, String jsbName) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(jsbName, "jsbName");
        Lazy<BridgeEventCenter> lazy = BridgeEventCenter.LIZIZ;
        return C1513140pMz.LIZ().LIZ(EventType.OPEN, new C1513150pN0(c1548490qI0, schema, jsbName));
    }
}
