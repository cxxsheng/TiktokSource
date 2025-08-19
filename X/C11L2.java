package X;

import com.bytedance.bdp.serviceapi.hostimpl.social.BdpBrandService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import java.util.Map;

/* renamed from: X.11L2, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11L2 implements BdpBrandService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.social.BdpBrandService
    public final Map<String, String> getDefaultMapForMoment() {
        BrandService.INSTANCE.getClass();
        return BrandService.LIZIZ;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.social.BdpBrandService
    public final String getString(int i, Map<String, String> map) {
        return BrandService.INSTANCE.getString(i, map);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.social.BdpBrandService
    public final String getString(String str, Map<String, String> map) {
        return BrandService.INSTANCE.getString(str, map);
    }
}
