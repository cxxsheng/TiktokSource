package X;

import com.bytedance.ies.ugc.aweme.hunter.service.HunterPopupService;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPopupService;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AxA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200251AxA {
    public static final /* synthetic */ C2200251AxA LIZ = new C2200251AxA();
    public static final IHunterPopupService LIZIZ;

    static {
        IHunterPopupService iHunterPopupServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHunterPopupService.class, false);
        if (serviceFromMap != null) {
            iHunterPopupServiceLIZIZ = (IHunterPopupService) serviceFromMap;
        } else {
            iHunterPopupServiceLIZIZ = HunterPopupService.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iHunterPopupServiceLIZIZ, "getService(...)");
        LIZIZ = iHunterPopupServiceLIZIZ;
    }
}
