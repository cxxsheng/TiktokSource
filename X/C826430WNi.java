package X;

import com.bytedance.ies.ugc.aweme.photos.service.IPhotosStateService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosStateServiceImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WNi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826430WNi implements IPhotosStateService {
    public static final C826430WNi LIZIZ = new C826430WNi();
    public final /* synthetic */ IPhotosStateService LIZ;

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosStateService
    public final void LIZ(C826410WNg photosStateData) {
        Intrinsics.checkNotNullParameter(photosStateData, "photosStateData");
        this.LIZ.LIZ(photosStateData);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosStateService
    public final C826410WNg LIZIZ(C826410WNg enterFrom, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LIZIZ(enterFrom, str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosStateService
    public final C826410WNg LIZJ(String str) {
        return this.LIZ.LIZJ(str);
    }

    public C826430WNi() {
        IPhotosStateService iPhotosStateServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPhotosStateService.class, false);
        if (serviceFromMap != null) {
            iPhotosStateServiceLIZLLL = (IPhotosStateService) serviceFromMap;
        } else {
            iPhotosStateServiceLIZLLL = PhotosStateServiceImpl.LIZLLL();
        }
        this.LIZ = iPhotosStateServiceLIZLLL;
    }
}
