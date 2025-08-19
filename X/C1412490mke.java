package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.Single;
import org.json.JSONObject;

/* renamed from: X.0mke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1412490mke extends BaseStatefulMethod<C1410860mi1, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1410860mi1 c1410860mi1, CallContext callContext) {
        Single<String> singleStartTwiceVerifyWithDialog = ((IHostVerify) ServiceManager.getService(IHostVerify.class)).startTwiceVerifyWithDialog(C1295704vQ.LIZ(callContext.getContext()), c1410860mi1.LIZ);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        singleStartTwiceVerifyWithDialog.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30(this, 521), new AConsumerS117S0100000_30(this, 523));
    }
}
