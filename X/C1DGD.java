package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.interactivity.service.uplink.FrontierTransformConfig;

/* renamed from: X.1DGD, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DGD {
    public static final FrontierTransformConfig LIZ;

    static {
        FrontierTransformConfig frontierTransformConfig;
        C19RC hostBoeParams;
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null && (hostBoeParams = iMiddleWareHostContext.getHostBoeParams()) != null && hostBoeParams.LIZ) {
            frontierTransformConfig = FrontierTransformConfig.BOE_DOUYIN_DOULITE;
        } else {
            frontierTransformConfig = FrontierTransformConfig.ONLINE_DOUYIN_DOULITE;
        }
        LIZ = frontierTransformConfig;
    }
}
