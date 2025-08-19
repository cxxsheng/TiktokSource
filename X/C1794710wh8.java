package X;

import com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wh8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1794710wh8 extends AbstractC1794700wh7 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
    public final ApiCallbackData LIZ(C1794720wh9 paramParser) throws JSONException {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = buildInternalError("");
        JSONObject jSONObject = paramParser.LIZLLL;
        jSONObject.putOpt("usage", paramParser.LIZIZ);
        jSONObject.putOpt("interactiveMode", paramParser.LIZJ);
        ((NativeViewManager) this.LIZ.getService(NativeViewManager.class)).createNativeView(jSONObject, "INTERACT_BUTTON", new ExtendDataFetchListener<SandboxJsonObject, NativeViewManager.NativeViewError>() { // from class: X.0wh5
            /* JADX WARN: Type inference failed for: r0v3, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onCommonError(ExtendDataFetchResult<SandboxJsonObject, NativeViewManager.NativeViewError> operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                Ref.ObjectRef<ApiCallbackData> objectRef2 = objectRef;
                C1794710wh8 c1794710wh8 = this;
                String errMsg = operateResult.getErrMsg();
                if (errMsg == null) {
                    errMsg = "";
                }
                objectRef2.element = c1794710wh8.buildInternalError(errMsg);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onSuccess(SandboxJsonObject sandboxJsonObject) {
                SandboxJsonObject data = sandboxJsonObject;
                Intrinsics.checkNotNullParameter(data, "data");
                objectRef.element = this.buildOkResult(data);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [T, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData] */
            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onBusinessError(Enum failType, ExtendDataFetchResult operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                objectRef.element = this.buildInternalError("create button fail");
            }
        });
        return (ApiCallbackData) objectRef.element;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1794710wh8(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
