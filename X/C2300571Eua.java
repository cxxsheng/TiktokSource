package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.canvas.CanvasServiceCn;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Eua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2300571Eua extends AbstractC2300551EuY {
    public Exception LIZIZ;
    public String LIZJ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((CanvasServiceCn) this.LIZ.getService(CanvasServiceCn.class)).createCanvasEnvSync(new CanvasServiceCn.CanvasCallback() { // from class: X.1Euc
            @Override // com.bytedance.bdp.appbase.service.protocol.canvas.CanvasServiceCn.CanvasCallback
            public final void onFail(Exception exc) {
                this.LIZ.LIZIZ = exc;
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.canvas.CanvasServiceCn.CanvasCallback
            public final void onSuccess(CanvasServiceCn.CanvasCallback.EngineType engineType) {
                Intrinsics.checkNotNullParameter(engineType, "engineType");
                this.LIZ.LIZJ = engineType.toString();
            }
        });
        if (!TextUtils.isEmpty(this.LIZJ)) {
            C2300561EuZ c2300561EuZ = new C2300561EuZ();
            c2300561EuZ.LIZ.put("engineType", this.LIZJ);
            return buildOkResult(c2300561EuZ.LIZ);
        }
        return buildNativeException(this.LIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2300571Eua(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZJ = "";
    }
}
