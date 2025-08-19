package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.service.core.FollowShotMainServiceImpl;
import com.ss.android.ugc.aweme.service.core.IFollowShotMainService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ko0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337690ko0 implements IFollowShotMainService {
    public static final C1337690ko0 LIZIZ = new C1337690ko0();
    public final /* synthetic */ IFollowShotMainService LIZ;

    @Override // com.ss.android.ugc.aweme.service.core.IFollowShotMainService
    public final InterfaceC1337710ko2 LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.core.IFollowShotMainService
    public final InterfaceC1338190koo LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.core.IFollowShotMainService
    public final InterfaceC1337680knz LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.service.core.IFollowShotMainService
    public final InterfaceC1338170kom LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.service.core.IFollowShotMainService
    public final InterfaceC1337740ko5 LJ() {
        return this.LIZ.LJ();
    }

    public C1337690ko0() {
        IFollowShotMainService iFollowShotMainServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFollowShotMainService.class, false);
        if (serviceFromMap != null) {
            iFollowShotMainServiceLJFF = (IFollowShotMainService) serviceFromMap;
        } else {
            iFollowShotMainServiceLJFF = FollowShotMainServiceImpl.LJFF();
        }
        Intrinsics.checkNotNull(iFollowShotMainServiceLJFF);
        this.LIZ = iFollowShotMainServiceLJFF;
    }
}
