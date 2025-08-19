package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Izf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488920Izf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BdpAppContext mAppContext, HostRelatedService.OpenCustomerServiceCallback callBack) {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        HostRelatedService hostRelatedService = (HostRelatedService) mAppContext.getService(HostRelatedService.class);
        if (hostRelatedService == null) {
            callBack.onFailure("feature is not supported in app");
        } else {
            hostRelatedService.openCustomerService(callBack);
        }
    }
}
