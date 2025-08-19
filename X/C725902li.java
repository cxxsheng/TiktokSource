package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.setting.services.ISettingDependService;
import com.ss.android.ugc.aweme.setting.services.SettingDependServiceImpl;
import java.util.List;

/* renamed from: X.02li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C725902li implements ISettingDependService {
    public static final C725902li LIZIZ = new C725902li();
    public final /* synthetic */ ISettingDependService LIZ;

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingDependService
    public final List<String> LIZ() {
        return this.LIZ.LIZ();
    }

    public C725902li() {
        ISettingDependService iSettingDependServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISettingDependService.class, false);
        if (serviceFromMap != null) {
            iSettingDependServiceLIZIZ = (ISettingDependService) serviceFromMap;
        } else {
            iSettingDependServiceLIZIZ = SettingDependServiceImpl.LIZIZ();
        }
        this.LIZ = iSettingDependServiceLIZIZ;
    }
}
