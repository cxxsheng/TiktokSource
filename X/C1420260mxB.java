package X;

import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.log.MobLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveInteractFunction;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;

/* renamed from: X.0mxB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420260mxB extends BaseStatelessMethod<C1575690qzs, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(C1575690qzs c1575690qzs, CallContext callContext) {
        if (!((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().interceptOperation(LiveInteractFunction.AT)) {
            MobLogger.with(callContext.getContext()).send("at_click", "profile_card");
            RxBus.LIZJ().LIZ(c1575690qzs);
            return null;
        }
        return null;
    }
}
