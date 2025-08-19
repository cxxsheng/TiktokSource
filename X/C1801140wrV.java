package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.service.protocol.api.CpApiStateService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801140wrV extends AbstractC1801130wrU {
    public final CpApiStateService LIZIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void onCallbackData(ApiCallbackData apiCallbackData) {
        Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
        super.onCallbackData(apiCallbackData);
        this.LIZIZ.changeCpApiState(getApiName(), CpApiStateService.CpApiStateType.DEFAULT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1801140wrV(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = (CpApiStateService) this.LIZ.getService(CpApiStateService.class);
    }
}
