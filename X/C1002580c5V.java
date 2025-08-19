package X;

import com.bytedance.locallife.aweme.groupon.container.api.INearbyC2ContainService;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2ContainServiceImpl;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c5V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002580c5V implements INearbyC2ContainService {
    public static final C1002580c5V LIZIZ = new C1002580c5V();
    public final /* synthetic */ INearbyC2ContainService LIZ;

    @Override // com.bytedance.locallife.aweme.groupon.container.api.INearbyC2ContainService
    public final InterfaceC1002600c5X LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return this.LIZ.LIZ(pageType);
    }

    public C1002580c5V() {
        INearbyC2ContainService iNearbyC2ContainServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INearbyC2ContainService.class, false);
        if (serviceFromMap != null) {
            iNearbyC2ContainServiceLIZIZ = (INearbyC2ContainService) serviceFromMap;
        } else {
            iNearbyC2ContainServiceLIZIZ = NearbyC2ContainServiceImpl.LIZIZ();
        }
        this.LIZ = iNearbyC2ContainServiceLIZIZ;
    }
}
