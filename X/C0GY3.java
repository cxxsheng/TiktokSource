package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0GY3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GY3 {
    public static final int LIZ;

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }

    static {
        int iAigcUgcFusionFollowRecordType;
        IABTestService iABTestServiceAbTestService;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (iABTestServiceAbTestService = iExternalService.abTestService()) != null) {
            iAigcUgcFusionFollowRecordType = iABTestServiceAbTestService.AigcUgcFusionFollowRecordType();
        } else {
            iAigcUgcFusionFollowRecordType = 0;
        }
        LIZ = iAigcUgcFusionFollowRecordType;
    }
}
