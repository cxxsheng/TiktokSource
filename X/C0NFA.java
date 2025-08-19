package X;

import com.bytedance.android.ec.host.api.alog.IECHostALogService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostALogService;
import com.bytedance.android.ec.sdk.ECSdk;

/* renamed from: X.0NFA, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NFA implements IHybridHostALogService {
    public static final C0NFA LIZ = new C0NFA();
    public static IECHostService LIZIZ;

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostALogService
    public final void log(int i, String str, String str2) {
        IECHostALogService iECHostALogService;
        if (LIZIZ == null) {
            LIZIZ = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        }
        IECHostService iECHostService = LIZIZ;
        if (iECHostService != null && (iECHostALogService = iECHostService.getIECHostALogService()) != null) {
            iECHostALogService.log(i, str, str2);
        }
    }
}
