package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.service.IMainActivityService;
import com.ss.android.ugc.aweme.homepage.service.MainActivityServiceImpl;

/* renamed from: X.02sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C770002sp implements IMainActivityService {
    public static final C770002sp LIZIZ = new C770002sp();
    public final /* synthetic */ IMainActivityService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.service.IMainActivityService
    public final Class<?> getMainRootFragmentClass() {
        return this.LIZ.getMainRootFragmentClass();
    }

    public C770002sp() {
        IMainActivityService iMainActivityServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMainActivityService.class, false);
        if (serviceFromMap != null) {
            iMainActivityServiceLIZ = (IMainActivityService) serviceFromMap;
        } else {
            iMainActivityServiceLIZ = MainActivityServiceImpl.LIZ();
        }
        this.LIZ = iMainActivityServiceLIZ;
    }
}
