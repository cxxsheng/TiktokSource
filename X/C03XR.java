package X;

import com.ss.android.ugc.aweme.im.utils.ExpResult;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03XR, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03XR {
    public static final void LIZ(ExpResult expResult, ExpResult expResult2) {
        Intrinsics.checkNotNullParameter(expResult, "<this>");
        if (expResult2 == null) {
            return;
        }
        if (expResult.LIZ() == null) {
            expResult.LIZIZ(expResult2.LIZ());
            return;
        }
        Map<String, Boolean> mapLIZ = expResult.LIZ();
        if (mapLIZ == null) {
            return;
        }
        Map<String, Boolean> mapLIZ2 = expResult2.LIZ();
        if (mapLIZ2 == null) {
            mapLIZ2 = MapsKt__MapsKt.emptyMap();
        }
        mapLIZ.putAll(mapLIZ2);
    }
}
