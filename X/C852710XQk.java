package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.SettingsFlavorServiceDefaultImpl;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsFlavorService;

/* renamed from: X.0XQk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852710XQk implements ISettingsFlavorService {
    public static final C852710XQk LIZIZ = new C852710XQk();
    public final /* synthetic */ ISettingsFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsFlavorService
    public final C852700XQj getProfileSlideDoubleListConfig() {
        return this.LIZ.getProfileSlideDoubleListConfig();
    }

    public C852710XQk() {
        ISettingsFlavorService iSettingsFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISettingsFlavorService.class, false);
        if (serviceFromMap != null) {
            iSettingsFlavorServiceLIZ = (ISettingsFlavorService) serviceFromMap;
        } else {
            iSettingsFlavorServiceLIZ = SettingsFlavorServiceDefaultImpl.LIZ();
        }
        this.LIZ = iSettingsFlavorServiceLIZ;
    }
}
