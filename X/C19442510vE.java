package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.young.api.volume.IGlobalVolumeService;
import com.ss.android.ugc.aweme.young.volume.GlobalVolumeServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10vE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19442510vE implements IGlobalVolumeService {
    public static final C19442510vE LIZIZ = new C19442510vE();
    public final /* synthetic */ IGlobalVolumeService LIZ;

    @Override // com.ss.android.ugc.aweme.young.api.volume.IGlobalVolumeService
    public final void LIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ.LIZ(eventType);
    }

    public C19442510vE() {
        IGlobalVolumeService iGlobalVolumeServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGlobalVolumeService.class, false);
        if (serviceFromMap != null) {
            iGlobalVolumeServiceLIZIZ = (IGlobalVolumeService) serviceFromMap;
        } else {
            iGlobalVolumeServiceLIZIZ = GlobalVolumeServiceImpl.LIZIZ();
        }
        this.LIZ = iGlobalVolumeServiceLIZIZ;
    }
}
