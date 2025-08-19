package X;

import com.bytedance.ies.ugc.aweme.hunter.service.HunterPreActiveService;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561810qdU {
    public static final /* synthetic */ C1561810qdU LIZ = new C1561810qdU();
    public static final IHunterPreActiveService LIZIZ;

    static {
        IHunterPreActiveService iHunterPreActiveServiceLIZIZ;
        String str = HunterPreActiveService.LIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHunterPreActiveService.class, false);
        if (serviceFromMap != null) {
            iHunterPreActiveServiceLIZIZ = (IHunterPreActiveService) serviceFromMap;
        } else {
            iHunterPreActiveServiceLIZIZ = HunterPreActiveService.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iHunterPreActiveServiceLIZIZ, "getService(...)");
        LIZIZ = iHunterPreActiveServiceLIZIZ;
    }
}
