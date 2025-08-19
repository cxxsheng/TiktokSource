package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.challenge.service.HashTagMainServiceImpl;
import com.ss.android.ugc.aweme.challenge.service.IHashTagMainService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359851HJc implements IHashTagMainService {
    public static final C2359851HJc LIZIZ = new C2359851HJc();
    public final /* synthetic */ IHashTagMainService LIZ;

    @Override // com.ss.android.ugc.aweme.challenge.service.IHashTagMainService
    public final C0U4W LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.challenge.service.IHashTagMainService
    public final InterfaceC2359741HIr LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    public C2359851HJc() {
        IHashTagMainService iHashTagMainServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHashTagMainService.class, false);
        if (serviceFromMap != null) {
            iHashTagMainServiceLIZJ = (IHashTagMainService) serviceFromMap;
        } else {
            iHashTagMainServiceLIZJ = HashTagMainServiceImpl.LIZJ();
        }
        Intrinsics.checkNotNull(iHashTagMainServiceLIZJ);
        this.LIZ = iHashTagMainServiceLIZJ;
    }
}
