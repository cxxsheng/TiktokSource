package X;

import com.bytedance.android.xr.awemepaas_adapt.douyin.XrSdkFlavorServiceDefaultImpl;
import com.bytedance.android.xr.awemepaas_adapt.service.IXrSdkFlavorService;
import com.ss.android.ugc.MonsterSingleTon;

/* renamed from: X.02lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C726002lj implements IXrSdkFlavorService {
    public static final C726002lj LIZIZ = new C726002lj();
    public final /* synthetic */ IXrSdkFlavorService LIZ;

    @Override // com.bytedance.android.xr.awemepaas_adapt.service.IXrSdkFlavorService
    public final int showFloatWindowContentResId() {
        return this.LIZ.showFloatWindowContentResId();
    }

    public C726002lj() {
        IXrSdkFlavorService iXrSdkFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrSdkFlavorService.class, false);
        if (serviceFromMap != null) {
            iXrSdkFlavorServiceLIZ = (IXrSdkFlavorService) serviceFromMap;
        } else {
            iXrSdkFlavorServiceLIZ = XrSdkFlavorServiceDefaultImpl.LIZ();
        }
        this.LIZ = iXrSdkFlavorServiceLIZ;
    }
}
