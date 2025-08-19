package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ml.api.SmartOHRService;
import com.ss.android.ugc.aweme.ml.impl.ohr.SmartOHRServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hY6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212510hY6 {
    public static final SmartOHRService LIZ;
    public static final InterfaceC1178570gfM LIZIZ;

    static {
        SmartOHRService smartOHRServiceLJIIJJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(SmartOHRService.class, false);
        if (serviceFromMap != null) {
            smartOHRServiceLJIIJJI = (SmartOHRService) serviceFromMap;
        } else {
            smartOHRServiceLJIIJJI = SmartOHRServiceImpl.LJIIJJI();
        }
        Intrinsics.checkNotNullExpressionValue(smartOHRServiceLJIIJJI, "getService(...)");
        LIZ = smartOHRServiceLJIIJJI;
        Intrinsics.checkNotNull(smartOHRServiceLJIIJJI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ml.api.SmartOHRServiceOperator");
        LIZIZ = (InterfaceC1178570gfM) smartOHRServiceLJIIJJI;
    }
}
