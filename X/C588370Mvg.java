package X;

import com.bytedance.android.ec.hybrid.card.impl.ECLynxLoadType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mvg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588370Mvg {
    public static final C588370Mvg LIZ = new C588370Mvg();
    public static final Map<String, InterfaceC588380Mvh> LIZIZ = new LinkedHashMap();

    public static ECLynxLoadType LIZ(C588370Mvg c588370Mvg, String sceneId, int i, int i2) {
        ECLynxLoadType fallback;
        ECLynxLoadType eCLynxLoadTypeLIZ;
        if ((i2 & 2) != 0) {
            i = -1;
        }
        if ((i2 & 4) != 0) {
            fallback = ECLynxLoadType.DEFAULT;
        } else {
            fallback = null;
        }
        c588370Mvg.getClass();
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        InterfaceC588380Mvh interfaceC588380Mvh = (InterfaceC588380Mvh) ((LinkedHashMap) LIZIZ).get(sceneId);
        if (interfaceC588380Mvh != null && (eCLynxLoadTypeLIZ = interfaceC588380Mvh.LIZ(i)) != null) {
            return eCLynxLoadTypeLIZ;
        }
        return fallback;
    }
}
