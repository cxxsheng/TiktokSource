package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ml.api.ISmartHARService;
import com.ss.android.ugc.aweme.ml.impl.har.SmartHARServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.135L, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C135L {
    public static final ISmartHARService LIZ;

    static {
        ISmartHARService iSmartHARServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISmartHARService.class, false);
        if (serviceFromMap != null) {
            iSmartHARServiceLIZJ = (ISmartHARService) serviceFromMap;
        } else {
            iSmartHARServiceLIZJ = SmartHARServiceImpl.LIZJ();
        }
        Intrinsics.checkNotNullExpressionValue(iSmartHARServiceLIZJ, "getService(...)");
        LIZ = iSmartHARServiceLIZJ;
    }
}
