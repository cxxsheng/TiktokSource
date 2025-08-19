package X;

import android.app.Activity;
import android.net.Uri;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.device_connect.DeviceConnectService;
import com.ss.android.ugc.aweme.pad_impl.device_connect.DeviceConnectServiceImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L3C, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L3C implements DeviceConnectService {
    public static final C0L3C LIZIZ = new C0L3C();
    public final /* synthetic */ DeviceConnectService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.device_connect.DeviceConnectService
    public final void LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.device_connect.DeviceConnectService
    public final void LIZIZ(String schemeUrl) {
        Intrinsics.checkNotNullParameter(schemeUrl, "schemeUrl");
        this.LIZ.LIZIZ(schemeUrl);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.device_connect.DeviceConnectService
    public final void LIZJ(Activity activity, Function0<? extends Uri> supplier) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        this.LIZ.LIZJ(activity, supplier);
    }

    public C0L3C() {
        DeviceConnectService deviceConnectServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(DeviceConnectService.class, false);
        if (serviceFromMap != null) {
            deviceConnectServiceLIZLLL = (DeviceConnectService) serviceFromMap;
        } else {
            deviceConnectServiceLIZLLL = DeviceConnectServiceImpl.LIZLLL();
        }
        this.LIZ = deviceConnectServiceLIZLLL;
    }
}
