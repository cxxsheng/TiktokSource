package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTaskServiceImpl;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarTaskService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255181D8n implements IFamiliarTaskService {
    public static final C2255181D8n LIZIZ = new C2255181D8n();
    public final /* synthetic */ IFamiliarTaskService LIZ;

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTaskService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTaskService
    public final void LIZIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ.LIZIZ(uid);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTaskService
    public final boolean LIZLLL(List<IMContact> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return this.LIZ.LIZLLL(list);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTaskService
    public final void LJ(boolean z) {
        this.LIZ.LJ(z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTaskService
    public final void LJFF(String token, String uid) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ.LJFF(token, uid);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTaskService
    public final void LJI(long j) {
        this.LIZ.LJI(j);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTaskService
    public final boolean getTaskStatus() {
        return this.LIZ.getTaskStatus();
    }

    public C2255181D8n() {
        IFamiliarTaskService iFamiliarTaskServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarTaskService.class, false);
        if (serviceFromMap != null) {
            iFamiliarTaskServiceLIZJ = (IFamiliarTaskService) serviceFromMap;
        } else {
            iFamiliarTaskServiceLIZJ = FamiliarTaskServiceImpl.LIZJ();
        }
        this.LIZ = iFamiliarTaskServiceLIZJ;
    }
}
