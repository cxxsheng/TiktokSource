package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.service.TabLandGuideServiceImpl;
import com.ss.android.ugc.aweme.service.ITabLandGuideService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a4U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925070a4U implements ITabLandGuideService {
    public static final C925070a4U LIZIZ = new C925070a4U();
    public final /* synthetic */ ITabLandGuideService LIZ;

    @Override // com.ss.android.ugc.aweme.service.ITabLandGuideService
    public final String LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.ITabLandGuideService
    public final void LIZIZ(C23611096w data, Function2<? super Boolean, ? super Boolean, Unit> function2) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.LIZIZ(data, function2);
    }

    @Override // com.ss.android.ugc.aweme.service.ITabLandGuideService
    public final void LIZJ(C23611096w data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.LIZJ(data);
    }

    @Override // com.ss.android.ugc.aweme.service.ITabLandGuideService
    public final boolean LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.service.ITabLandGuideService
    public final void LJ(C23611096w data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.LJ(data);
    }

    public C925070a4U() {
        ITabLandGuideService tabLandGuideServiceImpl;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITabLandGuideService.class, false);
        if (serviceFromMap != null) {
            tabLandGuideServiceImpl = (ITabLandGuideService) serviceFromMap;
        } else {
            tabLandGuideServiceImpl = new TabLandGuideServiceImpl();
        }
        this.LIZ = tabLandGuideServiceImpl;
    }
}
