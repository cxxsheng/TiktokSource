package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.ExecuteContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.android.shopping.model.abscontainer.PrePerformancePointType;
import com.bytedance.android.shopping.utils.PdpSchemaSkuEventCenter;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D0o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336390D0o extends CommonActionHandler<C336420D0r> implements ByteXGenericLifecycleObserver {
    public final AnchorV4VM a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public C336390D0o(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C336420D0r> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        Intrinsics.checkNotNullParameter(action, "action");
        return CheckParamResult.Companion.normalResult(C0D10.LIZ(map));
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, C336420D0r c336420D0r, ActionUIContext actionUIContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, C336420D0r c336420D0r, ActionUIContext actionUIContext, ExecuteContext executeContext) {
        String strLIZJ;
        C0D12<InterfaceC349760Dgh> c0d12StartupSkuBuyController;
        InterfaceC349760Dgh interfaceC349760DghLIZJ;
        String queryParam;
        InterfaceC349760Dgh interfaceC349760DghLIZJ2;
        IECBuyNowService buyNowService;
        C336480D0x schemaUnion;
        C336420D0r c336420D0r2 = c336420D0r;
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
        long jCurrentTimeMillis = System.currentTimeMillis();
        CommonMeta commonMetaBl1 = this.a.bl1();
        String queryParam2 = null;
        if (commonMetaBl1 != null && (schemaUnion = commonMetaBl1.getSchemaUnion()) != null) {
            strLIZJ = schemaUnion.LIZJ();
        } else {
            strLIZJ = null;
        }
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(strLIZJ);
        if (strTakeIfNotEmpty == null) {
            CommonActionHandler.reportActionError$default(this, "ultimateBuy schema is nil", actionContext, action, actionUIContext, executeContext, null, null, 96, null);
            return;
        }
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (buyNowService = iEShoppingService.getBuyNowService()) != null) {
            c0d12StartupSkuBuyController = buyNowService.startupSkuBuyController();
            if (c0d12StartupSkuBuyController != null) {
                c0d12StartupSkuBuyController.LIZ(Long.valueOf(jCurrentTimeMillis), PrePerformancePointType.PAGE_INIT.getValue());
                c0d12StartupSkuBuyController.LIZIZ(actionContext.getActivity(), strTakeIfNotEmpty, new EntranceInfoScene("sku", "orderUrl"), new ALambdaS230S0300000_7(c336420D0r2, this, actionUIContext, 39));
            }
        } else {
            c0d12StartupSkuBuyController = null;
        }
        PdpSchemaSkuEventCenter pdpSchemaSkuEventCenter = this.a.p2;
        if (c0d12StartupSkuBuyController != null && (interfaceC349760DghLIZJ2 = c0d12StartupSkuBuyController.LIZJ()) != null) {
            queryParam2 = interfaceC349760DghLIZJ2.getQueryParam("sku_session_id");
        }
        String str = "";
        if (queryParam2 == null) {
            queryParam2 = "";
        }
        if (c0d12StartupSkuBuyController != null && (interfaceC349760DghLIZJ = c0d12StartupSkuBuyController.LIZJ()) != null && (queryParam = interfaceC349760DghLIZJ.getQueryParam("scene_type")) != null) {
            str = queryParam;
        }
        pdpSchemaSkuEventCenter.LIZJ(queryParam2, new C0D11(str));
    }
}
