package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.google.common.base.Preconditions;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Tfp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756900Tfp {
    public static C0RZF LIZ;

    public static final C0RZF LIZ() {
        C0RZF cameraClientNavigator;
        if (LIZ == null) {
            synchronized (C0RZF.class) {
                if (LIZ == null) {
                    ServiceManager serviceManager = ServiceManager.get();
                    Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                    IAVInitialIzerConfigProviderService iAVInitialIzerConfigProviderService = (IAVInitialIzerConfigProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IAVInitialIzerConfigProviderService.class));
                    if (iAVInitialIzerConfigProviderService != null) {
                        cameraClientNavigator = iAVInitialIzerConfigProviderService.getCameraClientNavigator();
                    } else {
                        cameraClientNavigator = null;
                    }
                    LIZ = cameraClientNavigator;
                }
            }
        }
        Preconditions.checkNotNull(LIZ, "call initNavigation first", new Object[0]);
        C0RZF c0rzf = LIZ;
        Intrinsics.checkNotNull(c0rzf);
        return c0rzf;
    }
}
