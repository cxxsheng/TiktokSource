package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.NearbyC2DiamondServiceImpl;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.INearbyC2DiamondService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988970bjY implements INearbyC2DiamondService {
    public static final C988970bjY LIZIZ = new C988970bjY();
    public final /* synthetic */ INearbyC2DiamondService LIZ;

    @Override // com.ss.android.ugc.aweme.bizmodule.diamond.api.INearbyC2DiamondService
    public final InterfaceC988490bim LIZ(InterfaceC973680bKt pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        return this.LIZ.LIZ(pageContext);
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.diamond.api.INearbyC2DiamondService
    public final InterfaceC988490bim LIZIZ(C981140bWv pageContext, InterfaceC980940bWb pageAbilityProvider) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(pageAbilityProvider, "pageAbilityProvider");
        return this.LIZ.LIZIZ(pageContext, pageAbilityProvider);
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.diamond.api.INearbyC2DiamondService
    public final InterfaceC983710bb4 LIZJ(InterfaceC973680bKt pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        return this.LIZ.LIZJ(pageContext);
    }

    public C988970bjY() {
        INearbyC2DiamondService iNearbyC2DiamondServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INearbyC2DiamondService.class, false);
        if (serviceFromMap != null) {
            iNearbyC2DiamondServiceLIZLLL = (INearbyC2DiamondService) serviceFromMap;
        } else {
            iNearbyC2DiamondServiceLIZLLL = NearbyC2DiamondServiceImpl.LIZLLL();
        }
        this.LIZ = iNearbyC2DiamondServiceLIZLLL;
    }
}
