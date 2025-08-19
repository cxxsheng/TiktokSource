package X;

import com.bytedance.ies.hunter.preload.HunterPreActiveBaseService;
import com.bytedance.ies.hunter.preload.IHunterPreActiveBaseService;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qdV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561820qdV {
    public static final /* synthetic */ C1561820qdV LIZ = new C1561820qdV();
    public static final IHunterPreActiveBaseService LIZIZ;

    static {
        IHunterPreActiveBaseService iHunterPreActiveBaseServiceLIZIZ;
        String str = HunterPreActiveBaseService.LIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHunterPreActiveBaseService.class, false);
        if (serviceFromMap != null) {
            iHunterPreActiveBaseServiceLIZIZ = (IHunterPreActiveBaseService) serviceFromMap;
        } else {
            iHunterPreActiveBaseServiceLIZIZ = HunterPreActiveBaseService.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iHunterPreActiveBaseServiceLIZIZ, "get().getService(IHunter…eBaseService::class.java)");
        LIZIZ = iHunterPreActiveBaseServiceLIZIZ;
    }
}
