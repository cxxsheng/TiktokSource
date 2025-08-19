package X;

import com.bytedance.ies.safemode.awemepaasadapt.service.ISafeModeFlavorService;
import com.bytedance.ies.safemode.awemepaasadapt.service.SafeModeFlavorServiceForDefault;
import com.ss.android.ugc.MonsterSingleTon;

/* renamed from: X.02r4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C759102r4 implements ISafeModeFlavorService {
    public static final C759102r4 LIZIZ = new C759102r4();
    public final /* synthetic */ ISafeModeFlavorService LIZ;

    @Override // com.bytedance.ies.safemode.awemepaasadapt.service.ISafeModeFlavorService
    public final int alertTextResId() {
        return this.LIZ.alertTextResId();
    }

    @Override // com.bytedance.ies.safemode.awemepaasadapt.service.ISafeModeFlavorService
    public final int alertTitleResId() {
        return this.LIZ.alertTitleResId();
    }

    public C759102r4() {
        ISafeModeFlavorService iSafeModeFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISafeModeFlavorService.class, false);
        if (serviceFromMap != null) {
            iSafeModeFlavorServiceLIZ = (ISafeModeFlavorService) serviceFromMap;
        } else {
            iSafeModeFlavorServiceLIZ = SafeModeFlavorServiceForDefault.LIZ();
        }
        this.LIZ = iSafeModeFlavorServiceLIZ;
    }
}
