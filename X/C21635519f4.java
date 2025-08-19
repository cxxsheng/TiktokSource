package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.slide.ISlideSettingService;
import com.ss.android.ugc.aweme.slide.SlideSettingServiceImpl;

/* renamed from: X.19f4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21635519f4 implements ISlideSettingService {
    public static final C21635519f4 LIZIZ = new C21635519f4();
    public final /* synthetic */ ISlideSettingService LIZ;

    @Override // com.ss.android.ugc.aweme.slide.ISlideSettingService
    public final float LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.slide.ISlideSettingService
    public final Class<? extends CommonPageFragment> LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    public C21635519f4() {
        ISlideSettingService iSlideSettingServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISlideSettingService.class, false);
        if (serviceFromMap != null) {
            iSlideSettingServiceLIZJ = (ISlideSettingService) serviceFromMap;
        } else {
            iSlideSettingServiceLIZJ = SlideSettingServiceImpl.LIZJ();
        }
        this.LIZ = iSlideSettingServiceLIZJ;
    }
}
