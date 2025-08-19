package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.combine.IHomeCombineService;
import com.ss.android.ugc.aweme.homepage.combine.impl.HomeCombineServiceImpl;

/* renamed from: X.0364, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0364 implements IHomeCombineService {
    public static final AnonymousClass0364 LIZIZ = new AnonymousClass0364();
    public final /* synthetic */ IHomeCombineService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.combine.IHomeCombineService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.combine.IHomeCombineService
    public final void initData() {
        this.LIZ.initData();
    }

    public AnonymousClass0364() {
        IHomeCombineService iHomeCombineServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeCombineService.class, false);
        if (serviceFromMap != null) {
            iHomeCombineServiceLIZIZ = (IHomeCombineService) serviceFromMap;
        } else {
            iHomeCombineServiceLIZIZ = HomeCombineServiceImpl.LIZIZ();
        }
        this.LIZ = iHomeCombineServiceLIZIZ;
    }
}
