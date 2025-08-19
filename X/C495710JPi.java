package X;

import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.minigame.merge.miniapp.component.nativeview.NativeComponentService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C495710JPi {
    public static final /* synthetic */ int LIZ = 0;

    public static ApiCallbackData LIZ(ApiInvokeInfo apiInvokeInfo, ExtendOperateResult result) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            return ApiCallbackData.Builder.Companion.createOk(apiInvokeInfo.getApiName()).build();
        }
        if (result.isCustomerBizError()) {
            String str = "";
            if (result.getFailType() == NativeComponentService.ComponentServiceError.COMPONENT_NOT_FOUND) {
                ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
                String apiName = apiInvokeInfo.getApiName();
                String errMsg = result.getErrMsg();
                if (errMsg != null) {
                    str = errMsg;
                }
                return companion.createFail(apiName, str, 21101).build();
            }
            String apiName2 = apiInvokeInfo.getApiName();
            String errMsg2 = result.getErrMsg();
            if (errMsg2 != null) {
                str = errMsg2;
            }
            return CallbackDataHelper.buildInternalError(apiName2, str);
        }
        return CallbackDataHelper.buildCommonErrorResult(apiInvokeInfo.getApiName(), result);
    }
}
