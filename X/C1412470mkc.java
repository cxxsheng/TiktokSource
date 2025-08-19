package X;

import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mkc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1412470mkc extends AbstractC1410660mhh<C1412460mkb, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1412460mkb params = (C1412460mkb) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        if (NetworkUtils.isWifi(context.getContext())) {
            IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
            if (iHostLiveOpenPlatformLJIJJ != null) {
                if (strLIZ == null) {
                    strLIZ = "";
                }
                iHostLiveOpenPlatformLJIJJ.preloadMiniGame(strLIZ);
            }
        } else {
            finishWithFailure(new Throwable("This device is not in wifi environment!"));
        }
        finishWithSuccess();
    }
}
