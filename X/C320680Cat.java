package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cat, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320680Cat {
    public static final Map<String, C320780Cb3> LIZ;

    static {
        Map<String, C320780Cb3> mapLIZ;
        C320670Cas c320670Cas = C320670Cas.LIZ;
        synchronized (c320670Cas) {
            mapLIZ = C320670Cas.LIZJ;
            if (mapLIZ == null) {
                mapLIZ = c320670Cas.LIZ();
                C320670Cas.LIZJ = mapLIZ;
            }
        }
        LIZ = mapLIZ;
    }

    public static C320780Cb3 LIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Map<String, C320780Cb3> map = LIZ;
        if (map == null) {
            return null;
        }
        return map.get(tabId);
    }
}
