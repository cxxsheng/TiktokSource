package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.QrCodeFlavorServiceImpl;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IQrCodeFlavorService;

/* renamed from: X.02sm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C769702sm implements IQrCodeFlavorService {
    public static final C769702sm LIZIZ = new C769702sm();
    public final /* synthetic */ IQrCodeFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IQrCodeFlavorService
    public final boolean btnChangeStyleVisible() {
        return this.LIZ.btnChangeStyleVisible();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IQrCodeFlavorService
    public final Integer getDouyinSloganResId() {
        return this.LIZ.getDouyinSloganResId();
    }

    public C769702sm() {
        IQrCodeFlavorService iQrCodeFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IQrCodeFlavorService.class, false);
        if (serviceFromMap != null) {
            iQrCodeFlavorServiceLIZ = (IQrCodeFlavorService) serviceFromMap;
        } else {
            iQrCodeFlavorServiceLIZ = QrCodeFlavorServiceImpl.LIZ();
        }
        this.LIZ = iQrCodeFlavorServiceLIZ;
    }
}
