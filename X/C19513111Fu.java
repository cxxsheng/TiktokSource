package X;

import android.app.Application;
import com.bytedance.bdp.serviceapi.defaults.map.BdpLocateService;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator;

/* renamed from: X.11Fu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19513111Fu implements BdpLocateService {
    @Override // com.bytedance.bdp.serviceapi.defaults.map.BdpLocateService
    public final BdpLocator createLocateInstance(Application application) {
        if (application != null) {
            return new C1A0N(application);
        }
        return null;
    }
}
