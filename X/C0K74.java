package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K74, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K74 extends AbstractC516370K6u implements StatefulMethod {
    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        Object obj;
        FragmentActivity fragmentActivity;
        C1178160geh c1178160geh;
        C1178160geh c1178160geh2;
        String str;
        InterfaceC516390K6w params = (InterfaceC516390K6w) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity != null) {
            String enterMethod = params.getEnterMethod();
            String str2 = "";
            if (enterMethod == null) {
                enterMethod = "";
            }
            String switchName = params.getSwitchName();
            if (switchName == null) {
                switchName = "";
            }
            Map<String, Object> extra = params.getExtra();
            if (extra != null) {
                obj = extra.get("client_engine_extra");
            } else {
                obj = null;
            }
            if ((obj instanceof String) && (str = (String) obj) != null) {
                str2 = str;
            }
            if ((ownerActivity instanceof SearchResultActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                ViewModel viewModel = ViewModelProviders.of(fragmentActivity).get((Class<ViewModel>) C1178160geh.class);
                if (str2.length() != 0 && (c1178160geh2 = (C1178160geh) viewModel) != null) {
                    c1178160geh2.d = str2;
                }
                if (enterMethod.length() != 0 && (c1178160geh = (C1178160geh) viewModel) != null) {
                    c1178160geh.j = new Pair<>(C1176270gbe.LJIILL, enterMethod);
                }
                EventBusWrapper.post(new C1175710gak(null, switchName, null, null, null));
                return;
            }
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ == null) {
                return;
            }
            ecommerceServiceLIZIZ.switchEcomTab(switchName, enterMethod, str2, null);
        }
    }
}
