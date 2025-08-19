package X;

import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DOK, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DOK {
    public static final /* synthetic */ int LIZ = 0;

    public static IECHostFrescoService LIZ(C1894460zI1 defaultService) {
        Intrinsics.checkNotNullParameter(defaultService, "defaultService");
        IECHostFrescoService iECHostFrescoService = (IECHostFrescoService) ECSdk.INSTANCE.getService(IECHostFrescoService.class);
        if (iECHostFrescoService != null) {
            return iECHostFrescoService;
        }
        return defaultService;
    }
}
