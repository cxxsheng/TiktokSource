package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.qrcode.awemepaas_adapt.douyin.QrCodeScanFlavorServiceImpl;
import com.ss.android.ugc.aweme.qrcode.awemepaas_adapt.service.IQrCodeScanFlavorService;

/* renamed from: X.03BT, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BT implements IQrCodeScanFlavorService {
    public static final C03BT LIZIZ = new C03BT();
    public final /* synthetic */ IQrCodeScanFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.qrcode.awemepaas_adapt.service.IQrCodeScanFlavorService
    public final String permissionRequestText() {
        return this.LIZ.permissionRequestText();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.awemepaas_adapt.service.IQrCodeScanFlavorService
    public final String permissionTitleText() {
        return this.LIZ.permissionTitleText();
    }

    public C03BT() {
        IQrCodeScanFlavorService iQrCodeScanFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IQrCodeScanFlavorService.class, false);
        if (serviceFromMap != null) {
            iQrCodeScanFlavorServiceLIZ = (IQrCodeScanFlavorService) serviceFromMap;
        } else {
            iQrCodeScanFlavorServiceLIZ = QrCodeScanFlavorServiceImpl.LIZ();
        }
        this.LIZ = iQrCodeScanFlavorServiceLIZ;
    }
}
