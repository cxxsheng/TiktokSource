package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.notification.PushSettingsImpl;
import com.ss.android.ugc.aweme.notification.service.IPushSettingsService;

/* renamed from: X.0FxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411060FxN implements IPushSettingsService {
    public static final C411060FxN LIZIZ = new C411060FxN();
    public final /* synthetic */ IPushSettingsService LIZ;

    @Override // com.ss.android.ugc.aweme.notification.service.IPushSettingsService
    public final BaseResponse setPushSettingItem(String str, int i) {
        return this.LIZ.setPushSettingItem(str, i);
    }

    public C411060FxN() {
        IPushSettingsService iPushSettingsServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPushSettingsService.class, false);
        if (serviceFromMap != null) {
            iPushSettingsServiceLIZ = (IPushSettingsService) serviceFromMap;
        } else {
            iPushSettingsServiceLIZ = PushSettingsImpl.LIZ();
        }
        this.LIZ = iPushSettingsServiceLIZ;
    }
}
