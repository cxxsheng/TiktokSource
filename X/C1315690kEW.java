package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.teen.api.ITeenSwitchService;
import com.ss.android.ugc.aweme.teen.host.service.TeenSwitchServiceImpl;

/* renamed from: X.0kEW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315690kEW implements ITeenSwitchService {
    public static final C1315690kEW LIZIZ = new C1315690kEW();
    public final /* synthetic */ ITeenSwitchService LIZ;

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenSwitchService
    public final void enterTeenMode() {
        this.LIZ.enterTeenMode();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenSwitchService
    public final void exitTeenMode() {
        this.LIZ.exitTeenMode();
    }

    public C1315690kEW() {
        ITeenSwitchService iTeenSwitchServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITeenSwitchService.class, false);
        if (serviceFromMap != null) {
            iTeenSwitchServiceLIZ = (ITeenSwitchService) serviceFromMap;
        } else {
            iTeenSwitchServiceLIZ = TeenSwitchServiceImpl.LIZ();
        }
        this.LIZ = iTeenSwitchServiceLIZ;
    }
}
