package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.profile.service.IProfileTabNameUtilsService;
import com.ss.android.ugc.aweme.profile.service.ProfileTabNameUtilsServiceImpl;

/* renamed from: X.0uCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1698930uCe implements IProfileTabNameUtilsService {
    public static final C1698930uCe LIZIZ = new C1698930uCe();
    public final /* synthetic */ IProfileTabNameUtilsService LIZ;

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileTabNameUtilsService
    public final String LIZ(int i) {
        return this.LIZ.LIZ(i);
    }

    public C1698930uCe() {
        IProfileTabNameUtilsService iProfileTabNameUtilsServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IProfileTabNameUtilsService.class, false);
        if (serviceFromMap != null) {
            iProfileTabNameUtilsServiceLIZIZ = (IProfileTabNameUtilsService) serviceFromMap;
        } else {
            iProfileTabNameUtilsServiceLIZIZ = ProfileTabNameUtilsServiceImpl.LIZIZ();
        }
        this.LIZ = iProfileTabNameUtilsServiceLIZIZ;
    }
}
